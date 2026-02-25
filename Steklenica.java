/**
*
* Razred za delo s steklenico
*
* @author Uroš Grilc
* @version P-19.0
*
*/
public class Steklenica {
	
	//Deklariramo lastnosti
	private int volumen;  			// v mililitrih
	private boolean jeOdprta;
	private String vrstaVsebine;
	private int kolicinaVsebine;	// v mililitrih
	
	/**
	* Konstruktor za inicializacijo nove steklenice
	*
	* @param vol Volumen steklenice
	* @param vrsta Vrsta vsebine
	*
	*/
	public Steklenica(int vol, String vrsta) {
	
		// Izpišemo podatke o steklenici 
		System.out.println("Ustvarjam steklenico " + vrsta + " z volumnom " + vol + " ml.");
		
		// Inicializiramo lastnosti
		this.volumen =  vol;
		this.jeOdprta = false;
		this.vrstaVsebine = vrsta;
		this.kolicinaVsebine = vol;
	}
	
	/**
	* Metoda za pitje iz steklenice
	*
	* @return 				Količina vsebine, ki je ostala v steklenici po pitju
	* @param kolicina 		Količina vsebine, ki jo želimo izpili iz steklenice
	* @throws Exception e	V primeru, da je steklenica zaprta vrže izjemo
	*
	*/
	public int izpij(int kolicina) throws Exception {
		
			// Izpis
			System.out.println ("Iz steklenice " + vrstaVsebine + " pijem " + kolicina + "ml.");
		
			// Če je steklenica odprta
			if(jeOdprta)  {
				
				// Spremenimo količino vsebine
				kolicinaVsebine -= kolicina;
				
				// Če je količina negativna, popravimo na 0
				
				if(kolicinaVsebine < 0) {
				kolicinaVsebine = 0;
				}
			}
			
			//Sicer, če je steklenica zaprta
			else{
				//Vrže izjemo
				throw new Exception("Ne morem piti iz steklenice, ker je zaprta.");
				}
			
			
			// Izpis
			System.out.println ("Iz steklenice " + vrstaVsebine + " še " + kolicinaVsebine + "ml.");
			
			// Vrnemo (novo) količino vsebine
			return kolicinaVsebine;
	}
	/**
	* Metoda za odpiranje steklenice
	*
	* @return uspeh 	Vrne uspešnost odpiranja
	*
	*/
	public boolean odpri() {
		
		// Če je steklenica zaprta
		if(!jeOdprta) {
			
			// Odpremeo steklenico
			jeOdprta = true;
			System.out.println("Odpiram steklenico " + vrstaVsebine);
			return true;
		}
		// Če je steklenica že odprta
		else {
		System.out.println("Odpiram steklenico " + vrstaVsebine + " je že odprta.");
		return false;		
			
		}
	}
	/**
	* Klasična getter metoda, ki vrne volumen steklenice
	* @return Volumen steklenice v mililitrih
	**/
	public int getVolumen() {
		// Vrne volumen
		return volumen;
	}
	
}