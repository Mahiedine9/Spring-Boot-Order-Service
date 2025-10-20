package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.component.PreparationZoneCatalog;
import com.ordermanagement.preparation.domain.exception.PreparationZoneNotFoundException;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Objects;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.when;

public class PreparationZoneSpec {

    @Autowired
    private PreparationZoneService preparationZoneService;

    @Autowired
    private PreparationZoneRepository preparationZoneRepository;

    private Throwable throwable;

    private Set<PreparationZone> preparationZones;

    @Étantdonné("une zone de préparation {string} existe avec le numéro {string} et la capacité {string}")
    public void une_zone_de_preparation_existe_avec_le_numero_et_la_capacite(String zoneName,
                                                                             String zoneNumber,
                                                                             String zoneCapacity) {
        PreparationZoneCatalog preparationZoneCatalog = PreparationZoneCatalog.with(Set.of(
                PreparationZone.builder()
                        .name(zoneName)
                        .number(Integer.parseInt(zoneNumber))
                        .capacity(Integer.parseInt(zoneCapacity))
                        .build()
        ));

        preparationZoneRepository.save(preparationZoneCatalog);
    }

    @Étantdonné("une zone de préparation {string} existe")
    public void une_zone_de_preparation_existe(String zoneName) {
        when(preparationZoneRepository.get()).thenReturn(
                PreparationZoneCatalog.with(Set.of(
                        PreparationZone.builder()
                                .name(zoneName)
                                .number(101)
                                .capacity(20)
                                .build())
                )
        );
    }

    @Étantdonné("plusieurs zones de préparation existent dans le système")
    public void plusieurs_zones_de_preparation_existent_dans_le_systeme() {
        PreparationZoneCatalog preparationZoneCatalog = PreparationZoneCatalog.with(
                Set.of(
                        PreparationZone.builder()
                                .name("Zone F1")
                                .number(101)
                                .capacity(20)
                                .storageLevel(StorageLevel.FROZEN)
                                .build(),
                        PreparationZone.builder()
                                .name("Zone S1")
                                .number(102)
                                .capacity(15)
                                .storageLevel(StorageLevel.AMBIENT)
                                .build(),
                        PreparationZone.builder()
                                .name("Zone S2")
                                .number(103)
                                .capacity(25)
                                .storageLevel(StorageLevel.CHILLED)
                                .build()
                )
        );

        preparationZoneRepository.save(preparationZoneCatalog);
    }

    @Quand("l'utilisateur {string} crée la zone {string} avec le numéro {int}, la capacité {int} et le niveau de conservation {string}")
    public void l_utilisateur_cree_la_zone_avec_le_numero_la_capacite_et_le_niveau_de_conservation(String username,
                                                                                                   String zoneName,
                                                                                                   int zoneNumber,
                                                                                                   int zoneCapacity,
                                                                                                   String zoneStorageLevel) {
        PreparationZone preparationZone = PreparationZone.builder()
                .name(zoneName)
                .number(zoneNumber)
                .capacity(zoneCapacity)
                .storageLevel(StorageLevel.from(zoneStorageLevel))
                .build();

        try {
            preparationZoneService.createPreparationZone(preparationZone);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Quand("l'utilisateur {string} modifie la zone {string} pour changer le numéro en {int} et la capacité en {int}")
    public void l_utilisateur_modifie_la_zone_pour_changer_le_numero_en_et_la_capacite_en(String username,
                                                                                          String zoneName,
                                                                                          int newZoneNumber,
                                                                                          int newZoneCapacity) {
        try {
            PreparationZone existingZone = preparationZoneRepository.get().getPreparationZones().stream()
                    .filter(zone -> zone.getName().equals(zoneName))
                    .findFirst()
                    .orElseThrow(() -> new PreparationZoneNotFoundException("Zone not found: " + zoneName));

            PreparationZone updatedZone = PreparationZone.builder()
                    .name(existingZone.getName())
                    .number(newZoneNumber)
                    .capacity(newZoneCapacity)
                    .storageLevel(existingZone.getStorageLevel())
                    .build();

            preparationZoneService.updatePreparationZone(updatedZone);

        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Quand("un utilisateur {string} demande la liste des zones de préparation pour le niveau de conservation {string}")
    public void un_utilisateur_demande_la_liste_des_zones_de_preparation_pour_le_niveau_de_conservation(String username,
                                                                                                        String storageLevel) {
        StorageLevel level = StorageLevel.from(storageLevel);
        try {
            preparationZones = preparationZoneService.getPreparationZonesByStorageLevel(level);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Quand("l'utilisateur {string} supprime la zone {string}")
    public void l_utilisateur_supprime_la_zone(String username, String zoneName) {
        try {
            preparationZoneService.deletePreparationZone(zoneName);
        } catch (Throwable e) {
            throwable = e;
        }
    }

    @Alors("la zone de préparation {string} a pour numéro {int} et pour capacité {int}")
    public void la_zone_de_preparation_apour_numero_et_pour_capacite(String zoneName,
                                                                     int zoneNumber,
                                                                     int capacity) {
        PreparationZone expectedZone = PreparationZone.builder()
                .name(zoneName)
                .number(zoneNumber)
                .capacity(capacity)
                .build();

        assertThat(preparationZoneRepository.get().getPreparationZones().contains(expectedZone));
    }

    @Alors("la zone de préparation {string} est enregistrée avec le niveau de conservation {string}, le numéro {int} et la capacité {int}")
    public void la_zone_de_preparation_est_enregistree_avec_le_niveau_de_conservation_le_numero_et_la_capacite(String zoneName,
                                                                                                               String zoneStorageLevel,
                                                                                                               int zoneNumber,
                                                                                                               int zoneCapacity) {

        PreparationZone expectedZone = PreparationZone.builder()
                .name(zoneName)
                .number(zoneNumber)
                .capacity(zoneCapacity)
                .storageLevel(StorageLevel.from(zoneStorageLevel))
                .build();

        assertThat(throwable).isNull();
        assertThat(preparationZoneRepository.get().getPreparationZones().contains(expectedZone));
    }

    @Alors("la zone {string} n'existe plus dans le système")
    public void la_zone_n_existe_plus_dans_le_systeme(String zoneName) {
        assertThat(preparationZoneRepository.get().getPreparationZones()
                .stream()
                .noneMatch(zone -> Objects.equals(zone.getName(), zoneName)))
                .isTrue();
    }

    @Alors("seules les zones de préparation ayant le niveau {string} sont affichées")
    public void seules_les_zones_de_preparation_ayant_le_niveau_sont_affichees(String storageLevel) {
        StorageLevel expectedLevel = StorageLevel.from(storageLevel);

        assertThat(preparationZones.stream()
                .allMatch(preparationZone -> Objects.equals(preparationZone.getStorageLevel(), expectedLevel)))
                .isTrue();
    }
}
