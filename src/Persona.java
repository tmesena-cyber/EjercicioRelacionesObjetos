import java.time.LocalDate;

public class Persona {
    private String nombre;
    private String apellidos;
    private Pasaporte pasaporte;
    private Persona persona;
    private Mascota miMascota;
    private MaquinaSoldar welder;

    //Constructores
    public Persona(String nombre,
                   String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    //Getters
    public String getApellidos() {
        return apellidos;
    }
    public String getNombre() {
        return nombre;
    }

    //Setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }

    //ToString
    public String toString(){
        return nombre + " " + apellidos + " ";
    }

    //Funcionalidad
    public void sacarPasaporte(String numero,
                               String nacionalidad,
                               LocalDate fechaEmision,
                               LocalDate fechaVencimiento,
                               boolean estaVigente){
        pasaporte = new Pasaporte(numero, nacionalidad, fechaEmision, fechaVencimiento, estaVigente);
    }
    public void tomarVuelo(String pais){
        if (pasaporte.isEstaVigente() == true){
            System.out.println(toString() + " toma un vuelo a " + pais);
        } else {
            System.out.println(toString() + " no puede tomar el vuelo, ya que su pasaporte no está vigente \n");
        }
    }
    public void adoptarMascota(Mascota mascota){
        miMascota = mascota;
    }
    public void soldar(MaquinaSoldar welder, String metal){
        welder.soldar(metal);
    }
    public void mostrarPasaporte(){
        System.out.println(pasaporte);
    }

}
