import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Dit navn?");
        //Det overstående spørg om dit navn
        String name = input.nextLine();
        //Her for du mulighed for at skrive dit navn
        System.out.println("Dit navn er " + name);
        //Her skriver den "Dit navn er..." og indsætter dit oplyste navn
        System.out.println("Dit efternavn?");
        String lastname = input.nextLine();
        System.out.println("Dit efternavn er " + lastname);
        System.out.println("Dit fulde navn er " + name + " " + lastname);
        System.out.println("Din alder?");
        String age = input.nextLine();
        System.out.println("Din alder er " + age);
    }
}

