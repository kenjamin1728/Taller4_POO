package taller4;

public class Pokemon extends Carta 
{
	private int daño;
	private int energias;
	
	
	public Pokemon(String nombre, int rareza, String tipo, int daño, int energias) 
	{
		super(nombre , rareza , tipo);
		this.daño = daño;
		this.energias = energias;
	}


	public int getDaño() {
		return daño;
	}

	public int getEnergias() {
		return energias;
	}


	@Override
	void acceptar(Visitor visitor) 
	{
		visitor.visitar(this);
	}


	
	
	
}
