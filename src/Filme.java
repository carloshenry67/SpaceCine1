import enums.GeneroFilme;

import java.time.LocalDate;

public class Filme {
    private int id;
    private String nome;
    private GeneroFilme genero;
    private double duracao;
    private String idioma;
    private String sinopse;
    private LocalDate data_estreia;
    private String elenco_equipe;

    public String getNome(){
        return nome;
    }
    public Object setNome(String nome){
        this.nome = nome;
        return null;
    }

    public double getDuracao(){
        return duracao;
    }
    public void setDuracao(double duracao){
        if (duracao < 0){
            IO.println("A duração não pode ser negativa");
            } else  {
            this.duracao = duracao;
        }
        }


        public LocalDate getData_estreia(){
        return data_estreia;
        }public void setData_estreia(LocalDate data_estreia){
        this.data_estreia = data_estreia;

            }
            public GeneroFilme getGenero(){
        return genero;
            }public void setGenero(GeneroFilme genero){
        this.genero = genero;
    }

    public String getIdioma(){
        return idioma;
    }public void setIdioma (String idioma){
        this.idioma = idioma;
    }

    public int getId (){
        return id;
    }public void setId(int id) {
        this.id = id;
    }

    public String getSinopse() {
        return sinopse;
    }public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getElenco_equipe() {
        return elenco_equipe;
    }public void setElenco_equipe(String elenco_equipe) {
        this.elenco_equipe = elenco_equipe;

    }


}