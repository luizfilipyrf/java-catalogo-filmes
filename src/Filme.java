public record Filme (String nome, String anoLancamento, String descricao) implements Comparable<Filme> {
    public Filme (FilmeOmdb filmeOmdb){
        this(
                filmeOmdb.title(),
                filmeOmdb.year(),
                filmeOmdb.plot()
        );
    }

    @Override
    public String toString() {
        return "Título: " + nome +
                "\nAno: " + anoLancamento +
                "\nDescrição: " + descricao + "\n";
    }

    @Override
    public int compareTo(Filme outroFilme) {
        return this.anoLancamento.compareTo(outroFilme.anoLancamento);
    }
}
