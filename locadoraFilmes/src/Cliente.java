public class Cliente extends Pessoa{
    private String apelido;

    public Cliente(int id_pessoa, String nome, String cpf, String telefone, String endereco, String apelido) {
        super(id_pessoa, nome, cpf, telefone, endereco);
        this.apelido = apelido;
    }

    @Override
    public void exibirDadosPessoa() {
        super.exibirDadosPessoa();
        System.out.println("Apelido: " + apelido);
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    //exibir dados
    //exibir filmes locados
    //exibir debito
}
