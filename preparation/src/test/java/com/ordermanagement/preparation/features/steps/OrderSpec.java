package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.OrderPreparationService;
import com.ordermanagement.preparation.component.OrderCatalog;
import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.LockerNumber;
import com.ordermanagement.preparation.domain.model.Order;
import com.ordermanagement.preparation.domain.model.OrderNumber;
import com.ordermanagement.preparation.domain.model.OrderStatus;
import com.ordermanagement.preparation.domain.model.Product;
import com.ordermanagement.preparation.domain.model.ProductCode;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.OrderRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Objects;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class OrderSpec {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderPreparationService orderPreparationService;

    private List<Order> pendingOrders;

    private List<Product> preparedProducts;

    private OrderNumber currentOrderNumber;

    private Throwable throwable;

    @Étantdonné("il y a des commandes à livrer dans les 60 prochaines minutes")
    public void il_y_a_des_commandes_alivrer_dans_les_prochaines_minutes() {
        Set<Order> orders = Set.of(
                Order.builder()
                        .orderNumber(OrderNumber.from(1232))
                        .status(OrderStatus.PENDING)
                        .products(List.of())
                        .build(),
                Order.builder()
                        .orderNumber(OrderNumber.from(1233))
                        .status(OrderStatus.PENDING)
                        .products(List.of())
                        .build()
        );
        when(orderRepository.get()).thenReturn(OrderCatalog.with(orders));
    }

    @Étantdonné("une commande {int} à préparer")
    public void une_commande_a_preparer(int orderNumber) {
        currentOrderNumber = OrderNumber.from(orderNumber);
        Set<Order> orders = Set.of(
                Order.builder()
                        .orderNumber(currentOrderNumber)
                        .status(OrderStatus.PENDING)
                        .products(List.of(
                                Product.builder()
                                        .productCode(ProductCode.from("P001"))
                                        .productLabel("Bouteille d’eau")
                                        .location(Location.from("A11"))
                                        .productQuantity(2)
                                        .storageLevel(StorageLevel.AMBIENT)
                                        .isPicked(false)
                                        .build()
                        )).build()
        );
        when(orderRepository.get()).thenReturn(OrderCatalog.with(orders));
    }

    @Étantdonné("un casier numéro {int}")
    public void un_casier_numero(Integer lockerNumber) {
        // do nothing
    }


    @Étantdonné("le casier {int} en cours de préparation")
    public void le_casier_en_cours_de_preparation(int lockerNumber) {
        Set<Order> orders = Set.of(
                Order.builder()
                        .orderNumber(OrderNumber.from(156))
                        .status(OrderStatus.PENDING)
                        .lockerNumber(LockerNumber.from(lockerNumber))
                        .products(List.of(
                                Product.builder()
                                        .productCode(ProductCode.from("P001"))
                                        .productLabel("Produit 1")
                                        .location(Location.of(null, null))
                                        .productQuantity(1)
                                        .storageLevel(StorageLevel.AMBIENT)
                                        .isPicked(false)
                                        .build(),
                                Product.builder()
                                        .productCode(ProductCode.from("P002"))
                                        .productLabel("Produit 2")
                                        .location(Location.of(null, null))
                                        .productQuantity(1)
                                        .storageLevel(StorageLevel.AMBIENT)
                                        .isPicked(false)
                                        .build()
                        ))
                        .build()
        );

        when(orderRepository.get()).thenReturn(OrderCatalog.with(orders));
    }

    @Étantdonné("le casier est plein")
    public void le_casier_est_plein() {
        // do nothing
    }

    @Étantdonné("tous les produits d'un niveau de température sont rangés")
    public void tous_les_produits_dun_niveau_de_temperature_sont_ranges() {
        Order order = Order.builder()
                .orderNumber(OrderNumber.from(177))
                .status(OrderStatus.PENDING)
                .products(List.of(
                        Product.builder()
                                .productCode(ProductCode.from("P001"))
                                .productLabel("Produit 1")
                                .storageLevel(StorageLevel.AMBIENT)
                                .isPicked(true)
                                .productQuantity(1)
                                .build(),
                        Product.builder()
                                .productCode(ProductCode.from("P002"))
                                .productLabel("Produit 2")
                                .storageLevel(StorageLevel.AMBIENT)
                                .isPicked(true)
                                .productQuantity(2)
                                .build(),
                        Product.builder()
                                .productCode(ProductCode.from("P003"))
                                .productLabel("Produit 3")
                                .storageLevel(StorageLevel.CHILLED)
                                .isPicked(false)
                                .productQuantity(1)
                                .build()))
                .build();

        OrderCatalog catalog = OrderCatalog.with(Set.of(order));

        when(orderRepository.get()).thenReturn(catalog);
    }

    @Étantdonné("tous les produits de la commande {int} ont été rangés dans les casiers")
    public void tous_les_produits_de_la_commande_ont_ete_ranges_dans_les_casiers(int orderNumber) {
        Order order = Order.builder()
                .orderNumber(OrderNumber.from(orderNumber))
                .status(OrderStatus.PENDING)
                .products(List.of(
                        Product.builder()
                                .productCode(ProductCode.from("P001"))
                                .productLabel("Produit 1")
                                .storageLevel(StorageLevel.AMBIENT)
                                .isPicked(true)
                                .productQuantity(1)
                                .build(),
                        Product.builder()
                                .productCode(ProductCode.from("P002"))
                                .productLabel("Produit 2")
                                .storageLevel(StorageLevel.CHILLED)
                                .isPicked(true)
                                .productQuantity(2)
                                .build()
                ))
                .build();

        OrderCatalog catalog = OrderCatalog.with(Set.of(order));

        when(orderRepository.get()).thenReturn(catalog);
    }

    @Quand("l'employé passe au niveau de température suivant pour la commande {int}")
    public void l_employe_passe_au_niveau_de_temperature_suivant_pour_la_commande(int orderNumber) {
        StorageLevel nextLevel = orderPreparationService.getNextStorageLevel(OrderNumber.from(orderNumber));
        preparedProducts = orderPreparationService.getRemainingProducts(OrderNumber.from(orderNumber), nextLevel);
    }

    @Quand("l'employé demande la liste des commandes à préparer")
    public void l_employe_demande_la_liste_des_commandes_apreparer() {
        try {
            pendingOrders = orderPreparationService.getOrdersToPrepare();
        } catch (Throwable t) {
            throwable = t;
        }
    }

    @Quand("l'employé commence la préparation de la commande {int} dans le casier {int} pour le niveau de température {string}")
    public void l_employe_commence_la_preparation_de_la_commande_dans_le_casier(int orderNumber, int lockerNumber, String storageLevelValue) {

        StorageLevel storageLevel = StorageLevel.from(storageLevelValue);

        preparedProducts = orderPreparationService.startPreparation(
                OrderNumber.from(orderNumber),
                LockerNumber.from(lockerNumber),
                storageLevel
        );
    }

    @Quand("l'employé range le produit {string} dans le casier {int}")
    public void l_employe_range_le_produit_dans_le_casier(String productCode, int lockerNumber) {
        try {
            orderPreparationService.addProductToLocker(
                    currentOrderNumber,
                    LockerNumber.from(lockerNumber),
                    ProductCode.from(productCode));
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Quand("l'employé termine le remplissage du casier {int}")
    public void l_employe_termine_le_remplissage_du_casier(int lockerNumber) {
        preparedProducts = orderPreparationService.finishLocker(LockerNumber.from(lockerNumber));
    }

    @Quand("l'employé termine la préparation de la commande {int}")
    public void l_employe_termine_la_preparation_de_la_commande(int orderNumber) {
        try {
            orderPreparationService.finalizeOrderIfComplete(OrderNumber.from(orderNumber), 1L);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Alors("le système affiche toutes les commandes à préparer")
    public void le_systeme_affiche_toutes_les_commandes_a_preparer() {
        assertThat(pendingOrders).isNotNull().isNotEmpty();
    }

    @Alors("chaque commande affiche son numéro et son statut")
    public void chaque_commande_affiche_son_numero_et_son_statut() {
        pendingOrders.forEach(o -> {
            assertThat(o.getOrderNumber()).isNotNull();
            assertThat(o.getStatus()).isNotNull();
        });
    }

    @Alors("le système fournit la liste des produits à préparer pour la commande {int} et ce niveau de température {string}")
    public void le_systeme_fournit_la_liste_des_produits_apreparer_pour_la_commande_et_ce_niveau_de_temperature(int orderNumber, String storageLevel) {
        assertThat(preparedProducts)
                .isNotNull()
                .isNotEmpty()
                .allMatch(product -> Objects.equals(product.getStorageLevel(), StorageLevel.from(storageLevel)));
    }

    @Alors("le produit {string} est associé au casier {int} pour la commande {int}")
    public void le_produit_est_associe_au_casier_pour_la_commande(String productCode, int lockerNumber, int orderNumber) {
        Order order = orderRepository.get().getOrders().stream()
                .filter(o -> o.getOrderNumber().equals(OrderNumber.from(orderNumber)))
                .findFirst()
                .orElseThrow();

        Product product = order.getProducts().stream()
                .filter(p -> p.getProductCode().equals(ProductCode.from(productCode)))
                .findFirst()
                .orElseThrow();

        assertThat(product.getLockerNumber()).isEqualTo(lockerNumber);
        assertThat(product.isPicked()).isTrue();
    }

    @Alors("le système enregistre les produits rangés")
    public void le_systeme_enregistre_les_produits_ranges() {
        Order order = orderRepository.get().getOrders().stream().findFirst().orElseThrow();
        assertThat(order.getProducts()).isNotEmpty();
        assertThat(order.getProducts()).allMatch(Product::isPicked);
    }

    @Alors("l'employé peut reprendre la préparation avec les produits restants")
    public void l_employe_peut_reprendre_la_preparation_avec_les_produits_restants() {
        assertThat(preparedProducts).isNotNull();
    }

    @Alors("le système fournit la liste des produits restants pour ce nouveau niveau")
    public void le_systeme_fournit_la_liste_des_produits_restants_pour_ce_nouveau_niveau() {
        assertThat(preparedProducts)
                .isNotNull()
                .isNotEmpty()
                .allMatch(product -> !product.isPicked());
    }

    @Alors("le statut de la commande {int} devient {string}")
    public void le_statut_de_la_commande_devient(int orderNumber, String expectedStatus) {
        Order order = orderRepository.get().getOrders().stream()
                .filter(o -> o.getOrderNumber().equals(OrderNumber.from(orderNumber)))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Order not found: " + orderNumber));

        assertThat(order.getStatus()).isEqualTo(OrderStatus.from(expectedStatus));
    }
}
