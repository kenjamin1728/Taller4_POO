package taller4;

public class Supporter extends Carta 
{
	private int efectoxTurno;
	
	public Supporter(String nombre, int rareza, String tipo, int efectoxTurno) 
	{
		super(nombre, rareza, tipo);
		this.efectoxTurno = efectoxTurno;
	}

	@Override
	void acceptar(Visitor visitor) 
	{
		visitor.visitar(this);
		
	}

	public int getEfectoxTurno() {
		return efectoxTurno;
	}
	
	

}
