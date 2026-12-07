package br.edu.restaurante;

import br.edu.restaurante.exception.PersistenciaException;
import br.edu.restaurante.model.cardapio.*;
import br.edu.restaurante.model.cliente.Cliente;
import br.edu.restaurante.model.cliente.Endereco;
import br.edu.restaurante.model.entrega.Entregador;
import br.edu.restaurante.model.entrega.MeioTransporte;
import br.edu.restaurante.repository.*;
import br.edu.restaurante.service.*;
import br.edu.restaurante.ui.TelaPrincipal;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDate;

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

            seed(cardapioService, clienteService, entregadorService);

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
            JOptionPane.showMessageDialog(null, e.getMensagemUsuario(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void seed(CardapioService cs, ClienteService cls, EntregadorService es) {
        if (cs.listarDisponiveis().isEmpty()) {
            cs.incluir(new Prato("P01", "Feijoada", new BigDecimal("32.00"), 40, "Individual"));
            cs.incluir(new Bebida("B01", "Cerveja", new BigDecimal("8.00"), 350, true, 4.5));
            cs.incluir(new Sobremesa("S01", "Pudim", new BigDecimal("10.00"), 3, LocalDate.now()));
            Combo c = new Combo("C01", "Combo Feijoada", new BigDecimal("0"), new BigDecimal("10"));
            c.adicionarItem(new Prato("P01", "Feijoada", new BigDecimal("32.00"), 40, "Individual"), 1);
            c.adicionarItem(new Bebida("B01", "Cerveja", new BigDecimal("8.00"), 350, true, 4.5), 1);
            cs.incluir(c);
        }
        if (cls.buscar("CL01") == null) {
            cls.cadastrar(new Cliente("CL01", "João Adulto", "9999-1111", LocalDate.of(1990, 1, 1), new Endereco("Rua A", "10", "Centro", "65900-000", 3.0)));
            cls.cadastrar(new Cliente("CL02", "Pedro Menor", "9999-2222", LocalDate.of(2010, 5, 10), new Endereco("Rua B", "20", "Centro", "65900-000", 5.0)));
        }
        if (es.disponiveisPara(20).isEmpty()) {
            es.cadastrar(new Entregador("E01", "Carlos Moto", MeioTransporte.MOTO, 3));
            es.cadastrar(new Entregador("E02", "Ana Bike", MeioTransporte.BICICLETA, 2));
        }
    }
}