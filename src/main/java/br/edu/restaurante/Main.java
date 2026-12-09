package br.edu.restaurante;

import br.edu.restaurante.exception.PersistenciaException;
import br.edu.restaurante.model.cardapio.*;
import br.edu.restaurante.model.cliente.Cliente;
import br.edu.restaurante.model.cliente.Endereco;
import br.edu.restaurante.model.cupom.Cupom;
import br.edu.restaurante.model.entrega.Entregador;
import br.edu.restaurante.model.entrega.MeioTransporte;
import br.edu.restaurante.repository.*;
import br.edu.restaurante.service.*;
import br.edu.restaurante.ui.TelaPrincipal;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        try {
            String base = "dados/";
            CardapioRepository cardapioRepo = new CardapioRepository(base + "cardapio.json");
            ClienteRepository clienteRepo = new ClienteRepository(base + "clientes.json");
            EntregadorRepository entRepo = new EntregadorRepository(base + "entregadores.json");
            CupomRepository cupomRepo = new CupomRepository(base + "cupons.json");
            PedidoRepository pedidoRepo = new PedidoRepository(base + "pedidos.json");

            CardapioService cardapioService = new CardapioService(cardapioRepo);
            EntregadorService entregadorService = new EntregadorService(entRepo);
            ClienteService clienteService = new ClienteService(clienteRepo, pedidoRepo);
            PedidoService pedidoService = new PedidoService(cardapioService, entregadorService, pedidoRepo, cupomRepo);
            RelatorioService relatorioService = new RelatorioService(pedidoRepo);

            seed(cardapioService, clienteService, entregadorService, cupomRepo);

            // --- AQUI ESTÁ A PARTE PARA SABER QUEM ESTÁ USANDO ---
            String[] opcoes = {"Atendente", "Cozinha", "Dono/Gestor"};
            int escolha = JOptionPane.showOptionDialog(null, 
                    "Quem está usando o sistema?", 
                    "Sabor da Terra", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.QUESTION_MESSAGE, 
                    null, opcoes, opcoes[0]);

            String perfil = (escolha >= 0) ? opcoes[escolha] : "Atendente";

            SwingUtilities.invokeLater(() -> {
                TelaPrincipal tela = new TelaPrincipal(cardapioService, clienteService, pedidoService, entregadorService, relatorioService);
                tela.setTitle("Sabor da Terra — " + perfil);
                tela.setVisible(true);
            });
            // -----------------------------------------------------

        } catch (PersistenciaException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMensagemUsuario(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void seed(CardapioService cs, ClienteService cls, EntregadorService es, CupomRepository cupomRepo) {
        // 1. CARDÁPIO (4 Pratos, 4 Bebidas, 2 Sobremesas, 2 Combos)
        if (cs.listarDisponiveis().isEmpty()) {
            Prato p01 = new Prato("P01", "Feijoada", new BigDecimal("32.00"), 40, "Individual");
            Prato p02 = new Prato("P02", "Moqueca de Peixe", new BigDecimal("45.00"), 35, "Individual");
            Prato p03 = new Prato("P03", "Baião de Dois", new BigDecimal("36.00"), 30, "Individual");
            Prato p04 = new Prato("P04", "Picanha na Chapa", new BigDecimal("54.00"), 25, "Individual");

            Bebida b01 = new Bebida("B01", "Cerveja", new BigDecimal("8.00"), 350, true, 4.5);
            Bebida b02 = new Bebida("B02", "Caipirinha", new BigDecimal("14.00"), 300, true, 12.0);
            Bebida b03 = new Bebida("B03", "Suco de Laranja", new BigDecimal("9.00"), 500, false, 0.0);
            Bebida b04 = new Bebida("B04", "Refrigerante Lata", new BigDecimal("6.00"), 350, false, 0.0);

            Sobremesa s01 = new Sobremesa("S01", "Pudim", new BigDecimal("10.00"), 3, LocalDate.now().plusDays(3));
            Sobremesa s02 = new Sobremesa("S02", "Mousse de Maracujá", new BigDecimal("11.00"), 3, LocalDate.now().plusDays(3));

            Combo c01 = new Combo("C01", "Combo Feijoada", new BigDecimal("0"), new BigDecimal("10"));
            c01.adicionarItem(p01, 1);
            c01.adicionarItem(b01, 1);

            Combo c02 = new Combo("C02", "Combo Baião sem Álcool", new BigDecimal("0"), new BigDecimal("15"));
            c02.adicionarItem(p03, 1);
            c02.adicionarItem(b03, 1);
            c02.adicionarItem(s01, 1);

            cs.incluir(p01);
            cs.incluir(p02);
            cs.incluir(p03);
            cs.incluir(p04);
            cs.incluir(b01);
            cs.incluir(b02);
            cs.incluir(b03);
            cs.incluir(b04);
            cs.incluir(s01);
            cs.incluir(s02);
            cs.incluir(c01);
            cs.incluir(c02);
        }

        // 2. CLIENTES (Adultos e menor de idade para validar bebidas alcoólicas)
        if (cls.buscar("CL01") == null) {
            cls.cadastrar(new Cliente("CL01", "João Adulto", "9999-1111", LocalDate.of(1990, 1, 1), new Endereco("Rua A", "10", "Centro", "65900-000", 3.0)));
            cls.cadastrar(new Cliente("CL02", "Pedro Menor", "9999-2222", LocalDate.of(2010, 5, 10), new Endereco("Rua B", "20", "Centro", "65900-000", 5.0)));
            cls.cadastrar(new Cliente("CL03", "Maria Silva", "9999-3333", LocalDate.of(1995, 8, 15), new Endereco("Rua C", "30", "Centro", "65900-000", 2.5)));
            cls.cadastrar(new Cliente("CL04", "Carlos Mendes", "9999-4444", LocalDate.of(1988, 3, 22), new Endereco("Rua D", "40", "Bela Vista", "65900-000", 4.0)));
            cls.cadastrar(new Cliente("CL05", "Fernanda Lima", "9999-5555", LocalDate.of(1998, 11, 30), new Endereco("Av. Principal", "50", "Jardim", "65900-000", 6.5)));
            cls.cadastrar(new Cliente("CL06", "Roberto Alves", "9999-6666", LocalDate.of(1985, 7, 12), new Endereco("Travessa da Paz", "60", "Cohab", "65900-000", 1.5)));
        }

        // 3. ENTREGADORES (Moto, Bicicleta e A Pé)
        if (es.disponiveisPara(20).isEmpty()) {
            es.cadastrar(new Entregador("E01", "Carlos Moto", MeioTransporte.MOTO, 3));
            es.cadastrar(new Entregador("E02", "Ana Bike", MeioTransporte.BICICLETA, 2));
            es.cadastrar(new Entregador("E03", "Marcos A Pé", MeioTransporte.A_PE, 1));
            es.cadastrar(new Entregador("E04", "Rafael Moto", MeioTransporte.MOTO, 3));
            es.cadastrar(new Entregador("E05", "Juliana Bike", MeioTransporte.BICICLETA, 2));
            es.cadastrar(new Entregador("E06", "Lucas A Pé", MeioTransporte.A_PE, 1));
        }

        // 4. CUPONS (Grava na primeira inicialização se o arquivo ainda não existir)
        if (!java.nio.file.Files.exists(java.nio.file.Paths.get("dados/cupons.json"))) {
            cupomRepo.salvar(new Cupom("BEMVINDO10", new BigDecimal("10"), LocalDate.of(2030, 12, 31), BigDecimal.ZERO, null));
            cupomRepo.salvar(new Cupom("PRATO15", new BigDecimal("15"), LocalDate.of(2030, 12, 31), new BigDecimal("40.00"), Set.of(CategoriaItem.PRATO, CategoriaItem.SOBREMESA)));
            cupomRepo.salvar(new Cupom("COMBO20", new BigDecimal("20"), LocalDate.of(2030, 12, 31), new BigDecimal("35.00"), Set.of(CategoriaItem.COMBO)));
            cupomRepo.salvar(new Cupom("VENCIDO10", new BigDecimal("10"), LocalDate.of(2020, 1, 1), BigDecimal.ZERO, null));
        }
    }
}