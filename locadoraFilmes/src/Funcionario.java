public class Funcionario extends Pessoa{
    private double salario;
    private int cargaHoraria;
    private String cargo;

    public Funcionario(int id_pessoa, String nome, String cpf, String telefone, String endereco, String cargo) {
        super(id_pessoa, nome, cpf, telefone, endereco);
        this.cargo = cargo;
    }

    //exibirdados()
}
