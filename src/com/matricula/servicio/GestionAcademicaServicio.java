
package com.matricula.servicio;

import com.matricula.modelo.DetalleMatricula;
import com.matricula.modelo.EstadoMatricula;
import com.matricula.modelo.Estudiante;
import com.matricula.modelo.Matricula;
import com.matricula.repositorio.BaseDatosMemoria;
import java.util.ArrayList;
import java.util.List;

public class GestionAcademicaServicio {

    public Matricula obtenerMatricula(Estudiante estudiante) {
        if (estudiante == null) {
            return null;
        }

        String codigoMatricula = "MAT-2026-1-"+ estudiante.getCodigoEstudiante();

        return BaseDatosMemoria.buscarMatricula(codigoMatricula);
    }

    public List<DetalleMatricula> obtenerCursosMatriculados(Estudiante estudiante) {

        List<DetalleMatricula> cursos = new ArrayList<>();
        Matricula matricula = obtenerMatricula(estudiante);

        if (matricula == null) {
            return cursos;
        }

        for (DetalleMatricula detalle : matricula.getDetalles()) {
            if (detalle.getEstado() == EstadoMatricula.MATRICULADO) {
                cursos.add(detalle);
            }
        }
        return cursos;
    }

    public List<DetalleMatricula> obtenerHistorialAcademico(Estudiante estudiante) {

        List<DetalleMatricula> historial = new ArrayList<>();
        Matricula matricula = obtenerMatricula(estudiante);

        if (matricula == null) {
            return historial;
        }

        for (DetalleMatricula detalle : matricula.getDetalles()) {
            if (detalle.getEstado() == EstadoMatricula.APROBADO|| detalle.getEstado() == EstadoMatricula.DESAPROBADO) {
                historial.add(detalle);
            }
        }
        return historial;
    }
}

