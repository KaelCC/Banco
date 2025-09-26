package Model;

import javax.swing.*;

public class CuentaAhorro extends Cuenta {
    private boolean activa;
    public CuentaAhorro(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.activa = estaActiva();

    }
    public boolean estaActiva(){
        if (saldo >= 10000){
            activa = true;

        } else {
            activa = false;
        }
        return activa;
    }
@Override
public String toString(){
    return "su saldo actual es: " + saldo + "\n su numero de transacciones es de : " + (numeroRetiros + numeroConsignaciones)  + " \nsu tasa Anual es de: " +   tasaAnual +  "\n su comision Mensual es de: " +  comisionMensual;
}

@Override
public void imprimir(){
   JOptionPane.showMessageDialog(null, toString());
}
  @Override
  public void introducirDinero(float cantidad){
     if (activa) {
        super.introducirDinero(cantidad);
     } else {
        JOptionPane.showMessageDialog(null, "cuenta inactiva");
     }
  }
  @Override
  public void retirarDinero(float cantidad) {
        if (activa) {
            super.retirarDinero(cantidad);
        } else {
           JOptionPane.showMessageDialog(null,"cuenta inactiva, incapaz de retirar dinero");
        }
  }

    @Override
    public void extractoMensual() {
        int comisionExtra = 0;
        int numeroRetiros = super.getNumeroRetiros();

        if (numeroRetiros > 4) {
            comisionExtra = (numeroRetiros - 4) * 1000;
        }

        comisionMensual = comisionExtra;
        saldo -= comisionMensual;
        interesMensual();
        boolean estado = estaActiva();

        if (estado) {
            JOptionPane.showMessageDialog(null, "Su cuenta está activa");
        } else {
            JOptionPane.showMessageDialog(null, "Su cuenta está inactiva");
        }

        JOptionPane.showMessageDialog(null, "Se ha actualizado el saldo de su cuenta: " + saldo);
    }




    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
}
