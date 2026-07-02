package taller4;
import java.util.ArrayList;
import java.util.List;
//Benjamin mundaca 221712102 ICCI
import java.util.Scanner;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;

public class App {

	public static void main(String[] args) 
	{
		Sistema sistema = SistemaImpl.getInstancia();
		leerCartas(sistema);
		GUI(sistema);

	}
	
	public static void leerCartas(Sistema sistema)
	{
		try (Scanner lector = new Scanner(new File("sobres.txt")))
		{
			while(lector.hasNextLine())
			{
				String linea = lector.nextLine();
				String[] parts = linea.split(";");
				String nombre = parts[0];
				int rareza = Integer.parseInt(parts[1]);
				String tipo = parts[2];
				if(tipo.equalsIgnoreCase("pokemon"))
				{
					int daño = Integer.parseInt(parts[3]);
					int energias = Integer.parseInt(parts[4]);
					sistema.Creador(nombre, rareza, tipo, daño, energias, null);
				}
				else if(tipo.equalsIgnoreCase("Energy"))
				{
					String elemento = parts[3];
					sistema.Creador(nombre, rareza, tipo, 0, 0, elemento);
				}
				else
				{
					int atributoext = Integer.parseInt(parts[3]);
					sistema.Creador(nombre, rareza, tipo, 0, atributoext, null);
				}
				
				
			}
			
			
			
		} catch (FileNotFoundException e) 
		{
			System.out.println("Archivo no encontrado");
			e.printStackTrace();
		}
				
			
				
		
	}

	public static void GUI(Sistema sistema)
	{
		JFrame ventana = new JFrame("Mazo de Cartas - Taller 4");
        ventana.setSize(850, 450);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout());

       
        JPanel panelAdmin = new JPanel(new BorderLayout(10, 10));
        panelAdmin.setBackground(Color.LIGHT_GRAY);
        
        JLabel txtAdmin = new JLabel("PANTALLA 1: ADMINISTRACIÓN DE CARTAS", SwingConstants.CENTER);
        txtAdmin.setFont(new Font("Arial", Font.BOLD, 14));
        panelAdmin.add(txtAdmin, BorderLayout.NORTH);

      
        JPanel panelFormulario = new JPanel(null);
        panelFormulario.setBackground(Color.LIGHT_GRAY);

        JLabel lblNombre = new JLabel("Nombre de la Carta:");
        lblNombre.setBounds(200, 40, 150, 30);
        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(350, 40, 250, 30);

      
        panelFormulario.add(lblNombre);
        panelFormulario.add(txtNombre);
        panelAdmin.add(panelFormulario, BorderLayout.CENTER);

     
        JPanel barraBotonesAdmin = new JPanel();
        
        JButton btnEliminar = new JButton("Eliminar por Nombre");
        JButton btnIrColeccion = new JButton("Ver Colección ->");
        
       
        barraBotonesAdmin.add(btnEliminar);
        barraBotonesAdmin.add(btnIrColeccion); 
        panelAdmin.add(barraBotonesAdmin, BorderLayout.SOUTH);

       
        JPanel panelColeccion = new JPanel(new BorderLayout(10, 10));
        panelColeccion.setBackground(Color.DARK_GRAY);

        
        JPanel barraControl = new JPanel();
        JButton btnVolver = new JButton("<- Volver");
        JButton btnOrdenarPoder = new JButton("Ordenar por Poder");
        JButton btnOrdenarRareza = new JButton("Ordenar por Rareza");
        JButton btnOrdenarNombre = new JButton("Ordenar A-Z");
        
        barraControl.add(btnVolver);
        barraControl.add(btnOrdenarPoder);
        barraControl.add(btnOrdenarRareza);
        barraControl.add(btnOrdenarNombre);
        panelColeccion.add(barraControl, BorderLayout.NORTH);

       
        JPanel contenedorCartas = new JPanel();
        contenedorCartas.setLayout(new BoxLayout(contenedorCartas, BoxLayout.X_AXIS));
        contenedorCartas.setBackground(Color.GRAY);
        JScrollPane scroll = new JScrollPane(contenedorCartas);
        panelColeccion.add(scroll, BorderLayout.CENTER);


        btnIrColeccion.addActionListener(e -> {
            ventana.remove(panelAdmin);
            contenedorCartas.removeAll();

            int totalCartas = sistema.obtenerCantidadCartas();

            for (int i = 0; i < totalCartas; i++) {
                Carta carta = sistema.obtenerCartaPorIndice(i);

                JPanel tarjeta = new JPanel(new BorderLayout(5, 5));
                tarjeta.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
                tarjeta.setPreferredSize(new Dimension(150, 220));
                tarjeta.setMaximumSize(new Dimension(150, 220));

                
                String archivoImg = "/imagenes/" + carta.getNombre().toLowerCase() + ".png";
                URL url = App.class.getResource(archivoImg);
                JLabel lblFoto = new JLabel("", SwingConstants.CENTER);

                if (url != null) {
                    ImageIcon iconoOriginal = new ImageIcon(url);
                    Image imgEscalada = iconoOriginal.getImage().getScaledInstance(130, 150, Image.SCALE_SMOOTH);
                    lblFoto.setIcon(new ImageIcon(imgEscalada));
                } else {
                    URL urlPorDefecto = App.class.getResource("/imagenes/porDefecto.png");
                    
                    if (urlPorDefecto != null) {
                        ImageIcon iconoDefault = new ImageIcon(urlPorDefecto);
                        Image imgDefaultEscalada = iconoDefault.getImage().getScaledInstance(130, 150, Image.SCALE_SMOOTH);
                        lblFoto.setIcon(new ImageIcon(imgDefaultEscalada));
                    } else {
                        lblFoto.setText("[ " + carta.getNombre() + " ]");
                    }
                }
                tarjeta.add(lblFoto, BorderLayout.CENTER);
              
                JLabel lblInfo = new JLabel("Rareza: " + carta.getRareza(), SwingConstants.CENTER);
                tarjeta.add(lblInfo, BorderLayout.SOUTH);

                contenedorCartas.add(tarjeta);
                contenedorCartas.add(Box.createHorizontalStrut(10)); 
            }

            ventana.add(panelColeccion, BorderLayout.CENTER);
            ventana.revalidate();
            ventana.repaint();
        });

       
        btnVolver.addActionListener(e -> {
            ventana.remove(panelColeccion);
            ventana.add(panelAdmin, BorderLayout.CENTER);
            ventana.revalidate();
            ventana.repaint();
        });

        
        btnOrdenarPoder.addActionListener(e -> {
            sistema.ordenarColeccion(new PoderStrategy());
            btnIrColeccion.doClick(); 
        });

        btnOrdenarRareza.addActionListener(e -> {
            sistema.ordenarColeccion(new RarezaStrategy());
            btnIrColeccion.doClick(); 
        });

        btnOrdenarNombre.addActionListener(e -> {
            sistema.ordenarColeccion(new NombreStrategy());
            btnIrColeccion.doClick(); 
        });

        btnEliminar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(ventana, "Escribe el nombre de la carta a eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean eliminado = eliminarCartaPorNombre(nombre);

            if (eliminado) {
                JOptionPane.showMessageDialog(ventana, "Carta '" + nombre + "' eliminada del mazo.");
                txtNombre.setText("");
            } else {
                JOptionPane.showMessageDialog(ventana, "No se encontró ninguna carta con ese nombre.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        ventana.add(panelAdmin, BorderLayout.CENTER);
        ventana.setVisible(true);
    }
	
	
	public static boolean eliminarCartaPorNombre(String nombre)
	{
		File archivoOriginal = new File("sobres.txt");
	    List<String> lineasAlmacenadas = new ArrayList<>();
	    if(nombre == null) return false;
	    
	    if (archivoOriginal.exists()) {
	        try (FileReader fr = new FileReader(archivoOriginal);
	             BufferedReader br = new BufferedReader(fr)) {
	            
	            String linea;
	            while ((linea = br.readLine()) != null) {
	               
	                String[] datos = linea.split(";");
	                
	                if (datos.length > 0) {
	                    String nombreEnLinea = datos[0];
	                    
	                  
	                    if (nombreEnLinea.equalsIgnoreCase(nombre)) {
	                        continue; 
	                    }
	                }
	                
	               
	                lineasAlmacenadas.add(linea);
	            }
	        } catch (IOException e) {
	            System.out.println("Error al leer para eliminar: " + e.getMessage());
	        }
	    }

	   
	    try (FileWriter fw = new FileWriter(archivoOriginal, false);
	         PrintWriter pw = new PrintWriter(fw)) {
	         
	        for (String lineaRestante : lineasAlmacenadas) {
	            pw.println(lineaRestante);
	        }
	        
	    } catch (IOException e) {
	        System.out.println("Error al reescribir el archivo: " + e.getMessage());
	    }
	    return true;
	}
}



