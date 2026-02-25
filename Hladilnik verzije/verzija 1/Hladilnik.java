/**
*
* Razred za delo s hladilnikom
*
* @author Uroš Grilc
* @version P-27.0
*
*/
public class Hladilnik {
	
	//Deklariramo lastnosti
	private boolean napolnjen;  		
	private boolean jeZaprt;
	private boolean neHladi;
	private String vrstaVsebine;	// artikli v hladilniku
	private int kolicinaVsebine;	// v kosih
	
	/**
	* Konstruktor za vsebino v Hladilniku
	*
	*@param vol Kolicina Vsebine
	*@param vrsta Vrsta vsebine
	*
	*/
	public Hladilnik(int vol, String vrsta) {
	
		// Izpišemo podatke o steklenici 
		System.out.println("Hladilnik je napolnjen z " + vol + " kosov " + vrsta + ".");
		
		// Inicializiramo lastnosti
		this.napolnjen = true;
		this.jeZaprt = true;
		this.neHladi = false;
		this.vrstaVsebine = vrsta;
		this.kolicinaVsebine = vol;
		
	}
	/**
	* Metoda za odpiranje hladilnika
	*
	*@return uspeh 	Vrne uspešnost odpiranja
	*
	*/
	public boolean odpri() {
		//Če je hladilnik zaprt
		if(jeZaprt) {
			
			//Odpremo hladilnik
			jeZaprt = false;
			System.out.println("Odprem hladilnik.");
			return true;
		}
		
			// Če je hladilnik odprt
			else {
			System.out.println("Hladilnik je bil spet odprt! Kdo ni zaprl hladilnika!");
			return false;
			}
			
	}

	/**
	* Metoda za jemanje iz Hladilnika
	*
	*@return 			Vrsta vsebine, ki je ostala v hladilniku
	*@param kolicina 	Količina vsebine, ki jo želimo vzeti iz hladilnika
	*
	*/
	public int vzemi (int kolicina) {
		
		// Preverim če je hladilnik odprt
		if(jeZaprt) {
			System.out.println("Najprej odpri hladilnik.");
			return kolicinaVsebine;	
		}
		// Izpis
		System.out.println("Iz hladilnika vzamem " + kolicina + " kosov " + vrstaVsebine + ".");
		
		// Spremenimo količino Vsebine
		kolicinaVsebine -= kolicina;
	
		// Količina ne more biti negativna
		if(kolicinaVsebine < 0) {
		kolicinaVsebine = 0;
		}
		
		//Nove količine po jemanju iz hladilnika
		System.out.println("V hladilniku ostane še " + kolicinaVsebine + " kosov " + vrstaVsebine + ".");
		
		// Vrnemo (novo) količino vsebine
		return kolicinaVsebine;
		
	}
	
}	