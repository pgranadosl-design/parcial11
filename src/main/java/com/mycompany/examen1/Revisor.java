/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen1;

/**
 *
 * @author umg
 */
public class Revisor extends Empleados {

    private int noRev;

    public int getNoRev() {
        return noRev;
    }

    public void setNoRev(int noRev) {
        this.noRev = noRev;
    }

    @Override
    public double calcularSueldo() {

        double base = getSalarioBase().doubleValue();

        return base;

    }

}
