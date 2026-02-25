// Uvozimo paket vseh razredov za delo z vhodno-izhodnimi napravami
import java.io.*;

// Uvozimo paket vseh razredov s sistemskimi pripomočki
import java.util.*;
/**
*
* Razred HLADILNIK
*
* @author Uroš Grilc
* @version P-30.0
*
*/
public class Hlad {
	
	// Deklariramo lastnosti za branje vhoda iz konzole - tipkovnice
	private static BufferedReader in;
	
	//Deklariramo lastnosti - seznam objektov tipa Nakup
	private static ArrayList<Nakup> nakup;
	
	/**
	* Glavna metoda programa, ki se zažene vedno ob zagonu.
	*
	*@param args Seznamargumentov iz ukazne vrstice
	*
	*/
	public static void main(String[] args) {
	
		// Izpišemo naslov v konzolo
		System.out.println("HLADILNIK !");
		
		// Inicializiramo lastnost seznam Nakupa
		nakup = new ArrayList<>();
		
		// Deklariramo in inicializiramo različne objekte v hladilniku
		Hladilnik jogurt = new Hladilnik(5, "Jogurt");
		Hladilnik sir = new Hladilnik(2, "Sir");
		Hladilnik pivo = new Hladilnik(7, "Pivo");
		
		// Deklariramo in inicializiramo objekte podrazreda (Nakupujemo)
		Nakup jabolka = new Nakup("Spar", 4, "Jabolka");
		Nakup mleko = new Nakup("Mercator", 1, "Mleko");
		
		//objekt jogurt dodamo na seznam nakupa in mleko
		nakup.add(jabolka);
		nakup.add(new Nakup("Mercator", 1, "Mleko"));
		
		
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
		
		/** Preberemo naslednji izdelek iz konzole **/
		
				// Inicializiramo metodo in
		// Kot vhodni parameter prejme nov anonimni objekt
		in = new BufferedReader(new InputStreamReader(System.in));
		
		// Poskusimo prebrati s tipkovnice
		try {
			
			// Deklariramo in inicializiramo spremenljivke za lastnosti pivske steklenice
			String trgo = "";
			int vol = 1;
			String vrsta = "";

			// Preberemo nov izdelek, ki smo ga kupili v trgovini
			System.out.print("V kateri trgovini si kupoval? ");
			trgo = in.readLine();
			
			System.out.print("Kateri izdelek si kupil? ");
			vrsta = in.readLine();
			
			System.out.print("Koliko izdelka si kupil? ");
			try {
			vol = Integer.parseInt(in.readLine());
			}
			catch(NumberFormatException e) {
				System.out.println("Vnesi Število!");
			}
						
			System.out.println("Kupili smo " + vol + " kosov " + vrsta + " v trgovini " + trgo);
					
			// Ustvarimo nov izdelek 
			Nakup novNakup = new Nakup(trgo, vol, vrsta);
		}	
	//	Ulovimo in obravnavamo izjemo, ki jo lahko vrže metoda readLine
	//	Kot vhodni parameter prejme objekt razreda Exception
		catch(Exception e) {
			System.out.println("Izjama pri branju podatkov o izdelku: " + e);
		}
		
	}
}