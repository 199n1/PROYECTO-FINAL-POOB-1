package domain;

import java.util.Random;

/**
 * Motor del juego que maneja toda la logica principal
 * Soporta 3 modalidades: PvsM, PvsP, MvsM
 */
public class GameEngine {
    private Helado helado;
    private Nivel nivel;
    private String modalidad;
    private int puntaje;
    private int frutasRecolectadas;
    private boolean nivelCompletado;
    private boolean gameOver;
    // Para IA del helado en modo MvsM
    private String direccionHeladoIA;
    private int contadorMovimientoIA;
    private Random random;

    /**
     * Constructor del GameEngine
     */
    public GameEngine(String modalidad, String colorHelado) throws GameException {
        this.modalidad = modalidad;
        this.puntaje = 0;
        this.frutasRecolectadas = 0;
        this.nivelCompletado = false;
        this.gameOver = false;
        this.random = new Random();
        this.direccionHeladoIA = "derecha";
        this.contadorMovimientoIA = 0;
        inicializarJuego(colorHelado);
    }

    /**
     * Inicializa el juego creando el nivel y el helado
     */
    private void inicializarJuego(String colorHelado) throws GameException {
        try {
            nivel = new Nivel(1);
            int xInicial = 1; // Cambiado de 7 a 1 para evitar el iglú
            int yInicial = 1; // Cambiado de 7 a 1
            helado = new Helado(xInicial, yInicial, nivel.getMapa(), colorHelado);
        } catch (GameException e) {
            throw e;
        }
    }

    /**
     * Actualiza el estado del juego en cada frame
     */
    public void actualizar() {
        if (gameOver || nivelCompletado) {
            return;
        }
        // Si es MvsM, mover el helado automaticamente
        if (modalidad.equals("MvsM")) {
            moverHeladoIA();
        }
        nivel.actualizar();
        verificarColisiones();
        if (nivel.nivelCompletado()) {
            nivelCompletado = true;
        }
    }

    /**
     * Mueve el helado de forma inteligente en modo MvsM
     * El helado busca la fruta mas cercana
     */
    private void moverHeladoIA() {
        // Mover cada 10 frames para que sea mas lento para el helado (pero activo)
        contadorMovimientoIA++;
        if (contadorMovimientoIA < 10) {
            return;
        }
        contadorMovimientoIA = 0;
        // Buscar la fruta activa mas cercana
        Fruta frutaCercana = encontrarFrutaCercana();
        if (frutaCercana == null) {
            return;
        }
        int heladoX = helado.getX();
        int heladoY = helado.getY();
        int frutaX = frutaCercana.getX();
        int frutaY = frutaCercana.getY();
        // Decidir movimiento: priorizar eje con mayor distancia
        int distanciaX = Math.abs(frutaX - heladoX);
        int distanciaY = Math.abs(frutaY - heladoY);
        if (distanciaX > distanciaY) {
            // Moverse horizontalmente
            if (frutaX > heladoX) {
                moverHelado("derecha");
            } else if (frutaX < heladoX) {
                moverHelado("izquierda");
            }
        } else {
            // Moverse verticalmente
            if (frutaY > heladoY) {
                moverHelado("abajo");
            } else if (frutaY < heladoY) {
                moverHelado("arriba");
            }
        }
    }

    /**
     * Encuentra la fruta activa mas cercana al helado
     */
    private Fruta encontrarFrutaCercana() {
        Fruta cercana = null;
        int menorDistancia = Integer.MAX_VALUE;
        for (int i = 0; i < nivel.getFrutas().size(); i++) {
            Fruta fruta = nivel.getFrutas().get(i);
            if (!fruta.isActiva()) {
                continue;
            }
            int distancia = Math.abs(fruta.getX() - helado.getX()) + Math.abs(fruta.getY() - helado.getY());
            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                cercana = fruta;
            }
        }
        return cercana;
    }

    /**
     * Verifica todas las colisiones del juego
     */
    private void verificarColisiones() {
        Fruta frutaColisionada = nivel.verificarColisionFrutas(helado);
        if (frutaColisionada != null) {
            frutaColisionada.recolectar();
            puntaje += frutaColisionada.getPuntos();
            frutasRecolectadas++;
        }
        if (nivel.verificarColisionEnemigos(helado)) {
            helado.morir();
            gameOver = true;
        }
    }

    /**
     * Mueve el helado en una direccion
     * En PvsM y MvsM: el sistema mueve el helado
     * En PvsP: el jugador 1 mueve el helado
     */
    public void moverHelado(String direccion) {
        if (!gameOver && !nivelCompletado && helado.isVivo()) {
            helado.mover(direccion);
        }
    }

    /**
     * Ejecuta la accion de bloque (crear o romper)
     */
    public void accionBloque() {
        if (!gameOver && !nivelCompletado && helado.isVivo()) {
            int bloqueX = helado.getX();
            int bloqueY = helado.getY();
            String direccion = helado.getDireccionActual();
            if (direccion.equals("arriba")) {
                bloqueY--;
            } else if (direccion.equals("abajo")) {
                bloqueY++;
            } else if (direccion.equals("izquierda")) {
                bloqueX--;
            } else if (direccion.equals("derecha")) {
                bloqueX++;
            }
            if (nivel.getMapa().dentroLimites(bloqueX, bloqueY)) {
                BloqueHielo bloque = nivel.getMapa().getBloque(bloqueX, bloqueY);
                if (bloque != null && bloque.isActivo()) {
                    helado.romperBloques();
                } else {
                    helado.crearBloque();
                }
            }
        }
    }

    // Getters
    public Helado getHelado() {
        return helado;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getFrutasRecolectadas() {
        return frutasRecolectadas;
    }

    public boolean isNivelCompletado() {
        return nivelCompletado;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getModalidad() {
        return modalidad;
    }
}