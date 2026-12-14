package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Volador;
import org.example.modelo.Ave;

public class Flamenco extends Ave implements Caminante, Volador {

    public Flamenco(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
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
        System.out.println(getNombre()+ " dice: ¡Honk!");

    }

    @Override
    public String obtenerTipoAnimal() {
        return "Flamenco";
    }

    @Override
    public Flamenco copia() {
        Flamenco f= new Flamenco(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getEnvergaduraAlas());
        f.setCantidadAlientos(getCantidadAlientos());
        return f;
    }

}
