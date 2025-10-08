import java.util.ArrayList;

public class MaquinaSoldar {
    private String marca;
    private String modelo;
    private int potencia;
    private ArrayList<String> materialesSoldar;

    //Constructores
    public MaquinaSoldar(String marca, String modelo, int potencia, ArrayList<String> materialesSoldar) {
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.materialesSoldar = materialesSoldar;
    }

    //Getters
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public int getPotencia() {
        return potencia;
    }
    public ArrayList<String> getMaterialesSoldar() {
        return materialesSoldar;
    }

    //Setters
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
    public void setMaterialesSoldar(ArrayList<String> materialesSoldar) {
        this.materialesSoldar = materialesSoldar;
    }

    //Funcionalidad
    public void soldar(String metal){
        if (materialesSoldar.contains(metal)){
            System.out.println("La máquina de soldar " + marca + " " + modelo + " puede soldar " + metal);
        } else {
            System.out.println("La máquina de soldar " + marca + " " + modelo + " no puede soldar " + metal);
                }

}
}
