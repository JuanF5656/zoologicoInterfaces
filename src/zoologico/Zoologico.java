package zoologico;

import java.util.ArrayList;

public class Zoologico {
    ArrayList<Animal> animales;

    public void agregarAnimals(Animal animal) {
        animales.add(animal);
    }

    public void mostrarSonido() {
        for (Animal animal : animales) {
            animal.hacerSonido();
        }
    }

    public void mostrarHabilidades(){
        for (Animal animal : animales) {
            if (animal instanceof Delfin){
                System.out.println("Nado de Delfin");
            } else if (animal instanceof Loro){
                System.out.println("vuelo de Loro");
            }
        }
    }
}
