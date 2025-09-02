public class Main {
    public static void main(String[] args) {
        //In clasa LogicalOp, creati o metoda de tip int, care sa se numeasca checkBiggerNumber(),
        // si sa primeasca doua int-uri ca si parametrii. Folosind if - else,
        // verificati in interiorul metode care numar este mai mare,
        // dintre cele doua valori care va vin ca si parametrii, si returnati numarul mai mare.

        //int first = 10;
        //int second = 30;

        //Calculator op = new Calculator();
        //System.out.println("Numarul mai mare este: " +op.checkBiggerNumber(first, second));

        //Creati o metoda de tip String, care sa primeasca un parametru de tip String,
        // si un parametru de tip int. Daca textul primit ca si parametru este egal cu “FastTrackIT”,
        // si numarul primit ca si parametru este mai mic sau egal cu 3, returnati textul si numarul,
        // in ordinea asta. Daca textul nu este “FastTrackIT” si numarul este mai mare sau egal cu 4,
        // returnati numarul si textul, in ordinea asta. Apelati metoda in main()
        // pentru a verifica daca functioneaza.

        /* int first = 2;
        String text = "FastTrackIT";
        if(text.equals("FastTrackIT") && first <= 3){
            System.out.println(text + " " +first);
        }
        else{
            if(!text.equals("FastTrackIT") && first >= 4){
                System.out.println(first + " " +text);
            }
        }
        Calculator op = new Calculator();
        System.out.println(op.textAndNumberCompare(text, first)); */

        //Creati o metoda de tip String, care sa primeasca un parametru de tip String.
        // Verificati daca textul ce vine ca si parametru este egal cu “FastTrackIT”.
        // Daca da, atunci metoda sa returneze “Learning text comparison”.
        // aca nu, atunci metoda sa returneze “Got to try some more”.

        /*String text = "FastTrackIT";
        if(text.equals("FastTrackIT")){
            System.out.println("Learning Text Comparison");
        }
        else{
            System.out.println("Got to try some more");
        }
        Calculator op = new Calculator();
        System.out.println(op.textCompare(text)); */

        //Given a number if it's equal to or higher than 2 AND equal to or lower than 8, print the numnber
        /* int first = 10;
        if(first >= 2 && first <= 8){
            System.out.println(first);
        }
        else{
            System.out.println("No conditions met");
         } /*

        //Creati o metoda de tip String, care sa primeasca un parametru de tip int.
        // Daca numarul primit este mai mare de 8, SAU egal cu 6, atunci sa se returneze
        // “The amount of snow this winter was(cm): “ si numarul.
        // Daca nu, sa printeze “The forecast snow is(cm):” si numarul.
        // Apelati metoda in main() pentru a verifica daca functioneaza.
        /* int first = 10;
        if(first >= 8 || first == 6) {
            System.out.println("The amount of snow this winter was(cm): " +first);
        }
        else {
            System.out.println("The forecast snow is(cm): " + first);
        }
        Calculator op = new Calculator();
        System.out.println(op.snowCompare(first)); */

        //Creati o metoda de tip String, care sa primeasca un parametru de tip numar.
        // Daca numarul e mai mare decat 3, SI nu egal cu 4, returnati
        // “The number is greater than 3 and not equal to 4”.
        // Daca numarul este egal cu 4, returnati “The number is equal to 4”,
        // iar daca numarul este mai mic de 3 returnati “The number is lower than 3”.
        // Apelati metoda in main() pentru a verifica daca functioneaza.
        /* int first = 5;
        if(first > 3 && first != 4){
            System.out.println("The number is greater than 3 and not equal to 4.");
        }
        else if(first == 4){
            System.out.println("The number is equal to 4.");
        }
        else if(first < 3){
            System.out.println("The number is lower than 3.");

        }
        Calculator op = new Calculator();
        System.out.println(op.moreCompare(first)); */

        //Creati o metoda care primeste un numar ca si parametru si sa afiseze ce numar a primit.
        // Folosind constructia Switch-Case, verificati ce numar s-a primit si afisati textul
        // "The number is:  x !" unde x trebuie sa reprezinte numarul apasat.
        // Pentru exemplul de fata sa nu se foloseasca concatenarea stringului "The number is:"
        // cu numarul de la parametru, ci sa se scrie intreg textul cu tot cu numar pentru fiecare caz
        // din Switch-Case. Apelati metoda in main() pentru a verifica daca functioneaza.

        //Creati o metoda care sa se numeasca isNumberEven.
        // Metoda trebuie sa primeasca ca parametru un numar, si sa returneze adevarat sau fals.
        // Daca numarul e par sa returneze true iar daca e impar sa returnese false.
        // Apelati metoda in main() pentru a verifica daca functioneaza.
        /* int first = 3;
        Calculator op = new Calculator();
        System.out.println(op.isNumberEven(first)); */

        //Creati o metoda care sa se numeasca isEligibleToVote.
        // Metoda sa primeasca ca si parametru un numar, care sa reprezinte varsta,
        // iar metoda sa iti zica daca daca persoana are drept de vot.
        // Daca varsta e peste 18, sa se returneze true iar daca nu, sa returneze false.
        // Apelati metoda in main() pentru a verifica daca functioneaza.

        /* int first = 21;
        Calculator op = new Calculator();
        System.out.println(op.isEligibleToVote(first)); */

        //Creati o metoda care sa primeasca 3 numere ca si parametrii si sa returneze cel mai mare numar.
        // Apelati metoda in main() pentru a verifica daca functioneaza.
        int first = 8;
        int second = 11;
        int third = 9;
        Calculator op = new Calculator();
        System.out.println(op.checkBigNumOutOf3(first, second, third));
    }

}
