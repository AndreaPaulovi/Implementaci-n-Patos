package patos;

import comportamientos.vuelo.VolarConAlas;
import comportamientos.graznido.Quack;

public class PatoMallard extends Pato {

    public PatoMallard() {

        agregarComportamientoVuelo(
                new VolarConAlas());

        agregarComportamientoGraznido(
                new Quack());
    }

    @Override
    public void dibujar() {

        System.out.println(
                "🦆 Soy un Pato Mallard");
    }
}