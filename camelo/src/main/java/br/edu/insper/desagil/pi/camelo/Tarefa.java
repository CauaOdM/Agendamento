package br.edu.insper.desagil.pi.camelo;

import java.util.ArrayList;
import java.util.List;

public class Tarefa {
    private String titulo;
    private Data inicio;
    private Data fim;
    private List<String> tags;

    public Tarefa(String titulo) {
        this.titulo = titulo;
        this.inicio = null;
        this.fim = null;
        this.tags = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Data getInicio() {
        return inicio;
    }

    public Data getFim() {
        return fim;
    }

    public List<String> getTags() {
        return tags;
    }

    public void agendamento(Data inicio, Data fim) {
        if (inicio != null && fim != null) {
            if (fim.timestamp() <= inicio.timestamp()) {
                throw new IllegalArgumentException("Periodo inválido: Inicio é maio ou igual ao fim.");
            }

            this.inicio = inicio;
            this.fim = fim;

        }
    }

    public void adiciona(String tag) {
        tags = getTags();
        tags.add(tag);
    }

    public void remove(int index) {
        tags = getTags();
        tags.remove(index);
    }
}
