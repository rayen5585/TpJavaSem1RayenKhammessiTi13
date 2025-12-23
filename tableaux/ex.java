import java.util.ArrayList;

public class ex {
    public static void main(String[] args) {
        ArrayList<String> langage = new ArrayList<>();

        langage.add("PHP");
        langage.add("Java");
        langage.add("C++");
        langage.add("Python");

        System.out.println("Liste initiale : " + langage);

        langage.add(0, "Pascal");
        System.out.println("Après insertion de Pascal : " + langage);

        String troisieme = langage.get(2); 
        System.out.println("Le 3ème élément est : " + troisieme);

        
        langage.remove("PHP");
        langage.remove("Python");
        System.out.println("Après suppression de PHP et Python : " + langage);

        
langage.set(langage.indexOf("C++"), "C#");
        System.out.println("Après modification de C++ en C# : " + langage);

        }
    }
