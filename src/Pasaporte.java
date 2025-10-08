import java.time.LocalDate;

public class Pasaporte {
    private String numero;
    private String nacionalidad;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private boolean estaVigente;

    //Constructores
    Pasaporte (String numero,
               String nacionalidad,
               LocalDate fechaEmision,
               LocalDate fechaVencimiento,
               boolean estaVigente){
        this.numero = numero;
        this.nacionalidad = nacionalidad;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.estaVigente = estaVigente;
    }

    //Getters
    public String getNumero() {
        return numero;
    }
    public String getNacionalidad() {
        return nacionalidad;
    }
    public LocalDate getFechaEmision() {
        return fechaEmision;
    }
    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }
    public boolean isEstaVigente() {
        return estaVigente;
    }

    //Setters
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }
    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    public void setEstaVigente(boolean estaVigente) {
        this.estaVigente = estaVigente;
    }

    @Override
    public String toString() {
        return "Pasaporte{" +
                "numero='" + numero + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", fechaEmision=" + fechaEmision +
                ", fechaVencimiento=" + fechaVencimiento +
                ", estaVigente=" + estaVigente +
                '}';
    }
}
