package org.example.modelo;

public abstract class Reptil extends Animal{
    private double temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitad, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitad);
        this.temperaturaCorporal = temperaturaCorporal;
    }

    public double getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public void setTemperaturaCorporal(double temperaturaCorporal) {
        if (temperaturaCorporal<=0)
            throw new IllegalArgumentException("La temperatura corporal no puede ser menor o igual que 0");
        this.temperaturaCorporal = temperaturaCorporal;

    }
}
