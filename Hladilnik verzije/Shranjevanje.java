/**
*
* Vmesnik, ki predpisuje vse obveznosti za izdelke v hladilniku
* Implementirati ga morajo vsi izdelki, ki so v hladilniku (temperatura)
*
* @author Uroš Grilc
* @version P-33
*
*/

public interface Shranjevanje {
	
	/**
	*Javna abstraktna metoda, ki vrne priporočeno temperaturo
	*@return Priporočeno temperatura v stopinjah. C
	*/
	
	public double priporocenaTemperatura();
		
}