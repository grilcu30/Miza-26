/**
*
* Razred za prikaz delovanja objektno orientiranega programiranja
*
* @author Uroš Grilc
* @version P-15.b
*
*/
public class HelloWorld {
	
	/**
	* Glavna metoda programa, ki se zažene vedno ob zagonu.
	*
	*@param args Seznamargumentov iz ukazne vrstice
	*
	*/
	public static void main(String[] args) {
	
		// Izpišemo pozdrav v konzolo
		System.out.println("Pozdravljen, Svet!");
		
		// Deklariramo in inicializiramo različne objekte tipa Steklenica
		Steklenica plastenkaVode = new Steklenica(500, "Voda");
		Steklenica maloPivo = new Steklenica(330, "Pivo Union");
		
		// Odpremo pivo
		maloPivo.odpri();
		
		// Naredimo požirek piva
		maloPivo.izpij (200);
	}
}