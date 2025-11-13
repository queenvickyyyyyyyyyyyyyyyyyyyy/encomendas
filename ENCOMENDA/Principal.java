public class Principal {
    public static void main(String[] args) {
        Transportadora transportadora = new Transportadora();

        Encomenda encomenda1 = new Encomenda(101, "João Silva", "Rua A, 123", "Postado");
        Encomenda encomenda2 = new Encomenda(102, "Maria Lara", "Rua M, 567", "Postado");
        Encomenda encomenda3 = new Encomenda(103, "Sara Lima", "Rua J, 456", "Em trânsito");
        Encomenda encomenda4 = new Encomenda(104, "Carol Martins", "Rua D, 106", "Em trânsito");
        Encomenda encomenda5 = new Encomenda(105, "Marcio Blabla", "Rua B, 213", "Em trânsito");

        transportadora.adicionarEncomenda(encomenda1);
        transportadora.adicionarEncomenda(encomenda2);
        transportadora.adicionarEncomenda(encomenda3);
        transportadora.adicionarEncomenda(encomenda4);
        transportadora.adicionarEncomenda(encomenda5);

        System.out.println("=== LISTA DE ENCOMENDAS ===");
        transportadora.listarEncomendas();
        System.out.println("");


        System.out.println("=== BUSCA POR CÓDIGO ===");
        Encomenda buscada = transportadora.buscarPorCodigo(105);
        if(buscada != null){
            buscada.exibirInfo();
        }
        System.out.println("");

        System.out.println("=== LISTA DE ENCOMENDAS ATUALIZADA ===");
        encomenda1.setStatus(("Em trânsito")); 
        encomenda2.setStatus(("Em trânsito"));
        encomenda3.setStatus(("Entregue"));
        encomenda4.setStatus(("Entregue"));
        encomenda5.setStatus(("Entregue"));

        transportadora.listarEncomendas();


       

    }
}
