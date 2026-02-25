// Uvozimo paket vseh razredov za delo z vhodno-izhodnimi napravami
import java.io.*;

// Uvozimo paket vseh razredov s sistemskimi pripomočki
import java.util.*;

/**
*
* Razred za prikaz delovanja objektno orientiranega programiranja
*
* @author Uroš Grilc
* @version P-19.0
*
*/
public class HelloWorld {
	
	// Deklariramo lastnost za branje vhoda iz konzole - tipkovnica
	private static BufferedReader in; 
	
	
	// Deklariramo lastnost - seznam objektov tipa PivskaSteklenica
	private static ArrayList<PivskaSteklenica> pivskeSteklenice;
	
	/**
	* Glavna metoda programa, ki se zažene vedno ob zagonu.
	*
	*@param args Seznamargumentov iz ukazne vrstice
	*
	*/
	public static void main(String[] args) {
	
		// Izpišemo pozdrav v konzolo
		System.out.println("Pozdravljen, Svet!");
		
		// Inicializiramo plastnost - seznam pivskih steklenic
		pivskeSteklenice = new ArrayList<>();
		
		// Deklariramo in inicializiramo različne objekte tipa Steklenica
		Steklenica plastenkaVode = new Steklenica(500, "Voda");
		Steklenica maloPivo = new Steklenica(330, "Pivo Union");
		
		// Deklariramo in inicializiramo različne objekte razreda
		PivskaSteklenica laskoPivo = new PivskaSteklenica(500, "Laško", 8, 4.5);
		System.out.println("Pivo ima " + laskoPivo.getStopnjaAlkohola() + " % alkohola.");
		
		// Objekt Laško pivo dodamo na seznam pivskih steklenic
		pivskeSteklenice.add(laskoPivo);
	
		
		// Odpremo pivo
		maloPivo.odpri();
		
		// Poizkusimo narediti požirek piva
		try {
		maloPivo.izpij (200);
		laskoPivo.izpij(150);
		}
		//Če iz steklenice ne moremo piti
		catch(Exception e) {
			System.out.println("Prišlo je do izjeme pri pitju iz steklenice");
			maloPivo.odpri();
			laskoPivo.odpri();
		}
		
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
			double stopnjaAlkohola =4;
			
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
			
			// Kličemo statično metodo parseDouble razreda Double, ki prejme String in vrne double
			System.out.print("Vnesi stopnjo alkohola: ");
			stopnjaAlkohola = Double.parseDouble(in.readLine());
			
			// Ustvarimo novo pivsko steklenico in jo dodamo na seznam
			//PivskaSteklenica novaFlasa = new PivskaSteklenica(volumen, znamka, temperatura, stopnjaAlkohola);
			pivskeSteklenice.add(new PivskaSteklenica(volumen, znamka, temperatura, stopnjaAlkohola));
			
		}
		// Ulovimo in obravnavamo izjemo, ki jo lahko vrže metoda readLine
		// Kot vhodni parameter prejme objekt razreda Exception
		catch(Exception e) {
			System.out.println("Izjama pri branju podatkov o steklenici piva: " + e);
		}
		
		try {
		// Iz vsake steklenice na seznamu napravimo en požirek
			for(int c=0; c<pivskeSteklenice.size(); c++){
			
				// Za vsak slučaj odpremo steklenico. - Naredimo požirek iz trenutne steklenice
				pivskeSteklenice.get(c).odpri();
				pivskeSteklenice.get(c).izpij(50);
			
			}
		}
		catch (Exception e){
			System.out.println("Težava pri pitju iz steklenice v seznamu" + e);
		}
		
		
	}
}