/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


/**
 *
 * @author HP
 */
public class CitaModelo {
    public PacienteModelo pm;
    public MedicoModelo1 mm;
    public Especialidad em;
    public String descripcion;
    public String fecha;
    public String hora;
    private boolean atendido; // true = ATENDIDO, false = NO ATENDIDO

  public CitaModelo(PacienteModelo pm, MedicoModelo1 mm, Especialidad em, String descripcion, String fecha, String hora, boolean atendido) {
    this.pm = pm;
    this.mm = mm;
    this.em = em;
    this.descripcion = descripcion;
    this.fecha = fecha;
    this.hora = hora;
    this.atendido = atendido;
}

    public PacienteModelo getPm() {
        return pm;
    }

    public void setPm(PacienteModelo pm) {
        this.pm = pm;
    }

    public MedicoModelo1 getMm() {
        return mm;
    }

    public void setMm(MedicoModelo1 mm) {
        this.mm = mm;
    }

    public Especialidad getEm() {
        return em;
    }

    public void setEm(Especialidad em) {
        this.em = em;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
    
    public boolean isAtendido() {
    return atendido;
}

public void setAtendido(boolean atendido) {
    this.atendido = atendido;
}

// Método para obtener estado como texto
public String getEstadoTexto() {
    return atendido ? "ATENDIDO" : "NO ATENDIDO";
}

}
