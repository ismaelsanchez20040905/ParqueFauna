package org.example.modelo;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitad;
    private int cantidadAlientos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.energia = energia;
        this.habitad = habitad;
        this.cantidadAlientos=0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id<=0) throw new IllegalArgumentException("El ID debe ser positivo.");
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        this.nombre = nombre.trim();
    }
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad<0) throw new IllegalArgumentException("La edad no puede ser negativa");
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso<=0) throw new IllegalArgumentException("El peso debe ser mayor que cero");
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if (energia <0 || energia >100) throw new IllegalArgumentException("La energia debe estar entre 0 y 100");
        this.energia = energia;
    }

    public String getHabitad() {
        return habitad;
    }

    public void setHabitad(String habitad) {
        if (energia <0 || energia >100) throw new IllegalArgumentException("El habitat no puede estar vacio.");
        this.habitad = habitad.trim();
    }

    public int getCantidadAlientos() {
        return cantidadAlientos;
    }

    public void setCantidadAlientos(int cantidadAlientos) {
        if (cantidadAlientos<0) throw new IllegalArgumentException("La cantidad de alimentos no puede ser negativo");
        this.cantidadAlientos = cantidadAlientos;
    }


    private void aumentarEnergia(int cantidad){
        energia=Math.min(100, energia+ cantidad);
    }

    protected boolean consumirEnergia(int costo){
        if (energia< costo){
            System.out.println(nombre+ "no tiene energia suficiente (energia: "+energia+", requiere: "+costo+ ")");
            return false;
        }
        energia-=costo;
        return true;
    }

    public void volar(){
        if (consumirEnergia(15))
            System.out.println(getNombre()+" esta volando.");
    }

    public void alimantar(){
        aumentarEnergia(20);
        cantidadAlientos++;
    }
    public void alimentar(int cantidad){
        if (cantidad<=0) throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        aumentarEnergia(5*cantidad);
        cantidadAlientos++;
    }

    public void descansar(){
        aumentarEnergia(10);
    }
    public void descansar(int minutos){
        if (minutos<=0)
            throw new IllegalArgumentException("Los minutos deben ser mayores que cero");
        aumentarEnergia(minutos);
    }

    public void mostrarInformacion(){
        System.out.println("ID: "+id
                + "| Tipo: "+ obtenerTipoAnimal()
                + "| Nombre: "+nombre
                + "| Edad: "+ edad
                + "| Peso: "+ peso
                + "| Energia: "+energia
                + "| Habitat: "+ habitad
                + "| Alimentaciones: "+cantidadAlientos
        );
    }

    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();



}



