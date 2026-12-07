package parcial;
import java.util.Scanner;

public class Parcial {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double valorCompra = leerValorPositivo("Ingrese el valor de la compra: ");

        System.out.print("Ingrese la cantidad de productos: ");  //aqui l epido los datos al cliente
        int cantidadProductos = entrada.nextInt(); // guardo datos

      
        while (cantidadProductos <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que cero.");
            System.out.print("Ingrese nuevamente la cantidad: ");
            cantidadProductos = entrada.nextInt(); // comparo si los valores son mayores ya que el uauari dbe ingresar valores mayores a 0
        }   
      
        double descuento = calcularDescuento(valorCompra);
        double valorFinal = calcularValorFinal(valorCompra, descuento);
        String tipoCompra = clasificarCompra(cantidadProductos);
        System.out.println("La compra suya es la siguiente");
        System.out.println("Valor de la compra: $" + valorCompra);
        System.out.println("Descuento aplicado: $" + descuento);
        System.out.println("Valor final a pagar: $" + valorFinal);
        System.out.println("Tipo de compra: " + tipoCompra);

        entrada.close();
    }

   
    public static double leerValorPositivo(String mensaje) {

        Scanner entrada = new Scanner(System.in);

        double valor;

        System.out.print(mensaje);
        valor = entrada.nextDouble();

        while (valor <= 0) {
            System.out.println("Error: el valor debe ser mayor que cero.");
            System.out.print(mensaje);
            valor = entrada.nextDouble();
        }

        return valor;
    }
    
    public static double calcularDescuento(double valorCompra) {  // le puse double porque ingresa el valores con puntos

        double descuento;
        if (valorCompra >= 100000) { // en esta parte esta la la logica de cuando se aplica el descuento
            descuento = valorCompra * 0.10; // en esta parte se le aplica el el 10% de decuento que en realidd eso ya esta divido por cien  lo cual nos da 0.10 que seria el valor que  se le multiplica 
        } else {
            descuento = 0; // en esta parte la varible debe de estar en ceros
        }
        return descuento;// aqui se retorna el valor ya como tal  ya que en esta parte el sistem debe devolver el valor ya como con el descuento como tal 
    }
    
    
    public static double calcularValorFinal(double valorCompra, double descuento) {

        double valorFinal = valorCompra - descuento; // en esta parte de calcular el valor final  de la compra con el descuento final
        return valorFinal;//como es una funcion me debe retornar un valor el cual en conclucion es el valor final de la compra 
    }

    public static String clasificarCompra(int cantidadProductos) {

        if (cantidadProductos >= 5) { //en esta parte del codigo  esta l alogica de comparar si la compra es grande al cual aplique lo vusro en clses  con el conducional if  
            return "SU COMPRA ES GRANDE  ";
        } else {
            return "SU CIMPRA ES PEQUENA: ";
        }
    }
}













