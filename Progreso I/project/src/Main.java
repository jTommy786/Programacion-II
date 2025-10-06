import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Automovil auto1= new Automovil();

        Scanner sc= new Scanner(System.in);


        System.out.println("Ingrese la marca del auto: ");
        auto1.marca = sc.nextLine();
        System.out.printf(""+ auto1.marca);
        String cc;

        cc=auto1.detalle(auto1.marca);

        System.out.println(cc);

        JOptionPane.showMessageDialog(null,"Nueva Marca" + cc);




    }
}