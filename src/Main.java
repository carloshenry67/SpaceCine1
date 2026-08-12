void main() {
    Filme filme = new Filme();
    IO.println(filme.getNome());

    filme.setNome("Carros");
    IO.println(filme.setNome("Carros"));

    filme.setData_estreia(LocalDate.of(2026, 8, 12));
    IO.println(filme.getData_estreia());
    }