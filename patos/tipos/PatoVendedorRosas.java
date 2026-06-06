package patos.tipos;
import patos.Pato;


public class PatoVendedorRosas extends Pato{
    String nombre;
    public PatoVendedorRosas(String nombre ){
        this.nombre = nombre;

        this.establecerComportamientoDeVuelo("volarMarihuana");
        this.establecerComportamientoDeGraznido("Ñero");
        this.dibujar();

    }
    @Override
    public void dibujar() {
        System.out.println(" Soy un pato Collar ");
        
        
    }
    

    
}
