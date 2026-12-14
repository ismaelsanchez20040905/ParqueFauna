package org.example.modelo;

public abstract class Mamifero extends Animal {
    private String tipoPelaje;

    public Mamifero(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad);
        this.tipoPelaje = tipoPelaje;
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public void setTipoPelaje(String tipoPelaje) {
        if (tipoPelaje==null || tipoPelaje.trim().isEmpty())
            throw new IllegalArgumentException("El tipo de pelaje no puede estar vacio.");
        this.tipoPelaje = tipoPelaje.trim();
    }

}
