package br.edu.restaurante.service;

import br.edu.restaurante.exception.*;
import br.edu.restaurante.model.cardapio.CardapioItem;
import br.edu.restaurante.model.cliente.Cliente;
import br.edu.restaurante.model.cupom.Cupom;
import br.edu.restaurante.model.entrega.Entregador;
import br.edu.restaurante.model.pagamento.Pagamento;
import br.edu.restaurante.model.pedido.Pedido;
import br.edu.restaurante.repository.CupomRepository;
import br.edu.restaurante.repository.PedidoRepository;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PedidoService {
    private final CardapioService cardapioService;
    private final EntregadorService entregadorService;
    private final PedidoRepository pedidoRepo;
    private final CupomRepository cupomRepo;

    public PedidoService(CardapioService cs, EntregadorService es, PedidoRepository pr, CupomRepository cr) {
        this.cardapioService = cs; this.entregadorService = es; this.pedidoRepo = pr; this.cupomRepo = cr;
    }
    public Pedido criarPedido(Cliente cliente) { return new Pedido(pedidoRepo.proximoNumero(), cliente); }
    public void adicionarItem(Pedido pedido, String codigo, int qtd) throws RegraNegocioException {
        CardapioItem item = cardapioService.buscar(codigo);
        if (item == null) throw new ItemIndisponivelException("Item não encontrado.");
        pedido.adicionarItem(item, qtd);
    }
    public void aplicarCupom(Pedido pedido, String codigo) throws CupomInvalidoException {
        Cupom c = cupomRepo.buscarPorId(codigo);
        if (c == null) throw new CupomInvalidoException("Cupom inexistente.");
        if (!c.isValido(LocalDate.now())) throw new CupomInvalidoException("Cupom vencido.");
        pedido.setCupom(c);
    }
    public void finalizar(Pedido pedido, Pagamento pagamento, BigDecimal valorPago) throws RegraNegocioException {
        pagamento.setValorPago(valorPago);
        BigDecimal total = pedido.total();
        BigDecimal cobrado = pagamento.valorCobrado(total);
        pagamento.validar(cobrado, pedido);
        pedido.setPagamento(pagamento);
        pedidoRepo.salvar(pedido);
    }
    public void avancar(Pedido pedido) { pedido.avancarStatus(); pedidoRepo.salvar(pedido); }
    public Entregador atribuirEntregador(Pedido pedido) throws RegraNegocioException {
        double km = pedido.getCliente().getEndereco().getDistanciaKm();
        Entregador e = entregadorService.disponiveisPara(km).stream().findFirst()
                .orElseThrow(() -> new EnderecoForaDeAreaException("Nenhum entregador disponível."));
        e.assumir(pedido); pedidoRepo.salvar(pedido); return e;
    }
    public void cancelar(Pedido pedido) throws CancelamentoNaoPermitidoException {
        pedido.cancelar(); pedidoRepo.salvar(pedido);
    }
}