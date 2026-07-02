package taller4;

abstract class Carta 
{
	protected String nombre;
	protected int rareza;
	protected String tipo;
	
	
	protected Carta(String nombre, int rareza, String tipo) 
	{
		this.nombre = nombre;
		this.rareza = rareza;
		this.tipo = tipo;
	}

	public String getNombre() {
		return nombre;
	}


	public int getRareza() {
		return rareza;
	}
	
	abstract void acceptar(Visitor visitor);
	
	
}
