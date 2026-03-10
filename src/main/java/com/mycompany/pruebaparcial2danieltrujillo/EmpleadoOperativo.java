/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebaparcial2danieltrujillo;

/**
 *
 * @author danny
 */
public class EmpleadoOperativo {
    
    private boolean Operativo;
    private String Eleccion;
    
    public EmpleadoOperativo(boolean Operativo, String Eleccion) {
        this.Operativo = Operativo;
        this.Eleccion = Eleccion;
    }
    
    public boolean isOperativo() {
        return Operativo;
    }

    public void setOperativo(boolean Operativo) {
        this.Operativo = Operativo;
    }

    public String getEleccion() {
        return Eleccion;
    }

    public void setEleccion(String Eleccion) {
        this.Eleccion = Eleccion;
    }
}
