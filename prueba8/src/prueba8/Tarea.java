/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba8;

/**
 *
 * @author ANGILI PALACIOS
 */
import java.util.Random;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
public class Tarea implements Runnable {
 private String nombre;
    private JProgressBar barra;
    private JTextArea area;
    private Ventana ventana;
    private int id;
    private volatile boolean cancelado;

    public Tarea(String nombre, JProgressBar barra, JTextArea area, Ventana ventana, int id) {
        this.nombre = nombre;
        this.barra = barra;
        this.area = area;
        this.ventana = ventana;
        this.id = id;
    }
    
    public void cancelar() {
        cancelado = true;
    }
    public void run() {
        Random r = new Random();
        int n = 0;

        while (n < 100 && !cancelado) {
            try {
                Thread.sleep(r.nextInt(300) + 50);
            } catch (InterruptedException e) {
                break;
            }
            if (cancelado) {
                break;
            }
            n = n + r.nextInt(10) + 5;
            if (n > 100) {
                n = 100;
            }
            final int valor = n;
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    barra.setValue(valor);
                    area.append(nombre + ": descarga al " + valor + "%\n");
                }
            });
        }

        if (cancelado || n < 100) {
            return;
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                barra.setValue(100);
                area.append(nombre + ": descarga completada\n");
                ventana.sumar(id);
            }
        });
    }
    
}
