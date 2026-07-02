package taller4;
//Benjamin mundaca 221712102 ICCI

public interface Sistema 
{
public void Creador(String nombre, int rareza, String tipo, int valor1, int valor2,String elemento);
public int obtenerCantidadCartas();
public Carta obtenerCartaPorIndice(int indice);
public void ordenarColeccion(Strategy strategy);

}
