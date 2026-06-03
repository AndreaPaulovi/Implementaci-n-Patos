package comportamientos.graznido;

public class Quack
        implements ComportamientoGraznido {

    @Override
    public void quack() {

        System.out.println(
                "🦆 Quack Quack");
    }
}