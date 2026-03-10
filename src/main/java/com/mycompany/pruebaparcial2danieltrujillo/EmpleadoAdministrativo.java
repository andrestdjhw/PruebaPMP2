/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebaparcial2danieltrujillo;

/**
 *
 * @author danny
 */
public class EmpleadoAdministrativo {
    
    private boolean Administrativo;
    private String Eleccion;
    
    public EmpleadoAdministrativo(boolean Administrativo, String Eleccion) {
        this.Administrativo = Administrativo;
        this.Eleccion = Eleccion;
    }
    
    public boolean isAdministrativo() {
        return Administrativo;
    }

    public void setAdministrativo(boolean Administrativo) {
        this.Administrativo = Administrativo;
    }

    public String getEleccion() {
        return Eleccion;
    }

    public void setEleccion(String Eleccion) {
        this.Eleccion = Eleccion;
    }
    
}
