import java.util.Scanner;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;

public class App {

    Scanner sc = new Scanner(System.in);
    JSONArray llistaSeries = null;
    boolean dadesEstanCarregades = false;

    public static void main(String[] args) {
        App p = new App();
        p.principal();
    }

    public void principal() {
        int opcio = 0;

        do {
            System.out.println("Menu:");
            System.out.println("1. Carregar dades");
            System.out.println("2. Numero de series");
            System.out.println("3. Noms de les sèries");
            System.out.println("4. Idioma original");
            System.out.println("5. Pais d'origen");
            System.out.println("6. Gènere");
            System.out.println("7. Opció 7");
            System.out.println("8. Opció 8");
            System.out.println("9. Opció 9");
            System.out.println("10. Opció 10");
            System.out.println("11. Opció 11");
            System.out.println("12. Opció 12");
            System.out.println("13. Sortir del menu");
            
            opcio = sc.nextInt();

            switch (opcio) {
                case 1:
                    carregarDades();
                    break;
                case 2:
                    comptarSeries();
                    break;
                case 3:
                    imprimirNomSeries();
                    break;
                case 4:
                    idiomaOriginal();
                    break;
                case 5:
                    paisOrigen();
                    break;
                case 6:
                    genere();
                    break;
                case 7:
                    
                    break;
                case 8:
                    
                    break;
                case 9:
                    
                    break;
                case 10:
                    
                    break;
                case 11:
                    
                    break;
                case 12:
                    
                    break;
                case 13:
                    System.out.println("Sortint del menu ...");
                    break;
                default:
                    System.out.println("Opció no vàlida");
                    break;
            }

        } while (opcio != 13);
    }

    public void carregarDades() {
        try {
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(new FileReader("src/tvs.json"));
            this.llistaSeries = (JSONArray) obj;
            
            this.dadesEstanCarregades = true; 
            
            System.out.println("Dades carregades");
        } catch (Exception e) {
            System.out.println("Error al carregar.");
        }
    }

    public void comptarSeries() {

        if (dadesEstanCarregades == false) { 
        System.out.println("Primer has de carregar les dades.");
        return; 
        }
            int numero = llistaSeries.size();
            System.out.println("Hi ha " + numero + " sèries al fitxer.");
    }

    public void imprimirNomSeries() {

        if (dadesEstanCarregades == false) { 
        System.out.println("Primer has de carregar les dades.");
        return; 
        }
            System.out.println("Noms de les sèries:");

            for (int i = 0; i < llistaSeries.size(); i++) {

                JSONObject serie = (JSONObject) llistaSeries.get(i);
                String nombre = (String) serie.get("name");
                String nombreOriginal = (String) serie.get("original_name");

                System.out.println("Nom: " + nombre + ", Nom Original: " + nombreOriginal);
            }
    }

    public void idiomaOriginal() {

        if (dadesEstanCarregades == false) { 
        System.out.println("Primer has de carregar les dades.");
        return; 
        }
            System.out.println("Idiomes originals de les sèries:");

            for (int i = 0; i < llistaSeries.size(); i++) {

                JSONObject serie = (JSONObject) llistaSeries.get(i);
                String idiomaOrig = (String) serie.get("original_language");

                System.out.println("Idioma Original: " + idiomaOrig);
            }
    }

    public void paisOrigen() {
        
        if (dadesEstanCarregades == false) { 
        System.out.println("Primer has de carregar les dades.");
        return; 
        }
            System.out.println("País d'origen de les sèries:");

            for (int i = 0; i < llistaSeries.size(); i++) {

                JSONObject serie = (JSONObject) llistaSeries.get(i);
                JSONArray paisOrigen = (JSONArray) serie.get("origin_country");

                for (int j = 0; j < paisOrigen.size(); j++) {
                    
                    if (paisOrigen != null) {
                    System.out.println("País d'origen: " + paisOrigen.get(j));
                    }
                    else {
                        System.out.println("No té país d'origen");
                    }
                }
            }
    }


    public void genere() {
        
        if (dadesEstanCarregades == false) { 
        System.out.println("Primer has de carregar les dades.");
        return; 
        }
            System.out.println("Gènere de les sèries:");

            for (int i = 0; i < llistaSeries.size(); i++) {

                JSONObject serie = (JSONObject) llistaSeries.get(i);
                JSONArray generes = (JSONArray) serie.get("genres");

                for (int j = 0; j < generes.size(); j++) {
                    
                    if (generes != null) {
                    JSONObject genere = (JSONObject) generes.get(j);
                    System.out.println("Gènere: "  + genere.get("name"));
                    }
                    else {
                        System.out.println("No té gènere ");
                    }
                }
            }
    }

}