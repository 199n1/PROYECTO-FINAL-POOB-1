package domain;

import java.util.ArrayList;
import java.util.Random;

/**
 * Clase que representa un nivel del juego
 */
public class Nivel {
    
    private int numeroNivel;
    private Mapa mapa;
    private ArrayList<Fruta> frutas;
    private ArrayList<Enemigo> enemigos;
    private int frutasRecolectadas;
    private int totalFrutas;
    private boolean fase1Completa; // Fase de bananos
    private int frutasFase1; // Cantidad de bananos
    
    /**
     * Constructor del Nivel
     */
    public Nivel(int numeroNivel) throws GameException {
        this.numeroNivel = numeroNivel;
        this.frutasRecolectadas = 0;
        this.fase1Completa = false;
        this.frutasFase1 = 8; // 8 bananos primero
        this.totalFrutas = 16; // 8 bananos + 8 uvas
        
        try {
            mapa = new Mapa(15, 15);
            frutas = new ArrayList<Fruta>();
            enemigos = new ArrayList<Enemigo>();
            
            generarBananos(); // Solo generar bananos al inicio
            generarEnemigos();
            
        } catch (GameException e) {
            throw e;
        }
    }
    
    /**
     * Genera los bananos en posiciones aleatorias (FASE 1)
     */
    private void generarBananos() {
        Random random = new Random();
        int bananosCreados = 0;
        
        while (bananosCreados < frutasFase1) {
            int x = random.nextInt(13) + 1;
            int y = random.nextInt(13) + 1;
            
            // Verificar que no este en el iglu ni en bloques
            if (!posicionValida(x, y)) {
                continue;
            }
            
            frutas.add(new Banano(x, y));
            bananosCreados++;
        }
    }
    
    /**
     * Genera las uvas en posiciones aleatorias (FASE 2)
     */
    private void generarUvas() {
        Random random = new Random();
        int uvasCreadas = 0;
        int uvasTotal = totalFrutas - frutasFase1; // 8 uvas
        
        while (uvasCreadas < uvasTotal) {
            int x = random.nextInt(13) + 1;
            int y = random.nextInt(13) + 1;
            
            // Verificar que no este en el iglu ni en bloques
            if (!posicionValida(x, y)) {
                continue;
            }
            
            frutas.add(new Uvas(x, y));
            uvasCreadas++;
        }
    }
    
    /**
     * Verifica si una posicion es valida para colocar frutas
     */
    private boolean posicionValida(int x, int y) {
        // No en el iglu (centro 6-8, 6-8)
        if (x >= 6 && x <= 8 && y >= 6 && y <= 8) {
            return false;
        }
        
        // No en bloques activos
        BloqueHielo bloque = mapa.getBloque(x, y);
        if (bloque != null && bloque.isActivo()) {
            return false;
        }
        
        // No donde ya hay otra fruta
        for (int i = 0; i < frutas.size(); i++) {
            Fruta f = frutas.get(i);
            if (f.getX() == x && f.getY() == y) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Genera enemigos en posiciones seguras
     */
    private void generarEnemigos() throws GameException {
        // Crear 2 trolls en esquinas opuestas
        enemigos.add(new Troll(2, 2, mapa));
        enemigos.add(new Troll(12, 12, mapa));
    }
    
    /**
     * Actualiza el nivel y todos sus elementos
     */
    public void actualizar() {
        // Actualizar enemigos
        for (int i = 0; i < enemigos.size(); i++) {
            enemigos.get(i).actualizar();
        }
        
        // Contar frutas activas
        int activas = 0;
        for (int i = 0; i < frutas.size(); i++) {
            if (frutas.get(i).isActiva()) {
                activas++;
            }
        }
        
        frutasRecolectadas = frutas.size() - activas;
        
        // Si se completó la fase 1 (todos los bananos), generar uvas
        if (!fase1Completa && frutasRecolectadas >= frutasFase1) {
            fase1Completa = true;
            generarUvas();
        }
    }
    
    /**
     * Verifica si el nivel esta completado
     */
    public boolean nivelCompletado() {
        for (int i = 0; i < frutas.size(); i++) {
            if (frutas.get(i).isActiva()) {
                return false;
            }
        }
        return fase1Completa; // Solo completo si paso ambas fases
    }
    
    /**
     * Verifica colision del helado con frutas
     */
    public Fruta verificarColisionFrutas(Helado helado) {
        for (int i = 0; i < frutas.size(); i++) {
            Fruta fruta = frutas.get(i);
            if (fruta.isActiva() && 
                fruta.getX() == helado.getX() && 
                fruta.getY() == helado.getY()) {
                return fruta;
            }
        }
        return null;
    }
    
    /**
     * Verifica colision del helado con enemigos
     */
    public boolean verificarColisionEnemigos(Helado helado) {
        for (int i = 0; i < enemigos.size(); i++) {
            Enemigo enemigo = enemigos.get(i);
            if (enemigo.isActivo() && 
                enemigo.getX() == helado.getX() && 
                enemigo.getY() == helado.getY()) {
                return true;
            }
        }
        return false;
    }
    
    // Getters
    
    public Mapa getMapa() {
        return mapa;
    }
    
    public ArrayList<Fruta> getFrutas() {
        return frutas;
    }
    
    public ArrayList<Enemigo> getEnemigos() {
        return enemigos;
    }
    
    public int getFrutasRecolectadas() {
        return frutasRecolectadas;
    }
    
    public int getTotalFrutas() {
        return totalFrutas;
    }
    
    public int getNumeroNivel() {
        return numeroNivel;
    }
}