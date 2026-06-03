package patos;

import comportamientos.vuelo.SinVuelo;
import comportamientos.graznido.Chillido;

public class PatoHule extends Pato {

    public PatoHule() {

        agregarComportamientoVuelo(
                new SinVuelo());

        agregarComportamientoGraznido(
                new Chillido());
    }

    @Override
    public void dibujar() {

        System.out.println(
                "🧸 Soy un Pato de Hule");
    }
}
