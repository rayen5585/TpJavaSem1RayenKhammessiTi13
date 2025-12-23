import java.util.ArrayList;
import java.util.Scanner;

public class App3MethodeList {
    static Scanner sc=new Scanner(System.in);
    public static int lectureN(){
        int n;
do { 
    System.out.println("donner la taille n");
    n=sc.nextInt();
} while (n<=0);
return n;
    }
    static void RemplirT (ArrayList<Integer> T, int n) {
    System.out.print("donner n° élément : ");

    for (int i = 0; i < n; i++) {
        int val;
        do {
            System.out.print("T[" + i + "] = ");
            val = sc.nextInt();
        } while (val < 0);

        T.add(val);
    }
}

public static ArrayList<Integer> CreePair (ArrayList<Integer> T) {
    ArrayList<Integer> Tpair = new ArrayList<>();

    for (int i = 0; i < T.size(); i++) {
        if (T.get(i) % 2 == 0) {
            Tpair.add(T.get(i));
        }
    }
    return Tpair;
}
public static ArrayList<Integer> CreeimPair (ArrayList<Integer> T) {
    ArrayList<Integer> Timpair = new ArrayList<>();

    for (int i = 0; i < T.size(); i++) {
        if (T.get(i) % 2 != 0) {
            Timpair.add(T.get(i));
        }
    }
    return Timpair;
}

public static void AfficheListe (ArrayList<Integer> T) {
    System.out.println(T);
}

public static void main(String[] args) {
    int n = lectureN();
    ArrayList<Integer> T = new ArrayList<>();

    RemplirT(T, n);

    ArrayList<Integer> Tpair = CreePair(T);
    ArrayList<Integer> Timpair = CreeimPair(T);

    System.out.println("Les listes sont : ");
    AfficheListe(T);
    AfficheListe(Tpair);
    AfficheListe(Timpair);
}
}