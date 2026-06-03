package modelo;

import java.io.Serializable;

public class Simulacion implements Serializable {

    private static final long serialVersionUID = 1L;

    private Cliente cliente;
    private CDT cdt;

    public Simulacion() {
        super();
    }

    public Simulacion(Cliente cliente, CDT cdt) {
        this.cliente = new Cliente(cliente);
        this.cdt = new CDT(cdt);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public CDT getCdt() {
        return cdt;
    }

    public void setCdt(CDT cdt) {
        this.cdt = cdt;
    }
}
