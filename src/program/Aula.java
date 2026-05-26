package program;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Aula {

    private static int contadorId = 0;
    private int idAula;
    private String objetivo;
    private LocalDate data;
    private List<Recurso> recursos;

    public Aula(String objetivo, LocalDate data) {
        this.idAula = contadorId;
        contadorId++;
        this.objetivo = objetivo;
        this.data = data;
        this.recursos = new ArrayList<>();
    }

    public int getIdAula() {
        return idAula;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public LocalDate getData() {
        return data;
    }

    public List<Recurso> getRecursos() {
        return recursos;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public boolean adicionarRecurso(Recurso recurso){
        if (!recursos.contains(recurso)) {
            return this.recursos.add(recurso);
        }
        return true;
    }

    public boolean removerRecurso(Recurso recurso){
        return this.recursos.remove(recurso);
    }

    @Override
    public String toString() {
        return  " ID da Aula: "+ idAula+
                "\n Objetivo: " + objetivo +
                "\n Data: " + data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                "\n Recursos:" + recursos;
    }
}












