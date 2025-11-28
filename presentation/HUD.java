package presentation;

import javax.swing.*;
import java.awt.*;

/**
 * Clase que representa el HUD (Head-Up Display) del juego
 * Muestra informacion sobre frutas recolectadas, tiempo y puntaje
 */
public class HUD extends JPanel {
    
    private JLabel lblFrutas;
    private JLabel lblTiempo;
    private JLabel lblPuntaje;
    
    private int frutasRecolectadas;
    private int frutasTotales;
    private int tiempoRestante;
    private int puntaje;
    
    /**
     * Constructor del HUD
     */
    public HUD() {
        frutasRecolectadas = 0;
        frutasTotales = 16;
        tiempoRestante = 180;
        puntaje = 0;
        
        configurarPanel();
        inicializarComponentes();
    }
    
    /**
     * Configura las propiedades del panel
     */
    private void configurarPanel() {
        setPreferredSize(new Dimension(600, 60));
        setBackground(new Color(100, 150, 200));
        setLayout(new FlowLayout(FlowLayout.CENTER, 30, 15));
    }
    
    /**
     * Inicializa los componentes del HUD
     */
    private void inicializarComponentes() {
        Font fuente = new Font("Arial", Font.BOLD, 16);
        Color colorTexto = Color.WHITE;
        
        // Label de frutas
        lblFrutas = new JLabel("Frutas: " + frutasRecolectadas + " / " + frutasTotales);
        lblFrutas.setFont(fuente);
        lblFrutas.setForeground(colorTexto);
        add(lblFrutas);
        
        // Label de tiempo
        lblTiempo = new JLabel("Tiempo: " + formatearTiempo(tiempoRestante));
        lblTiempo.setFont(fuente);
        lblTiempo.setForeground(colorTexto);
        add(lblTiempo);
        
        // Label de puntaje
        lblPuntaje = new JLabel("Puntaje: " + puntaje);
        lblPuntaje.setFont(fuente);
        lblPuntaje.setForeground(colorTexto);
        add(lblPuntaje);
    }
    
    /**
     * Actualiza el contador de frutas recolectadas
     */
    public void actualizarFrutas(int recolectadas) {
        this.frutasRecolectadas = recolectadas;
        lblFrutas.setText("Frutas: " + frutasRecolectadas + " / " + frutasTotales);
    }
    
    /**
     * Actualiza el tiempo restante
     */
    public void actualizarTiempo(int segundos) {
        this.tiempoRestante = segundos;
        lblTiempo.setText("Tiempo: " + formatearTiempo(tiempoRestante));
    }
    
    /**
     * Actualiza el puntaje
     */
    public void actualizarPuntaje(int puntaje) {
        this.puntaje = puntaje;
        lblPuntaje.setText("Puntaje: " + puntaje);
    }
    
    /**
     * Formatea el tiempo en formato MM:SS
     */
    private String formatearTiempo(int segundos) {
        int minutos = segundos / 60;
        int segs = segundos % 60;
        return String.format("%02d:%02d", minutos, segs);
    }
    
    /**
     * Obtiene las frutas totales del nivel
     */
    public int getFrutasTotales() {
        return frutasTotales;
    }
    
    /**
     * Obtiene las frutas recolectadas
     */
    public int getFrutasRecolectadas() {
        return frutasRecolectadas;
    }
}