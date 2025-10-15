package com.ordermanagement.withdrawal.features.steps;

import io.cucumber.java.fr.*;
import org.junit.jupiter.api.Assertions;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.Set;

public class DockManagementSteps {

    @Etantdonné("un administrateur {string} existe dans le système")
    public void admin_existe(String login) {

    }

    @Et("un employé {string} existe dans le système")
    public void user_existe(String login) {
    }

    @Quand("l'utilisateur {string} consulte la liste des quais")
    public void liste_quais(String login) {

    }

    @Alors("la liste des quais est renvoyée")
    public void liste_renvoyee() {

    }

    @Et("chaque quai a un numéro unique compris entre {string} et {string}")
    public void numeros_uniques(String minStr, String maxStr) {

    }

    @Etantdonné("aucun quai ne porte le numéro {string}")
    public void aucun_quai(String numStr) {

    }

    @Quand("l'utilisateur {string} crée le quai numéro {string} aux coordonnées \\({int}, {int}) avec la taille \\(longueur={int}, largeur={int})")
    public void creer_quai(String login, String numStr, int x, int y, int l, int w) {

    }

    @Alors("le quai numéro {string} existe avec les coordonnées \\({int}, {int}) et la taille \\({int}, {int})")
    public void quai_existe(String numStr, int x, int y, int l, int w) {

    }

    @Etantdonné("un quai numéro {string} existe aux coordonnées \\({int}, {int}) avec la taille \\({int}, {int})")
    public void quai_existe_deja(String numStr, int x, int y, int l, int w) {

    }

    @Quand("l'utilisateur {string} met à jour le quai numéro {string} avec les coordonnées \\({int}, {int}) et la taille \\({int}, {int})")
    public void maj_quai(String login, String numStr, int x, int y, int l, int w) {

    }

    @Alors("le quai numéro {string} a les coordonnées \\({int}, {int}) et la taille \\({int}, {int})")
    public void quai_mis_ajour(String numStr, int x, int y, int l, int w) {
        quai_existe(numStr, x, y, l, w);
    }

    @Etantdonné("un quai numéro {string} existe")
    public void quai_simple_existe(String numStr) {

    }

    @Quand("l'utilisateur {string} supprime le quai numéro {string}")
    public void supprimer_quai(String login, String numStr) {

    }

    @Alors("le quai numéro {string} n'existe plus")
    public void quai_nexiste_plus(String numStr) {

    }

    @Alors("l'opération est rejetée pour absence de droits administrateur")
    public void rejet_sans_droits() {
        }

    @Alors("l'opération est rejetée car le quai {string} existe déjà")
    public void rejection_conflit(String numStr) {
        }
}