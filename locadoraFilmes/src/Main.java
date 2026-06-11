import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Cadastros c = new Cadastros();

        int escolhaUsuario;

        do {
            System.out.println("======================");
            System.out.println("Locadora Loca");
            System.out.println("======================");
            System.out.println("1 - Cadastro");
            System.out.println("2 - Buscar");
            System.out.println("3 - Editar");
            System.out.println("4 - Exibir");
            System.out.println("5 - Sair");
            System.out.println("Escolha uma opção: ");

            escolhaUsuario = scan.nextInt();


            switch (escolhaUsuario){
                case 1:

                    int escolhaUser;
                    do {
                        System.out.println("===============");
                        System.out.println("Aba de Cadastros");
                        System.out.println("===============");
                        System.out.println("1 - Cadastro de Filme");
                        System.out.println("2 - Cadastro de Cliente");
                        System.out.println("3 - Cadastro de Locação");
                        System.out.println("4 - Sair");
                        System.out.println("Escolha uma opção: ");
                        escolhaUser = scan.nextInt();

                        if(escolhaUser == 1){
                            c.CadastroFilme();
                        } else if (escolhaUser == 2) {
                            c.CadastroCliente();
                        } else if (escolhaUser == 3) {
                            c.CadastroLocacao();
                        }else{
                            System.out.println("Valor inválido");
                        }

                    }while (escolhaUser != 4);




                    //cadastro de filme OK
                    //cadastro de cliente OK
                    //cadastro de locacao OK
                    break;
                case 2:

                    do {
                        System.out.println("===============");
                        System.out.println("Aba de Buscas");
                        System.out.println("===============");
                        System.out.println("1 - Busca de Filme");
                        System.out.println("2 - Busca de Cliente");
                        System.out.println("3 - Busca de Locação");
                        System.out.println("4 - Sair");
                        System.out.println("Escolha uma opção: ");
                        escolhaUsuario = scan.nextInt();

                        if(escolhaUsuario == 1){

                            System.out.println("Insira o nome do filme: ");
                            String titulo;
                            titulo = scan.next();
                            c.pesquisarFilme(titulo);

                        } else if (escolhaUsuario == 2) {
                            System.out.println("Insira o CPF: ");
                            String cpf;
                            cpf = scan.next();
                            c.pesquisarCliente(cpf);

                        } else if (escolhaUsuario == 3) {
                            System.out.println("Insira o ID da locação: ");
                            int id;
                            id = scan.nextInt();
                            c.pesquisarLocacao(id);

                        }else{
                            System.out.println("Valor inválido");
                        }

                    }while (escolhaUsuario != 4);
                    //buscar filme OK
                    //buscar cliente OK
                    //buscar locacao OK
                    break;
                case 3:
                    do {
                        System.out.println("===============");
                        System.out.println("Aba de Edição");
                        System.out.println("===============");
                        System.out.println("1 - Editar Filme");
                        System.out.println("2 - Editar Cliente");
                        System.out.println("3 - Editar Locação");
                        System.out.println("4 - Sair");
                        System.out.println("Escolha uma opção: ");
                        escolhaUsuario = scan.nextInt();

                        if(escolhaUsuario == 1){

                            System.out.println("Insira o nome do filme: ");
                            String titulo;
                            titulo = scan.next();
                            c.editarFilme(titulo);

                        } else if (escolhaUsuario == 2) {
                            System.out.println("Insira o CPF: ");
                            String cpf;
                            cpf = scan.next();
                            c.editarCliente(cpf);

                        } else if (escolhaUsuario == 3) {
                            System.out.println("Insira o ID da locação: ");
                            int id;
                            id = scan.nextInt();
                            c.editarLocacao(id);

                        }else{
                            System.out.println("Valor inválido");
                        }

                    }while (escolhaUsuario != 4);


                    //editar filme
                    //editar cliente
                    //editar locacao
                    break;
                case 4:
                    do {
                        System.out.println("==================");
                        System.out.println("Aba de Exibições");
                        System.out.println("==================");
                        System.out.println("1 - Exibir Filmes");
                        System.out.println("2 - Exibir Clientes");
                        System.out.println("3 - Sair");
                        System.out.println("Escolha uma opção: ");
                        escolhaUsuario = scan.nextInt();

                        if(escolhaUsuario == 1){
                            c.exibirFilmes();
                        } else if (escolhaUsuario == 2) {
                            c.exibirClientes();
                        }else{
                            System.out.println("Valor inválido");
                        }
                    }while (escolhaUsuario != 3);

                    //exibir filmes OK

                    //exibir clientes OK
                    break;
                default:
                    System.out.println("Insira um valor válido.");


            }

        }while (escolhaUsuario != 5);



//        Pessoa p = new Pessoa(1);
//        p.setCpf("123");
//
//        p.exibirDadosPessoa();


    }
}