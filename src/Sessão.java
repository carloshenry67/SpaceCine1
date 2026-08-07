public class Sessão {
    public String especificacao_ingresso;
    public String sala;
    public String horario;
    public String local;
    public String dia;
    public String tipo_sessao;

    public Sessão(String especificacao_ingresso, String sala, String horario, String local, String dia, String tipo_sessao) {
        this.especificacao_ingresso = especificacao_ingresso;
        this.sala = sala;
        this.horario = horario;
        this.local = local;
        this.dia = dia;
        this.tipo_sessao = tipo_sessao;
    }
}
