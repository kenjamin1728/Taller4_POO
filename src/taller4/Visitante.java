package taller4;

public class Visitante implements Visitor 
{
	private int poderxcarta;
	
	@Override
	public void visitar(Pokemon pokemon) 
	{
		poderxcarta = (pokemon.getDaño()/pokemon.getEnergias())*100;

	}

	@Override
	public void visitar(Item item) 
	{
		poderxcarta = item.getBonificacion()*20;

	}

	@Override
	public void visitar(Supporter sup) 
	{
		poderxcarta = sup.getEfectoxTurno()*50;

	}

	@Override
	public void visitar(Energy energia) 
	{
		poderxcarta = 1;

	}

	public int getPoderxcarta() {
		return poderxcarta;
	}
	

}
