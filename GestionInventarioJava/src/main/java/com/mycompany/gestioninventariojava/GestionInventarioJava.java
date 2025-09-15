/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestioninventariojava;

/**
 *
 * @author Luis
 */

import view.MenuPrincipal;

public class GestionInventarioJava {
    public static void main(String[] args)throws java.io.UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        
        MenuPrincipal menu = new MenuPrincipal();
        menu.mostrarMenu();
    }
}
