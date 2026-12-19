/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_1;

/**
 *
 * @author salacity410
 */
public class Cons_parametrizado {

    public Cons_parametrizado (String placa, String marca, String modelo, int annio, String color, int kilometraje, String tipoCombustible, Boolean disponible, Boolean vendido) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.annio = annio;
        this.color = color;
        this.kilometraje = kilometraje;
        this.tipoCombustible = tipoCombustible;
        this.disponible = disponible;
        this.vendido = vendido;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnnio() {
        return annio;
    }

    public String getColor() {
        return color;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public Boolean getVendido() {
        return vendido;
    }
    private String placa;
    private String marca;
    private String modelo;
    private int annio;
    private  String color;
    private int kilometraje;
    private String tipoCombustible;
    public Boolean disponible;
    private Boolean vendido;
}
