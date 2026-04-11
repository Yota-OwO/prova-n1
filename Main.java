// Interface para a estratégia de cálculo de frete
interface EntregaStrategy {
    double calcular(double valor);
}


// Estratégia para compras com entregas econômicas, cujo o preço são supera muito o valor comum de entrega
class ValorEconomica
 implements
 EntregaStrategy {
    
    public double calcular(double valor){
        return valor * 0.1;
    }
 }
//estratégia para compras com entregas rápidas, cujo o preço é levemente maior do que se fosse uma entrega comum
 class ValorRapido
  implements
   EntregaStrategy{

    public double calcular (double valor){
        return valor * 0.3;
    }
   }

//Estratégia para compras agendadas, cujo o preço geralmente é mais alto do que entregas econômicas e rápidas
   class ValorAgendado
    implements
    EntregaStrategy{
        public double calcular (double valor){
            return valor * 0.5;
        }
    }

// Classe Pedido que utiliza a estratégia de entrega para calcular o total do pedido, incluindo o valor do frete
class Pedido {
    private EntregaStrategy strategy;
    
    public Pedido(EntregaStrategy strategy){
        this.strategy = strategy;
    }

   
   public double calcularTotalFrete(double valor) {
    double frete = strategy.calcular(valor);
    return valor + frete;
   }
}
// Classe principal para testar as estratégias de entrega
public class Main{
    public static void main(String[] args){
        EntregaStrategy estrategia =
            new ValorRapido();

            Pedido pedido = new Pedido(estrategia);

            double total =
            pedido.calcularTotalFrete(100.0);

            System.out.println("Total: " + total);
    }
}