package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Guepardo extends Mamifero implements Caminante, Corredor {
    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getNombre()+ " esta corriendo");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Chirp");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Guepardo";
    }

    @Override
    public Guepardo copia() {
        Guepardo g= new Guepardo(getId(), getNombre(),getEdad(),getPeso(), getEnergia(), getHabitad(), getTipoPelaje());
        g.setCantidadAlientos(getCantidadAlientos());
        return g;

    }
}
