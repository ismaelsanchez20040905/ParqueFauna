package org.example.modelo;

public abstract class Invertebrados  extends Animal{

    private String terreMarin;

    public Invertebrados(int id, String nombre, int edad, double peso, int energia, String habitad, String terreMarin) {
        super(id, nombre, edad, peso, energia, habitad);
        this.terreMarin = terreMarin;
    }


    public String getTerreMarin() {
        return terreMarin;
    }

    public void setTerreMarin(String terreMarin) {
        if (terreMarin ==null || terreMarin.trim().isEmpty())
                throw new IllegalArgumentException("De ser un animal terrestre o marino");
        this.terreMarin = terreMarin;
    }
}
