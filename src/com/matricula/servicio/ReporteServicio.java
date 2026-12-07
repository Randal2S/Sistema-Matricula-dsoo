package com.matricula.servicio;

import com.matricula.modelo.DetalleMatricula;
import com.matricula.modelo.EstadoMatricula;
import com.matricula.modelo.Matricula;

public class ReporteServicio {

    public String generarFichaMatricula(Matricula matricula) {

        if (matricula == null) {
            return "No se encontro la matricula.";
        }

        String reporte = "===== FICHA DE MATRICULA =====\n";

        reporte += "Codigo: " + matricula.getIdMatricula() + "\n";

        reporte += "Estudiante: "
                + matricula.getEstudiante().getNombres() + " "
                + matricula.getEstudiante().getApellidos() + "\n";

        reporte += "Codigo de estudiante: "
                + matricula.getEstudiante().getCodigoEstudiante() + "\n";

        reporte += "\nCursos matriculados:\n";

        int totalCreditos = 0;

        for (DetalleMatricula detalle : matricula.getDetalles()) {

            if (detalle.getEstado() == EstadoMatricula.MATRICULADO) {

                reporte += "- "
                        + detalle.getSeccion().getCurso().getNombre()
                        + " | Seccion: "
                        + detalle.getSeccion().getCodigoSeccion()
                        + " | Creditos: "
                        + detalle.getSeccion().getCurso().getCreditos()
                        + "\n";

                totalCreditos += detalle.getSeccion()
                        .getCurso().getCreditos();
            }
        }

        reporte += "\nTotal de creditos: " + totalCreditos;
        reporte += "\n================================";

        return reporte;
    }
    public String generarActaNotas(Matricula matricula) {

        if (matricula == null) {
            return "No se encontro la matricula.";
        }

        String reporte = "========== ACTA DE NOTAS ==========\n";

        reporte += "Estudiante: "+ matricula.getEstudiante().getNombres() + " "
                + matricula.getEstudiante().getApellidos() + "\n";

        reporte += "Codigo: "+ matricula.getEstudiante().getCodigoEstudiante() + "\n\n";

        reporte += "CURSOS Y CALIFICACIONES\n";

        EvaluacionServicio evaluacion = new EvaluacionServicio();

        boolean hayNotas = false;

        for (DetalleMatricula detalle : matricula.getDetalles()) {

            if (detalle.getEstado() == EstadoMatricula.APROBADO|| detalle.getEstado() == EstadoMatricula.DESAPROBADO) {

                double promedio = evaluacion.calcularPromedio(detalle);

                reporte += "\nCurso: "+ detalle.getSeccion().getCurso().getNombre();

                reporte += "\nNota parcial: " + detalle.getNotaParcial();

                reporte += "\nNota final: " + detalle.getNotaFinal();

                reporte += "\nPromedio: " + promedio;

                reporte += "\nEstado: " + detalle.getEstado() + "\n";

                hayNotas = true;
            }
        }

        if (!hayNotas) {
            reporte += "No hay cursos con notas registradas.\n";
        }

        reporte += "\n===================================";

        return reporte;
    }    
}
