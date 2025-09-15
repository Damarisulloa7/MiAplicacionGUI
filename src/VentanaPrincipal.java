/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame {
    // Componentes de la interfaz
    private JLabel etiquetaAgregar;
    private JTextField campoTexto;
    private JButton botonAgregar;
    private JLabel etiquetaLista;
    private JScrollPane panelDesplazamiento;
    private JList<String> listaElementos;
    private JButton botonLimpiar;
    
    // Modelo de datos para la lista
    private DefaultListModel<String> modeloLista;
    
    public VentanaPrincipal() {
        // Configurar la ventana principal
        super("Gestión de Elementos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null); // Centrar en pantalla
        
        // Inicializar componentes
        inicializarComponentes();
        
        // Configurar el diseño
        configurarLayout();
        
        // Configurar eventos
        configurarEventos();
    }
    
    private void inicializarComponentes() {
        // Crear los componentes
        etiquetaAgregar = new JLabel("Agregar elemento:");
        campoTexto = new JTextField(20);
        botonAgregar = new JButton("Agregar");
        etiquetaLista = new JLabel("Elementos agregados:");
        modeloLista = new DefaultListModel<>();
        listaElementos = new JList<>(modeloLista);
        panelDesplazamiento = new JScrollPane(listaElementos);
        botonLimpiar = new JButton("Limpiar");
    }
    
    private void configurarLayout() {
        // Usar BorderLayout como layout principal
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior (para agregar elementos)
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.add(etiquetaAgregar);
        panelSuperior.add(campoTexto);
        panelSuperior.add(botonAgregar);
        add(panelSuperior, BorderLayout.NORTH);
        
        // Panel central (para mostrar la lista)
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.add(etiquetaLista, BorderLayout.NORTH);
        panelCentral.add(panelDesplazamiento, BorderLayout.CENTER);
        add(panelCentral, BorderLayout.CENTER);
        
        // Panel inferior (para el botón limpiar)
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.add(botonLimpiar);
        add(panelInferior, BorderLayout.SOUTH);
        
        // Agregar márgenes alrededor de los componentes
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
    }
    
    private void configurarEventos() {
        // Evento para el botón Agregar
        botonAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarElemento();
            }
        });
        
        // Evento para el botón Limpiar
        botonLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarElementos();
            }
        });
        
        // Evento para la tecla Enter en el campo de texto
        campoTexto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarElemento();
            }
        });
    }
    
    private void agregarElemento() {
        String texto = campoTexto.getText().trim();
        if (!texto.isEmpty()) {
            modeloLista.addElement(texto);
            campoTexto.setText("");
            campoTexto.requestFocus();
        } else {
            JOptionPane.showMessageDialog(this, 
                "No puede agregar cadenas vacías", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarElementos() {
        modeloLista.clear();
        campoTexto.setText("");
        campoTexto.requestFocus();
    }
    
    public static void main(String[] args) {
        // Ejecutar en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}
