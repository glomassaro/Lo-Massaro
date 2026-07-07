package primoPackage;

public class Camicia { //corrisponde al primo rigo del diagramma UML

	public int camiciaID;
	public String descrizione = "-descrzione mancante-";
	public char codiceColore = 'U';
	public double prezzo;
	public int disponibile;
	
	public void display()
	{
		System.out.println("ID della camicia" + camiciaID);
		System.out.println("Descrizione" + descrizione);
		System.out.println("Codice colore" + codiceColore);
		System.out.println("Prezzo unitario" + prezzo + "euro");
		System.out.println("Quantità disponibile" + disponibile);
		System.out.println();
	}
	
	
	
}
