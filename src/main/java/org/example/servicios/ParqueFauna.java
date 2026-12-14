package org.example.servicios;

import org.example.contratos.*;
import org.example.modelo.*;

import java.util.ArrayList;
import java.util.HashMap;

public class ParqueFauna {
     private ArrayList<Animal> animales= new ArrayList<>();
     private HashMap<Integer, Animal> animalPorId = new HashMap<>();
     private ArrayList<Volador> voladores= new ArrayList<>();
     private ArrayList<Caminante> caminantes= new ArrayList<>();
     private ArrayList<Nadador> nadadores= new ArrayList<>();
     private ArrayList<Trepador> trepadores = new ArrayList<>();
     private ArrayList<Buceador> buceadores= new ArrayList<>();
     private ArrayList<Corredor> corredores= new ArrayList<>();


     private void clasificar(Animal a){
         if (a instanceof  Volador) voladores.add((Volador) a);
         if (a instanceof Nadador) nadadores.add((Nadador) a);
         if (a instanceof Caminante) caminantes.add((Caminante) a);
         if (a instanceof Corredor) corredores.add((Corredor) a);
         if (a instanceof Trepador) trepadores.add((Trepador) a);
         if (a instanceof Buceador) buceadores.add((Buceador) a);

     }

     public void registrar(Animal a){
         if (a==null)
             throw new IllegalArgumentException("El animal no puede ser nulo");
         if (animalPorId.containsKey(a.getId()))
             throw new IllegalArgumentException("Ya existe un animal con ese ID");

         animales.add(a);
         animalPorId.put(a.getId(), a);
         clasificar(a);
     }
     public boolean existeId(int id){
         return animalPorId.containsKey(id);
     }


     public Animal buscarPorId(int id){
         return animalPorId.get(id);
     }
     public ArrayList<Animal> buscarPorNombre(String texto){
         ArrayList<Animal> encontrados = new ArrayList<>();
         for (Animal a : animales){
             if (a.getNombre().toLowerCase().contains(texto.trim().toLowerCase())){
                 encontrados.add(a);
             }
         }
         return encontrados;
     }

     public boolean eliminar(int id){
         Animal a= animalPorId.remove(id);
        if (a==null){
            return false;
        }
        animales.remove(a);
        if (a instanceof Volador) voladores.remove((Volador) a);
        if (a instanceof Nadador) nadadores.remove((Nadador) a);
        if (a instanceof Caminante) caminantes.remove((Caminante) a);
        if (a instanceof Trepador) trepadores.remove((Trepador) a);
        if (a instanceof Corredor) corredores.remove((Corredor) a);
        if (a instanceof  Buceador) buceadores.remove((Buceador) a);
        return true;

     }


     public Animal duplicar(int id){
         Animal origianl = animalPorId.get(id);
         if (origianl==null){
             return null;
         }
         Animal copia = origianl.copia();
         copia.setId(generarNuevoId());
         registrar(copia);
         return copia;
     }
     public int generarNuevoId(){
         int max=0;
         for (Animal a : animales){
             if (a.getId()>max){
                 max=a.getId();
             }
         }
         return max+1;
     }

     public ArrayList<Animal> getAnimals(){
         return animales;
     }
     public ArrayList<Volador> getVoladores(){
         return voladores;
     }
     public ArrayList<Nadador> getNadadores(){
         return nadadores;
     }
     public ArrayList<Caminante> getCaminantes(){
         return caminantes;
     }
     public ArrayList<Trepador> getTrepadores(){
         return trepadores;
     }
     public ArrayList<Corredor> getCorredores(){
         return corredores;
     }
     public ArrayList<Buceador> getBuceadores(){
         return buceadores;
     }


    public int contarCapacidades(Animal a) {
        int n = 0;
        if (a instanceof Volador)   n++;
        if (a instanceof Nadador)   n++;
        if (a instanceof Caminante) n++;
        if (a instanceof Trepador)  n++;
        if (a instanceof Corredor)  n++;
        if (a instanceof Buceador)  n++;
        return n;
    }


    public void mostrarEstadisticas() {
        System.out.println("===== ESTADÍSTICAS DEL PARQUE =====");
        System.out.println("Total de animales: " + animales.size());

        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados para calcular estadísticas.");
            return;
        }

        int mamiferos = 0, aves = 0, reptiles = 0, peces = 0, invertebrados = 0;
        int unaCap = 0, dosCap = 0, tresOMas = 0;
        int totalAlimentaciones = 0;
        double sumaEdad = 0, sumaPeso = 0, sumaEnergia = 0;
        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);
        ArrayList<Animal> energiaBaja = new ArrayList<>();

        for (Animal a : animales) {
            if (a instanceof Mamifero)          mamiferos++;
            else if (a instanceof Ave)          aves++;
            else if (a instanceof Reptil)       reptiles++;
            else if (a instanceof Pez)          peces++;
            else if (a instanceof Invertebrados) invertebrados++;

            int caps = contarCapacidades(a);
            if (caps == 1)      unaCap++;
            else if (caps == 2) dosCap++;
            else if (caps >= 3) tresOMas++;

            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();
            totalAlimentaciones += a.getCantidadAlientos();

            if (a.getPeso() > mayorPeso.getPeso()) mayorPeso = a;
            if (a.getEdad() > mayorEdad.getEdad()) mayorEdad = a;
            if (a.getEnergia() < 20)               energiaBaja.add(a);
        }

        int total = animales.size();

        System.out.println("\n-- Por tipo --");
        System.out.println("Mamíferos: " + mamiferos);
        System.out.println("Aves: " + aves);
        System.out.println("Reptiles: " + reptiles);
        System.out.println("Peces: " + peces);
        System.out.println("Invertebrados: " + invertebrados);

        System.out.println("\n-- Por capacidad --");
        System.out.println("Voladores: " + voladores.size());
        System.out.println("Nadadores: " + nadadores.size());
        System.out.println("Caminantes: " + caminantes.size());
        System.out.println("Trepadores: " + trepadores.size());
        System.out.println("Corredores: " + corredores.size());
        System.out.println("Buceadores: " + buceadores.size());

        System.out.println("\n-- Cantidad de capacidades --");
        System.out.println("Con una capacidad: " + unaCap);
        System.out.println("Con dos capacidades: " + dosCap);
        System.out.println("Con tres o más: " + tresOMas);

        System.out.println("\n-- Promedios --");
        System.out.printf("Edad: %.2f años%n", sumaEdad / total);
        System.out.printf("Peso: %.2f kg%n", sumaPeso / total);
        System.out.printf("Energía: %.2f%n", sumaEnergia / total);

        System.out.println("\n-- Destacados --");
        System.out.println("Mayor peso: " + mayorPeso.getNombre()
                + " (" + mayorPeso.obtenerTipoAnimal() + ", " + mayorPeso.getPeso() + " kg)");
        System.out.println("Mayor edad: " + mayorEdad.getNombre()
                + " (" + mayorEdad.obtenerTipoAnimal() + ", " + mayorEdad.getEdad() + " años)");

        System.out.println("\n-- Energía inferior a 20: " + energiaBaja.size() + " --");
        for (Animal a : energiaBaja) {
            System.out.println("  " + a.getNombre() + " (energía " + a.getEnergia() + ")");
        }

        System.out.println("\nTotal de alimentaciones: " + totalAlimentaciones);
    }






}
