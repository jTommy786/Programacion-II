public class FiguraGeometrica {

    /**Declaracion de atributos a usar**/

    private double base;
    private double altura;
    private double area;
    private double perimetro;

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    /**Metodos para triangulo**/

    public double Areatriangulo(){
        double area;
        area = (this.base*this.altura)/2;

        return area;
    }
    public double Perimetrotriangulo(){
        double perimetro;
        perimetro = this.base*3;

        return perimetro;
    }

    /**Metodos para rectangulo**/

}
