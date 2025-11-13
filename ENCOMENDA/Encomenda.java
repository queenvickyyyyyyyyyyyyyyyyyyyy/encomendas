public class Encomenda{
    private int codigo;
    private String destinatario;
    private String endereco;
    private String status;

    public Encomenda(int codigo, String destinatario, String endereco, String status){
        this.codigo =  codigo;
        this.destinatario = destinatario;
        this.endereco = endereco;
        this.status = status;
    }

    public void exibirInfo(){
        System.out.println("Código: "+codigo+"| Destinatario: "+destinatario+"| Endereço: "+endereco+"| Status: "+status);
    }

    public void atualizarStatus(String novoStatus){
        this.status = novoStatus;
    }

    public int getCodigo(){
        return codigo;
    }

    public void setStatus(String status){
        this.status = status;
    }
}