import patos.Pato;
import patos.PatoMallard;
import patos.PatoMandarin;
import patos.PatoHule;
import patos.PatoCaza;

public class Main {

    public static void main(String[] args) {

        System.out.println(
                "===== SIMULADOR DE PATOS =====");

        System.out.println();

        Pato mallard =
                new PatoMallard();

        mallard.dibujar();
        mallard.nadar();
        mallard.emprenderVuelo();
        mallard.hacerQuack();

        System.out.println();

        Pato mandarin =
                new PatoMandarin();

        mandarin.dibujar();
        mandarin.nadar();
        mandarin.emprenderVuelo();
        mandarin.hacerQuack();

        System.out.println();

        Pato hule =
                new PatoHule();

        hule.dibujar();
        hule.nadar();
        hule.emprenderVuelo();
        hule.hacerQuack();

        System.out.println();

        Pato caza =
                new PatoCaza();

        caza.dibujar();
        caza.nadar();
        caza.emprenderVuelo();
        caza.hacerQuack();
    }
}
