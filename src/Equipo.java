public class Equipo {
    private int id;
    private String nombre;
    private String tipo;

    public Equipo(int id, String nombre, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String toArchivo() {
        return id + ";" + nombre + ";" + tipo;
    }
}
