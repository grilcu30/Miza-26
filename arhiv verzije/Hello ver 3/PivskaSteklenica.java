/**
*
* Razred za prikaz uporabe dedovanja
* razširja osnovni razred Steklenica
*
* @author Uroš Grilc
* @version P-16
*
*/
public class PivskaSteklenica extends Steklenica {
	
	// Vse lastnosti in atributi iz nadrazreda se prenesejo
	// Deklariramo dodatne lastnosti, ki so skupne le pivskim steklenicam
	private String znamka;
	private double temperatura; 
	
	/**
	* Konstruktor za inicializacijo nove pivske steklenice
	*
	*@param vol Volumen steklenice
	*@param z Znamka piva
	*@param t Začetna temperatura piva
	*
	*/
	public PivskaSteklenica(int v, String z, double t) {
		
		// Kličemo konstruktor nadrazreda
		super(v, "Pivo");
		
		// Izpišemo
		System.out.println("Pivska steklenica " + z + " ima temperaturo " + t);
		
		// Inicializiramo dodatne lastnosti razreda
		znamka = z; 
		temperatura = t;
	}
	
}