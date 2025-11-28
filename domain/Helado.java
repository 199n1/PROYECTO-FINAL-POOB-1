package domain;

/**
 * Clase que representa al personaje principal: el helado
 * El helado puede moverse, crear y destruir bloques de hielo
 */
public class Helado {
    
    private int x;
    private int y;
    private Mapa mapa;
    private String sabor;
    private boolean vivo;
    private String direccionActual;
    
    /**
     * Constructor del Helado
     * @param x Posicion inicial en X
     * @param y Posicion inicial en Y
     * @param mapa Referencia al mapa del juego
     * @param sabor Sabor del helado (Vainilla, Chocolate)
     */
    public Helado(int x, int y, Mapa mapa, String sabor) {
        this.x = x;
        this.y = y;
        this.mapa = mapa;
        this.sabor = sabor;
        this.vivo = true;
        this.direccionActual = "derecha";
    }
    
    /**
     * Mueve el helado en una direccion
     * @param direccion Direccion del movimiento (arriba, abajo, izquierda, derecha)
     */
    public void mover(String direccion) {
        if (!vivo) {
            return;
        }
        
        this.direccionActual = direccion;
        
        int nuevoX = x;
        int nuevoY = y;
        
        // Calcular nueva posicion segun la direccion
        if (direccion.equals("arriba")) {
            nuevoY--;
        } else if (direccion.equals("abajo")) {
            nuevoY++;
        } else if (direccion.equals("izquierda")) {
            nuevoX--;
        } else if (direccion.equals("derecha")) {
            nuevoX++;
        }
        
        // Verificar que no choque con el iglu (centro 6-8, 6-8)
        if (nuevoX >= 6 && nuevoX <= 8 && nuevoY >= 6 && nuevoY <= 8) {
            return; // No permitir movimiento al iglu
        }
        
        // Verificar limites y bloques
        if (mapa.posicionLibre(nuevoX, nuevoY)) {
            x = nuevoX;
            y = nuevoY;
        }
    }
    
    /**
     * Crea un bloque de hielo en la direccion actual del helado
     */
    public void crearBloque() {
        int bloqueX = x;
        int bloqueY = y;
        
        // Calcular posicion del bloque segun la direccion
        if (direccionActual.equals("arriba")) {
            bloqueY--;
        } else if (direccionActual.equals("abajo")) {
            bloqueY++;
        } else if (direccionActual.equals("izquierda")) {
            bloqueX--;
        } else if (direccionActual.equals("derecha")) {
            bloqueX++;
        }
        
        // No crear bloques en el iglu
        if (bloqueX >= 6 && bloqueX <= 8 && bloqueY >= 6 && bloqueY <= 8) {
            return;
        }
        
        // Verificar que la posicion sea valida
        if (mapa.dentroLimites(bloqueX, bloqueY)) {
            BloqueHielo bloqueExistente = mapa.getBloque(bloqueX, bloqueY);
            
            // Solo crear si no hay bloque o si esta inactivo
            if (bloqueExistente == null || !bloqueExistente.isActivo()) {
                BloqueHielo nuevoBloque = new BloqueHielo(bloqueX, bloqueY, false);
                mapa.setBloque(bloqueX, bloqueY, nuevoBloque);
            }
        }
    }
    
    /**
     * Rompe bloques en la direccion actual (efecto domino)
     * Destruye todos los bloques en linea recta hasta encontrar un espacio vacio
     */
    public void romperBloques() {
        int bloqueX = x;
        int bloqueY = y;
        
        int deltaX = 0;
        int deltaY = 0;
        
        // Determinar la direccion del efecto domino
        if (direccionActual.equals("arriba")) {
            deltaY = -1;
        } else if (direccionActual.equals("abajo")) {
            deltaY = 1;
        } else if (direccionActual.equals("izquierda")) {
            deltaX = -1;
        } else if (direccionActual.equals("derecha")) {
            deltaX = 1;
        }
        
        // Romper bloques en cadena hasta encontrar un espacio vacio
        while (true) {
            bloqueX += deltaX;
            bloqueY += deltaY;
            
            // Verificar limites del mapa
            if (!mapa.dentroLimites(bloqueX, bloqueY)) {
                break;
            }
            
            BloqueHielo bloque = mapa.getBloque(bloqueX, bloqueY);
            
            // Si no hay bloque o ya esta inactivo, terminar
            if (bloque == null || !bloque.isActivo()) {
                break;
            }
            
            // No romper bloques permanentes
            if (bloque.isPermanente()) {
                break;
            }
            
            // Destruir el bloque
            bloque.destruir();
        }
    }
    
    /**
     * Marca al helado como muerto
     */
    public void morir() {
        vivo = false;
    }
    
    /**
     * Revive al helado (util para reiniciar nivel)
     */
    public void revivir() {
        vivo = true;
    }
    
    // ==================== GETTERS Y SETTERS ====================
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public String getSabor() {
        return sabor;
    }
    
    public boolean isVivo() {
        return vivo;
    }
    
    public String getDireccionActual() {
        return direccionActual;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public void setDireccionActual(String direccion) {
        this.direccionActual = direccion;
    }
    
    public void setSabor(String sabor) {
        this.sabor = sabor;
    }
}