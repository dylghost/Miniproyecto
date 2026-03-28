public class Gato extends Animal {
    public Gato(String id, String nombre, int edad, String estado){
        super(id, nombre, edad, estado);
    }
    @Override
    public void hacerSonido(){
        System.out.println("Miauuuuu");
    }
    @Override
    public void mostrarAccion(){
        System.out.println("El gato esta aranando");
    }

}
