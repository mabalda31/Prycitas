/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.CitaModelo;
import modelo.Especialidad;
import modelo.MedicoModelo1;
import modelo.PacienteModelo;

/**
 *
 * @author HP
 */
public class CitaControlador {
public ArrayList<CitaModelo> citaModelos;
private static CitaControlador instancia;
private CitaControlador(){
    citaModelos=new ArrayList<>();
}
public static CitaControlador getInstancia(){
    if(instancia==null){
        instancia=new CitaControlador();
    }
    return instancia;
}
public CitaModelo guardar (PacienteModelo pm, MedicoModelo1 mm, Especialidad em, String descripcion, String fecha, String hora, boolean atendido){
    CitaModelo nuevaCita = new CitaModelo(pm, mm, em, descripcion, fecha, hora, atendido);
    citaModelos.add(nuevaCita); // Suponiendo que usas una lista para almacenar las citas
    return nuevaCita;
}
public ArrayList<CitaModelo> listadoCompleto(){
        return citaModelos;
    }
 public List<CitaModelo> listadoCompletoPorPaciente(String nombrePaciente) {
    List<CitaModelo> citasFiltradas = new ArrayList<>();
    for (CitaModelo cita : listadoCompleto()) {
        if (cita.getPm() != null && cita.getPm().getNombre().equals(nombrePaciente)) {
            citasFiltradas.add(cita);
        }
    }
    return citasFiltradas;
}
 public List<CitaModelo> listadoCompletoPorEspecialidad(String nombreEspecialidad) {
    List<CitaModelo> citasFiltradas = new ArrayList<>();
    for (CitaModelo cita : listadoCompleto()) {
        // Verificar que la especialidad de la cita coincida con la seleccionada
        if (cita.getEm() != null && cita.getEm().getNombre().equals(nombreEspecialidad)) {
            citasFiltradas.add(cita);
        }
    }
    return citasFiltradas;
}
 public List<CitaModelo> listadoCompletoPorMedico(String nombreMedico) {
    List<CitaModelo> citasFiltradas = new ArrayList<>();
    for (CitaModelo cita : listadoCompleto()) {
        // Verificar que el médico de la cita coincida con el seleccionado
        if (cita.getMm() != null && cita.getMm().getNombre().equals(nombreMedico)) {
            citasFiltradas.add(cita);
        }
    }
    return citasFiltradas;
}
  public ArrayList<CitaModelo> listadoCompletoPorFecha(String fecha){
    ArrayList<CitaModelo>nuevoListado=new ArrayList<>();
     for (CitaModelo cm : listadoCompleto()) {
         if(cm.getFecha().contains(fecha)){
             nuevoListado.add(cm);   
         }
     }
     return nuevoListado;
}
public List<CitaModelo> listadoCompletoPorEstado(boolean atendido) {
    List<CitaModelo> citasFiltradas = new ArrayList<>();
    for (CitaModelo cita : listadoCompleto()) { // Suponiendo que listadoCompleto() devuelve todas las citas
        if (cita.isAtendido() == atendido) { // Suponiendo que tienes un método isAtendido() en CitaModelo
            citasFiltradas.add(cita);
        }
    }
    return citasFiltradas;
}
}
