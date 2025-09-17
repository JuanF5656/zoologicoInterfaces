package zoologico;

public class Loro extends Animal implements Volador{

    public Loro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("*silva*");
    }

    @Override
    public void volar() {
        System.out.println("*vuelo de loro*");
        Habilidad = true;
    }



}
