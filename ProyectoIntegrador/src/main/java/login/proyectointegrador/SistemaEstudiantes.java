
package login.proyectointegrador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SistemaEstudiantes extends JFrame implements ActionListener{
    
    private JTextField tfNombre, tfMatricula, tfPromedio;
    private JComboBox<String> cmbCarrera;
    private JRadioButton rbMatutino, rbVespertino, rbNocturno;
    private ButtonGroup bgTurno;
    private JCheckBox chkBiblioteca, chkDeportes, chkCafeteria;
    private JButton btnRegistrar;
    private JTextArea areaRegistros;
    private JScrollPane scroll;
    
    // Menu
    private JMenuBar menuBar;
    private JMenu menuOpciones;
    private JMenuItem miNuevo, miLimpiar, miExportar, miSalir;
    
    public SistemaEstudiantes() {
        setLayout(null);
        setTitle("Sistema de Registro de Estudiantes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- Barra de Menú ---
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        menuOpciones = new JMenu("Opciones");
        menuBar.add(menuOpciones);

        miNuevo = new JMenuItem("Nuevo registro");
        miLimpiar = new JMenuItem("Limpiar lista");
        miExportar = new JMenuItem("Exportar");
        miSalir = new JMenuItem("Salir");

        // Aceleradores de teclado (Buenas prácticas)
        miNuevo.setAccelerator(KeyStroke.getKeyStroke("ctrl N"));
        miSalir.setAccelerator(KeyStroke.getKeyStroke("ctrl Q"));

        menuOpciones.add(miNuevo);
        menuOpciones.add(miLimpiar);
        menuOpciones.addSeparator();
        menuOpciones.add(miExportar);
        menuOpciones.add(miSalir);

        miNuevo.addActionListener(this);
        miLimpiar.addActionListener(this);
        miExportar.addActionListener(this);
        miSalir.addActionListener(this);

        // --- Campos de Captura ---
        JLabel lblNom = new JLabel("Nombre:");
        lblNom.setBounds(20, 20, 100, 25);
        add(lblNom);
        tfNombre = new JTextField();
        tfNombre.setBounds(120, 20, 200, 25);
        add(tfNombre);

        JLabel lblMat = new JLabel("Matrícula:");
        lblMat.setBounds(20, 55, 100, 25);
        add(lblMat);
        tfMatricula = new JTextField();
        tfMatricula.setBounds(120, 55, 200, 25);
        add(tfMatricula);

        JLabel lblProm = new JLabel("Promedio:");
        lblProm.setBounds(20, 90, 100, 25);
        add(lblProm);
        tfPromedio = new JTextField();
        tfPromedio.setBounds(120, 90, 80, 25);
        add(tfPromedio);

        // --- ComboBox Carrera ---
        JLabel lblCar = new JLabel("Carrera:");
        lblCar.setBounds(20, 125, 100, 25);
        add(lblCar);
        String[] carreras = {"Sistemas", "Electrónica", "Industrial", "Mecánica", "Gestión"};
        cmbCarrera = new JComboBox<>(carreras);
        cmbCarrera.setBounds(120, 125, 200, 25);
        add(cmbCarrera);

        // --- RadioButtons Turno ---
        JLabel lblTur = new JLabel("Turno:");
        lblTur.setBounds(20, 160, 100, 25);
        add(lblTur);
        bgTurno = new ButtonGroup();
        rbMatutino = new JRadioButton("Matutino", true);
        rbVespertino = new JRadioButton("Vespertino");
        rbNocturno = new JRadioButton("Nocturno");
        rbMatutino.setBounds(120, 160, 90, 25);
        rbVespertino.setBounds(210, 160, 95, 25);
        rbNocturno.setBounds(305, 160, 90, 25);
        bgTurno.add(rbMatutino); bgTurno.add(rbVespertino); bgTurno.add(rbNocturno);
        add(rbMatutino); add(rbVespertino); add(rbNocturno);

        // --- CheckBox Servicios ---
        JLabel lblServ = new JLabel("Servicios:");
        lblServ.setBounds(20, 195, 100, 25);
        add(lblServ);
        chkBiblioteca = new JCheckBox("Biblioteca");
        chkDeportes = new JCheckBox("Deportes");
        chkCafeteria = new JCheckBox("Cafetería");
        chkBiblioteca.setBounds(120, 195, 100, 25);
        chkDeportes.setBounds(220, 195, 100, 25);
        chkCafeteria.setBounds(320, 195, 100, 25);
        add(chkBiblioteca); add(chkDeportes); add(chkCafeteria);

        // --- Botón Registrar ---
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(120, 240, 150, 35);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);

        // --- Área de Texto Acumulativa ---
        areaRegistros = new JTextArea();
        areaRegistros.setEditable(false);
        scroll = new JScrollPane(areaRegistros);
        scroll.setBounds(20, 290, 440, 150);
        add(scroll);
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar || e.getSource() == miNuevo) {
            registrarEstudiante();
        } else if (e.getSource() == miLimpiar) {
            areaRegistros.setText("");
        } else if (e.getSource() == miExportar) {
            JOptionPane.showMessageDialog(this, "Datos exportados exitosamente.");
        } else if (e.getSource() == miSalir) {
            int opc = JOptionPane.showConfirmDialog(this, "¿Desea salir?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (opc == JOptionPane.YES_OPTION) System.exit(0);
        }
    }

    private void registrarEstudiante() {
        // Validar campos vacíos
        if (tfNombre.getText().trim().isEmpty() || tfMatricula.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor completa Nombre y Matrícula", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double prom = Double.parseDouble(tfPromedio.getText());
            String turno = rbMatutino.isSelected() ? "Matutino" : rbVespertino.isSelected() ? "Vespertino" : "Nocturno";
            
            // Construir cadena de servicios
            String servicios = "";
            if (chkBiblioteca.isSelected()) servicios += "[Biblioteca] ";
            if (chkDeportes.isSelected()) servicios += "[Deportes] ";
            if (chkCafeteria.isSelected()) servicios += "[Cafetería] ";

            // Acumular en el JTextArea
            String registro = String.format("Mat: %s \n| %s \n| %s \n| %s \n| Prom: %.1f \n| Servicios: %s\n",
                    tfMatricula.getText(), tfNombre.getText(), cmbCarrera.getSelectedItem(), turno, prom, servicios);
            
            areaRegistros.append(registro);
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El promedio debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        tfNombre.setText("");
        tfMatricula.setText("");
        tfPromedio.setText("");
        cmbCarrera.setSelectedIndex(0);
        rbMatutino.setSelected(true);
        chkBiblioteca.setSelected(false);
        chkDeportes.setSelected(false);
        chkCafeteria.setSelected(false);
    
        
        
        
        
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public static void main(String[] args) {
        SistemaEstudiantes app = new SistemaEstudiantes();
        app.setBounds(100, 100, 500, 520);
        app.setVisible(true);
    }
       
}
