package App;
import Model.CuentaAhorro;

import javax.swing.JOptionPane;
public class App {
    public static void main(String[] args) {
        CuentaAhorro cuentaAhorro = new CuentaAhorro((float) 10000, 0.0925F);
       int option;
        do {
           option =  Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la opcion \n " +

                   "\n1. consignar" +
                   "\n2. retirar " +
                   "\n3. Extracto Mensual" +
                   "\n4. informacion" +
                   "\n5. salir "));
           switch (option) {
               case 1:
                   float cantidad = Float.parseFloat(JOptionPane.showInputDialog(null, "Ingrese la  cantidad a consignar: "));
                   cuentaAhorro.introducirDinero(cantidad);
                   break;

               case 2:
                   float cantidadRetiro = Float.parseFloat(JOptionPane.showInputDialog(null, "ingrese la cantidad de dinero que quiere retirar de la cuenta. " +
                           "\n saldo actual: " + cuentaAhorro.getSaldo()));
                   cuentaAhorro.retirarDinero(cantidadRetiro);
                   break;
               case 3:
                   cuentaAhorro.extractoMensual();
                   break;
               case 4:
                   cuentaAhorro.imprimir();
                   break;
           }
       } while (option != 5);
    }
}
