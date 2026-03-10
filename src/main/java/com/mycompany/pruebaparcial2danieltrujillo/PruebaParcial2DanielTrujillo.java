/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pruebaparcial2danieltrujillo;

/**
 *
 * @author danny
 */
public class PruebaParcial2DanielTrujillo {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            
            public void run(){
                new frmSistemaCalculoSalarios().setVisible(true);
            }
        
        }
        
        );
    }
}
