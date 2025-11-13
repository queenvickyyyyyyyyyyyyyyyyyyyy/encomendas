public class Transportadora{
   private Encomenda [] encomenda;
   private int qtd;
   
   public Transportadora(){
    this.encomenda = new Encomenda[10];
    this.qtd = 0;
   }

   public void adicionarEncomenda(Encomenda e){
    if(qtd < encomenda.length){
      encomenda[qtd] = e;
      qtd++;
    }else{
      System.out.println("Limite de encomendas excedido!");
    }
   }

   public void listarEncomendas(){
      for(int i = 0; i < qtd; i++){
         if(encomenda[i] != null){
            encomenda[i].exibirInfo();
         }
      }
   }

   public Encomenda buscarPorCodigo(int codigo){
      for(int i = 0; i < qtd; i++){
         if(encomenda[i] != null && encomenda[i].getCodigo() == codigo){
            return encomenda[i];
         }
      }
      return null;
   }
}