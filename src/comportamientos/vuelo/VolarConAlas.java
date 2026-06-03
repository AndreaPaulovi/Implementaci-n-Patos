package comportamientos.vuelo;

public class VolarConAlas
        implements ComportamientoDeVuelo {

    @Override
    public void volar() {

        System.out.println(
                "🦅 Estoy volando con alas");
    }
}