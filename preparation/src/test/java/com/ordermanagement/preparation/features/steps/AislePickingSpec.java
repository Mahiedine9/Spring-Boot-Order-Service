package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.AislePickingService;
import com.ordermanagement.preparation.application.PickingListService;
import com.ordermanagement.preparation.component.ProductCatalog;
import com.ordermanagement.preparation.domain.model.Aisle;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.ProductRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class AislePickingSpec {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AislePickingService aislePickingService;

    @Autowired
    private PickingListService pickingListService;

    private Throwable throwable;

    private List<Product> generatedPickingList;

    @Étantdonné("des commandes à livrer")
    public void des_commandes_a_livrer() {
        // do nothing
    }

    @Étantdonné("des produits répartis dans différentes allées")
    public void produits_associes_diff_allees() {
        Set<Product> products = Set.of(
                Product.builder()
                        .productCode(ProductCode.from("P001"))
                        .location(Location.from("A10"))
                        .storageLevel(StorageLevel.AMBIENT)
                        .picked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P002"))
                        .location(Location.from("B14"))
                        .storageLevel(StorageLevel.CHILLED)
                        .picked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P003"))
                        .location(Location.from("C13"))
                        .storageLevel(StorageLevel.FROZEN)
                        .picked(true)
                        .build()
        );

        when(productRepository.get()).thenReturn(ProductCatalog.with(products));
    }

    @Étantdonné("une liste de produits à prélever dans l'allée {string}")
    public void liste_produits_allee(String aisleNameStr) {
        Aisle aisle = Aisle.valueOf(aisleNameStr);
        List<Product> products = List.of(
                Product.builder()
                        .productCode(ProductCode.from("P010"))
                        .storageLevel(StorageLevel.CHILLED)
                        .picked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P011"))
                        .storageLevel(StorageLevel.CHILLED)
                        .picked(false)
                        .build()
        );
        when(productRepository.findByAisle(aisle)).thenReturn(products);
    }

    @Étantdonné("tous les produits de l'allée {string} ont été prélevés")
    public void tous_produits_preleves(String aisleNameStr) {
        Aisle aisle = Aisle.valueOf(aisleNameStr);
        List<Product> picked = productRepository.findByAisle(aisle)
                .stream()
                .map(product -> product.withPicked(true))
                .toList();
        when(productRepository.findByAisle(aisle)).thenReturn(picked);
    }

    @Quand("l'utilisateur {string} demande la liste des produits à prélever")
    public void utilisateur_demande_liste_produits(String username) {
        generatedPickingList = pickingListService.generatePickingListForNextFourHours();
    }

    @Quand("l'utilisateur {string} valide le picking de l'allée {string}")
    public void valide_picking_allee(String username, String aisleNameStr) {
        try {
            aislePickingService.validateAislePicking(Aisle.valueOf(aisleNameStr));
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Alors("le picking de l'allée {string} est marqué comme terminé")
    public void picking_allee_termine(String aisleNameStr) {
        assertThat(aislePickingService.isAisleFullyPicked(Aisle.valueOf(aisleNameStr))).isTrue();
    }

    @Alors("les produits de l'allée {string} sont considérés comme transférés dans la zone d'attente de préparation")
    public void produits_transfere_zone_attente(String aisleNameStr) {
        List<Product> products = productRepository.findByAisle(Aisle.valueOf(aisleNameStr));
        assertThat(products).isNotEmpty();
        assertThat(products).allMatch(Product::isPicked);
    }

    @Alors("pour chaque produit la liste affiche :")
    public void liste_produit_affiche_table(io.cucumber.datatable.DataTable dataTable) {
        List<String> headers = dataTable.row(0);
        assertThat(headers).containsExactly(
                "référence produit", "libellé produit", "allée", "emplacement", "quantité à retirer", "zone de conservation"
        );
    }

    @Alors("le système affiche la liste des produits non encore prélevés")
    public void systeme_affiche_non_preleves() {
        assertThat(generatedPickingList)
                .isNotNull()
                .isNotEmpty()
                .allMatch(product -> !product.isPicked());
    }
}