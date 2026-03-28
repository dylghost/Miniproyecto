public abstract class Animal {
private String id;
private String nombre;
private int edad;
private String estado;
public Animal(String id, String nombre, int edad, String estado){
setId(id);
this.nombre=nombre;
setEdad(edad);
setEstado(estado);
}
public String getId(){
    return this.id;
}
public void setId(String id){
    if(id != null && id.length() == 5){
    this.id = id;
}else{
    System.out.println("Ingrese una id valida debe ser de 5 digitos");
}
}
public String getNombre(){
    return this.nombre;
}
public void setNombre(String nombre){
    this.nombre=nombre;
}
public int getEdad(){
    return this.edad;
}
public void setEdad(int edad){
    if(edad>=0){
    this.edad=edad;
    }else{
        System.out.println("Edad invalida");
    }

}
public String getEstado(){
    return this.estado;
}
public void setEstado(String estado){
    if("Disponible".equals(estado)){
    this.estado = estado;
}
else if("Adoptado".equals(estado)){
    this.estado = estado;
}
}
public abstract void hacerSonido();
public abstract void mostrarAccion();
public void mostrarEstado(){
    System.out.println("El animal esta " + this.estado);
}
}
