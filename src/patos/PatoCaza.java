package patos;

import comportamientos.vuelo.VolarConAlas;
import comportamientos.graznido.Mudo;

public class PatoCaza extends Pato {

    public PatoCaza() {

        agregarComportamientoVuelo(
                new VolarConAlas());

        agregarComportamientoGraznido(
                new Mudo());
    }

    @Override
    public void dibujar() {

        System.out.println(
                "🎯 Soy un Pato de Caza");
    }
}
