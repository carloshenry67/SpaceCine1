public class Sessão {
    private String especificacao_ingresso;
    private String sala;
    private String horario;
    private String local;
    private String dia;
    private String tipo_sessao;

    public Sessão(String especificacao_ingresso, String sala, String horario, String local, String dia, String tipo_sessao) {
        this.especificacao_ingresso = especificacao_ingresso;
        this.sala = sala;
        this.horario = horario;
        this.local = local;
        this.dia = dia;
        this.tipo_sessao = tipo_sessao;
    }

    public String getEspecificacao_ingresso() {
        return especificacao_ingresso;
    }public void setEspecificacao_ingresso(String especificacao_ingresso) {
        this.especificacao_ingresso = especificacao_ingresso;
    }

    public String getSala() {
        return sala;
    }public void setSala(String sala) {
        this.sala = sala;
    }

    public String getHorario() {
        return horario;
    }public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }public void setLocal(String local) {
        this.local = local;
    }

    public String getDia() {
        return dia;
    }public void setDia(String dia) {
        this.dia = dia;
    }

    public String getTipo_sessao() {
        return tipo_sessao;
    }public void setTipo_sessao(String tipo_sessao) {
        this.tipo_sessao = tipo_sessao;
    }
}
