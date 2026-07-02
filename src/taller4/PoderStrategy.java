package taller4;

import java.util.List;

public class PoderStrategy implements Strategy 
{

	@Override
	public void ordenar(List<Carta> cartas) 
	{
		Visitante visitante = new Visitante();
		for(int a = 0 ; a<cartas.size()-1 ; a++)
		{
			for(int b = a+1 ; b<cartas.size() ; b++)
			{
				cartas.get(a).acceptar(visitante);
				int poderA = visitante.getPoderxcarta();
				cartas.get(b).acceptar(visitante);
				int poderB = visitante.getPoderxcarta();

				if(poderA < poderB)
				{
					Carta temp = cartas.get(a);
					cartas.set(a, cartas.get(b));
					cartas.set(b, temp);
				}
			}
		}

	}

}
