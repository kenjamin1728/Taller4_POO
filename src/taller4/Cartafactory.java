package taller4;

public class Cartafactory 
{
	public static Carta crear(String nombre,int rareza, String tipo, int valor1, int valor2, String elemento)
	{
		Carta carta;
		
		if(tipo.equalsIgnoreCase("Pokemon"))
		{
			carta = new Pokemon(nombre, rareza, tipo, valor1, valor2);
			
		}else if (tipo.equalsIgnoreCase("item"))
		{
			carta = new Item(nombre, rareza, tipo, valor2);
			
		} else if (tipo.equalsIgnoreCase("Supporter"))
		{
			carta = new Supporter(nombre, rareza, tipo, valor2);
			
		} else 
		{
			carta = new Energy(nombre, rareza, tipo, elemento);
		}
		
		return carta;
	}
	
	
}
