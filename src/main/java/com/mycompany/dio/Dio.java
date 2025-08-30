/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dio;
import java.util.*;
/**
 *
 * @author vkimb
 */
public class Dio {

    // =====================================================
    // 1. SINGLETON PATTERN - Configurações da aplicação
    // =====================================================
    static class ConfiguracaoSistema {
        private static ConfiguracaoSistema instancia;
        private Map<String, String> propriedades;
        
        private ConfiguracaoSistema() {
            propriedades = new HashMap<>();
            carregarConfiguracoes();
        }
        
        public static ConfiguracaoSistema getInstancia() {
            if (instancia == null) {
                synchronized (ConfiguracaoSistema.class) {
                    if (instancia == null) {
                        instancia = new ConfiguracaoSistema();
                    }
                }
            }
            return instancia;
        }
        
        private void carregarConfiguracoes() {
            propriedades.put("sistema.nome", "E-commerce Design Patterns");
            propriedades.put("sistema.versao", "1.0.0");
            propriedades.put("banco.url", "jdbc:mysql://localhost/ecommerce");
            propriedades.put("email.smtp", "smtp.gmail.com");
            propriedades.put("carrinho.max.itens", "20");
        }
        
        public String getPropriedade(String chave) {
            return propriedades.get(chave);
        }
        
        public void exibirConfiguracoes() {
            System.out.println("\n=== CONFIGURAÇÕES DO SISTEMA ===");
            propriedades.forEach((k, v) -> System.out.println(k + " = " + v));
        }
    }

    // =====================================================
    // 2. FACTORY PATTERN - Criação de diferentes produtos
    // =====================================================
    
    // Produto base
    static abstract class Produto {
        protected String nome;
        protected double preco;
        protected String categoria;
        
        public abstract void exibirDetalhes();
        
        public String getNome() { return nome; }
        public double getPreco() { return preco; }
        public String getCategoria() { return categoria; }
    }
    
    // Produtos concretos
    static class Eletronico extends Produto {
        private String garantia;
        
        public Eletronico(String nome, double preco, String garantia) {
            this.nome = nome;
            this.preco = preco;
            this.categoria = "Eletrônicos";
            this.garantia = garantia;
        }
        
        @Override
        public void exibirDetalhes() {
            System.out.printf("📱 %s - R$ %.2f (Garantia: %s)%n", nome, preco, garantia);
        }
    }
    
    static class Livro extends Produto {
        private String autor;
        
        public Livro(String nome, double preco, String autor) {
            this.nome = nome;
            this.preco = preco;
            this.categoria = "Livros";
            this.autor = autor;
        }
        
        @Override
        public void exibirDetalhes() {
            System.out.printf("📚 %s - R$ %.2f (Autor: %s)%n", nome, preco, autor);
        }
    }
    
    static class Roupa extends Produto {
        private String tamanho;
        
        public Roupa(String nome, double preco, String tamanho) {
            this.nome = nome;
            this.preco = preco;
            this.categoria = "Roupas";
            this.tamanho = tamanho;
        }
        
        @Override
        public void exibirDetalhes() {
            System.out.printf("👕 %s - R$ %.2f (Tamanho: %s)%n", nome, preco, tamanho);
        }
    }
    
    // Factory
    static class FabricaProdutos {
        public static Produto criarProduto(String tipo, String nome, double preco, String extra) {
            switch (tipo.toUpperCase()) {
                case "ELETRONICO":
                    return new Eletronico(nome, preco, extra);
                case "LIVRO":
                    return new Livro(nome, preco, extra);
                case "ROUPA":
                    return new Roupa(nome, preco, extra);
                default:
                    throw new IllegalArgumentException("Tipo de produto inválido: " + tipo);
            }
        }
    }

    // =====================================================
    // 3. STRATEGY PATTERN - Diferentes formas de pagamento
    // =====================================================
    
    interface EstrategiaPagamento {
        boolean processar(double valor);
        String getTipo();
    }
    
    static class PagamentoCartao implements EstrategiaPagamento {
        private String numeroCartao;
        
        public PagamentoCartao(String numeroCartao) {
            this.numeroCartao = numeroCartao;
        }
        
        @Override
        public boolean processar(double valor) {
            System.out.printf("💳 Processando pagamento de R$ %.2f no cartão **** %s%n", 
                            valor, numeroCartao.substring(numeroCartao.length() - 4));
            // Simula processamento
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            System.out.println("✅ Pagamento aprovado!");
            return true;
        }
        
        @Override
        public String getTipo() { return "Cartão de Crédito"; }
    }
    
    static class PagamentoPix implements EstrategiaPagamento {
        private String chavePix;
        
        public PagamentoPix(String chavePix) {
            this.chavePix = chavePix;
        }
        
        @Override
        public boolean processar(double valor) {
            System.out.printf("📱 Processando PIX de R$ %.2f para: %s%n", valor, chavePix);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            System.out.println("⚡ Pagamento instantâneo realizado!");
            return true;
        }
        
        @Override
        public String getTipo() { return "PIX"; }
    }
    
    static class PagamentoBoleto implements EstrategiaPagamento {
        @Override
        public boolean processar(double valor) {
            String codigoBoleto = "03399." + (System.currentTimeMillis() % 100000) + 
                                " 67890.123456 78901.234567 1 " + (System.currentTimeMillis() / 1000);
            System.out.printf("📄 Boleto gerado para R$ %.2f%n", valor);
            System.out.println("🔢 Código: " + codigoBoleto);
            return true;
        }
        
        @Override
        public String getTipo() { return "Boleto Bancário"; }
    }
    
    // Contexto que usa a estratégia
    static class ProcessadorPagamento {
        private EstrategiaPagamento estrategia;
        
        public void setEstrategia(EstrategiaPagamento estrategia) {
            this.estrategia = estrategia;
        }
        
        public boolean processar(double valor) {
            if (estrategia == null) {
                throw new IllegalStateException("Estratégia de pagamento não definida!");
            }
            System.out.println("\n🔄 Processando pagamento via " + estrategia.getTipo());
            return estrategia.processar(valor);
        }
    }

    // =====================================================
    // 4. OBSERVER PATTERN - Sistema de notificações
    // =====================================================
    
    interface Observer {
        void notificar(String mensagem);
    }
    
    interface Observable {
        void adicionarObserver(Observer observer);
        void removerObserver(Observer observer);
        void notificarObservers(String mensagem);
    }
    
    static class NotificadorEmail implements Observer {
        private String email;
        
        public NotificadorEmail(String email) {
            this.email = email;
        }
        
        @Override
        public void notificar(String mensagem) {
            System.out.println("📧 Email enviado para " + email + ": " + mensagem);
        }
    }
    
    static class NotificadorSMS implements Observer {
        private String telefone;
        
        public NotificadorSMS(String telefone) {
            this.telefone = telefone;
        }
        
        @Override
        public void notificar(String mensagem) {
            System.out.println("📱 SMS enviado para " + telefone + ": " + mensagem);
        }
    }
    
    static class NotificadorPush implements Observer {
        private String dispositivo;
        
        public NotificadorPush(String dispositivo) {
            this.dispositivo = dispositivo;
        }
        
        @Override
        public void notificar(String mensagem) {
            System.out.println("🔔 Push enviado para " + dispositivo + ": " + mensagem);
        }
    }
    
    static class ServicoNotificacaoPedido implements Observable {
        private List<Observer> observers = new ArrayList<>();
        
        @Override
        public void adicionarObserver(Observer observer) {
            observers.add(observer);
        }
        
        @Override
        public void removerObserver(Observer observer) {
            observers.remove(observer);
        }
        
        @Override
        public void notificarObservers(String mensagem) {
            for (Observer observer : observers) {
                observer.notificar(mensagem);
            }
        }
        
        public void alterarStatusPedido(String pedidoId, String status) {
            String mensagem = "Pedido " + pedidoId + " - Novo status: " + status;
            System.out.println("\n📦 Status do pedido alterado!");
            notificarObservers(mensagem);
        }
    }

    // =====================================================
    // 5. DECORATOR PATTERN - Adicionais para produtos
    // =====================================================
    
    interface ComponenteProduto {
        String getDescricao();
        double getPreco();
    }
    
    static class ProdutoBasico implements ComponenteProduto {
        private String nome;
        private double precoBase;
        
        public ProdutoBasico(String nome, double precoBase) {
            this.nome = nome;
            this.precoBase = precoBase;
        }
        
        @Override
        public String getDescricao() {
            return nome;
        }
        
        @Override
        public double getPreco() {
            return precoBase;
        }
    }
    
    static abstract class DecoradorProduto implements ComponenteProduto {
        protected ComponenteProduto produto;
        
        public DecoradorProduto(ComponenteProduto produto) {
            this.produto = produto;
        }
    }
    
    static class GarantiaEstendida extends DecoradorProduto {
        public GarantiaEstendida(ComponenteProduto produto) {
            super(produto);
        }
        
        @Override
        public String getDescricao() {
            return produto.getDescricao() + " + Garantia Estendida";
        }
        
        @Override
        public double getPreco() {
            return produto.getPreco() + 99.90;
        }
    }
    
    static class EmbalgemPresente extends DecoradorProduto {
        public EmbalgemPresente(ComponenteProduto produto) {
            super(produto);
        }
        
        @Override
        public String getDescricao() {
            return produto.getDescricao() + " + Embalagem Presente";
        }
        
        @Override
        public double getPreco() {
            return produto.getPreco() + 19.90;
        }
    }
    
    static class EntregaExpressa extends DecoradorProduto {
        public EntregaExpressa(ComponenteProduto produto) {
            super(produto);
        }
        
        @Override
        public String getDescricao() {
            return produto.getDescricao() + " + Entrega Expressa";
        }
        
        @Override
        public double getPreco() {
            return produto.getPreco() + 29.90;
        }
    }

    // =====================================================
    // 6. BUILDER PATTERN - Construção de pedidos complexos
    // =====================================================
    
    static class Pedido {
        private String id;
        private String cliente;
        private List<Produto> itens;
        private String enderecoEntrega;
        private String formaPagamento;
        private boolean embalgemPresente;
        private boolean entregaExpressa;
        private double total;
        
        private Pedido() {
            this.itens = new ArrayList<>();
        }
        
        // Getters
        public String getId() { return id; }
        public String getCliente() { return cliente; }
        public List<Produto> getItens() { return itens; }
        public double getTotal() { return total; }
        
        public void exibir() {
            System.out.println("\n📋 DETALHES DO PEDIDO");
            System.out.println("ID: " + id);
            System.out.println("Cliente: " + cliente);
            System.out.println("Endereço: " + enderecoEntrega);
            System.out.println("Forma de Pagamento: " + formaPagamento);
            System.out.println("Embalagem Presente: " + (embalgemPresente ? "Sim" : "Não"));
            System.out.println("Entrega Expressa: " + (entregaExpressa ? "Sim" : "Não"));
            System.out.println("Itens:");
            itens.forEach(item -> System.out.println("  - " + item.getNome() + " - R$ " + item.getPreco()));
            System.out.printf("Total: R$ %.2f%n", total);
        }
        
        static class Builder {
            private Pedido pedido;
            
            public Builder(String cliente) {
                pedido = new Pedido();
                pedido.id = "PED" + System.currentTimeMillis();
                pedido.cliente = cliente;
            }
            
            public Builder adicionarItem(Produto produto) {
                pedido.itens.add(produto);
                return this;
            }
            
            public Builder enderecoEntrega(String endereco) {
                pedido.enderecoEntrega = endereco;
                return this;
            }
            
            public Builder formaPagamento(String forma) {
                pedido.formaPagamento = forma;
                return this;
            }
            
            public Builder embalgemPresente(boolean embalagem) {
                pedido.embalgemPresente = embalagem;
                return this;
            }
            
            public Builder entregaExpressa(boolean expressa) {
                pedido.entregaExpressa = expressa;
                return this;
            }
            
            public Pedido construir() {
                pedido.total = pedido.itens.stream()
                    .mapToDouble(Produto::getPreco)
                    .sum();
                
                if (pedido.embalgemPresente) pedido.total += 19.90;
                if (pedido.entregaExpressa) pedido.total += 29.90;
                
                return pedido;
            }
        }
    }

    // =====================================================
    // MÉTODO MAIN - DEMONSTRAÇÃO
    // =====================================================
    
    public static void main(String[] args) {
        System.out.println("🛍️  SISTEMA E-COMMERCE - DESIGN PATTERNS DEMO");
        System.out.println("=".repeat(60));
        
        // 1. SINGLETON - Configurações do sistema
        System.out.println("\n🔧 1. SINGLETON PATTERN");
        ConfiguracaoSistema config = ConfiguracaoSistema.getInstancia();
        config.exibirConfiguracoes();
        
        // 2. FACTORY - Criando produtos
        System.out.println("\n🏭 2. FACTORY PATTERN");
        System.out.println("=".repeat(30));
        
        Produto smartphone = FabricaProdutos.criarProduto("ELETRONICO", "iPhone 15", 4999.99, "2 anos");
        Produto livro = FabricaProdutos.criarProduto("LIVRO", "Clean Code", 89.90, "Robert Martin");
        Produto camiseta = FabricaProdutos.criarProduto("ROUPA", "Camiseta Premium", 79.90, "M");
        
        smartphone.exibirDetalhes();
        livro.exibirDetalhes();
        camiseta.exibirDetalhes();
        
        // 3. BUILDER - Construindo pedido
        System.out.println("\n🔨 3. BUILDER PATTERN");
        System.out.println("=".repeat(25));
        
        Pedido pedido = new Pedido.Builder("João Silva")
            .adicionarItem(smartphone)
            .adicionarItem(livro)
            .enderecoEntrega("Rua das Flores, 123 - São Paulo/SP")
            .formaPagamento("Cartão de Crédito")
            .embalgemPresente(true)
            .entregaExpressa(true)
            .construir();
        
        pedido.exibir();
        
        // 4. OBSERVER - Sistema de notificações
        System.out.println("\n👀 4. OBSERVER PATTERN");
        System.out.println("=".repeat(25));
        
        ServicoNotificacaoPedido servicoNotificacao = new ServicoNotificacaoPedido();
        servicoNotificacao.adicionarObserver(new NotificadorEmail("joao@email.com"));
        servicoNotificacao.adicionarObserver(new NotificadorSMS("+55 11 99999-9999"));
        servicoNotificacao.adicionarObserver(new NotificadorPush("device123"));
        
        servicoNotificacao.alterarStatusPedido(pedido.getId(), "Confirmado");
        servicoNotificacao.alterarStatusPedido(pedido.getId(), "Em preparação");
        servicoNotificacao.alterarStatusPedido(pedido.getId(), "Enviado");
        
        // 5. DECORATOR - Adicionais para produtos
        System.out.println("\n🎨 5. DECORATOR PATTERN");
        System.out.println("=".repeat(27));
        
        ComponenteProduto produtoSimples = new ProdutoBasico("Notebook Gamer", 3499.99);
        System.out.printf("Produto base: %s - R$ %.2f%n", 
                         produtoSimples.getDescricao(), produtoSimples.getPreco());
        
        ComponenteProduto comGarantia = new GarantiaEstendida(produtoSimples);
        System.out.printf("Com garantia: %s - R$ %.2f%n", 
                         comGarantia.getDescricao(), comGarantia.getPreco());
        
        ComponenteProduto pacoteCompleto = new EntregaExpressa(
            new EmbalgemPresente(comGarantia)
        );
        System.out.printf("Pacote completo: %s - R$ %.2f%n", 
                         pacoteCompleto.getDescricao(), pacoteCompleto.getPreco());
        
        // 6. STRATEGY - Processamento de pagamento
        System.out.println("\n💰 6. STRATEGY PATTERN");
        System.out.println("=".repeat(25));
        
        ProcessadorPagamento processador = new ProcessadorPagamento();
        double valorPagamento = pedido.getTotal();
        
        // Teste com diferentes estratégias
        processador.setEstrategia(new PagamentoCartao("1234567890123456"));
        processador.processar(valorPagamento);
        
        processador.setEstrategia(new PagamentoPix("joao@banco.com"));
        processador.processar(valorPagamento);
        
        processador.setEstrategia(new PagamentoBoleto());
        processador.processar(valorPagamento);
        
        // Finalização
        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ DEMONSTRAÇÃO CONCLUÍDA COM SUCESSO!");
        System.out.println("\n📚 Padrões demonstrados:");
        System.out.println("  1. Singleton Pattern - Configurações únicas");
        System.out.println("  2. Factory Pattern - Criação de produtos");
        System.out.println("  3. Builder Pattern - Construção de pedidos");
        System.out.println("  4. Observer Pattern - Sistema de notificações");
        System.out.println("  5. Decorator Pattern - Adicionais para produtos");
        System.out.println("  6. Strategy Pattern - Formas de pagamento");
        System.out.println("=".repeat(60));
    }
}
   

