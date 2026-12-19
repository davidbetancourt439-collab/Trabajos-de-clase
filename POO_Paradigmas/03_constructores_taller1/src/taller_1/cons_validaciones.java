/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_1;

/**
 *
 * @author salacity410
 */
public class cons_validaciones {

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
    private String color;
    private int kilometraje;
    private String tipoCombustible;
    public Boolean disponible;
    private Boolean vendido;
    
        
  public cons_validaciones(String placa, String marca, String modelo, int annio, String color, int kilometraje, String tipoCombustible, Boolean disponible, Boolean vendido) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("Placa no puede estar vacia");
        }
        if (placa.length() > 10 || placa.length() < 6) {
            throw new IllegalArgumentException("Placa no valida");
        }
        if (annio < 1886 || annio > 2027) {
            throw new IllegalArgumentException("Año no valido");
        }
        if (kilometraje < 0) {
            throw new IllegalArgumentException("Kilometraje no valido");
        }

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
}
    

