/**
*
* Razred za prikaz uporabe dedovanja
* razširja osnovni razred Hladilnik
*
* @author Uroš Grilc
* @version P-28.0
*
*/
public class Sladoled extends Hladilnik {


    private boolean vZamrzovalniku;

	/**
	* Konstruktor za inicializacijo sladoleda, ki sodi v zamrzovalni del hladilnika
	*
	*@param Sladoled
	*@param nov del hladilnka (zamrzovalnik)
	*@param kol sladoleda
	*
	*/
    public Sladoled(int vol) {

        // Dodamo dodatno lastnost
        super(vol, "sladoled");

		// Inicializiramo lastnosti
        this.vZamrzovalniku = false;

		
        System.out.println("Kupili smo sladoled.");
    }

    // metoda za shranjevanje v zamrzovalnik
    public void shraniVZamrzovalnik() {

        System.out.println("Sladoled dam v zamrzovalni del hladilnika.");

        vZamrzovalniku = true;
    }

    // preverjanje stanja
    public void preveri() {

        if(vZamrzovalniku) {
            System.out.println("Sladoled je varno zamrznjen.");
        } else {
            System.out.println("POZOR! Sladoled se bo stopil!");
        }
    }
}