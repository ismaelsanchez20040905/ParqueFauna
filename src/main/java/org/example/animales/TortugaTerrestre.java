package org.example.animales;

import org.example.contratos.Caminante;
import org.example.modelo.Animal;
import org.example.modelo.Reptil;

public class TortugaTerrestre extends Reptil implements Caminante {

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitad, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitad, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: (un siseo suave)");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tortuga terrestre";
    }

    @Override
    public TortugaTerrestre copia() {
        TortugaTerrestre t= new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTemperaturaCorporal());
        t.setCantidadAlientos(getCantidadAlientos());
        return t;
    }
}
