public class Avaliações {
    private String Usuario;
    private String estrela;
    private String resenha_critica;
    private String data_resenha;

    public Avaliações(String usuario, String estrela, String resenha_critica, String data_resenha) {
        Usuario = usuario;
        this.estrela = estrela;
        this.resenha_critica = resenha_critica;
        this.data_resenha = data_resenha;
    }

    public String getUsuario() {
        return Usuario;
    }public void setUsuario(String usuario) {
        Usuario = usuario;
    }

    public String getEstrela() {
        return estrela;
    }public void setEstrela(String estrela) {
        this.estrela = estrela;
    }

    public String getResenha_critica() {
        return resenha_critica;
    }public void setResenha_critica(String resenha_critica) {
        this.resenha_critica = resenha_critica;
    }

    public String getData_resenha() {
        return data_resenha;
    }public void setData_resenha(String data_resenha) {
        this.data_resenha = data_resenha;
    }
}
