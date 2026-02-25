/**
*
* Razred za prikaz uporabe dedovanja
* razširja osnovni razred Hladilnik
*
* @author Uroš Grilc
* @version P-28.0
*
*/
public class Nakup extends Hladilnik {
	
	// Vse lastnosti in atributi iz nadrazreda se prenesejo
	// Deklariramo dodatne lastnosti, ki so skupne le artiklom v hladilniku
	private String trgovina;
	private boolean ohlajeno; 
	
	/**
	* Konstruktor za inicializacijo nabave za v Hladilnik
	*
	*@param trgo Trgovina v kateri kupujemo
	*@param art Artikel
	*@param kol Količina artiklov v kosih
	*
	*/
	public Nakup (String trgo, int vol, String vrsta) {
		
		// Kličemo konstruktor nadrazreda ( po vrsti isto kot v razredu)
		super(vol, vrsta);
		
		this.trgovina = trgo; 
		this.ohlajeno = false;
		
		// Izpišemo
		System.out.println("V trgovini " + trgo + " sem kupil " + vol + " " + vrsta + " in jih dal v hladilnik.");
	}
	// Nastavimo ali mora biti artikel hlajen
	public void setOhlajeno(boolean stanje) {
		this.ohlajeno = stanje;
	}
	// Preverimo, ali izdelek potrebuje hlajenje
	public void preveriHlajenje() {
		if (ohlajeno) {
			System.out.println("Izdelek mora biti na hladnem.");
		}
		else {
			System.out.println("Izdelek ne potrebuje hlajenja.");
		}
	}
}