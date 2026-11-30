import com.sun.jna.Library;
import com.sun.jna.Native;
import java.util.Scanner;
import java.nio.file.*;

public class Main {

    // Interface que representa a DLL, usando JNA
    public interface ImpressoraDLL extends Library {
        ImpressoraDLL INSTANCE = (ImpressoraDLL) Native.load(
                Paths.get("E1_Impressora01.dll").toAbsolutePath().toString(), ImpressoraDLL.class); // DLL na raiz do projeto

        int AbreConexaoImpressora(int tipo, String modelo, String conexao, int param);

        int FechaConexaoImpressora();

        int ImpressaoTexto(String dados, int posicao, int estilo, int tamanho);

        int Corte(int avanco);

        int ImpressaoQRCode(String dados, int tamanho, int nivelCorrecao);

        int ImpressaoCodigoBarras(int tipo, String dados, int altura, int largura, int HRI);

        int AvancaPapel(int linhas);

        int StatusImpressora(int param);

        int AbreGavetaElgin(int pino, int ti, int tf);

        int AbreGaveta(int pino, int ti, int tf);

        int SinalSonoro(int qtd, int tempoInicio, int tempoFim);

        int ModoPagina();

        int LimpaBufferModoPagina();

        int ImprimeModoPagina();

        int ModoPadrao();

        int PosicaoImpressaoHorizontal(int posicao);

        int PosicaoImpressaoVertical(int posicao);

        int ImprimeXMLSAT(String dados, int param);

        int ImprimeXMLCancelamentoSAT(String dados, String assQRCode, int param);
    }

    private static boolean conexaoAberta = false;
    private static int tipo;
    private static String modelo;
    private static String conexao;
    private static int parametro;
    private static final Scanner scanner = new Scanner(System.in); // Scanner estático e final

    // Função para capturar entradas do usuário
    private static String capturarEntrada(String mensagem) {
        System.out.println(mensagem);
        return scanner.nextLine();

    }


    // Função para configurar conexão
    public static void configurarConexao() {
        System.out.println("Digite o tipo: ");
        tipo = scanner.nextInt();

        System.out.println("Digite o modelo: ");
        modelo = scanner.next();

        System.out.println("Digite a conexao: ");
        conexao = scanner.next();

        System.out.println("Digite o parametro");
        parametro = scanner.nextInt();

        System.out.println("Dados armazenados com sucesso");

    }

    public static boolean fazerlogin() {
        String usuario1 = "teste";
        String senha1 = "1234";

        for (int tentativa = 2; tentativa >= 0; tentativa--) {
            System.out.println("Digite seu usuario: ");
            String usuario2 = scanner.nextLine();
            System.out.println("Digite sua senha: ");
            String senha2 = scanner.nextLine();

            if (usuario2.equals(usuario1) && senha2.equals(senha1)) {

                System.out.println("Login realizado com sucesso");
                return true;
            } else {
                System.out.println("Usuario ou senha incorretos. Restam " + tentativa + " tentativas");

            }
        }
        System.out.println("Numero de tentativas excedido. Tente novamente mais tarde.");
        return false;
    }


    public static void abrirConexao() {
        // Função para abrir a conexão com a impressora
        if (!conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.AbreConexaoImpressora(tipo, modelo, conexao, parametro);
            if (retorno == 0) {
                conexaoAberta = true;
                System.out.println("Conexão aberta com sucesso.");
            } else {
                System.out.println("Erro ao abrir conexão. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Conexão já está aberta.");
        }
    }


    public static void FechaConexaoImpressora() {
        if (conexaoAberta == false) {
            System.out.println("Conexão fechada com sucesso");
        } else {
            System.out.println("Erro ao fechar conexão");
        }
    }

    public static void impressaoTexto() {
        if (conexaoAberta == true) {
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoTexto("Teste", 1, 4, 0);
            if (retorno > 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            FechaConexaoImpressora();
            System.out.println("Nao existe uma comunicaçao em aberta.");
        }
    }

    public static void impressaoQRCode() {
        if (conexaoAberta == true) {
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoQRCode("teste", 6, 4);
            if (retorno == 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Nao existe uma comunicaçao em aberta.");
        }

    }

    public static void exibirMenu() {
        System.out.println("\n*************************************************");
        System.out.println("**************** MENU IMPRESSORA *******************");
        System.out.println("*************************************************\n");

        System.out.println("1  - Configurar Conexao");
        System.out.println("2  - Abrir Conexao");
        System.out.println("3  - Fechar Conexao");
        System.out.println("4  - Imprimir Texto");
        System.out.println("5  - Imprimir QRCODE");
        System.out.println("6  - Imprimir Codigo de Barras");
        System.out.println("7  - Imprimir XML SAT");
        System.out.println("8  - Imprimir XML de cancelamento SAT");
        System.out.println("9  - Abrir Gaveta");
        System.out.println("10  - Sinal Sonoro");
        System.out.println("11  - Avançar Papel");
        System.out.println("0  - Sair");

    }

    public static void ImpressaoCodigoBarras() {
        if (conexaoAberta == true) {
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoCodigoBarras(8, "{A12345678912", 100, 2, 3);
            if (retorno == 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Não existe uma conexão em aberta.");
        }
    }

    public static void ImprimeXMLSAT() {
        if (conexaoAberta == true) {
            int retorno = ImpressoraDLL.INSTANCE.ImprimeXMLSAT("path=C://Users//sena_cunha//Downloads//drive-download-20261116T221225Z-1-001//impressora//XMLSAT.xml", 0);
            if (retorno == 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Não existe uma conexão em aberta.");
        }
    }

    public static void ImprimeXMLCancelamentoSAT(){

        if (conexaoAberta == true) {
            String ASS_QRCODE = "Q5DLkpdRijIRGY6YSSNsTWK1TztHL1vD0V1Jc4spo/CEUqICEb9SFy82ym8EhBRZjbh3btsZhF+sjHqEMR159i4agru9x6KsepK/q0E2e5xlU5cv3m1woYfgHyOkWDNcSdMsS6bBh2Bpq6s89yJ9Q6qh/J8YHi306ce9Tqb/drKvN2XdE5noRSS32TAWuaQEVd7u+TrvXlOQsE3fHR1D5f1saUwQLPSdIv01NF6Ny7jZwjCwv1uNDgGZONJdlTJ6p0ccqnZvuE70aHOI09elpjEO6Cd+orI7XHHrFCwhFhAcbalc+ZfO5b/+vkyAHS6CYVFCDtYR9Hi5qgdk31v23w==";
            int retorno = ImpressoraDLL.INSTANCE.ImprimeXMLCancelamentoSAT("path=CANC_SAT.xml", ASS_QRCODE, 0);
            if (retorno == 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Não existe uma conexão em aberta.");
        }
    }

    public static void AbreGaveta(){
        if (conexaoAberta == true) {
            int retorno = ImpressoraDLL.INSTANCE.AbreGaveta(1, 5, 0);
            if (retorno == 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Não existe uma conexão em aberta.");
        }
    }

    public static void SinalSonoro(){
        System.out.println("Quantos bips?");
        int quantidade = scanner.nextInt();

        if (!conexaoAberta) {
            System.out.println("Conexão fechada. Abra a conexão antes (opção 2).");
            return;
        }
        int retorno = ImpressoraDLL.INSTANCE.SinalSonoro(quantidade, 5, 5);
        if (retorno == 0) {
            System.out.println("Bip!");
        } else {
            System.out.println("Erro no sinal sonoro. Código: " + retorno);
        }
    }

    public static void AvancaPapel(){
        if (conexaoAberta == true) {
            int retorno = ImpressoraDLL.INSTANCE.AvancaPapel(5);
            if (retorno == 0) {
                ImpressoraDLL.INSTANCE.Corte(5);
                System.out.println("impressao realizada com sucesso.");
            } else {
                System.out.println("Erro ao abrir imprimir. Código de erro: " + retorno);
            }
        } else {
            System.out.println("Não existe uma conexão em aberta.");
        }
    }


    public static void main(String[] args) throws java.io.IOException {
        if(fazerlogin()) {

            while (true) {

                exibirMenu();
                String escolha = capturarEntrada("\nDigite a opção desejada: ");

                if (escolha.equals("0")) {
                    FechaConexaoImpressora();
                    System.out.println("Programa encerrado.");
                    break;
                } else if (escolha.equals("1")) {
                    configurarConexao();
                } else if (escolha.equals("2")) {
                    abrirConexao();
                } else if (escolha.equals("3")) {
                    FechaConexaoImpressora();
                } else if (escolha.equals("4")) {
                    impressaoTexto();
                } else if (escolha.equals("5")) {
                    impressaoQRCode();
                } else if (escolha.equals("6")) {
                    ImpressaoCodigoBarras();
                } else if (escolha.equals("7")) {
                    ImprimeXMLSAT();
                } else if (escolha.equals("8")) {
                    ImprimeXMLCancelamentoSAT();
                } else if (escolha.equals("9")) {
                    AbreGaveta();
                } else if (escolha.equals("10")) {
                    SinalSonoro();
                } else if (escolha.equals("11")) {
                    AvancaPapel();
                }


            }
        }
        scanner.close(); // Fecha o scanner ao final do programa
    }
}