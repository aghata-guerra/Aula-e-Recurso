package program;

public class Recurso {

    private static int contadorId = 1001;
    private int idRecurso;
    private String descricao;
    private char tipo;

    public Recurso(String descricao, char tipo) {
        this.idRecurso = contadorId;
        contadorId++;
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public int getIdRecurso() {
        return idRecurso;
    }

    public String getDescricao() {
        return descricao;
    }

    public char getTipo() {
        return tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    public String toString() {
        return "\n ID do recurso: " + idRecurso +
                "\n Descrição: " + descricao +
                "\n Tipo: " + tipo;
    }
}
