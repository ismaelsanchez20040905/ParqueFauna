package org.example.animales;

import org.example.contratos.Caminante;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Elefante extends Mamifero implements Caminante {
    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Prrrruuuu!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Elefante";
    }

    @Override
    public Elefante copia() {
        Elefante e=new Elefante(getId(), getNombre(),getEdad(), getPeso(),getEnergia(), getHabitad(), getTipoPelaje());
        e.setCantidadAlientos(getCantidadAlientos());
        return e;
    }
}
