package org.example.animales;

import org.example.contratos.Volador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Murcielago extends Mamifero implements Volador {
    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }
    @Override
    public void volar() {
        if (consumirEnergia(15)){
            System.out.println(getNombre()+ " esta valando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: ¡Iiii!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Murcielago";
    }

    @Override
    public Murcielago copia() {
        Murcielago m= new Murcielago(getId(), getNombre(),getEdad(), getPeso(),getEnergia(), getHabitad(), getTipoPelaje());
        m.setCantidadAlientos(getCantidadAlientos());
        return m;
    }
}
