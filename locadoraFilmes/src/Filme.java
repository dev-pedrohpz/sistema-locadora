public class Filme {
    private int id_Filme;
    private String titulo;
    private int anoLancamento;
    private String genero;
    private boolean disponivel;

    public Filme(int id_Filme, String titulo, int anoLancamento, String genero, boolean disponivel) {
        this.id_Filme = id_Filme;
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.disponivel = disponivel;
    }

    public Filme(int id_Filme, String titulo, int anoLancamento, String genero) {
        this.id_Filme = id_Filme;
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
    }

    public void exibirDadosFilme(){
        System.out.println("Título: " + this.titulo);
        System.out.println("ID: " + this.id_Filme);
        System.out.println("Ano de Lançamento: " + this.anoLancamento);
        System.out.println("Genêro: " + this.genero);
        System.out.println("Disponível: " + this.disponivel);
    }

    //getters e setter

    public int getId_Filme() {
        return id_Filme;
    }

    public void setId_Filme(int id_Filme) {
        this.id_Filme = id_Filme;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isDisponivel(String disponivel) {
        return this.disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
