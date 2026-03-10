/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebaparcial2danieltrujillo;

/**
 *
 * @author danny
 */
public class Empleado {
    
    private String nombre;
    private int horas_trabajadas;
    private int pago_por_hora;
    
    public Empleado(String nombre, int horas_trabajadas, int pago_por_hora) {
        this.nombre = nombre;
        this.horas_trabajadas = horas_trabajadas;
        this.pago_por_hora = pago_por_hora;
    }
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras_trabajadas() {
        return horas_trabajadas;
    }

    public void setHoras_trabajadas(int horas_trabajadas) {
        this.horas_trabajadas = horas_trabajadas;
    }

    public int getPago_por_hora() {
        return pago_por_hora;
    }

    public void setPago_por_hora(int pago_por_hora) {
        this.pago_por_hora = pago_por_hora;
    }
    
    
}
