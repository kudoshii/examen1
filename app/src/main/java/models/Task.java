package models;

public class Task {

    private String titulo;
    private String prioridad;

    public Task(String titulo, String prioridad) {
        this.titulo = titulo;
        this.prioridad = prioridad;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPrioridad() {
        return prioridad;
    }
}
