package presentation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase que representa el menu principal del juego Bad Ice Cream
 */
public class MenuPrincipal extends JFrame {
    
    private JComboBox comboModalidad;
    private JComboBox comboNivel;
    private JComboBox comboColorHelado;
    private JButton btnJugar;
    private JButton btnSalir;
    
    /**
     * Constructor del menu principal
     */
    public MenuPrincipal() {
        configurarVentana();
        inicializarComponentes();
    }
    
    /**
     * Configura las propiedades basicas de la ventana
     */
    private void configurarVentana() {
        setTitle("Bad Ice Cream - Menu Principal");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    /**
     * Inicializa y configura todos los componentes del menu
     */
    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelPrincipal.setBackground(new Color(200, 230, 255));
        
        // Titulo
        JLabel titulo = new JLabel("BAD ICE CREAM");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(titulo);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Panel de seleccion de modalidad
        JPanel panelModalidad = crearPanelSeleccion("Modalidad:", 
            new String[]{"Jugador vs Maquina", "Jugador vs Jugador", "Maquina vs Maquina"});
        comboModalidad = (JComboBox) panelModalidad.getComponent(1);
        panelPrincipal.add(panelModalidad);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Panel de seleccion de nivel
        JPanel panelNivel = crearPanelSeleccion("Nivel:", 
            new String[]{"Nivel 1"});
        comboNivel = (JComboBox) panelNivel.getComponent(1);
        panelPrincipal.add(panelNivel);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Panel de seleccion de color
        JPanel panelColor = crearPanelSeleccion("Sabor Helado:", 
            new String[]{"Vainilla", "Chocolate"});
        comboColorHelado = (JComboBox) panelColor.getComponent(1);
        panelPrincipal.add(panelColor);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(200, 230, 255));
        
        btnJugar = new JButton("JUGAR");
        btnJugar.setPreferredSize(new Dimension(120, 40));
        btnJugar.setFont(new Font("Arial", Font.BOLD, 16));
        btnJugar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                iniciarJuego();
            }
        });
        
        btnSalir = new JButton("SALIR");
        btnSalir.setPreferredSize(new Dimension(120, 40));
        btnSalir.setFont(new Font("Arial", Font.BOLD, 16));
        btnSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        panelBotones.add(btnJugar);
        panelBotones.add(Box.createRigidArea(new Dimension(10, 0)));
        panelBotones.add(btnSalir);
        
        panelPrincipal.add(panelBotones);
        
        add(panelPrincipal);
    }
    
    /**
     * Crea un panel con una etiqueta y un combo box
     */
    private JPanel crearPanelSeleccion(String etiqueta, String[] opciones) {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(200, 230, 255));
        
        JLabel label = new JLabel(etiqueta);
        label.setPreferredSize(new Dimension(120, 25));
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JComboBox combo = new JComboBox(opciones);
        combo.setPreferredSize(new Dimension(200, 25));
        
        panel.add(label);
        panel.add(combo);
        
        return panel;
    }
    
    /**
     * Inicia el juego con las opciones seleccionadas
     */
    private void iniciarJuego() {
        String modalidad = (String) comboModalidad.getSelectedItem();
        String nivel = (String) comboNivel.getSelectedItem();
        String colorHelado = (String) comboColorHelado.getSelectedItem();
        
        // Convertir modalidad a formato corto
        String modalidadCorta = "PvsM";
        if (modalidad.equals("Jugador vs Jugador")) {
            modalidadCorta = "PvsP";
        } else if (modalidad.equals("Maquina vs Maquina")) {
            modalidadCorta = "MvsM";
        }
        
        // Crear y mostrar la ventana de juego
        VentanaJuego ventanaJuego = new VentanaJuego(modalidadCorta, nivel, colorHelado);
        ventanaJuego.setVisible(true);
        
        // Cerrar el menu
        this.dispose();
    }
    
    /**
     * Metodo main para ejecutar el juego
     */
    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.setVisible(true);
    }
}