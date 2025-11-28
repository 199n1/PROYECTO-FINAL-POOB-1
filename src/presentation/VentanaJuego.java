package presentation;

import javax.swing.JFrame;
import java.awt.BorderLayout;

/**
 * Ventana principal del juego que contiene el canvas y el HUD
 */
public class VentanaJuego extends JFrame {
    
    private CanvasJuego canvas;
    private HUD hud;
    private String modalidad;
    private String nivel;
    private String colorHelado;
    
    /**
     * Constructor de la ventana de juego
     */
    public VentanaJuego(String modalidad, String nivel, String colorHelado) {
        this.modalidad = modalidad;
        this.nivel = nivel;
        this.colorHelado = colorHelado;
        
        configurarVentana();
        inicializarComponentes();
    }
    
    /**
     * Configura las propiedades de la ventana
     */
    private void configurarVentana() {
        setTitle("Bad Ice Cream - " + nivel);
        // Removido setSize fijo; ahora usa pack() para ajustar dinámicamente
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
        setVisible(true);
    }
    
    /**
     * Inicializa los componentes de la ventana
     */
    private void inicializarComponentes() {
        // Crear HUD (parte superior)
        hud = new HUD();
        add(hud, BorderLayout.NORTH);
        
        // Crear canvas de juego (parte central)
        canvas = new CanvasJuego(modalidad, colorHelado, hud);
        add(canvas, BorderLayout.CENTER);
        
        // Agregar listener de teclado al canvas
        canvas.setFocusable(true);
        canvas.requestFocusInWindow();
        
        // Ajustar tamaño de la ventana al contenido
        pack();
    }
    
    /**
     * Obtiene el canvas del juego
     */
    public CanvasJuego getCanvas() {
        return canvas;
    }
    
    /**
     * Obtiene el HUD del juego
     */
    public HUD getHUD() {
        return hud;
    }
}