package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.Location;
import com.ordermanagement.preparation.domain.Product;
import com.ordermanagement.preparation.domain.Role;
import com.ordermanagement.preparation.domain.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryUserRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.argThat;
import static org.mockito.Mockito.atMostOnce;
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
    public void administrateurExiste(String username) {
        User admin = new User(username, Role.ADMIN);
        when(userRepository.findByUsername(username))
                .thenReturn(Optional.of(admin));
    }

    @Étantdonné("un employé {string} existe dans le système")
    public void employeExiste(String username) {
        User employee = new User(username, Role.EMPLOYEE);
        when(userRepository.findByUsername(username))
                .thenReturn(Optional.of(employee));
    }

    @Étantdonné("un produit {string} existe dans le catalogue")
    public void produitExiste(String code) {
        Product product = new Product(code, "Produit " + code);
        when(productRepository.findByCode(code))
                .thenReturn(Optional.of(product));
    }

    @Étantdonné("l'emplacement {string} est libre")
    public void emplacementLibre(String locStr) {
        Location loc = parseLocation(locStr);
        when(productRepository.findByLocation(loc)).thenReturn(Optional.empty());
    }

    @Étantdonné("l'emplacement {string} est déjà assigné au produit {string}")
    public void emplacementDejaAssigne(String locStr, String code) {
        Location loc = parseLocation(locStr);
        Product product = new Product(code, "Produit " + code);
        product.setLocation(loc);
        when(productRepository.findByLocation(loc)).thenReturn(Optional.of(product));
    }

    @Quand("l'administrateur {string} assigne l'emplacement {string} au produit {string}")
    public void administrateurAssigne(String username, String locStr, String productCode) {
        performAssign(username, locStr, productCode);
    }

    @Quand("l'employé {string} tente d'assigner l'emplacement {string} au produit {string}")
    public void employeTenteAssigner(String username, String locStr, String productCode) {
        performAssign(username, locStr, productCode);
    }

    private void performAssign(String username, String locStr, String productCode) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Location location = parseLocation(locStr);
        try {
            productService.assignLocationToProduct(user, productCode, location);
        } catch (Exception e) {
            throwable = e;
        }
    }

    @Alors("le produit {string} a pour emplacement {string}")
    public void produitAPourEmplacement(String productCode, String locStr) {
        Location loc = parseLocation(locStr);
        Product product = new Product(productCode, "Produit " + productCode);
        product.setLocation(loc);

        verify(productRepository).save(argThat(saved ->
                saved.getCode().equals(productCode)
                        && saved.getLocation().isPresent()
                        && saved.getLocation().get().equals(loc)
        ));
    }

    @Alors("aucun autre produit n'occupe l'emplacement {string}")
    public void aucunAutreProduitNoccupe(String locStr) {
        Location loc = parseLocation(locStr);
        verify(productRepository, atMostOnce()).findByLocation(loc);
    }

    @Alors("un message d'erreur est affiché")
    public void messageErreurEstAffiche() {
        assertNotNull(throwable, "Expected an exception but none was thrown");
    }

    @Alors("le message indique que l'emplacement {string} est déjà occupé par le produit {string}")
    public void messageIndiqueEmplacementDejaOccupe(String locStr, String code) {
        assertNotNull(throwable);
        assertTrue(throwable.getMessage().contains(locStr));
        assertTrue(throwable.getMessage().contains(code));
    }

    @Alors("un message d'erreur est affiché indiquant que l'opération nécessite les droits d'administrateur")
    public void messageErreurDroitsAdministrateur() {
        assertNotNull(throwable);
        assertTrue(throwable.getMessage().toLowerCase().contains("administrateur"));
    }

    private Location parseLocation(String locStr) {
        String aisle = locStr.substring(0, 1);
        String shelf = locStr.substring(1);
        return new Location(aisle, shelf);
    }
}