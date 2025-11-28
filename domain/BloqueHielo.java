package domain;

/**
 * Clase que representa un bloque de hielo en el juego
 * Los bloques pueden ser creados y destruidos por el helado
 * Existen bloques permanentes (bordes) y bloques temporales
 */
public class BloqueHielo {
    
    private int x;
    private int y;
    private boolean activo;
    private boolean permanente;
    
    /**
     * Constructor para bloques normales (no permanentes)
     * @param x Posicion X del bloque
     * @param y Posicion Y del bloque
     */
    public BloqueHielo(int x, int y) {
        this.x = x;
        this.y = y;
        this.activo = true;
        this.permanente = false;
    }
    
    /**
     * Constructor completo para bloques permanentes o temporales
     * @param x Posicion X del bloque
     * @param y Posicion Y del bloque
     * @param permanente true si el bloque es permanente (no se puede destruir)
     */
    public BloqueHielo(int x, int y, boolean permanente) {
        this.x = x;
        this.y = y;
        this.activo = true;
        this.permanente = permanente;
    }
    
    /**
     * Destruye el bloque si no es permanente
     * Los bloques permanentes (bordes del mapa) no pueden ser destruidos
     */
    public void destruir() {
        if (!permanente) {
            activo = false;
        }
    }
    
    /**
     * Verifica si el bloque esta activo
     * @return true si esta activo, false si fue destruido
     */
    public boolean isActivo() {
        return activo;
    }
    
    /**
     * Reactiva el bloque (lo vuelve a hacer visible)
     */
    public void activar() {
        activo = true;
    }
    
    /**
     * Verifica si el bloque es permanente
     * @return true si es permanente, false si puede ser destruido
     */
    public boolean isPermanente() {
        return permanente;
    }
    
    /**
     * Establece si el bloque es permanente
     * @param permanente true para hacer el bloque permanente
     */
    public void setPermanente(boolean permanente) {
        this.permanente = permanente;
    }
    
    /**
     * Obtiene la posicion X del bloque
     */
    public int getX() {
        return x;
    }
    
    /**
     * Obtiene la posicion Y del bloque
     */
    public int getY() {
        return y;
    }
    
    /**
     * Establece la posicion X del bloque
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Establece la posicion Y del bloque
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Establece el estado activo del bloque
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}