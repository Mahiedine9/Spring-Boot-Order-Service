package com.ordermanagement.preparation.features.steps;

import com.ordermanagement.preparation.application.PreparationZoneService;
import com.ordermanagement.preparation.domain.model.PreparationZone;
import com.ordermanagement.preparation.domain.model.StorageLevel;
import com.ordermanagement.preparation.domain.port.PreparationZoneRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Étantdonné;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class PreparationZoneSpec {

    @Autowired
    private PreparationZoneService preparationZoneService;

    @Autowired
    private PreparationZoneRepository preparationZoneRepository;

    private Throwable throwable;


    @Étantdonné("une zone de préparation {string} existe avec le numéro {string} et la capacité {string}")
    public void une_zone_de_preparation_existe_avec_le_numero_et_la_capacite(String arg0, String arg1, String arg2) {
        //when(preparationZoneRepository.
    }

    @Quand("l'utilisateur {string} crée la zone {string} avec le numéro {int}, la capacité {int} et le niveau de conservation {string}") // TODO : cucumber mapper
    public void l_utilisateur_cree_la_zone_avec_le_numero_la_capacite_et_le_niveau_de_conservation(String username, String zoneName, int zoneNumber, int zoneCapacity, String zoneStorageLevel) {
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

    @Alors("la zone de préparation {string} est enregistrée avec le niveau de conservation {string}, le numéro {string} et la capacité {int}")
    public void la_zone_de_preparation_est_enregistree_avec_le_niveau_de_conservation_le_numero_et_la_capacite(String zoneName, String zoneStorageLevel, Integer zoneNumber, int zoneCapacity) {
        PreparationZone expectedZone = PreparationZone.builder()
                .name(zoneName)
                .number(zoneNumber)
                .capacity(zoneCapacity)
                .storageLevel(StorageLevel.from(zoneStorageLevel))
                .build();

        assertThat(preparationZoneRepository.get().getPreparationZones().contains(expectedZone));
    }
}
