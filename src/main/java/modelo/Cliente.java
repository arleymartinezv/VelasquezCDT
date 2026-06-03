package modelo;

public class Cliente extends Persona {

    private static final long serialVersionUID = 1L;

    public Cliente() {
        super();
    }

    public Cliente(String nombres, String apellidos, String correo, String telefono) {
        super(nombres, apellidos, correo, telefono);
    }

    public Cliente(Cliente otro) {
        super(otro.getNombres(), otro.getApellidos(), otro.getCorreo(), otro.getTelefono());
    }
}
