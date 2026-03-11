package com.restaurant.commande.model;

public class StatutCommande {
    public static final String EN_ATTENTE = "EN_ATTENTE";
    public static final String EN_PREPARATION = "EN_PREPARATION";
    public static final String PRETE = "PRETE";
    public static final String LIVREE = "LIVREE";
    public static final String ANNULEE = "ANNULEE";

    public static final String[] TOUS = {
            EN_ATTENTE, EN_PREPARATION, PRETE, LIVREE, ANNULEE
    };
}