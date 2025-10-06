import javax.swing.*;

public class Proveedor {
    /** Declaracion de atributos**/
    String RUC;
    String razonSocial;
    String direccion;
    String mensaje;

    /** Declaracion de Constructors y Destructores**/
    public Proveedor(){

    }

    public Proveedor(String RUC) {
        this.RUC = RUC;
    }

    public Proveedor(String RUC, String razonSocial) {
        this.RUC = RUC;
        this.razonSocial = razonSocial;
    }

    public Proveedor(String RUC, String razonSocial, String direccion) {
        this.RUC = RUC;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
    }

    public String detalleProveedor(String ruc, String rs, String dir){
        String detcom;
        detcom = "El RUC del proveedor es: "+ ruc + " Razon social: " + rs + " Direccion: " + dir;

        return detcom;
    }

    public void despliegue(String dp){
        JOptionPane.showMessageDialog(null, ""+ dp);
    }

}
