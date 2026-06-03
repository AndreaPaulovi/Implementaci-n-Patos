package comportamientos.graznido;

public class Chillido
        implements ComportamientoGraznido {

    @Override
    public void quack() {

        System.out.println(
                "📢 Piiiii Piiii");
    }
}