package Model;

import javax.swing.JOptionPane;
import java.net.StandardSocketOptions;

public class Cuenta {
    protected float saldo;
    protected int numeroConsignaciones;
    protected int numeroRetiros;
    protected float tasaAnual;
    protected float comisionMensual;
    public Cuenta(float saldo, float tasaAnual){
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;

    }

public void introducirDinero(float cantidad){
        this.saldo += cantidad;
        numeroConsignaciones++;
        JOptionPane.showMessageDialog(null,"se ha actualizado el saldo: " + saldo);
}

//Retirar una cantidad de
// dinero en la cuenta actualizando su saldo. El valor a retirar no debe superar el saldo.
    public void retirarDinero(float cantidad) {
       if (cantidad > saldo){
           JOptionPane.showMessageDialog(null,"saldo insuficiente");

       } else {
           this.saldo -= cantidad;
           numeroRetiros++;
          JOptionPane.showMessageDialog(null, "se ha retirado la cantidad requerida, saldo restante: " + saldo);
       }

    }


    //Calcular el interés mensual de la cuenta y actualiza el saldo correspondiente.

    public void interesMensual(){
        float interesMensual = tasaAnual / 12;
        float interes = (saldo * interesMensual);
        this.saldo += interes;
        JOptionPane.showMessageDialog(null,"se ha actualizado el saldo: " + saldo);
    }
    //Extracto mensual: actualiza el saldo restándole la comisión mensual
    // y calculando el interés mensual correspondiente
    // (invoca el metodo anterior)


    public void extractoMensual(){
        saldo -= comisionMensual;
        interesMensual();
        JOptionPane.showMessageDialog(null, " se ha actualizado el saldo de su cuenta: " + saldo);
    }

public void imprimir(){
         JOptionPane.showMessageDialog(null, toString());
}
    @Override
    public String toString(){
        return "su saldo actual es: " + saldo + "\n su numero de consignaciones es de " +  numeroConsignaciones
                + "\n su numero de retiros es de: " +  numeroRetiros + "\n su tasa anual es: " +  tasaAnual +  "\n su comision Mensual es de: " +  comisionMensual;
    }



































    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public int getNumeroConsignaciones() {
        return numeroConsignaciones;
    }

    public void setNumeroConsignaciones(int numeroConsignaciones) {
        this.numeroConsignaciones = numeroConsignaciones;
    }

    public int getNumeroRetiros() {
        return numeroRetiros;
    }

    public void setNumeroRetiros(int numeroRetiros) {
        this.numeroRetiros = numeroRetiros;
    }

    public float getTasaAnual() {
        return tasaAnual;
    }

    public void setTasaAnual(float tasaAnual) {
        this.tasaAnual = tasaAnual;
    }

    public float getComisionMensual() {
        return comisionMensual;
    }

    public void setComisionMensual(float comisionMensual) {
        this.comisionMensual = comisionMensual;
    }
}
