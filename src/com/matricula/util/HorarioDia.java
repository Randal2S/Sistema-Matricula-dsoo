package com.matricula.util;

public class HorarioDia {

    public static String obtenerNombreDia(int diaIndice) {
        String[] dias = {
            "Lunes",
            "Martes",
            "Miercoles",
            "Jueves",
            "Viernes"
        };

        if (diaIndice >= 0 && diaIndice < dias.length) {
            return dias[diaIndice];
        }

        return "Dia no valido";
    }
}
