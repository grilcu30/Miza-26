/**
*
* Razred za prikaz uporabe dedovanja
* razširja osnovni razred Steklenica
*
* @author Uroš Grilc
* @version P-19a
*
*/
public class PivskaSteklenica extends Steklenica implements AlkoholnaPijaca {
	
	// Vse lastnosti in atributi iz nadrazreda se prenesejo
	// Deklariramo dodatne lastnosti, ki so skupne le pivskim steklenicam
	private String znamka;
	private double temperatura; 
	private double stopnjaAlkohola;
	
	/**
	* Konstruktor za inicializacijo nove pivske steklenice
	*
	* @param vol Volumen steklenice
	* @param z Znamka piva
	* @param t Začetna temperatura piva
	* @param s Stopnja alkohola
	*/
	public PivskaSteklenica(int v, String z, double t, double s) {
		
		// Kličemo konstruktor nadrazreda
		super(v, "Pivo");
		
		// Izpišemo
		System.out.println("Pivska steklenica " + z + " ima temperaturo " + t);
		System.out.println("Pivska steklenica " + z + " ima " + s + "% alkohola");
		
		// Inicializiramo dodatne lastnosti razreda
		znamka = z; 
		temperatura = t;
		stopnjaAlkohola = s;
	}
	/**
	*Metoda, predpisana z vmesnikom AlkoholnaPijaca
	* @return Stopnja alkohola v odstotkih
	**/
	public double getStopnjaAlkohola() {
		// Vrne stopnjo alkohola
		return stopnjaAlkohola;
	}
	/**
	*Klasična getter metoda, ki vrne temperaturao
	* @return Temperatura v stopinjah celzija
	**/
	public double getTemperatura() {
		// Vrne temperaturo
		return temperatura;
	}
	/**
	*Klasična getter metoda, ki vrne znamko piva
	* @return Znamka piva
	**/
	public String getZnamka() {
		// Vrne znamko
		return znamka;
	}
}