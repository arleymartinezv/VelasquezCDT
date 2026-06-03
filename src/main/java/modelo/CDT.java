package modelo;

import java.io.Serializable;

public class CDT implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final double DIAS_ANIO = 365.0;

    private int dias;
    private Double valorInvertido;
    private Double tasaInteresAnual;
    private double gananciaBruta;
    private double valorFuturo;

    public CDT() {
        super();
    }

    public CDT(int dias, double valorInvertido, double tasaInteresAnual) {
        super();
        this.dias = dias;
        this.valorInvertido = valorInvertido;
        this.tasaInteresAnual = tasaInteresAnual;
    }

    public CDT(CDT otro) {
        this(otro.dias, otro.valorInvertido, otro.tasaInteresAnual);
        this.gananciaBruta = otro.gananciaBruta;
        this.valorFuturo = otro.valorFuturo;
    }

    public void calcular() {
        double tasaDecimal = tasaInteresAnual / 100.0;
        this.gananciaBruta = valorInvertido * (tasaDecimal * (dias / DIAS_ANIO));
        this.valorFuturo = valorInvertido + gananciaBruta;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public Double getValorInvertido() {
        return valorInvertido;
    }

    public void setValorInvertido(Double valorInvertido) {
        this.valorInvertido = valorInvertido;
    }

    public Double getTasaInteresAnual() {
        return tasaInteresAnual;
    }

    public void setTasaInteresAnual(Double tasaInteresAnual) {
        this.tasaInteresAnual = tasaInteresAnual;
    }

    public double getGananciaBruta() {
        return gananciaBruta;
    }

    public double getValorFuturo() {
        return valorFuturo;
    }

    public double getTasaDecimal() {
        return tasaInteresAnual / 100.0;
    }

    @Override
    public String toString() {
        return "CDT [dias=" + dias + ", inversión=$" + valorInvertido
                + ", tasa=" + tasaInteresAnual + "%, ganancia=$" + gananciaBruta
                + ", valorFuturo=$" + valorFuturo + "]";
    }
}
