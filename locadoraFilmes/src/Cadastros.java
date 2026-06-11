import java.util.Scanner;
import java.util.ArrayList;

public class Cadastros {

    private Filme filme;
    private Locacao locacao;
    private Cliente cliente;

    Scanner scan = new Scanner(System.in);

    private ArrayList<Filme> lista_filmes = new ArrayList<>();
    private ArrayList<Locacao> lista_locacoes = new ArrayList<>();
    private ArrayList<Cliente> lista_clientes = new ArrayList<>();


    // escopo filmes

    public void CadastroFilme(){
        int id_Filme, anoLancamento;
        String titulo, genero;
        boolean disponivel;

        System.out.println("Insira o ID: ");
        id_Filme = scan.nextInt();

        System.out.println("Insira o Título: ");
        titulo = scan.next();

        System.out.println("Insira o Ano de Lançamento: ");
        anoLancamento = scan.nextInt();

        System.out.println("Insira o Genêro: ");
        genero = scan.next();

//        System.out.println("Disponível?: ");
//        disponivel = scan.nextBoolean();

        Filme filme = new Filme(id_Filme,titulo,anoLancamento,genero);
        lista_filmes.add(filme);

    }

    public void exibirFilmes() {
        for (Filme filme : lista_filmes) {
            filme.exibirDadosFilme();
        }
    }

    public String pesquisarFilme(String titulo) {
        for (Filme filme : lista_filmes) {
            if (filme.getTitulo().equals(titulo)) {
                filme.exibirDadosFilme();
            }else {
                System.out.println("Filme não encontrado.");
            }
        }
        return null;
    }

    //escopo editar dados filme
    public String editarFilme(String titulo) {
        for (Filme filme : lista_filmes) {
            if (filme.getTitulo().equals(titulo)) {
                editarDadosFilme();
            }else {
                System.out.println("Filme não encontrado.");
            }
        }
        return null;
    }

    public void editarDadosFilme(){

        // filme.exibirDadosFilme();

        int id_Filme, anoLancamento;
        String titulo, genero, disponivel;

        int escolhaUsuario;

        do {

            System.out.println("1 - Título");
            System.out.println("2 - Ano de Lançamento");
            System.out.println("3 - Genêro");
            System.out.println("4 - Disponível");
            System.out.println("5 - Sair");

            System.out.println("Informe qual campo deseja alterar: ");
            escolhaUsuario = scan.nextInt();

            switch (escolhaUsuario){
                case 1:
                    System.out.println("1. Alterar Título");
                    System.out.println("================");
                    System.out.println("Insira o novo título: ");
                    titulo = scan.next();
                    filme.setTitulo(titulo);
                    System.out.println("=================");
                    System.out.println("Título alterado com sucesso!");
                    System.out.println("=================");
                    filme.exibirDadosFilme();
                    break;

                case 2:
                    System.out.println("2. Alterar Ano de Lançamento");
                    System.out.println("================");
                    System.out.println("Insira o novo Ano de Lançamento: ");
                    anoLancamento = scan.nextInt();
                    filme.setAnoLancamento(anoLancamento);
                    System.out.println("=================");
                    System.out.println("Ano de Lançamento alterado com sucesso!");
                    System.out.println("=================");
                    filme.exibirDadosFilme();
                    break;

                case 3:
                    System.out.println("3. Alterar Genêro");
                    System.out.println("================");
                    System.out.println("Insira o novo genêro: ");
                    genero = scan.next();
                    filme.setGenero(genero);
                    System.out.println("=================");
                    System.out.println("Genêro alterado com sucesso!");
                    System.out.println("=================");
                    filme.exibirDadosFilme();
                    break;

                case 4:
                    System.out.println("3. Alterar Disponibilidade");
                    System.out.println("================");
                    System.out.println("Insira se Sim ou Não para disponível: ");
                    disponivel = scan.next();
                    filme.isDisponivel(disponivel);
                    System.out.println("=================");
                    System.out.println("Disponibilidade alterada com sucesso!");
                    System.out.println("=================");
                    filme.exibirDadosFilme();
                    break;

                default:
                    System.out.println("Valor Inválido");
            }

        }while (escolhaUsuario != 5);

    }





    // escopo clientes

    public void CadastroCliente(){
        int id_pessoa;
        String nome, cpf, telefone, endereco, apelido;

        System.out.println("Insira o ID: ");
        id_pessoa = scan.nextInt();
        System.out.println("Insira o nome: ");
        nome = scan.next();
        System.out.println("Insira o CPF: ");
        cpf = scan.next();
        System.out.println("Insira o Telefone: ");
        telefone = scan.next();
        System.out.println("Insira o endereço: ");
        endereco = scan.next();
        System.out.println("Insira o apelido (opcional): ");
        apelido = scan.next();

        Cliente cliente = new Cliente(id_pessoa,nome,cpf,telefone,endereco,apelido);
        lista_clientes.add(cliente);
    }

    public void exibirClientes() {
        for (Cliente cliente : lista_clientes) {
            cliente.exibirDadosPessoa();
        }
    }

    public String pesquisarCliente(String cpf) {
        for (Cliente cliente : lista_clientes) {
            if (cliente.getCpf().equals(cpf)) {
                cliente.exibirDadosPessoa();
            }else {
                System.out.println("Cliente não encontrado.");
            }
        }
        return null;
    }

    //editar cliente
    public String editarCliente(String cpf) {
        for (Cliente cliente : lista_clientes) {
            if (cliente.getCpf().equals(cpf)) {
                editarDadosCliente();
            }else {
                System.out.println("Cliente não encontrado.");
            }
        }
        return null;
    }

    public void editarDadosCliente(){

        cliente.exibirDadosPessoa();

        int id_pessoa;
        String nome, cpf, telefone, endereco, apelido;

        int escolhaUsuario;

        do {

            System.out.println("1 - Nome");
            System.out.println("2 - CPF");
            System.out.println("3 - Telefone");
            System.out.println("4 - Endereço");
            System.out.println("5 - Apelido");
            System.out.println("6 - Sair");

            System.out.println("Informe qual campo deseja alterar: ");
            escolhaUsuario = scan.nextInt();

            switch (escolhaUsuario){
                case 1:
                    System.out.println("1. Alterar Nome");
                    System.out.println("================");
                    System.out.println("Insira a novo nome: ");
                    nome = scan.next();
                    cliente.setNome(nome);
                    System.out.println("=================");
                    System.out.println("Nome alterado com sucesso!");
                    System.out.println("=================");
                    cliente.exibirDadosPessoa();
                    break;

                case 2:
                    System.out.println("2. Alterar CPF");
                    System.out.println("================");
                    System.out.println("Insira o novo CPF: ");
                    cpf = scan.next();
                    cliente.setCpf(cpf);
                    System.out.println("=================");
                    System.out.println("CPF alterado com sucesso!");
                    System.out.println("=================");
                    cliente.exibirDadosPessoa();
                    break;

                case 3:
                    System.out.println("3. Alterar Telefone");
                    System.out.println("================");
                    System.out.println("Insira o novo telefone: ");
                    telefone = scan.next();
                    cliente.setTelefone(telefone);
                    System.out.println("=================");
                    System.out.println("Telefone alterado com sucesso!");
                    System.out.println("=================");
                    cliente.exibirDadosPessoa();
                    break;

                case 4:
                    System.out.println("3. Alterar Endereço");
                    System.out.println("================");
                    System.out.println("Insira o novo endereço: ");
                    endereco = scan.next();
                    cliente.setEndereco(endereco);
                    System.out.println("=================");
                    System.out.println("Endereço alterado com sucesso!");
                    System.out.println("=================");
                    cliente.exibirDadosPessoa();
                    break;

                case 5:
                    System.out.println("3. Alterar Apelido");
                    System.out.println("================");
                    System.out.println("Insira o novo apelido: ");
                    apelido = scan.next();
                    cliente.setApelido(apelido);
                    System.out.println("=================");
                    System.out.println("Apelido alterado com sucesso!");
                    System.out.println("=================");
                    cliente.exibirDadosPessoa();
                    break;

                default:
                    System.out.println("Valor Inválido");
            }

        }while (escolhaUsuario != 6);

    }



    // escopo locação

    public void CadastroLocacao(){
        int idLocacao, dataDevolucao, dataRetirada, dataLimite;
        double valorIncial, multaCliente;
        String status;

        System.out.println("Insira o ID: ");
        idLocacao = scan.nextInt();
        System.out.println("Insira a data de retirada: ");
        dataRetirada = scan.nextInt();
        System.out.println("Insira a data de devolução: ");
        dataDevolucao = scan.nextInt();
        System.out.println("Insira a data limite: ");
        dataLimite = scan.nextInt();
        System.out.println("Insira o valor: ");
        valorIncial = scan.nextDouble();
        System.out.println("Insira o Status: ");
        status = scan.next();

        Locacao locacao = new Locacao(idLocacao);

        //Cliente cliente = new Cliente(id_pessoa,nome,cpf,telefone,endereco,apelido);
        lista_clientes.add(cliente);



        //falta aqui
    }

    public void exibirLocacoes() {
        for (Locacao locacao : lista_locacoes) {
            locacao.exibirDadosLocacao();
        }
    }

    //pesquisar/buscar locacao
    public String pesquisarLocacao(int idLocacao) {
        for (Locacao locacao : lista_locacoes) {
            if (locacao.getIdLocacao() == idLocacao) {
                locacao.exibirDadosLocacao();
            }else {
                System.out.println("Locacao não encontrado.");
            }
        }
        return null;
    }

    //editar locação
    public String editarLocacao(int idLocacao) {
        for (Locacao locacao : lista_locacoes) {
            if (locacao.getIdLocacao() == idLocacao) {
                editarDadosLocacao();
            }else {
                System.out.println("Locacao não encontrado.");
            }
        }
        return null;
    }

    public void editarDadosLocacao(){

        locacao.exibirDadosLocacao();

        int idLocacao, dataDevolucao, dataRetirada, dataLimite;
        double valorInicial;
        String status;

        int escolhaUsuario;
        do {

            System.out.println("1 - Data de Retirada");
            System.out.println("2 - Data de Devolução");
            System.out.println("3 - Data Limite");
            System.out.println("4 - Status");
            System.out.println("5 - Valor Inicial");
            System.out.println("6 - Sair");

            System.out.println("Informe qual campo deseja alterar: ");
            escolhaUsuario = scan.nextInt();

            switch (escolhaUsuario){
                case 1:
                    System.out.println("1. Alterar Data de Retirada");
                    System.out.println("================");
                    System.out.println("Insira a nova data: ");
                    dataRetirada = scan.nextInt();
                    locacao.setDataRetirada(dataRetirada);
                    System.out.println("=================");
                    System.out.println("Data de Retirada alterada com sucesso!");
                    System.out.println("=================");
                    locacao.exibirDadosLocacao();
                    break;

                case 2:
                    System.out.println("2. Alterar Data de Devolução");
                    System.out.println("================");
                    System.out.println("Insira a nova data: ");
                    dataDevolucao = scan.nextInt();
                    locacao.setDataDevolucao(dataDevolucao);
                    System.out.println("=================");
                    System.out.println("Data de Devolução alterada com sucesso!");
                    System.out.println("=================");
                    locacao.exibirDadosLocacao();
                    break;

                case 3:
                    System.out.println("3. Alterar Data Limite");
                    System.out.println("================");
                    System.out.println("Insira a nova data: ");
                    dataLimite = scan.nextInt();
                    locacao.setDataLimite(dataLimite);
                    System.out.println("=================");
                    System.out.println("Data Limite alterada com sucesso!");
                    System.out.println("=================");
                    locacao.exibirDadosLocacao();
                    break;

                case 4:
                    System.out.println("3. Alterar Status");
                    System.out.println("================");
                    System.out.println("Insira o novo Status: ");
                    status = scan.next();
                    locacao.setStatus(status);
                    System.out.println("=================");
                    System.out.println("Status alterado com sucesso!");
                    System.out.println("=================");
                    locacao.exibirDadosLocacao();
                    break;

                case 5:
                    System.out.println("3. Alterar Valor Inicial");
                    System.out.println("================");
                    System.out.println("Insira o novo Valor: ");
                    valorInicial = scan.nextDouble();
                    locacao.setValorInicial(valorInicial);
                    System.out.println("=================");
                    System.out.println("Valor Inicial alterado com sucesso!");
                    System.out.println("=================");
                    locacao.exibirDadosLocacao();
                    break;

                default:
                    System.out.println("Valor Inválido");
            }

        }while (escolhaUsuario != 6);

    }

}
