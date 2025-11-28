package domain;

/**
 * Clase abstracta que representa un enemigo en el juego
 * Los enemigos se mueven automaticamente y pueden colisionar con el helado
 */
public abstract class Enemigo {

    protected int x;
    protected int y;
    protected Mapa mapa;
    protected boolean activo;
    protected String direccion;

    /**
     * Constructor de Enemigo
     * @param x Posicion inicial en X
     * @param y Posicion inicial en Y
     * @param mapa Referencia al mapa del juego
     */
    public Enemigo(int x, int y, Mapa mapa) {
        this.x = x;
        this.y = y;
        this.mapa = mapa;
        this.activo = true;
        this.direccion = "derecha";
    }

    /**
     * Metodo abstracto para actualizar el comportamiento del enemigo
     * Cada tipo de enemigo implementa su propia logica
     */
    public abstract void actualizar();

    /**
     * Metodo abstracto para el movimiento del enemigo (patron automatico)
     * Cada tipo de enemigo tiene su patron de movimiento
     */
    public abstract void mover();

    /**
     * Permite mover manualmente el enemigo en una direccion simple (usado en PvsP).
     * Devuelve true si el enemigo se movio.
     * Implementacion por defecto intenta moverse una casilla en la direccion indicada
     */
    public boolean moverManual(String direccion) {
        if (!activo) return false;

        int nuevoX = x;
        int nuevoY = y;

        if ("arriba".equals(direccion)) {
            nuevoY--;
        } else if ("abajo".equals(direccion)) {
            nuevoY++;
        } else if ("izquierda".equals(direccion)) {
            nuevoX--;
        } else if ("derecha".equals(direccion)) {
            nuevoX++;
        }

        if (posicionValida(nuevoX, nuevoY)) {
            x = nuevoX;
            y = nuevoY;
            this.direccion = direccion;
            return true;
        }
        return false;
    }

    /**
     * Verifica si una posicion es valida para moverse
     * No se puede mover a bloques activos ni al iglu
     * @param nuevoX Nueva posicion X
     * @param nuevoY Nueva posicion Y
     * @return true si la posicion es valida, false si no
     */
    protected boolean posicionValida(int nuevoX, int nuevoY) {
        // No moverse al iglu (centro 6-8, 6-8)
        if (nuevoX >= 6 && nuevoX <= 8 && nuevoY >= 6 && nuevoY <= 8) {
            return false;
        }

        // Verificar que la posicion este libre (sin bloques activos)
        return mapa.posicionLibre(nuevoX, nuevoY);
    }

    /**
     * Desactiva el enemigo
     */
    public void desactivar() {
        this.activo = false;
    }

    /**
     * Activa el enemigo
     */
    public void activar() {
        this.activo = true;
    }

    // ==================== GETTERS Y SETTERS ====================

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
