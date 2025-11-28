package presentation;

import domain.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

/**
 * Canvas donde se dibuja y actualiza el juego
 */
public class CanvasJuego extends JPanel implements KeyListener {
    
    private GameEngine gameEngine;
    private HUD hud;
    private Timer timer;
    private Timer timerTiempo;
    private String modalidad;
    private String colorHelado;
    private int tiempoSegundos;
    private boolean pausado;
    private JButton btnPausa;
    
    private static final int TILE_SIZE = 40;
    
    // HashMap para almacenar las imagenes cargadas
    private HashMap<String, Image> sprites;
    
    /**
     * Constructor del canvas
     */
    public CanvasJuego(String modalidad, String colorHelado, HUD hud) {
        this.modalidad = modalidad;
        this.colorHelado = colorHelado;
        this.hud = hud;
        this.tiempoSegundos = 180;
        this.pausado = false;
        this.sprites = new HashMap<String, Image>();
        
        cargarSprites();
        configurarPanel();
        inicializarJuego();
        iniciarTimers();
    }
    
    /**
     * Carga todas las imagenes del juego
     */
    private void cargarSprites() {
        sprites.put("helado_vainilla", cargarImagen("/resources/sprites/helado_vainilla.png"));
        sprites.put("helado_chocolate", cargarImagen("/resources/sprites/helado_chocolate.png"));
        sprites.put("troll", cargarImagen("/resources/sprites/troll.png"));
        sprites.put("uvas", cargarImagen("/resources/sprites/uvas.png"));
        sprites.put("banano", cargarImagen("/resources/sprites/banano.png"));
        sprites.put("bloque_hielo", cargarImagen("/resources/sprites/bloque_hielo.png"));
        sprites.put("iglu", cargarImagen("/resources/sprites/iglu.png"));
    }
    
    /**
     * Carga una imagen desde el classpath
     */
    private Image cargarImagen(String path) {
        try {
            java.net.URL imgURL = getClass().getResource(path);
            if (imgURL != null) {
                return new ImageIcon(imgURL).getImage();
            } else {
                System.err.println("No se encontro la imagen: " + path);
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error al cargar imagen " + path + ": " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Configura las propiedades del panel
     */
    private void configurarPanel() {
        setLayout(null); // Layout absoluto para el boton
        setBackground(new Color(230, 240, 255));
        setPreferredSize(new Dimension(600, 600));
        setMinimumSize(new Dimension(600, 600));
        setFocusable(true);
        addKeyListener(this);
        
        // Crear boton de pausa
        btnPausa = new JButton("PAUSAR");
        btnPausa.setBounds(500, 10, 90, 30);
        btnPausa.setFont(new Font("Arial", Font.BOLD, 12));
        btnPausa.setFocusable(false);
        btnPausa.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                togglePausa();
            }
        });
        add(btnPausa);
    }
    
    /**
     * Pausa o reanuda el juego
     */
    private void togglePausa() {
        if (pausado) {
            // Reanudar
            timer.start();
            timerTiempo.start();
            pausado = false;
            btnPausa.setText("PAUSAR");
            requestFocusInWindow();
        } else {
            // Pausar
            timer.stop();
            timerTiempo.stop();
            pausado = true;
            btnPausa.setText("REANUDAR");
        }
    }
    
    /**
     * Inicializa el motor del juego
     */
    private void inicializarJuego() {
        try {
            gameEngine = new GameEngine(modalidad, colorHelado);
        } catch (GameException e) {
            JOptionPane.showMessageDialog(this, 
                "Error al inicializar el juego: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Inicia los timers del juego
     */
    private void iniciarTimers() {
        // Timer para actualizar y redibujar el juego (60 FPS)
        timer = new Timer(16, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (gameEngine != null) {
                    gameEngine.actualizar();
                    actualizarHUD();
                    repaint();
                    verificarEstadoJuego();
                }
            }
        });
        timer.start();
        
        // Timer para el tiempo del nivel (cada segundo)
        timerTiempo = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tiempoSegundos--;
                hud.actualizarTiempo(tiempoSegundos);
                
                if (tiempoSegundos <= 0) {
                    timerTiempo.stop();
                    timer.stop();
                    mostrarGameOver("Se acabo el tiempo!");
                }
            }
        });
        timerTiempo.start();
    }
    
    /**
     * Actualiza la informacion del HUD
     */
    private void actualizarHUD() {
        hud.actualizarFrutas(gameEngine.getFrutasRecolectadas());
        hud.actualizarPuntaje(gameEngine.getPuntaje());
    }
    
    /**
     * Verifica el estado del juego
     */
    private void verificarEstadoJuego() {
        if (gameEngine.isNivelCompletado()) {
            timer.stop();
            timerTiempo.stop();
            mostrarVictoria();
        } else if (gameEngine.isGameOver()) {
            timer.stop();
            timerTiempo.stop();
            mostrarGameOver("El enemigo te atrapo!");
        }
    }
    
    /**
     * Muestra mensaje de victoria
     */
    private void mostrarVictoria() {
        int opcion = JOptionPane.showConfirmDialog(this,
            "Nivel completado!\nPuntaje: " + gameEngine.getPuntaje() + 
            "\nDeseas volver al menu?",
            "Victoria", JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            volverAlMenu();
        }
    }
    
    /**
     * Muestra mensaje de game over
     */
    private void mostrarGameOver(String mensaje) {
        int opcion = JOptionPane.showConfirmDialog(this,
            mensaje + "\nDeseas reintentar?",
            "Game Over", JOptionPane.YES_NO_OPTION);
        
        if (opcion == JOptionPane.YES_OPTION) {
            reiniciarNivel();
        } else {
            volverAlMenu();
        }
    }
    
    /**
     * Reinicia el nivel actual
     */
    private void reiniciarNivel() {
        tiempoSegundos = 180;
        pausado = false;
        btnPausa.setText("PAUSAR");
        inicializarJuego();
        hud.actualizarFrutas(0);
        hud.actualizarPuntaje(0);
        hud.actualizarTiempo(tiempoSegundos);
        timer.start();
        timerTiempo.start();
        requestFocusInWindow();
    }
    
    /**
     * Vuelve al menu principal
     */
    private void volverAlMenu() {
        timer.stop();
        timerTiempo.stop();
        Window ventana = SwingUtilities.getWindowAncestor(this);
        ventana.dispose();
        
        MenuPrincipal menu = new MenuPrincipal();
        menu.setVisible(true);
    }
    
    /**
     * Dibuja todos los elementos del juego
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (gameEngine == null || gameEngine.getNivel() == null) {
            g.setColor(Color.RED);
            g.drawString("Cargando...", 250, 300);
            return;
        }
        
        Nivel nivel = gameEngine.getNivel();
        Mapa mapa = nivel.getMapa();
        
        if (mapa == null) {
            return;
        }
        
        dibujarBloques(g, mapa);
        dibujarIglu(g);
        dibujarFrutas(g, nivel);
        dibujarEnemigos(g, nivel);
        dibujarHelado(g, gameEngine.getHelado());
        
        // Mostrar indicador de pausa
        if (pausado) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("PAUSADO", 200, 300);
        }
    }
    
    /**
     * Dibuja los bloques de hielo
     */
    private void dibujarBloques(Graphics g, Mapa mapa) {
        BloqueHielo[][] bloques = mapa.getBloques();
        Image imgBloque = sprites.get("bloque_hielo");
        
        for (int i = 0; i < bloques.length; i++) {
            for (int j = 0; j < bloques[i].length; j++) {
                if (bloques[i][j] != null && bloques[i][j].isActivo()) {
                    int x = j * TILE_SIZE;
                    int y = i * TILE_SIZE;
                    
                    if (imgBloque != null) {
                        g.drawImage(imgBloque, x, y, TILE_SIZE, TILE_SIZE, this);
                    } else {
                        g.setColor(new Color(150, 220, 255));
                        g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                        g.setColor(new Color(100, 180, 230));
                        g.drawRect(x, y, TILE_SIZE, TILE_SIZE);
                    }
                }
            }
        }
    }
    
    /**
     * Dibuja el iglu en el centro
     */
    private void dibujarIglu(Graphics g) {
        int centroX = 7 * TILE_SIZE;
        int centroY = 7 * TILE_SIZE;
        int tamanio = TILE_SIZE * 2;
        
        Image imgIglu = sprites.get("iglu");
        
        if (imgIglu != null) {
            g.drawImage(imgIglu, centroX - TILE_SIZE / 2, centroY - TILE_SIZE / 2, 
                       tamanio, tamanio, this);
        } else {
            int radio = TILE_SIZE * 2;
            centroX = centroX + TILE_SIZE / 2;
            centroY = centroY + TILE_SIZE / 2;
            
            g.setColor(new Color(180, 220, 240));
            g.fillOval(centroX - radio, centroY - radio, radio * 2, radio * 2);
            g.setColor(new Color(100, 150, 200));
            g.drawOval(centroX - radio, centroY - radio, radio * 2, radio * 2);
        }
    }
    
    /**
     * Dibuja las frutas (MAS PEQUEÑAS)
     */
    private void dibujarFrutas(Graphics g, Nivel nivel) {
        int tamanoFruta = TILE_SIZE * 2 / 3; // 66% del tamaño original
        int offset = (TILE_SIZE - tamanoFruta) / 2;
        
        for (int i = 0; i < nivel.getFrutas().size(); i++) {
            Fruta fruta = nivel.getFrutas().get(i);
            
            if (fruta.isActiva()) {
                int x = fruta.getX() * TILE_SIZE + offset;
                int y = fruta.getY() * TILE_SIZE + offset;
                
                Image imgFruta = null;
                if (fruta instanceof Uvas) {
                    imgFruta = sprites.get("uvas");
                } else if (fruta instanceof Banano) {
                    imgFruta = sprites.get("banano");
                }
                
                if (imgFruta != null) {
                    g.drawImage(imgFruta, x, y, tamanoFruta, tamanoFruta, this);
                } else {
                    dibujarFrutaSimple(g, fruta, x, y, tamanoFruta);
                }
            }
        }
    }
    
    /**
     * Dibuja una fruta de forma simple sin imagen
     */
    private void dibujarFrutaSimple(Graphics g, Fruta fruta, int x, int y, int tam) {
        if (fruta instanceof Uvas) {
            g.setColor(new Color(128, 0, 128));
            g.fillOval(x, y, tam, tam);
        } else if (fruta instanceof Banano) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, tam * 3 / 4, tam);
        }
    }
    
    /**
     * Dibuja los enemigos (MAS GRANDES)
     */
    private void dibujarEnemigos(Graphics g, Nivel nivel) {
        int tamanoEnemigo = TILE_SIZE + 5; // 25% mas grande
        int offset = -2;
        
        for (int i = 0; i < nivel.getEnemigos().size(); i++) {
            Enemigo enemigo = nivel.getEnemigos().get(i);
            
            if (enemigo.isActivo()) {
                int x = enemigo.getX() * TILE_SIZE + offset;
                int y = enemigo.getY() * TILE_SIZE + offset;
                
                Image imgEnemigo = null;
                if (enemigo instanceof Troll) {
                    imgEnemigo = sprites.get("troll");
                }
                
                if (imgEnemigo != null) {
                    g.drawImage(imgEnemigo, x, y, tamanoEnemigo, tamanoEnemigo, this);
                } else {
                    dibujarEnemigoSimple(g, enemigo, x, y, tamanoEnemigo);
                }
            }
        }
    }
    
    /**
     * Dibuja un enemigo de forma simple sin imagen
     */
    private void dibujarEnemigoSimple(Graphics g, Enemigo enemigo, int x, int y, int tam) {
        if (enemigo instanceof Troll) {
            g.setColor(new Color(100, 150, 50));
            g.fillRect(x + 5, y + 10, tam - 10, tam - 10);
            g.setColor(new Color(200, 100, 100));
            g.fillOval(x + 10, y + 5, tam - 20, tam - 25);
        }
    }
    
    /**
     * Dibuja el helado (MAS GRANDE)
     */
    private void dibujarHelado(Graphics g, Helado helado) {
        if (helado == null) {
            return;
        }
        
        int tamanoHelado = TILE_SIZE + 5; // 25% mas grande
        int offset = -2;
        
        int x = helado.getX() * TILE_SIZE + offset;
        int y = helado.getY() * TILE_SIZE + offset;
        
        Image imgHelado = null;
        String sabor = helado.getSabor();
        
        if (sabor.equals("Vainilla")) {
            imgHelado = sprites.get("helado_vainilla");
        } else if (sabor.equals("Chocolate")) {
            imgHelado = sprites.get("helado_chocolate");
        }
        
        if (imgHelado != null) {
            g.drawImage(imgHelado, x, y, tamanoHelado, tamanoHelado, this);
        } else {
            dibujarHeladoSimple(g, helado, x, y, tamanoHelado);
        }
    }
    
    /**
     * Dibuja el helado de forma simple sin imagen
     */
    private void dibujarHeladoSimple(Graphics g, Helado helado, int x, int y, int tam) {
        Color colorBola = obtenerColorHelado(helado);
        
        // Cono
        int[] xPoints = new int[3];
        int[] yPoints = new int[3];
        xPoints[0] = x + tam / 2;
        xPoints[1] = x + 10;
        xPoints[2] = x + tam - 10;
        yPoints[0] = y + tam - 5;
        yPoints[1] = y + tam / 2;
        yPoints[2] = y + tam / 2;
        
        g.setColor(new Color(210, 180, 140));
        g.fillPolygon(xPoints, yPoints, 3);
        
        // Bola de helado
        int radioBola = tam / 3;
        g.setColor(colorBola);
        g.fillOval(x + tam / 2 - radioBola, y + 5, radioBola * 2, radioBola * 2);
    }
    
    /**
     * Obtiene el color del helado segun su sabor
     */
    private Color obtenerColorHelado(Helado helado) {
        String sabor = helado.getSabor();
        
        if (sabor.equals("Vainilla")) {
            return new Color(255, 250, 240);
        } else if (sabor.equals("Chocolate")) {
            return new Color(139, 69, 19);
        }
        return Color.WHITE;
    }
    
    // Implementacion de KeyListener
    
    public void keyPressed(KeyEvent e) {
        if (pausado || gameEngine == null) {
            return;
        }
        
        if (gameEngine.isNivelCompletado() || gameEngine.isGameOver()) {
            return;
        }
        
        int codigo = e.getKeyCode();
        
        // Solo el jugador 1 controla el helado (excepto en MvsM)
        if (modalidad.equals("PvsM") || modalidad.equals("PvsP")) {
            if (codigo == KeyEvent.VK_UP || codigo == KeyEvent.VK_W) {
                gameEngine.moverHelado("arriba");
            } else if (codigo == KeyEvent.VK_DOWN || codigo == KeyEvent.VK_S) {
                gameEngine.moverHelado("abajo");
            } else if (codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
                gameEngine.moverHelado("izquierda");
            } else if (codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
                gameEngine.moverHelado("derecha");
            } else if (codigo == KeyEvent.VK_SPACE) {
                gameEngine.accionBloque();
            }
        }
        
        // Pausa con P o ESC
        if (codigo == KeyEvent.VK_P || codigo == KeyEvent.VK_ESCAPE) {
            togglePausa();
        }
    }
    
    public void keyReleased(KeyEvent e) {
    }
    
    public void keyTyped(KeyEvent e) {
    }
}