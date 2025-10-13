package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.exception.ProductServiceException;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryUserRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.atMostOnce;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ProductLocationSpec {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InMemoryUserRepository userRepository;

    @Autowired
    private ProductService productService;

    private Throwable throwable;

    @Étantdonné("un administrateur {string} existe dans le système")
    public void administrateur_existe_dans_le_systeme(String username) {
        when(userRepository.findByUsername(username))
                .thenReturn(Optional.of(User.adminFrom(username)));
    }

    @Étantdonné("un employé {string} existe dans le système")
    public void employe_existe_dans_le_systeme(String username) {
        when(userRepository.findByUsername(username))
                .thenReturn(Optional.of(User.employeeFrom(username)));
    }

    @Étantdonné("un produit {string} existe dans le catalogue")
    public void produit_existe_dans_le_catalogue(String productCode) { // TODO Cucumber mapper
        when(productRepository.findByCode(ProductCode.from(productCode)))
                .thenReturn(Optional.of(Product.from(ProductCode.from(productCode), "Produit " + productCode)));
    }

    @Étantdonné("l'emplacement {string} est libre")
    public void emplacement_est_libre(String productLocation) {
        Location location = Location.from(productLocation);
        when(productRepository.findByLocation(location)).thenReturn(Optional.empty());
    }

    @Étantdonné("l'emplacement {string} est occupé par le produit {string}")
    public void emplacement_occupe_par_le_produit(String productLocation, String productCode) { // TODO Cucumber mapper
        Location loc = Location.from(productLocation);
        when(productRepository.findByLocation(loc)).thenReturn(
                Optional.of(
                        Product.from(ProductCode.from(productCode), "Produit" + productCode)
                ));
    }

    @Étantdonné("l'emplacement {string} est déjà assigné au produit {string}")
    public void emplacement_deja_assigne_au_produit(String productLocation, String productCode) { // TODO Cucumber mapper
        Location loc = Location.from(productLocation);
        Product product = Product.from(ProductCode.from(productCode), "Produit" + productCode);
        product.setLocation(loc);
        when(productRepository.findByLocation(loc)).thenReturn(Optional.of(product));
    }

    @Quand("l'utilisateur {string} assigne l'emplacement {string} au produit {string}")
    public void administrateur_assigne_l_emplacement_au_produit(String username, String productLocation, String productCode) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Location location = Location.from(productLocation);
        try {
            productService.assignLocationToProduct(user, ProductCode.from(productCode), location);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Alors("le produit {string} a pour emplacement {string}")
    public void produit_apour_emplacement(String productCode, String productLocation) {
        Location location = Location.from(productLocation);

        Product product = productRepository.findByCode(ProductCode.from(productCode))
                .orElseThrow();

        assertTrue(product.getLocation().isPresent());
        assertEquals(location, product.getLocation().get());
    }

    @Alors("aucun autre produit n'occupe l'emplacement {string}")
    public void aucun_autre_produit_n_occupe_l_emplacement(String productLocation) {
        verify(productRepository, atMostOnce()).findByLocation(Location.from(productLocation));
    }

    @Alors("un message d'erreur est affiché")
    public void message_erreur_est_affiche() {
        assertNotNull(throwable, "Expected an exception but none was thrown");
    }

    @Alors("le message d'erreur indique que l'emplacement {string} est déjà occupé par le produit {string}")
    public void message_d_erreur_indique_que_emplacement_deja_occupe(String productLocation, String productCode) {
        assertNotNull(throwable);
        assertTrue(throwable.getMessage().contains(productLocation));
        assertTrue(throwable.getMessage().contains(productCode));
    }

    @Alors("un message d'erreur est affiché indiquant que l'opération nécessite les droits d'administrateur")
    public void message_erreur_droits_administrateur() {
        assertNotNull(throwable);
        assertTrue(throwable.getMessage().toLowerCase().contains("administrateur"));
    }

    @Alors("l'assignation de l'emplacement est rejetée")
    public void l_assignation_de_lemplacement_est_rejetee() {
        assertThat(throwable)
                .isNotNull()
                .isInstanceOf(ProductServiceException.class);
        Mockito.verify(productRepository, times(0)).save(Mockito.any());
    }
}