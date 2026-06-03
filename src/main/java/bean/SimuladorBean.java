package bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.bar.BarChartDataSet;
import org.primefaces.model.charts.bar.BarChartModel;

import dao.SimulacionDAO;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import modelo.CDT;
import modelo.Cliente;
import modelo.Simulacion;

@Named("simuladorBean")
@SessionScoped
public class SimuladorBean implements Serializable {

    private static final long serialVersionUID = 2L;

    private Cliente cliente;

    private CDT cdt;

    private SimulacionDAO simulacionDAO;

    private int selectedIndex = -1;

    private String archivoSubido = "";

    public SimuladorBean() {
        this.cliente = new Cliente();
        this.cdt = new CDT();
        this.simulacionDAO = new SimulacionDAO();
    }

    public String simular() {
        cdt.calcular();
        Simulacion simulacion = new Simulacion(cliente, cdt);
        simulacionDAO.agregar(simulacion);
        this.cliente = new Cliente();
        this.cdt = new CDT();
        return "resultado?faces-redirect=true";
    }

    public String nuevaSimulacion() {
        this.cliente = new Cliente();
        this.cdt = new CDT();
        return "index?faces-redirect=true";
    }

    public void prepararEliminacion(int index) {
        this.selectedIndex = index;
    }


    public void confirmarEliminacion() {
        if (selectedIndex >= 0 && selectedIndex < simulacionDAO.listar().size()) {
            simulacionDAO.eliminar(selectedIndex);
            agregarMensaje(FacesMessage.SEVERITY_INFO,
                    "Registro eliminado", "La simulación #" + (selectedIndex + 1) + " fue eliminada.");
            selectedIndex = -1;
        }
    }

    public void limpiarRegistros() {
        simulacionDAO.limpiar();
        agregarMensaje(FacesMessage.SEVERITY_WARN,
                "Historial limpiado", "Todos los registros han sido eliminados.");
    }

    public void manejarCargaArchivo(FileUploadEvent event) {
        this.archivoSubido = event.getFile().getFileName();
        long tamanio = event.getFile().getSize();
        String tipo = event.getFile().getContentType();
        agregarMensaje(FacesMessage.SEVERITY_INFO,
                "Archivo recibido",
                "Nombre: " + archivoSubido + " | Tamaño: " + (tamanio / 1024) + " KB | Tipo: " + tipo);
    }

    public BarChartModel getChartModel() {
        BarChartModel model = new BarChartModel();
        ChartData data = new ChartData();

        BarChartDataSet dsValorFuturo = new BarChartDataSet();
        dsValorFuturo.setLabel("Valor Futuro (COP)");

        BarChartDataSet dsGanancia = new BarChartDataSet();
        dsGanancia.setLabel("Ganancia Bruta (COP)");

        List<Number> valoresFuturos = new ArrayList<>();
        List<Number> ganancias = new ArrayList<>();
        List<String> etiquetas = new ArrayList<>();

        List<Simulacion> lista = simulacionDAO.listar();
        for (int i = 0; i < lista.size(); i++) {
            Simulacion sim = lista.get(i);
            valoresFuturos.add(sim.getCdt().getValorFuturo());
            ganancias.add(sim.getCdt().getGananciaBruta());
            etiquetas.add(sim.getCliente().getNombres() + " #" + (i + 1));
        }

        List<String> colorFuturo = new ArrayList<>();
        List<String> colorGanancia = new ArrayList<>();
        for (int i = 0; i < lista.size(); i++) {
            colorFuturo.add("rgba(59, 130, 246, 0.8)");   // azul
            colorGanancia.add("rgba(16, 185, 129, 0.8)"); // verde
        }

        dsValorFuturo.setData(valoresFuturos);
        dsValorFuturo.setBackgroundColor(colorFuturo);

        dsGanancia.setData(ganancias);
        dsGanancia.setBackgroundColor(colorGanancia);

        data.addChartDataSet(dsValorFuturo);
        data.addChartDataSet(dsGanancia);
        data.setLabels(etiquetas);

        model.setData(data);
        return model;
    }

    private void agregarMensaje(FacesMessage.Severity nivel, String titulo, String detalle) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(nivel, titulo, detalle));
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public CDT getCdt() { return cdt; }
    public void setCdt(CDT cdt) { this.cdt = cdt; }

    public int getSelectedIndex() { return selectedIndex; }
    public void setSelectedIndex(int selectedIndex) { this.selectedIndex = selectedIndex; }

    public String getArchivoSubido() { return archivoSubido; }

    public List<Simulacion> getSimulaciones() {
        return simulacionDAO.listar();
    }

    public boolean isHaySimulaciones() {
        return !simulacionDAO.listar().isEmpty();
    }
    
    public String getChartDataJson() {
        List<Simulacion> lista = simulacionDAO.listar();
        StringBuilder json = new StringBuilder("{");

        json.append("\"labels\":[");
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) json.append(",");
            String nombre = lista.get(i).getCliente().getNombres()
                .replace("\\", "\\\\").replace("\"", "\\\"");
            json.append("\"").append(nombre).append(" #").append(i + 1).append("\"");
        }
        json.append("],");
        
        json.append("\"futuros\":[");
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) json.append(",");
            json.append(lista.get(i).getCdt().getValorFuturo());
        }
        json.append("],");

        json.append("\"ganancias\":[");
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) json.append(",");
            json.append(lista.get(i).getCdt().getGananciaBruta());
        }
        json.append("]}");

        return json.toString();
    }
}
