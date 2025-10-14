package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.ProductService;
import com.ordermanagement.preparation.domain.exception.ProductServiceException;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.model.User;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import com.ordermanagement.preparation.infra.InMemoryUserRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Etantdonné;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

public class ProductStorageSpec {

    @Autowired
    private ProductService productService;

    @Autowired
    private InMemoryUserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    private Throwable throwable;

    @Étantdonné("un produit {string} existe avec le niveau de conservation {string}")
    public void un_produit_existe_avec_le_niveau_de_conservation(String productCode, String storageLevel) {
        when(productRepository.findByCode(ProductCode.from(productCode)))
                .thenReturn(Optional.of(Product.builder()
                        .productCode(ProductCode.from(productCode))
                        .storageLevel(StorageLevel.from(storageLevel))
                        .build()));
    }

    @Quand("l'utilisateur {string} assigne le niveau de conservation {string} au produit {string}")
    public void l_utilisateur_assigne_le_niveau_de_conservation_au_produit(String username, String storageLevel, String productCode) {
        User user = userRepository.findByUsername(username).orElseThrow();
        StorageLevel level = StorageLevel.from(storageLevel);

        try {
            productService.assignStorageLevelToProduct(user, ProductCode.from(productCode), level);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Alors("le produit {string} a pour niveau de conservation {string}")
    public void le_produit_a_pour_niveau_de_conservation(String productCode, String storageLevel) {
        StorageLevel level = StorageLevel.from(storageLevel);

        Product product = productRepository.findByCode(ProductCode.from(productCode))
                .orElseThrow();

        assertEquals(product.getStorageLevel(), level);
    }

    @Alors("l'assignation du niveau de conservation est rejetée")
    public void l_assignation_du_niveau_de_conservation_est_rejetee() {
        assertThat(throwable)
                .isNotNull()
                .isInstanceOf(ProductServiceException.class);
        Mockito.verify(productRepository, times(0)).save(Mockito.any());
    }

    @Alors("le message d'erreur indique que l'opération nécessite les droits d'administrateur")
    public void message_d_erreur_indique_que_l_operation_necessite_les_droits_d_administrateur() {
        assertNotNull(throwable);
        assertTrue(throwable.getMessage().toLowerCase().contains("administrateur"));
    }
}
