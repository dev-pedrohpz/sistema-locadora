public class Locacao {
    private int idLocacao;
    private int dataDevolucao, dataRetirada, dataLimite;
    private double valorInicial, multaCliente;
    private String status;
    private Cliente cliente;

    public Locacao(int idLocacao) {
        this.idLocacao = idLocacao;
    }

    //funcao exibir dados

    public void exibirDadosLocacao(){
        System.out.println("ID: " + idLocacao);
        System.out.println("Data de Retirada: " + dataRetirada);
        System.out.println("Data de Devolução: " + dataDevolucao);
        System.out.println("Status: " + status);
        System.out.println("Valor inicial: " + valorInicial);
        calcularMulta();
    }

    //funcao calcular o valor
    public void calcularMulta(){
        if(dataDevolucao > dataLimite){
            double multa = this.valorInicial * 1.10;
            System.out.println("Multa: " + multaCliente);
            System.out.println("Total: " + multa);
        }
    }

    //getters e setters

    public int getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(int dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public int getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(int dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public int getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(int dataLimite) {
        this.dataLimite = dataLimite;
    }

    public double getValorInicial() {
        return valorInicial;
    }

    public void setValorInicial(double valorInicial) {
        this.valorInicial = valorInicial;
    }

    public double getMultaCliente() {
        return multaCliente;
    }

    public void setMultaCliente(double multaCliente) {
        this.multaCliente = multaCliente;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getIdLocacao() {
        return idLocacao;
    }

    public void setIdLocacao(int idLocacao) {
        this.idLocacao = idLocacao;
    }
}
