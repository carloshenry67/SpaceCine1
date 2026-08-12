public class Cartaz {
    private String titulo;
    private String imagem;
    private String classificacao_indicativa;
    private String data_estreia;
    private String genero;
    private String duracao;

    public Cartaz(String titulo, String imagem, String classificacao_indicativa, String data_estreia, String genero, String duracao) {
        this.titulo = titulo;
        this.imagem = imagem;
        this.classificacao_indicativa = classificacao_indicativa;
        this.data_estreia = data_estreia;
        this.genero = genero;
        this.duracao = duracao;
    }

    public String getTitulo() {
        return titulo;
    }public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getImagem() {
        return imagem;
    }public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getClassificacao_indicativa() {
        return classificacao_indicativa;
    }public void setClassificacao_indicativa(String classificacao_indicativa) {
        this.classificacao_indicativa = classificacao_indicativa;
    }

    public String getData_estreia() {
        return data_estreia;
    }public void setData_estreia(String data_estreia) {
        this.data_estreia = data_estreia;
    }

    public String getGenero() {
        return genero;
    }public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDuracao() {
        return duracao;
    }public void setDuracao(String duracao) {
        this.duracao = duracao;
    }
}
