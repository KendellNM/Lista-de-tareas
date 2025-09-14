package com.example.sqlite.model;

public class Tareas {
    private Integer _Id;
    private String titulo;
    private String descripcion;
    private Boolean estado;

    public Tareas() {
    }

    public Tareas(Integer _Id, String titulo, String descripcion, Boolean estado) {
        this._Id = _Id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public Integer get_Id() {
        return _Id;
    }

    public void set_Id(Integer _Id) {
        this._Id = _Id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}
