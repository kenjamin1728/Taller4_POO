package taller4;
//Benjamin mundaca 221712102 ICCI

import java.util.ArrayList;
import java.util.List;

public class SistemaImpl implements Sistema 
{
	private static SistemaImpl instancia;
	private List<Carta> cartas = new ArrayList<>();
	private Strategy estrategiaorden;
	
	
	
	public void setEstrategiaorden(Strategy estrategiaorden) {
		this.estrategiaorden = estrategiaorden;
	}







	public static SistemaImpl getInstancia() 
	{
		if(instancia == null)
		{
			instancia = new SistemaImpl();
		}
		return instancia;
	}







	@Override
	public void Creador(String nombre, int rareza, String tipo, int valor1, int valor2, String elemento) 
	{
		cartas.add(Cartafactory.crear(nombre, rareza, tipo, valor1, valor2, elemento));
		
	}







	@Override
	public int obtenerCantidadCartas() 
	{
		
		return cartas.size();
	}


	@Override
	public Carta obtenerCartaPorIndice(int indice) 
	{
		return cartas.get(indice);
	}







	@Override
	public void ordenarColeccion(Strategy strategy) 
	{
		this.setEstrategiaorden(strategy);
		strategy.ordenar(cartas);
		
	}























	




	
}
