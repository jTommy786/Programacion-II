import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /**Declaracion de objetos**/
        Proveedor vendor1=new Proveedor();
        Scanner sc= new Scanner(System.in);

        /**Lectura de datos**/
        String dp,ruc, rs, dir;
        System.out.println("Proveedor RUC: ");
        ruc=sc.nextLine();
        System.out.println();
        System.out.println("Razon Social: ");
        rs=sc.nextLine();
        System.out.println();
        System.out.println("Proveedor Direccion: ");
        dir=sc.nextLine();
        System.out.println();

        dp=vendor1.detalleProveedor(ruc, rs, dir);

        System.out.println("Los datos del proveedor: " + dp);

        vendor1.despliegue(dp);
    }
}