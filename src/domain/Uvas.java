package domain;

/**
 * Clase que representa uvas en el juego
 * Las uvas son frutas estaticas que otorgan 100 puntos
 * Aparecen en la Fase 2 (despues de recolectar todos los bananos)
 */
public class Uvas extends Fruta {
    
    /**
     * Constructor de Uvas
     * @param x Posicion X
     * @param y Posicion Y
     */
    public Uvas(int x, int y) {
        super(x, y, 100);
    }
    
    /**
     * Obtiene el tipo de fruta
     * @return "Uvas"
     */
    public String getTipo() {
        return "Uvas";
    }
    
    /**
     * Actualiza el comportamiento de las uvas
     * Las uvas son estaticas, no requieren actualizacion
     */
    public void actualizar() {
        // Las uvas son estaticas, no hacen nada
    }
}