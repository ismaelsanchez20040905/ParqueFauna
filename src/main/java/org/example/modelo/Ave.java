package org.example.modelo;

public abstract class Ave extends Animal{
    private double envergaduraAlas;

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitad);
        this.envergaduraAlas = envergaduraAlas;
    }

    public double getEnvergaduraAlas() {
        return envergaduraAlas;
    }

    public void setEnvergaduraAlas(double envergaduraAlas) {
        if (envergaduraAlas <=0 )
            throw  new IllegalArgumentException("La envergadura de las alas no puede ser menor o igual a 0");
        this.envergaduraAlas = envergaduraAlas;

    }
}
