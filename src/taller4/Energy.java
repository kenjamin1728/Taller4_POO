package taller4;

public class Energy extends Carta 
{

	private String elemento;
	
	public Energy(String nombre, int rareza, String tipo, String elemento) 
	{
		super(nombre, rareza, tipo);
		this.elemento = elemento;
	}

	@Override
	void acceptar(Visitor visitor) 
	{
		visitor.visitar(this);
	}

	public String getElemento() {
		return elemento;
	}

	
}
