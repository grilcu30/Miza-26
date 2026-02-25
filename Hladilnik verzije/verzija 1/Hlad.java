/**
*
* Razred HLADILNIK
*
* @author Uroš Grilc
* @version P-27.0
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
		
		// Odpremo hladilnikajava
		pivo.odpri();
		
		// Vzamemo iz hladilnika
		pivo.vzemi (3);
		
	}
}