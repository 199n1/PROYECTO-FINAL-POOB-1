package domain;

/**
 * Clase que representa el mapa del juego
 * Contiene la matriz de bloques de hielo
 */
public class Mapa {
    
    private BloqueHielo[][] bloques;
    private int ancho;
    private int alto;
    
    /**
     * Constructor del Mapa
     */
    public Mapa(int ancho, int alto) throws GameException {
        if (ancho <= 0 || alto <= 0) {
            throw GameException.errorMapa("Dimensiones invalidas: ancho=" + ancho + ", alto=" + alto);
        }
        
        this.ancho = ancho;
        this.alto = alto;
        this.bloques = new BloqueHielo[alto][ancho];
        inicializarMapaNivel1();
    }
    
    /**
     * Inicializa el mapa del nivel 1 con bloques predefinidos
     */
    private void inicializarMapaNivel1() {
        // Crear bordes permanentes
        for (int i = 0; i < alto; i++) {
            bloques[i][0] = new BloqueHielo(0, i, true);
            bloques[i][ancho - 1] = new BloqueHielo(ancho - 1, i, true);
        }
        
        for (int j = 0; j < ancho; j++) {
            bloques[0][j] = new BloqueHielo(j, 0, true);
            bloques[alto - 1][j] = new BloqueHielo(j, alto - 1, true);
        }
        
        // Crear algunos bloques internos formando un laberinto simple
        crearBloqueVertical(3, 2, 5);
        crearBloqueVertical(5, 2, 5);
        crearBloqueVertical(9, 2, 5);
        crearBloqueVertical(11, 2, 5);
        
        crearBloqueHorizontal(2, 7, 4);
        crearBloqueHorizontal(10, 7, 4);
        
        crearBloqueVertical(3, 9, 4);
        crearBloqueVertical(5, 9, 4);
        crearBloqueVertical(9, 9, 4);
        crearBloqueVertical(11, 9, 4);
    }
    
    /**
     * Crea una linea vertical de bloques
     */
    private void crearBloqueVertical(int x, int yInicio, int longitud) {
        for (int i = 0; i < longitud; i++) {
            int y = yInicio + i;
            if (dentroLimites(x, y)) {
                bloques[y][x] = new BloqueHielo(x, y, true);
            }
        }
    }
    
    /**
     * Crea una linea horizontal de bloques
     */
    private void crearBloqueHorizontal(int xInicio, int y, int longitud) {
        for (int i = 0; i < longitud; i++) {
            int x = xInicio + i;
            if (dentroLimites(x, y)) {
                bloques[y][x] = new BloqueHielo(x, y, true);
            }
        }
    }
    
    /**
     * Verifica si una posicion esta dentro de los limites
     */
    public boolean dentroLimites(int x, int y) {
        return x >= 0 && x < ancho && y >= 0 && y < alto;
    }
    
    /**
     * Obtiene un bloque en una posicion
     */
    public BloqueHielo getBloque(int x, int y) {
        if (!dentroLimites(x, y)) {
            return null;
        }
        return bloques[y][x];
    }
    
    /**
     * Establece un bloque en una posicion
     */
    public void setBloque(int x, int y, BloqueHielo bloque) {
        if (dentroLimites(x, y)) {
            bloques[y][x] = bloque;
        }
    }
    
    /**
     * Verifica si una posicion esta libre (sin bloque activo)
     */
    public boolean posicionLibre(int x, int y) {
        if (!dentroLimites(x, y)) {
            return false;
        }
        
        BloqueHielo bloque = bloques[y][x];
        return bloque == null || !bloque.isActivo();
    }
    
    /**
     * Obtiene la matriz completa de bloques
     */
    public BloqueHielo[][] getBloques() {
        return bloques;
    }
    
    /**
     * Obtiene el ancho del mapa
     */
    public int getAncho() {
        return ancho;
    }
    
    /**
     * Obtiene el alto del mapa
     */
    public int getAlto() {
        return alto;
    }
}