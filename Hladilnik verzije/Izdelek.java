/**
* Razred za prikaz uporabe nadrazreda
* razširja osnovni razred Hladilnik
*
* @author Uroš Grilc
* @version P-33.0
**/

public class Izdelek implements Shranjevanje {

    private String naziv;
    private double temperaturaShranjevanja;

    public Izdelek(String naziv, double temperaturaShranjevanja) {
        this.naziv = naziv;
        this.temperaturaShranjevanja = temperaturaShranjevanja;
    }

    public String getNaziv() {
        return naziv;
    }

    @Override
    public double priporocenaTemperatura() {
        return temperaturaShranjevanja;
    }
}