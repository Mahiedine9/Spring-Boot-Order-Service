package com.ordermanagement.withdrawal.features.steps;

import com.ordermanagement.withdrawal.application.DockService;
import com.ordermanagement.withdrawal.domain.exception.DockException;
import com.ordermanagement.withdrawal.domain.model.Dock;
import com.ordermanagement.withdrawal.domain.model.DockId;
import com.ordermanagement.withdrawal.domain.port.DockRepository;
import io.cucumber.java.fr.*;
import org.junit.jupiter.api.Assertions;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.Set;

public class DockManagementSteps {

    @Autowired DockService service;
    @Autowired DockRepository repo;

    String adminLogin;
    String userLogin;
    Set<Dock> lastList;
    Exception lastError;

    @Etantdonné("un administrateur {string} existe dans le système")
    public void admin_existe(String login) {
        this.adminLogin = login;
    }

    @Et("un employé {string} existe dans le système")
    public void user_existe(String login) {
        this.userLogin = login;
    }

    @Quand("l'utilisateur {string} consulte la liste des quais")
    public void liste_quais(String login) {
        lastList = service.list(login);
    }

    @Alors("la liste des quais est renvoyée")
    public void liste_renvoyee() {
        Assertions.assertNotNull(lastList);
    }

    @Et("chaque quai a un numéro unique compris entre {string} et {string}")
    public void numeros_uniques(String minStr, String maxStr) {
        int min = Integer.parseInt(minStr), max = Integer.parseInt(maxStr);
        lastList.forEach(d -> {
            int n = d.getId().getValue();
            Assertions.assertTrue(n >= min && n <= max);
        });
        long distinct = lastList.stream().map(d -> d.getId().getValue()).distinct().count();
        Assertions.assertEquals(lastList.size(), distinct);
    }

    @Etantdonné("aucun quai ne porte le numéro {string}")
    public void aucun_quai(String numStr) {
        int n = Integer.parseInt(numStr);
        Assertions.assertTrue(repo.findById(DockId.of(n)).isEmpty());
    }

    @Quand("l'utilisateur {string} crée le quai numéro {string} aux coordonnées \\({int}, {int}) avec la taille \\(longueur={int}, largeur={int})")
    public void creer_quai(String login, String numStr, int x, int y, int l, int w) {
        int n = Integer.parseInt(numStr);
        try {
            service.create(login, n, x, y, l, w);
            lastError = null;
        } catch (Exception e) {
            lastError = e;
        }
    }

    @Alors("le quai numéro {string} existe avec les coordonnées \\({int}, {int}) et la taille \\({int}, {int})")
    public void quai_existe(String numStr, int x, int y, int l, int w) {
        int n = Integer.parseInt(numStr);
        Dock d = repo.findById(DockId.of(n)).orElseThrow();
        Assertions.assertEquals(x, d.getCoordinates().getX());
        Assertions.assertEquals(y, d.getCoordinates().getY());
        Assertions.assertEquals(l, d.getSize().getLength());
        Assertions.assertEquals(w, d.getSize().getWidth());
    }

    @Etantdonné("un quai numéro {string} existe aux coordonnées \\({int}, {int}) avec la taille \\({int}, {int})")
    public void quai_existe_deja(String numStr, int x, int y, int l, int w) {
        int n = Integer.parseInt(numStr);
        service.create(adminLogin, n, x, y, l, w);
    }

    @Quand("l'utilisateur {string} met à jour le quai numéro {string} avec les coordonnées \\({int}, {int}) et la taille \\({int}, {int})")
    public void maj_quai(String login, String numStr, int x, int y, int l, int w) {
        int n = Integer.parseInt(numStr);
        service.update(login, n, x, y, l, w);
    }

    @Alors("le quai numéro {string} a les coordonnées \\({int}, {int}) et la taille \\({int}, {int})")
    public void quai_mis_ajour(String numStr, int x, int y, int l, int w) {
        quai_existe(numStr, x, y, l, w);
    }

    @Etantdonné("un quai numéro {string} existe")
    public void quai_simple_existe(String numStr) {
        int n = Integer.parseInt(numStr);
        if (repo.findById(DockId.of(n)).isEmpty()){
            service.create(adminLogin, n, 0, 0, 1, 1);
        }
    }

    @Quand("l'utilisateur {string} supprime le quai numéro {string}")
    public void supprimer_quai(String login, String numStr) {
        int n = Integer.parseInt(numStr);
        service.delete(login, n);
    }

    @Alors("le quai numéro {string} n'existe plus")
    public void quai_nexiste_plus(String numStr) {
        int n = Integer.parseInt(numStr);
        Optional<Dock> d = repo.findById(DockId.of(n));
        Assertions.assertTrue(d.isEmpty());
    }

    @Alors("l'opération est rejetée pour absence de droits administrateur")
    public void rejet_sans_droits() {
        Assertions.assertNotNull(lastError);
        Assertions.assertTrue(lastError instanceof DockException
                && lastError.getMessage().toLowerCase().contains("administr"));
    }

    @Alors("l'opération est rejetée car le quai {string} existe déjà")
    public void rejection_conflit(String numStr) {
        Assertions.assertNotNull(lastError);
        Assertions.assertTrue(lastError instanceof DockException
                && lastError.getMessage().contains(numStr));
    }
}