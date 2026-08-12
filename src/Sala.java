import enums.TipoSala;

public class Sala {
    private int id;
    private String assentos;
    private String informacao_sala;
    private TipoSala tipo_sala;

    public Sala(int id, String assentos, String informacao_sala, TipoSala tipo_sala) {
        this.id = id;
        this.assentos = assentos;
        this.informacao_sala = informacao_sala;
        this.tipo_sala = tipo_sala;
    }

    public int getId() {
        return id;
    }public void setId(int id) {
        this.id = id;
    }

    public String getAssentos() {
        return assentos;
    }public void setAssentos(String assentos) {
        this.assentos = assentos;
    }

    public String getInformacao_sala() {
        return informacao_sala;
    }public void setInformacao_sala(String informacao_sala) {
        this.informacao_sala = informacao_sala;
    }

    public TipoSala getTipo_sala() {
        return tipo_sala;
    }public void setTipo_sala(TipoSala tipo_sala) {
        this.tipo_sala = tipo_sala;
    }
}
