public class Mascota {
    private String nombre;
    private String raza;
    private int edad;

    //Constructores
    public Mascota(String nombre, String raza, int edad) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }
    public String getRaza() {
        return raza;
    }
    public int getEdad() {
        return edad;
    }

    //Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setRaza(String raza) {
        this.raza = raza;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    //Funcionalidad
    public void jugar(String instruccion){
        System.out.println(nombre + " empieza a " + instruccion + " \n");
    }
}
