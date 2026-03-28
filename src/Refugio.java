import java.util.ArrayList;
public class Refugio {
    private ArrayList<Animal> animales;
    
    public Refugio(){
        animales= new ArrayList<>();
    }
    public void registrarPerro(Perro p1){
        animales.add(p1);
    }
    public void registrarGato(Gato g1){
        animales.add(g1);
    }
    public void mostrarAnimales(){
        for(Animal a : animales){
            System.out.println(a.getNombre() + " - " + a.getEstado());
        }
    }
    public Animal buscarPorId(String id){
        for(Animal a : animales){
            if(a.getId().equals(id)){
                return a;
            }
        }
        return null;
    }
    public void cambiarEstado(String id, String nuevoEstado){
        Animal a = buscarPorId(id);
        if(a != null){
            a.setEstado(nuevoEstado);
        } else {
            System.out.println("Animal no encontrado");
        }
    }
}

