package zoologico;

public class Delfin extends Animal implements Acuatico{

    public Delfin(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("*Sonido de delfín*");
    }

    @Override
    public void nadar() {
        System.out.println("*nado de delfín*");
        Habilidad = true;
    }
}
