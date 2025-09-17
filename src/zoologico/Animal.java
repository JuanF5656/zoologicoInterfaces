package zoologico;

public abstract class Animal {
    private String nombre;
    private int edad;
    boolean Habilidad = false;

    public Animal() {
    }

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void alimentar(){
        System.out.println(nombre+": ñam");
    }

    public boolean isHabilidad() {
        return Habilidad;
    }

    public abstract void hacerSonido();
}
