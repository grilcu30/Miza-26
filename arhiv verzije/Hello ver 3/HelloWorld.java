/**
*
* Razred za prikaz delovanja objektno orientiranega programiranja
*
* @author Uroš Grilc
* @version P-16.0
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
		
		// Deklariramo in inicializiramo različne objekte razreda
		PivskaSteklenica laskoPivo = new PivskaSteklenica(500, "Laško", 8);
		
		
		// Odpremo pivo
		maloPivo.odpri();
		
		// Naredimo požirek piva
		maloPivo.izpij (200);
		laskoPivo.izpij(150);
	}
}