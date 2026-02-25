/**
*
* Razred HLADILNIK
*
* @author Uroš Grilc
* @version P-28.0
*
*/
public class Hlad {
	
	/**
	* Glavna metoda programa, ki se zažene vedno ob zagonu.
	*
	*@param args Seznamargumentov iz ukazne vrstice
	*
	*/
	public static void main(String[] args) {
	
		// Izpišemo naslov v konzolo
		System.out.println("HLADILNIK !");
		
		// Deklariramo in inicializiramo različne objekte v hladilniku
		Hladilnik jogurt = new Hladilnik(5, "Jogurt");
		Hladilnik sir = new Hladilnik(2, "Sir");
		Hladilnik pivo = new Hladilnik(7, "Pivo");
		
		// Deklariramo in inicializiramo objekte podrazreda (Nakupujemo)
		Nakup jabolka = new Nakup("Spar", 4, "Jabolka");
		Nakup mleko = new Nakup("Mercator", 1, "Mleko");
		
		// Odpremo hladilnik in vzamemo iz hladilnika
		jogurt.odpri();
		jogurt.vzemi (1);
		jabolka.odpri();		
		jabolka.vzemi (3);
		
		// Preverimo ali mora biti izdelek na hladnem za obstoj
		mleko.setOhlajeno(true);
		mleko.preveriHlajenje();
		
		// Kupimo sladoled in preverimo
		Sladoled sladoled = new Sladoled (3);
		sladoled.preveri();
		sladoled.shraniVZamrzovalnik();
		sladoled.preveri();
		
		// Vzamemo sladoled
		sladoled.odpri();
		sladoled.vzemi (1);
	}
}