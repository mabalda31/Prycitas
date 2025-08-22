/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prycitasmedicas;

import controlador.MedicoControlador1;
import controlador.PacienteControlador;
import controlador.especialidad;
import modelo.Especialidad;
import vista.Principal;

/**
 *
 * @author HP
 */
public class PryCitasMedicas {

    public static void main(String[] args) {
        
        PacienteControlador pc=PacienteControlador.getInstancia();
        pc.guardarDatos("1234567890", "JOSUE", 20, true);
        pc.guardarDatos("0987654321", "FELIPE", 10, true);
        pc.guardarDatos("3412567809", "ANA", 30, false);
        especialidad e=especialidad.getInstancia();
        Especialidad em1= e.guardar("MEDICINA GENERAL");
       Especialidad em2= e.guardar("PEDIATRIA");
        Especialidad em3=e.guardar("ODONTOLOGIA");
        MedicoControlador1 mc=MedicoControlador1.getInstancia();
        mc.guardar(em1, "0987654312", "PEDRO", 50, true);
        mc.guardar(em2, "9856874310", "JUAN", 40, true);
        mc.guardar(em3, "9856432178", "MARIA", 30, false);
        
        
        
        Principal p=new Principal();
        p.setVisible(true);
        p.setLocationRelativeTo(null);
    }
}
