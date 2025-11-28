package domain;

/**
 * Clase que representa un banano en el juego
 * Los bananos son frutas estaticas que otorgan 150 puntos
 * Aparecen en la Fase 1 (primeras frutas del nivel)
 */
public class Banano extends Fruta {
    
    /**
     * Constructor de Banano
     * @param x Posicion X
     * @param y Posicion Y
     */
    public Banano(int x, int y) {
        super(x, y, 150);
    }
    
    /**
     * Obtiene el tipo de fruta
     * @return "Banano"
     */
    public String getTipo() {
        return "Banano";
    }
    
    /**
     * Actualiza el comportamiento del banano
     * Los bananos son estaticos, no requieren actualizacion
     */
    public void actualizar() {
        // Los bananos son estaticos, no hacen nada
    }
}