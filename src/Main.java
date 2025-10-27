import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

//        Time time1 = new Time("SenacMaringa",
//                new Estadio("Arena Senac", "Maringa"),
//                new SocioTorcedor("Rui", "Master"));
        Estadio arenaSenac = new Estadio("Arena Senac", "Maringa");
        ArrayList<SocioTorcedor> listaSocioTorcedor = new ArrayList<>();
        listaSocioTorcedor.add(new SocioTorcedor("Rui", "Master"));
        listaSocioTorcedor.add(new SocioTorcedor("Ronie", "Senior"));

        Time senacMaringa = new Time("Senac Maringa", arenaSenac, listaSocioTorcedor.get(1));
        System.out.println(senacMaringa);
    }
}