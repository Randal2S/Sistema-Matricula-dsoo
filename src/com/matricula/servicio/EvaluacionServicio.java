package com.matricula.servicio;

import com.matricula.modelo.DetalleMatricula;
import com.matricula.modelo.EstadoMatricula;

public class EvaluacionServicio {

    private static final double PESO_PARCIAL = 0.40;
    private static final double PESO_FINAL = 0.60;
    private static final double NOTA_MINIMA = 10.5;

    public boolean registrarNotas(
            DetalleMatricula detalle,
            double notaParcial,
            double notaFinal) {

        if (detalle == null) {
            return false;
        }

        if (detalle.getEstado() != EstadoMatricula.MATRICULADO) {
            return false;
        }

        if (notaParcial < 0 || notaParcial > 20 || notaFinal < 0 || notaFinal > 20) {
            return false;
        }

        detalle.setNotaParcial(notaParcial);
        detalle.setNotaFinal(notaFinal);

        double promedio = calcularPromedio(detalle);

        if (promedio >= NOTA_MINIMA) {
            detalle.setEstado(EstadoMatricula.APROBADO);
        } else {
            detalle.setEstado(EstadoMatricula.DESAPROBADO);
        }

        return true;
    }

    public double calcularPromedio(DetalleMatricula detalle) {
        return (detalle.getNotaParcial() * PESO_PARCIAL)+ (detalle.getNotaFinal() * PESO_FINAL);
    }
}
