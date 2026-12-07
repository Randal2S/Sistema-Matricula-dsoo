package com.vista;

import com.matricula.modelo.Curso;
import com.matricula.modelo.Estudiante;
import com.matricula.modelo.Matricula;
import com.matricula.modelo.Seccion;
import com.matricula.repositorio.BaseDatosMemoria;
import com.matricula.servicio.MatriculaServicio;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import com.matricula.modelo.DetalleMatricula;
import com.matricula.modelo.EstadoMatricula;
import com.matricula.modelo.Horario;
import com.matricula.util.HorarioDia;

public class EstudianteFrame extends JFrame {
    private Estudiante estudiante;
    private Matricula matricula;
    private MatriculaServicio matriculaServicio;
    private ArrayList<Curso> cursosAprobados;
    private ArrayList<Seccion> seccionesDisponibles;
    private JTable tablaSecciones;
    private DefaultTableModel modeloTabla;
    private JLabel lblCreditos;
    private LoginFrame loginFrame;

    public EstudianteFrame(Estudiante estudiante, LoginFrame loginFrame) {
        this.estudiante = estudiante;
        this.loginFrame = loginFrame;
        this.matriculaServicio = new MatriculaServicio();
        this.matricula = matriculaServicio.obtenerOCrearMatricula(estudiante);
        this.cursosAprobados = new ArrayList<>();
        this.seccionesDisponibles = new ArrayList<>(BaseDatosMemoria.listarSecciones());

        setTitle("Panel de Matricula - " + estudiante.getNombres());
        setSize(680, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
        refrescarTabla();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                loginFrame.setVisible(true);
            }
        });
    }

    private void inicializarComponentes() {
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        panelSuperior.add(new JLabel("Estudiante: " + estudiante.getNombres() + " " + estudiante.getApellidos() + "   |   "));
        lblCreditos = new JLabel("Creditos matriculados: 0 / 22");
        panelSuperior.add(lblCreditos);

        String[] columnas = {"Codigo Sec.", "Curso", "Creditos", "Docente", "Vacantes"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaSecciones = new JTable(modeloTabla);

        JButton btnMatricular = new JButton("Matricularse en seccion");
        btnMatricular.addActionListener(e -> procesarMatricula());

        JButton btnVerHorario = new JButton("Ver mi horario");
        btnVerHorario.addActionListener(e -> mostrarHorario());

        JButton btnAprobarAlgoritmia = new JButton("Simular aprobar Algoritmia (IS-102)");
        btnAprobarAlgoritmia.addActionListener(e -> simularAprobado());

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panelInferior.add(btnVerHorario);
        panelInferior.add(btnAprobarAlgoritmia);
        panelInferior.add(btnMatricular);

        add(panelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(tablaSecciones), BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        for (Seccion s : seccionesDisponibles) {
            String nombreCurso = (s.getCurso() != null) ? s.getCurso().getNombre() : "Sin curso";
            int creditos = (s.getCurso() != null) ? s.getCurso().getCreditos() : 0;
            String docente = (s.getProfesor() != null) ? s.getProfesor().getNombres() : "Por asignar";
            modeloTabla.addRow(new Object[]{
                s.getCodigoSeccion(),
                nombreCurso,
                creditos,
                docente,
                s.getVacantesDisponibles()
            });
        }
        lblCreditos.setText("Creditos matriculados: " + matricula.getTotalCreditosMatriculados() + " / 22");
    }

    private void procesarMatricula() {
        int fila = tablaSecciones.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una seccion de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Seccion seleccionada = seccionesDisponibles.get(fila);
        boolean ok = matriculaServicio.matricularSeccion(matricula, seleccionada, cursosAprobados);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Matricula registrada en " + seleccionada.getCurso().getNombre());
            refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo realizar la matricula. Revisa los requisitos o vacantes.", "Error de matricula", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simularAprobado() {
        Curso algoritmia = BaseDatosMemoria.buscarCurso("IS-102");
        if (algoritmia != null && !cursosAprobados.contains(algoritmia)) {
            cursosAprobados.add(algoritmia);
            JOptionPane.showMessageDialog(this, "Se marco Estructuras de Datos y Algoritmos como aprobado.");
        }
    }

    private void mostrarHorario() {
        String[] columnas = {
            "Curso",
            "Seccion",
            "Dia",
            "Hora inicio",
            "Hora fin"
        };

        DefaultTableModel modeloHorario =
            new DefaultTableModel(columnas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        for (DetalleMatricula detalle : matricula.getDetalles()) {

            if (detalle.getEstado() == EstadoMatricula.MATRICULADO) {

                Seccion seccion = detalle.getSeccion();

                for (Horario horario : seccion.getHorarios()) {

                    String dia = HorarioDia.obtenerNombreDia(
                        horario.getDiaIndice()
                    );

                    modeloHorario.addRow(new Object[]{
                        seccion.getCurso().getNombre(),
                        seccion.getCodigoSeccion(),
                        dia,
                        String.format("%02d:00", horario.getHoraInicio()),
                        String.format("%02d:00", horario.getHoraFin())
                    });
                }
            }
        }

        if (modeloHorario.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,"No tienes cursos matriculados con horario asignado.",
                "Mi horario",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JTable tablaHorario = new JTable(modeloHorario);

        JOptionPane.showMessageDialog(this,new JScrollPane(tablaHorario),"Mi horario de clases",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}