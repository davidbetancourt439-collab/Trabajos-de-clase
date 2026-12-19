/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_1;

/**
 *
 * @author salacity410
 */
public class Cons_sobrecarga {

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnnio() {
        return annio;
    }

    public void setAnnio(int annio) {
        this.annio = annio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Boolean getVendido() {
        return vendido;
    }

    public void setVendido(Boolean vendido) {
        this.vendido = vendido;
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

    public Cons_sobrecarga(String placa){
        this(placa, "", "", 0, "", 0, "", false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca){
        this(placa, marca, "", 0, "", 0, "", false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo){
        // Corregido el error tipográfico de ""0, por "", y ajustados los 9 parámetros
        this(placa, marca, modelo, 0, "", 0, "", false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo, int annio){
        this(placa, marca, modelo, annio, "", 0, "", false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo, int annio, String color){
        this(placa, marca, modelo, annio, color, 0, "", false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo, int annio, String color, int kilometraje){
        this(placa, marca, modelo, annio, color, kilometraje, "", false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo, int annio, String color, int kilometraje, String tipoCombustible){
        this(placa, marca, modelo, annio, color, kilometraje, tipoCombustible, false, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo, int annio, String color, int kilometraje, String tipoCombustible, Boolean disponible){
        this(placa, marca, modelo, annio, color, kilometraje, tipoCombustible, disponible, false);
    }
    
    public Cons_sobrecarga(String placa, String marca, String modelo, int annio, String color, int kilometraje, String tipoCombustible, Boolean disponible, Boolean vendido){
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