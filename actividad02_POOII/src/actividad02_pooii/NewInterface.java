/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package actividad02_pooii;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class NewInterface extends JFrame {
    private JList<String> listaCursos;
    private JTextField txtCodigo, txtNombre;
    private JButton btnCargar;

    public NewInterface() {
        setTitle("Cursos disponibles");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        listaCursos = new JList<>();
        JScrollPane scroll = new JScrollPane(listaCursos);

        JPanel panelDer = new JPanel(new GridLayout(3, 2, 10, 10));
        panelDer.add(new JLabel("Código alumno:"));
        txtCodigo = new JTextField(10);
        panelDer.add(txtCodigo);

        panelDer.add(new JLabel("Nombre alumno:"));
        txtNombre = new JTextField(15);
        panelDer.add(txtNombre);

        btnCargar = new JButton("Cargar datos");
        panelDer.add(btnCargar);

        add(scroll, BorderLayout.WEST);
        add(panelDer, BorderLayout.CENTER);

        btnCargar.addActionListener(e -> cargarDatos());
    }

    private void cargarDatos() {
        Curso c1 = new Curso("TEPROO", "Teoría de Progra");
        Curso c2 = new Curso("INSICO", "Inglés");
        Curso c3 = new Curso("MATE1", "Matemática I");

        java.util.List<Curso> cursos = new ArrayList<>();
        cursos.add(c1);
        cursos.add(c2);
        cursos.add(c3);

        Alumno alu = new Alumno("N001", "Luis Romero", cursos);

        txtCodigo.setText(alu.getCodigoAlumno());
        txtNombre.setText(alu.getNombreCompleto());

        DefaultListModel<String> modelo = new DefaultListModel<>();
        for (Curso c : cursos) {
            modelo.addElement(c.getNombreCurso());
        }
        listaCursos.setModel(modelo);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NewInterface().setVisible(true);
        });
    }
}
