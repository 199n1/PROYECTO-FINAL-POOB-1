package domain;

import java.util.Random;

/**
 * Clase que representa un Troll enemigo
 * El troll se mueve en un patron cuadrado fijo
 * No persigue al helado, solo patrulla su area
 */
public class Troll extends Enemigo {
    private int pasoActual;
    private int pasosPorLado;
    private int contadorPasos;
    private int contadorFrames; // Nuevo: para ralentizar movimiento
    private Random random; // Nuevo: para direcciones aleatorias

    /**
     * Constructor del Troll
     * @param x Posicion inicial en X
     * @param y Posicion inicial en Y
     * @param mapa Referencia al mapa del juego
     * @throws GameException Si hay error al crear el troll
     */
    public Troll(int x, int y, Mapa mapa) throws GameException {
        super(x, y, mapa);
        this.pasoActual = 0;
        this.pasosPorLado = 5; // Aumentado para cubrir más área
        this.contadorPasos = 0;
        this.contadorFrames = 0; // Inicializar contador
        this.random = new Random(); // Para aleatoriedad
        this.direccion = "derecha";
        // Validar posicion inicial
        if (!mapa.dentroLimites(x, y)) {
            throw GameException.errorInicializacion("Posicion del troll fuera de limites");
        }
    }

    /**
     * Actualiza el estado del troll
     * Llama al metodo de movimiento si esta activo
     */
    public void actualizar() {
        if (!activo) {
            return;
        }
        contadorFrames++;
        if (contadorFrames >= 30) { // Mover solo cada 30 frames (~0.5 seg a 60 FPS)
            mover();
            contadorFrames = 0;
        }
    }

    /**
     * Mueve el troll en patron cuadrado
     * Patron: derecha -> abajo -> izquierda -> arriba -> repite
     * Cambia de direccion cada N pasos o si encuentra un obstaculo
     */
    public void mover() {
        int nuevoX = x;
        int nuevoY = y;
        // Calcular nueva posicion segun la direccion actual
        if (direccion.equals("derecha")) {
            nuevoX++;
        } else if (direccion.equals("abajo")) {
            nuevoY++;
        } else if (direccion.equals("izquierda")) {
            nuevoX--;
        } else if (direccion.equals("arriba")) {
            nuevoY--;
        }
        // Verificar si puede moverse a la nueva posicion
        if (posicionValida(nuevoX, nuevoY)) {
            // Moverse exitosamente
            x = nuevoX;
            y = nuevoY;
            contadorPasos++;
            // Cambiar direccion despues de completar un lado del cuadrado
            if (contadorPasos >= pasosPorLado) {
                contadorPasos = 0;
                cambiarDireccion();
            }
        } else {
            // Si hay obstaculo, cambiar direccion aleatoriamente para variar el patrón
            contadorPasos = 0;
            cambiarDireccionAleatoria();
        }
    }

    /**
     * Cambia la direccion en patron circular (sentido horario)
     * derecha -> abajo -> izquierda -> arriba -> derecha
     */
    private void cambiarDireccion() {
        if (direccion.equals("derecha")) {
            direccion = "abajo";
        } else if (direccion.equals("abajo")) {
            direccion = "izquierda";
        } else if (direccion.equals("izquierda")) {
            direccion = "arriba";
        } else if (direccion.equals("arriba")) {
            direccion = "derecha";
        }
    }

    /**
     * Cambia la direccion de forma aleatoria para un patrón más variado
     */
    private void cambiarDireccionAleatoria() {
        String[] direcciones = {"arriba", "abajo", "izquierda", "derecha"};
        this.direccion = direcciones[random.nextInt(4)];
    }

    /**
     * Obtiene los pasos por lado del patron
     */
    public int getPasosPorLado() {
        return pasosPorLado;
    }

    /**
     * Establece cuantos pasos da por cada lado del cuadrado
     * @param pasos Numero de pasos (debe ser mayor a 0)
     */
    public void setPasosPorLado(int pasos) {
        if (pasos > 0) {
            this.pasosPorLado = pasos;
        }
    }

    /**
     * Obtiene el contador de pasos actual
     */
    public int getContadorPasos() {
        return contadorPasos;
    }

    /**
     * Reinicia el patron de movimiento al estado inicial
     */
    public void reiniciarPatron() {
        this.contadorPasos = 0;
        this.pasoActual = 0;
        this.contadorFrames = 0;
        this.direccion = "derecha";
    }
}