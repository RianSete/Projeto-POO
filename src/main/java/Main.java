package main.java;

import main.java.view.MenuPrincipal;
import main.java.model.db.DB;

public class Main {
    public static void main(String[] args) {
        DB.init();
        MenuPrincipal menu = new MenuPrincipal();
        menu.exibir();
    }
}