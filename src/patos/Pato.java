package patos;

import java.util.ArrayList;
import java.util.List;

import comportamientos.vuelo.ComportamientoDeVuelo;
import comportamientos.graznido.ComportamientoGraznido;

public abstract class Pato {

    protected List<ComportamientoDeVuelo>
            comportamientosVuelo;

    protected List<ComportamientoGraznido>
            comportamientosGraznido;

    public Pato() {

        comportamientosVuelo =
                new ArrayList<>();

        comportamientosGraznido =
                new ArrayList<>();
    }

    public void agregarComportamientoVuelo(
            ComportamientoDeVuelo cv) {

        comportamientosVuelo.add(cv);
    }

    public void agregarComportamientoGraznido(
            ComportamientoGraznido cg) {

        comportamientosGraznido.add(cg);
    }

    public void emprenderVuelo() {

        for (ComportamientoDeVuelo cv
                : comportamientosVuelo) {

            cv.volar();
        }
    }

    public void hacerQuack() {

        for (ComportamientoGraznido cg
                : comportamientosGraznido) {

            cg.quack();
        }
    }

    public void nadar() {

        System.out.println(
                "🦆 Todos los patos nadan");
    }

    public abstract void dibujar();
}