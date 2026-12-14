package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Volador;
import org.example.modelo.Animal;
import org.example.modelo.Ave;

public class Aguila extends Ave implements Volador, Caminante {

    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitad, envergaduraAlas);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }
    @Override
    public void volar() {
        if (consumirEnergia(15)){
            System.out.println(getNombre()+ " esta volando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Kiii kiii!");

    }

    @Override
    public String obtenerTipoAnimal() {
        return "Aguila";
    }

    @Override
    public Aguila copia() {
        Aguila a= new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getEnvergaduraAlas());
        a.setCantidadAlientos(getCantidadAlientos());
        return a;
    }
}
