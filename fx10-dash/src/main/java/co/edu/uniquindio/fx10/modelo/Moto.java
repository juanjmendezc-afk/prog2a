package co.edu.uniquindio.fx10.modelo;

/**
 * Clase que representa una Moto
 */
public class Moto {
    private String placa;
    private String marca;
    private int modelo; // año del modelo

    public Moto(String placa, String marca, int modelo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
    }

    // Getters y Setters
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getModelo() { return modelo; }
    public void setModelo(int modelo) { this.modelo = modelo; }

    @Override
    public String toString() {
        return placa + " - " + marca + " - " + modelo;
    }
}