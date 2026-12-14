package org.example.modelo;

public abstract class Pez extends Animal{
    public String tipoAgua;

    public Pez(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitad);
        this.tipoAgua = tipoAgua;
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        if (tipoAgua ==null || tipoAgua.trim().isEmpty())
            throw new IllegalArgumentException("El tipo de agua no debe quedar vacio");
        this.tipoAgua = tipoAgua;
    }
}
