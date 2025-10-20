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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

public class PickingSpec {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PickingListService pickingListService;

    @Autowired
    private AislePickingService aislePickingService;

    private List<Product> generatedPickingList;

    private List<Product> waitingProducts;

    private Throwable throwable;

    @Étantdonné("des commandes à livrer dans les {int} prochaines heures")
    public void des_commandes_a_livrer_dans_les_prochaines_heures(int arg0) {
        // do nothing
    }

    @Étantdonné("des produits associés à ces commandes répartis dans différentes allées")
    public void des_produits_associes_aces_commandes_repartis_dans_differentes_allees() {
        Set<Product> products = Set.of(
                Product.builder()
                        .productCode(ProductCode.from("P001"))
                        .location(Location.from("A10"))
                        .storageLevel(StorageLevel.AMBIENT)
                        .isPicked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P002"))
                        .location(Location.from("B14"))
                        .storageLevel(StorageLevel.CHILLED)
                        .isPicked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P003"))
                        .location(Location.from("C13"))
                        .storageLevel(StorageLevel.FROZEN)
                        .isPicked(true)
                        .build()
        );

        when(productRepository.get()).thenReturn(ProductCatalog.with(products));
    }

    @Étantdonné("certains produits ont déjà été prélevés")
    public void certains_produits_ont_deja_ete_preleves() {
        // do nothing
    }

    @Étantdonné("une liste de produits à prélever dans l'allée {string}")
    public void une_liste_de_produits_a_prelever_dans_l_allee(String aisleToPick) {
        Aisle aisle = Aisle.valueOf(aisleToPick);

        List<Product> products = List.of(
                Product.builder()
                        .productCode(ProductCode.from("P010"))
                        .storageLevel(StorageLevel.CHILLED)
                        .isPicked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P011"))
                        .storageLevel(StorageLevel.CHILLED)
                        .isPicked(false)
                        .build()
        );
        when(productRepository.findByAisle(aisle)).thenReturn(products);
    }

    @Étantdonné("tous les produits de l'allée {string} ont été prélevés")
    public void tous_les_produits_de_l_allee_ont_ete_preleves(String aisleValue) {
        Aisle aisle = Aisle.valueOf(aisleValue);
        List<Product> picked = productRepository.findByAisle(aisle)
                .stream()
                .map(product -> product.withPicked(true))
                .toList();
        when(productRepository.findByAisle(aisle)).thenReturn(picked);
    }

    @Étantdonné("plusieurs allées en cours de picking")
    public void plusieurs_allees_en_cours_de_picking() {
        List<Product> products = List.of(
                Product.builder()
                        .productCode(ProductCode.from("P100"))
                        .location(Location.from("A10"))
                        .isPicked(false)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P101"))
                        .location(Location.from("C11"))
                        .isPicked(true)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P102"))
                        .location(Location.from("B10"))
                        .isPicked(false).build()
        );
        when(productRepository.get()).thenReturn(ProductCatalog.with(Set.copyOf(products)));
    }

    @Étantdonné("certaines allées ont déjà été complètement prélevées")
    public void certaines_allees_ont_deja_ete_completement_prelevees() {
        // do nothing
    }

    @Étantdonné("aucune commande n'est prévue pour les 4 prochaines heures")
    public void aucune_commande_nest_prevue_pour_les_prochaines_heures() {
        when(productRepository.get()).thenReturn(ProductCatalog.EMPTY);
    }

    @Quand("l'employé demande la liste des produits à prélever")
    public void l_employe_demande_la_liste_des_produits_aprelever() {
        try {
            generatedPickingList = pickingListService.generatePickingList();
        } catch (Throwable t) {
            throwable = t;
        }
    }

    @Quand("l'employé valide le picking de l'allée {string}")
    public void l_employe_valide_le_picking_de_lallee(String aisleValue) {
        Aisle aisle = Aisle.valueOf(aisleValue);

        try {
            aislePickingService.validateAislePicking(aisle);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Quand("l'employé consulte l'état d'avancement du picking")
    public void employe_consulte_l_etat_d_avancement_du_picking() {
        generatedPickingList = pickingListService.getUnfinishedAisles();
    }

    @Quand("l'employé demande la liste des produits à préparer pour le niveau de conservation {string}")
    public void l_employe_demande_la_liste_des_produits_apreparer_pour_le_niveau_de_conservation(String storageLevelValue) {
        StorageLevel storageLevel = StorageLevel.from(storageLevelValue);

        waitingProducts = productRepository.get().getProducts().stream()
                .filter(product -> product.getStorageLevel().equals(storageLevel))
                .filter(Product::isPicked)
                .toList();
    }

    @Alors("le système affiche la liste des produits non encore prélevés")
    public void le_systeme_affiche_la_liste_des_produits_non_encore_preleves() {
        assertNotNull(generatedPickingList);
        assertFalse(generatedPickingList.isEmpty());
        assertTrue(generatedPickingList.stream().noneMatch(Product::isPicked));
    }

    @Alors("le picking de l'allée {string} est marqué comme terminé")
    public void le_picking_de_lallee_est_marque_comme_termine(String aisleValue) {
        Aisle aisle = Aisle.valueOf(aisleValue);

        assertThat(aislePickingService.isPickingComplete(aisle)).isTrue();
    }

    @Alors("le système affiche les allées dont la préparation n'est pas encore terminée")
    public void le_systeme_affiche_les_allees_dont_la_preparation_nest_pas_encore_terminee() {
        List<String> unfinished = generatedPickingList.stream()
                .map(product -> product.getLocation().aisle().name())
                .distinct()
                .toList();

        assertThat(unfinished).containsExactlyInAnyOrder("A", "B");
    }

    @Alors("la liste est vide")
    public void la_liste_est_vide() {
        assertThat(generatedPickingList).isEmpty();
    }

    @Étantdonné("les produits ont été prélevés dans les allées")
    public void les_produits_ont_ete_preleves_dans_les_allees() {
        Set<Product> pickedProducts = Set.of(
                Product.builder()
                        .productCode(ProductCode.from("P001"))
                        .storageLevel(StorageLevel.AMBIENT)
                        .isPicked(true)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P002"))
                        .storageLevel(StorageLevel.CHILLED)
                        .isPicked(true)
                        .build(),
                Product.builder()
                        .productCode(ProductCode.from("P003"))
                        .storageLevel(StorageLevel.AMBIENT)
                        .isPicked(true)
                        .build()
        );

        when(productRepository.get()).thenReturn(ProductCatalog.with(pickedProducts));
    }

    @Alors("le système retourne tous les produits prélevés pour le niveau {string}")
    public void le_systeme_retourne_tous_les_produits_preleves_pour_le_niveau(String storageLevelValue) {
        StorageLevel storageLevel = StorageLevel.from(storageLevelValue);

        assertThat(waitingProducts)
                .isNotEmpty()
                .allMatch(product -> product.getStorageLevel().equals(storageLevel) && product.isPicked());

    }
}
