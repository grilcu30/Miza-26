// Uvozimo paket vseh razredov za delo z vhodno-izhodnimi napravami
import java.io.*;

/**
*
* Razred za prikaz delovanja objektno orientiranega programiranja
*
* @author Uroš Grilc
* @version P-16.0
*
*/
public class HelloWorld {
	
	// Deklariramo lastnost za branje vhoda iz konzole - tipkovnica
	private static BufferedReader in; 
	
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
		
		/** Preberemo znamko naslednjega piva iz konzole **/
		
		// Inicializiramo metodo in
		// Kot vhodni parameter prejme nov anonimni objekt
		in = new BufferedReader(new InputStreamReader(System.in));
		
		// Poskusimo prebrati s tipkovnice
		try {
			
			// Deklariramo in inicializiramo spremenljivke za lastnosti pivske steklenice
			String znamka = "";
			int volumen = 0;
			double temperatura = 8;
			
			// Preberemo znamko piva iz konzole
			System.out.print("Vnesi znamko piva: ");
			
			// Metoda readLine iz razreda BufferedReader v primeru napake lahko vrže izjemo (catch)
			znamka = in.readLine();
			
			System.out.println("Dodajam pivsko steklenico znamke " + znamka);
			
			System.out.println("Je pivo veliko (d/n)? ");
			// Primerjamo vsebino niza iz tipkovnice z vsebino statičnega niza "d"
			if(in.readLine().equals("d")) {
				volumen = 500;
			}
			else {
				volumen = 330;
			}
			// Kličemo statično metodo parseDouble razreda Double, ki prejme String in vrne double
			System.out.print("Vnesi temperaturo: ");
			temperatura = Double.parseDouble(in.readLine());
			
			// Ustvarimo novo pivsko steklenico
			PivskaSteklenica novaFlasa = new PivskaSteklenica(volumen, znamka, temperatura);
			
		}
		// Ulovimo in obravnavamo izjemo, ki jo lahko vrže metoda readLine
		// Kot vhodni parameter prejme objekt razreda Exception
		catch(Exception e) {
			System.out.println("Izjama pri branju podatkov o steklenici piva: " + e);
		}
	}
}