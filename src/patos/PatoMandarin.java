package patos;

import comportamientos.vuelo.VolarConAlas;
import comportamientos.graznido.Quack;

public class PatoMandarin extends Pato {

    public PatoMandarin() {

        agregarComportamientoVuelo(
                new VolarConAlas());

        agregarComportamientoGraznido(
                new Quack());
    }

    @Override
    public void dibujar() {

        System.out.println(
                "🌈 Soy un Pato Mandarín");
    }
}