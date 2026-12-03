package lojamusica;

import lojamusica.enums.TipoServico;
import lojamusica.exception.DadosInvalidosException;
import lojamusica.exception.EstoqueInsuficienteException;
import lojamusica.model.Bateria;
import lojamusica.model.Chamado;
import lojamusica.model.Compra;
import lojamusica.model.Contrabaixo;
import lojamusica.model.Guitarra;
import lojamusica.model.Instrumento;
import lojamusica.model.Usuario;
import lojamusica.model.Violao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final List<Instrumento> catalogo = criarCatalogo();
    private static final List<Chamado> chamados = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("       LOJA DE INSTRUMENTOS");
        System.out.println("=================================");

        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> listarInstrumentos();
                case 2 -> realizarCompra();
                case 3 -> solicitarServico();
                case 4 -> listarChamados();
                case 0 -> System.out.println("Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Listar instrumentos");
        System.out.println("2 - Realizar compra");
        System.out.println("3 - Solicitar serviço de luthieria");
        System.out.println("4 - Listar chamados");
        System.out.println("0 - Sair");
    }

    private static void listarInstrumentos() {
        System.out.println("\n--- CATÁLOGO ---");
        for (int i = 0; i < catalogo.size(); i++) {
            Instrumento instrumento = catalogo.get(i);
            System.out.printf(Locale.forLanguageTag("pt-BR"), "%d - %s | %s | R$ %.2f | Estoque: %d%n",
                    i + 1, instrumento.getNome(), instrumento.getMarca(), instrumento.getPreco(),
                    instrumento.getQtdEstoque());
            System.out.println("    " + instrumento.getDetalhes());
        }
    }

    private static void realizarCompra() {
        System.out.println("\n--- NOVA COMPRA ---");
        Usuario cliente = lerCliente();
        if (cliente == null) return;

        Compra compra = new Compra(cliente);
        listarInstrumentos();
        while (true) {
            int opcao = lerInt("Digite o número do instrumento (0 para finalizar): ");
            if (opcao == 0) break;
            Instrumento instrumento = buscarInstrumento(opcao);
            if (instrumento == null) {
                System.out.println("Instrumento não encontrado.");
                continue;
            }
            int quantidade = lerInt("Quantidade: ");
            try {
                compra.adicionarItem(instrumento, quantidade);
                System.out.println("Item adicionado ao carrinho.");
            } catch (EstoqueInsuficienteException | IllegalArgumentException | DadosInvalidosException e) {
                System.out.println("Não foi possível adicionar: " + e.getMessage());
            }
        }

        if (compra.isVazia()) {
            System.out.println("Compra cancelada: nenhum item foi selecionado.");
            return;
        }

        System.out.printf(Locale.forLanguageTag("pt-BR"), "Total da compra: R$ %.2f%n", compra.calcularTotal());
        if (!confirmar("Confirmar compra? (s/n): ")) {
            System.out.println("Compra cancelada.");
            return;
        }

        // Confere todos os itens antes de baixar qualquer quantidade do estoque.
        for (var item : compra.getItens()) {
            if (item.getQuantidade() > item.getInstrumento().getQtdEstoque()) {
                System.out.println("Compra não concluída: estoque insuficiente para "
                        + item.getInstrumento().getNome() + ".");
                return;
            }
        }
        try {
            for (var item : compra.getItens()) {
                item.getInstrumento().baixarEstoque(item.getQuantidade());
            }
            System.out.println("Compra realizada com sucesso para " + cliente.getNome() + ".");
        } catch (EstoqueInsuficienteException e) {
            System.out.println("Não foi possível concluir a compra: " + e.getMessage());
        }
    }

    private static void solicitarServico() {
        System.out.println("\n--- SOLICITAR SERVIÇO ---");
        Usuario cliente = lerCliente();
        if (cliente == null) return;

        System.out.println("Tipo de serviço:");
        TipoServico[] tipos = TipoServico.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.printf("%d - %s%n", i + 1, tipos[i]);
        }
        int escolhaTipo = lerInt("Escolha: ");
        if (escolhaTipo < 1 || escolhaTipo > tipos.length) {
            System.out.println("Tipo de serviço inválido.");
            return;
        }

        String descricao = lerTexto("Descreva o serviço: ");
        int escolhaInstrumento = lerInt("Número do instrumento do catálogo (0 se é do cliente): ");
        Instrumento instrumento = null;
        String instrumentoCliente = null;
        if (escolhaInstrumento == 0) {
            instrumentoCliente = lerTexto("Qual é o instrumento do cliente? ");
        } else {
            instrumento = buscarInstrumento(escolhaInstrumento);
            if (instrumento == null) {
                System.out.println("Instrumento não encontrado.");
                return;
            }
        }

        try {
            Chamado chamado = new Chamado(cliente, null, tipos[escolhaTipo - 1], descricao, null);
            chamado.setInstrumento(instrumento);
            chamado.setInstrumentoCliente(instrumentoCliente);
            chamado.validar();
            chamados.add(chamado);
            System.out.println("Chamado registrado com sucesso. Status: " + chamado.getStatus());
        } catch (IllegalArgumentException | DadosInvalidosException e) {
            System.out.println("Não foi possível registrar o chamado: " + e.getMessage());
        }
    }

    private static void listarChamados() {
        System.out.println("\n--- CHAMADOS ---");
        if (chamados.isEmpty()) {
            System.out.println("Nenhum chamado cadastrado.");
            return;
        }
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        for (int i = 0; i < chamados.size(); i++) {
            Chamado chamado = chamados.get(i);
            String nomeInstrumento = chamado.getInstrumento() != null
                    ? chamado.getInstrumento().getNome() : chamado.getInstrumentoCliente();
            System.out.printf("%d - %s | %s | %s | %s | %s%n", i + 1,
                    chamado.getUsuario().getNome(), chamado.getTipoServico(), nomeInstrumento,
                    chamado.getStatus(), chamado.getDataEmissao().format(formato));
            System.out.println("    " + chamado.getDescricao());
        }
    }

    private static Usuario lerCliente() {
        try {
            String nome = lerTexto("Nome: ");
            String email = lerTexto("E-mail: ");
            String cpf = lerTexto("CPF (11 dígitos): ");
            String telefone = lerTexto("Telefone: ");
            // Esta aplicação de terminal não autentica usuários; a senha é apenas um valor local.
            return new Usuario(nome, email, cpf, telefone, "acesso-local");
        } catch (IllegalArgumentException | DadosInvalidosException e) {
            System.out.println("Dados do cliente inválidos: " + e.getMessage());
            return null;
        }
    }

    private static Instrumento buscarInstrumento(int numero) {
        int indice = numero - 1;
        return indice >= 0 && indice < catalogo.size() ? catalogo.get(indice) : null;
    }

    private static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = entrada.nextLine().trim();
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private static boolean confirmar(String mensagem) {
        return lerTexto(mensagem).equalsIgnoreCase("s");
    }

    private static List<Instrumento> criarCatalogo() {
        List<Instrumento> instrumentos = new ArrayList<>();
        instrumentos.add(new Violao("Violão Folk", "Violão folk aço", "Tagima",
                new BigDecimal("1299.90"), 8, "aço", 6, "folk", true));
        instrumentos.add(new Guitarra("Guitarra Stratocaster", "Guitarra elétrica", "Squier",
                new BigDecimal("2499.00"), 5, "single coil", "SSS", 6, "tremolo"));
        instrumentos.add(new Contrabaixo("Contrabaixo Jazz Bass", "Baixo elétrico", "Tagima",
                new BigDecimal("2199.00"), 4, 4, "single coil", "JJ", "passivo", 20));
        instrumentos.add(new Bateria("Bateria acústica", "Bateria de cinco peças", "Michael",
                new BigDecimal("3599.00"), 2, "acústica", 5, "maple", "latão"));
        return instrumentos;
    }
}
