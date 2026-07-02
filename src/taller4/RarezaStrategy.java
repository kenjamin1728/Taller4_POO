package taller4;

import java.util.List;

public class RarezaStrategy implements Strategy 
{

	@Override
	public void ordenar(List<Carta> cartas) 
	{
		for(int a = 0 ; a<cartas.size()-1 ; a++)
		{
			for(int b = a+1 ; b<cartas.size() ; b++)
			{
				if(cartas.get(a).getRareza() < cartas.get(b).getRareza())
				{
					Carta temp = cartas.get(a);
					cartas.set(a, cartas.get(b));
					cartas.set(b, temp);
				}
			}
		}
		
	}


}
