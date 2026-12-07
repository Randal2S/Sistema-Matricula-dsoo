package com.matricula.repositorio;

import com.matricula.modelo.Curso;
import com.matricula.modelo.Estudiante;
import com.matricula.modelo.Persona;
import com.matricula.modelo.Seccion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.matricula.modelo.Matricula;

public class BaseDatosMemoria {
    private static Map<String, Curso> cursos = new HashMap<>();
    private static Map<String, Estudiante> estudiantes = new HashMap<>();
    private static Map<String, Persona> usuarios = new HashMap<>();
    private static Map<String, Seccion> secciones = new HashMap<>();
    private static Map<String, Matricula> matriculas = new HashMap<>();

    public static void guardarCurso(Curso curso) {
        cursos.put(curso.getCodigoCurso(), curso);
    }

    public static Curso buscarCurso(String codigo) {
        return cursos.get(codigo);
    }

    public static List<Curso> listarCursos() {
        return new ArrayList<>(cursos.values());
    }

    public static void guardarEstudiante(Estudiante estudiante) {
        estudiantes.put(estudiante.getCodigoEstudiante(), estudiante);
        usuarios.put(estudiante.getCorreo().toLowerCase(), estudiante);
    }

    public static Estudiante buscarEstudiante(String codigo) {
        return estudiantes.get(codigo);
    }

    public static void guardarUsuario(Persona persona) {
        usuarios.put(persona.getCorreo().toLowerCase(), persona);
    }

    public static List<Persona> listarUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    public static void guardarSeccion(Seccion seccion) {
        secciones.put(seccion.getCodigoSeccion(), seccion);
    }

    public static List<Seccion> listarSecciones() {
        return new ArrayList<>(secciones.values());
    }
    public static void guardarMatricula(Matricula matricula) {
        matriculas.put(matricula.getIdMatricula(), matricula);
    }

    public static Matricula buscarMatricula(String codigo) {
        return matriculas.get(codigo);
    }

    public static List<Matricula> listarMatriculas() {
        return new ArrayList<>(matriculas.values());
    }
}