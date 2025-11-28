package domain;

/**
 * Clase abstracta que representa una fruta en el juego
 * Las frutas pueden ser recolectadas por el helado para obtener puntos
 */
public abstract class Fruta {
    
    protected int x;
    protected int y;
    protected boolean activa;
    protected int puntos;
    
    /**
     * Constructor de Fruta
     * @param x Posicion X de la fruta
     * @param y Posicion Y de la fruta
     * @param puntos Puntos que otorga al ser recolectada
     */
    public Fruta(int x, int y, int puntos) {
        this.x = x;
        this.y = y;
        this.activa = true;
        this.puntos = puntos;
    }
    
    /**
     * Recolecta la fruta (la desactiva)
     */
    public void recolectar() {
        activa = false;
    }
    
    /**
     * Verifica si la fruta esta activa
     * @return true si esta activa, false si fue recolectada
     */
    public boolean isActiva() {
        return activa;
    }
    
    /**
     * Obtiene los puntos que otorga la fruta
     * @return Puntos de la fruta
     */
    public int getPuntos() {
        return puntos;
    }
    
    /**
     * Metodo abstracto para obtener el tipo de fruta
     * @return Tipo de fruta (ej: "Uvas", "Banano")
     */
    public abstract String getTipo();
    
    /**
     * Metodo abstracto para actualizar el comportamiento de la fruta
     * Cada tipo de fruta puede tener comportamiento especifico
     */
    public abstract void actualizar();
    
    // Getters y Setters
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}