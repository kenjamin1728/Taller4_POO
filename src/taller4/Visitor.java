package taller4;

public interface Visitor 
{
	public void visitar(Pokemon pokemon);
	public void visitar(Item item);
	public void visitar(Supporter sup);
	public void visitar(Energy energia);

}
