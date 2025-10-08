import java.time.LocalDate;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    //Crear personas
        Persona persona1 = new Persona("Adin", "Mesén Corea");
        Persona persona2 = new Persona("Joab", "Mesén Arias");

    //Crear mascota
        Mascota mascota1 = new Mascota("Venus", "Pastor Alemán", 8);

    //Crear máquina de soldar
        ArrayList<String> materiales = new ArrayList<>();
        materiales.add("Acero");
        materiales.add("Titanio");
        materiales.add("Aluminio");
        MaquinaSoldar welder1 = new MaquinaSoldar("Kerher", "MIG/MAG Doble Pulso", 500, materiales);

    //Funcionalidades

        persona1.sacarPasaporte("B1575875", "Costarricense", LocalDate.now(), LocalDate.of(2035, 10,07), true);
        persona2.sacarPasaporte("B1654845", "Costarricense", LocalDate.of(2010, 05, 18), LocalDate.of(2020, 05,18), false);

        persona1.tomarVuelo("Suiza");
        persona2.tomarVuelo("Emiratos Árabes Unidos");

        persona1.adoptarMascota(mascota1);
        persona2.adoptarMascota(mascota1);

        persona1.soldar(welder1, "Titanio");
        persona1.soldar(welder1, "Cobre");
    }
    }
