// Uvozimo vse razrede iz paketa za delo z GUI ter iz paketa za delo z dogodki
import javax.swing.*;
import java.awt.event.*;

/**
*
* Razred za prikaz delovanja grafičnega uporabniškega vmesnika
*
* @author Uroš Grilc
* @version P-19.0
*
*/
public class Miza extends JFrame implements ActionListener {
	
	// Deklariramo lastnosti - elemente GUI
	private JPanel povrsinaPanel;
	private JTextField znamkaTextField;
	private JTextField temperaturaTextField;
	private JTextField stopnjaAlkoholaTextField;
	private JButton dodajVelikoPivoButton;
	private JButton dodajMaloPivoButton;
	
	private PivskaSteklenicaTableModel modelTabele;
	
	/**
	* Glavna metoda programa, ki se zažene vedno ob zagonu.
	*
	*@param args Seznamargumentov iz ukazne vrstice
	*
	*/
	public static void main(String[] args) {
		
			System.out.println("Zaganjam GUI....");
			
			// Ustvarimo objekt tipa Miza (kličemo konstruktor razreda Miza)
			Miza m = new Miza();
	}
	
	/**
	* Konstruktor, ki postavi osnovne lastnosti okna
	*
	*
	*/
	public Miza() {
		// Pokličemo konstruktor nadrazreda
		super("Miza s pivskimi steklenicami");
		
		// Nastavimo obnašanje križca [X] tako, da se zapre aplikacija, ko kliknemo nanj. 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		// Nastavimo začetno velikost
		setSize(800, 600);
		
		/** Inicializiramo elemente GUI**/
		
		//Ustvarimo površino
		povrsinaPanel = new JPanel();
		
		//Ustvarimo vnosno polje - znamka - 20 znakov in ga dodamo na površino
		znamkaTextField = new JTextField(20);
		povrsinaPanel.add(new JLabel("Vnesi znamko piva:"));
		povrsinaPanel.add(znamkaTextField);
		
		//Ustvarimo vnosno polje - znamka - 5 znakov in ga dodamo na površino
		temperaturaTextField = new JTextField(5);
		povrsinaPanel.add(new JLabel("Vnesi temperaturo:"));
		povrsinaPanel.add(temperaturaTextField);
		
		//Ustvarimo vnosno polje - znamka - 5 znakov in ga dodamo na površino
		stopnjaAlkoholaTextField = new JTextField(5);
		povrsinaPanel.add(new JLabel("Vnesi stopnjo alkohola:"));
		povrsinaPanel.add(stopnjaAlkoholaTextField);
		
		// Dodamo gumbe za dodajanje pivskih steklenic na seznam
		dodajVelikoPivoButton = new JButton("Dodaj veliko pivo!");
		dodajVelikoPivoButton.addActionListener(this);
		povrsinaPanel.add(dodajVelikoPivoButton);
		
		dodajMaloPivoButton = new JButton("Dodaj malo pivo!");
		dodajMaloPivoButton.addActionListener(this);
		povrsinaPanel.add(dodajMaloPivoButton);
		
		// Dodamo tabelo pivskih steklenic
		modelTabele = new PivskaSteklenicaTableModel();
		povrsinaPanel.add(new JTable(modelTabele));
		
		// Dodamo površino na okno
		add(povrsinaPanel);
		
		// Prikažemo okno
		setVisible(true);
	}
	/**
	* Metoda, ki jo predpiseuje vmesnik ActionListener
	* se kliče vedno, ko je pritisnjen nek gumb
	* @param e Dogodek ob kliku
	*/
	public void actionPerformed(ActionEvent e) {
		
		System.out.println("Bil je pritisnjen gumb... ");
		
		// Pretvorimo nize iz vnosnih polj v double
		double sa = Double.parseDouble(stopnjaAlkoholaTextField.getText());
		double t = Double.parseDouble(temperaturaTextField.getText());
		
		// Ustvarimo pivsko steklenico (navaden objekt) z vrednostmi iz vnosnih polj
		PivskaSteklenica nova = new PivskaSteklenica(500, znamkaTextField.getText(), t, sa);
		
		// Pivsko steklenico dodamo v model tabele
		modelTabele.addPivskaSteklenica(nova);
	}	
}