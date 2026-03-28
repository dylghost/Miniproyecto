public class Perro extends Animal{
    public Perro(String id, String nombre, int edad, String estado){
        super(id, nombre, edad, estado);
    }
    @Override
    public void hacerSonido(){
        System.out.println("Guauuuuu");
    }
    @Override
    public void mostrarAccion(){
        System.out.println("El perro esta corriendo");
    }

}
