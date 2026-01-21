public class Mantenimiento {
    private int idEquipo;
    private String fecha;
    private String descripcion;

    public Mantenimiento(int idEquipo, String fecha, String descripcion) {
        this.idEquipo = idEquipo;
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    public String toArchivo() {
        return idEquipo + ";" + fecha + ";" + descripcion;
    }
}
