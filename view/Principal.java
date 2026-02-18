package view;

import javax.swing.JOptionPane;

import controller.RecursividadeController;

public class Principal{
    public static void main(String args[]){
        RecursividadeController rc = new RecursividadeController();

        int numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o numero desejado: "));
        double res = rc.serieRecursiva(numero, 1);
        System.out.println("resultado: "+res);
    }
}