import javax.swing.*;
import java.awt.*;
import java.io.InputStream;

public class WinPanel extends JPanel {
    private Image imagenVictoria;
    private static Font fuenteArcade;
    
    public WinPanel(JFrame ventana, int puntaje) {
        setLayout(null);
        
        cargarFuente();
        
        imagenVictoria = new ImageIcon(getClass().getResource("/imagenes/imagenJuegoGanado.png")).getImage();

        JButton btnMenu = new JButton("Volver al Menu");
        btnMenu.setBounds(700, 820, 500, 80); 
        btnMenu.setFont(fuenteArcade.deriveFont(Font.PLAIN, 20f)); 
        btnMenu.setForeground(Color.WHITE);
        btnMenu.setBackground(new Color(0, 0, 0, 180)); 
        btnMenu.setFocusPainted(false);
        btnMenu.addActionListener(e -> {
            ventana.dispose();
            main.main(null);
        });
        add(btnMenu);

        JLabel lblPuntaje = new JLabel("Puntaje final: " + puntaje, SwingConstants.CENTER);
        lblPuntaje.setBounds(700, 900, 500, 50);
        lblPuntaje.setFont(fuenteArcade.deriveFont(Font.PLAIN, 20f)); 
        lblPuntaje.setForeground(Color.WHITE);
        add(lblPuntaje);
    }
    
    private static void cargarFuente() {
        try {
            InputStream is = WinPanel.class.getResourceAsStream("/fuentes/PressStart2P.ttf");
            if (is != null) {
                fuenteArcade = Font.createFont(Font.TRUETYPE_FONT, is);
                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                ge.registerFont(fuenteArcade);
            } else {
                fuenteArcade = new Font("Arial", Font.BOLD, 20); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            fuenteArcade = new Font("Arial", Font.BOLD, 20);
        }
    }
    
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagenVictoria != null) {
            g.drawImage(imagenVictoria, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
