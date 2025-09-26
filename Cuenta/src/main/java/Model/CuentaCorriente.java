package Model;

import javax.swing.*;

public class CuentaCorriente extends Cuenta{
    private float sobregiro;

    public CuentaCorriente(float saldo, float tasaAnual, float sobregiro) {
        super(saldo, tasaAnual);
        this.sobregiro = sobregiro;
    }
@Override
public void retirarDinero(float cantidad) {
        if (cantidad <= saldo){
            saldo -= cantidad;
            JOptionPane.showMessageDialog(null, "se ha retirado: " + cantidad + " su saldo restante es de: " + saldo);
            numeroRetiros ++;
        } else {
            sobregiro = cantidad - saldo;
            saldo = 0;
            numeroRetiros++;
            JOptionPane.showMessageDialog(null, "se ha retirado. su saldo restante es de: " + saldo + " y tiene una deuda de: " + sobregiro);
        }
}

@Override
    public void introducirDinero(float cantidad) {
    if (sobregiro > 0) {
        if (cantidad > sobregiro) {
            cantidad -= sobregiro;
            sobregiro = 0;
            super.introducirDinero(cantidad);
        } else {
            sobregiro -= cantidad;
        }

    } else {
        super.introducirDinero(cantidad);
    }
}

@Override
     public void extractoMensual(){
        super.extractoMensual();
     }

@Override
public String toString(){
        return "\n el saldo de la cuenta es de: " + saldo + "\n la comision mensual es de: " +
                comisionMensual + "\n el numero de transacciones realizadas es de: "
                + (numeroRetiros + numeroConsignaciones) + "\n el valor actual del sobregiro o deuda es de: "
                + sobregiro;
}

@Override
public void imprimir(){
    JOptionPane.showMessageDialog(null, toString());
}



}

