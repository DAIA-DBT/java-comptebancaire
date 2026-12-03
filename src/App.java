
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<CompteBancaire> list = new ArrayList<CompteBancaire>();
        //
        list.add(0,new CompteEpargne(123));
        list.add(1 ,new CompteEpargne(456));
        list.add(2, new ComptePayant(789));
        list.add(3, new ComptePayant(147));
        for (Object compt : list) {
            System.out.println(compt.toString());
        }
        //
        (list.get(0)).depot(258);
        (list.get(1)).depot(369);
        (list.get(2)).depot(159);
        (list.get(3)).depot(357);
        //
        for (Object compt : list) {
            System.out.println(compt.toString());
        }
        //
        (list.get(0)).retrait(258);
        (list.get(1)).retrait(369);
        (list.get(2)).retrait(159);
        (list.get(3)).retrait(357);
        //
        for (Object compt : list) {
            System.out.println(compt.toString());
        }
        //
        ((CompteEpargne)list.get(0)).calculInteret();
        ((CompteEpargne)list.get(1)).calculInteret();
        //
        for (Object compt : list) {
            System.out.println(compt.toString());
        }
        //
        ((CompteEpargne)list.get(0)).effectuerVirement(list.get(2),258);
        ((ComptePayant)list.get(3)).effectuerVirement(list.get(1),258);
        //
        for (Object compt : list) {
            System.out.println(compt.toString());
        }
        //
        ((ComptePayant)list.get(2)).appliquerFraisGestion();
        ((ComptePayant)list.get(3)).appliquerFraisGestion();
        //
        for (Object compt : list) {
            System.out.println(compt.toString());
        }




    }
}
