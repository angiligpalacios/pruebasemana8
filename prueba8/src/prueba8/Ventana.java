/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba8;

/**
 *
 * @author ANGILI PALACIOS
 */
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Ventana extends JFrame {
    private JProgressBar b1, b2, b3;
    private JTextArea area;
    private Tarea t1, t2, t3;
    private Thread h1, h2, h3;
    private int listos;
    private int ronda;

    public Ventana() {
        setTitle("Descarga Múltiple ANGILI PALACIOS-62611135");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(560, 480);
        setLocationRelativeTo(null);

        b1 = barra();
        b2 = barra();
        b3 = barra();
        area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Dialog", Font.PLAIN, 14));
        area.setMargin(new Insets(8, 8, 8, 8));

        JPanel centro = new JPanel(new GridLayout(3, 1, 0, 12));
        centro.setOpaque(false);
        centro.add(fila("Archivo 1", b1));
        centro.add(fila("Archivo 2", b2));
        centro.add(fila("Archivo 3", b3));

        JButton iniciar = new JButton("Iniciar descargas");
        JButton cancelar = new JButton("Cancelar");
        iniciar.addActionListener(e -> iniciar());
        cancelar.addActionListener(e -> parar());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        botones.setOpaque(false);
        botones.add(iniciar);
        botones.add(cancelar);

        JPanel arriba = new JPanel(new BorderLayout(0, 16));
        arriba.setOpaque(false);
        arriba.setBorder(new EmptyBorder(16, 16, 8, 16));
        arriba.add(centro, BorderLayout.CENTER);
        arriba.add(botones, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createTitledBorder("Bitacora"));

        JPanel abajo = new JPanel(new BorderLayout());
        abajo.setOpaque(false);
        abajo.setBorder(new EmptyBorder(0, 16, 16, 16));
        abajo.add(scroll, BorderLayout.CENTER);

        getContentPane().setBackground(new Color(245, 245, 245));
        add(arriba, BorderLayout.NORTH);
        add(abajo, BorderLayout.CENTER);
    }

    private JProgressBar barra() {
        JProgressBar b = new JProgressBar(0, 100);
        b.setStringPainted(true);
        b.setPreferredSize(new Dimension(360, 26));
        b.setFont(new Font("Dialog", Font.PLAIN, 13));
        return b;
    }

    private JPanel fila(String texto, JProgressBar b) {
        JPanel p = new JPanel(new BorderLayout(12, 0));
        p.setOpaque(false);
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setPreferredSize(new Dimension(90, 26));
        etiqueta.setFont(new Font("Dialog", Font.PLAIN, 14));
        p.add(etiqueta, BorderLayout.WEST);
        p.add(b, BorderLayout.CENTER);
        return p;
    }

    private void iniciar() {
        pararHilos();
        ronda = ronda + 1;
        listos = 0;
        b1.setValue(0);
        b2.setValue(0);
        b3.setValue(0);
        area.setText("");

        t1 = new Tarea("Archivo 1", b1, area, this, ronda);
        t2 = new Tarea("Archivo 2", b2, area, this, ronda);
        t3 = new Tarea("Archivo 3", b3, area, this, ronda);

        h1 = new Thread(t1);
        h2 = new Thread(t2);
        h3 = new Thread(t3);
        h1.start();
        h2.start();
        h3.start();
    }

    private void parar() {
        pararHilos();
        area.append("Descargas canceladas");
    }

    private void pararHilos() {
        if (t1 != null) {
            t1.cancelar();
        }
        if (t2 != null) {
            t2.cancelar();
        }
        if (t3 != null) {
            t3.cancelar();
        }
        if (h1 != null) {
            h1.interrupt();
        }
        if (h2 != null) {
            h2.interrupt();
        }
        if (h3 != null) {
            h3.interrupt();
        }
    }

    public synchronized void sumar(int id) {
        if (id != ronda) {
            return;
        }
        listos = listos + 1;
        if (listos == 3) {
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    area.append("Todas las descargas han finalizado");
                }
            });
        }
    }
}