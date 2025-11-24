//bibliotecas utilizadas
import com.sun.jna.Library;
import com.sun.jna.Native;
import java.util.Scanner;
import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;

public class Main {

    // Interface que representa a DLL, usando JNA
    public interface ImpressoraDLL extends Library {

        // Caminho completo para a DLL
        ImpressoraDLL INSTANCE = (ImpressoraDLL) Native.load(
                "C:\\Users\\garcia_victor\\Downloads\\Java-Aluno EM\\Java-Aluno EM\\E1_Impressora01.dll",
                ImpressoraDLL.class
        );

        // declaração de variáveis
        int AbreConexaoImpressora(int tipo, String modelo, String conexao, int param);
        int FechaConexaoImpressora();
        int ImpressaoTexto(String dados, int posicao, int estilo, int tamanho);
        int Corte(int avanco);
        int ImpressaoQRCode(String dados, int tamanho, int nivelCorrecao);
        int ImpressaoCodigoBarras(int tipo, String dados, int altura, int largura, int HRI);
        int AvancaPapel(int linhas);
        int StatusImpressora(int param);
        int AbreGavetaElgin();
        int AbreGaveta(int pino, int ti, int tf);
        int SinalSonoro(int qtd, int tempoInicio, int tempoFim);
        int ModoPagina();
        int LimpaBufferModoPagina();
        int ImprimeModoPagina();
        int ModoPadrao();
        int PosicaoImpressaoHorizontal(int posicao);
        int PosicaoImpressaoVertical(int posicao);
        int ImprimeXMLSAT	(String dados, int param);
        int ImprimeXMLCancelamentoSAT(String dados, String assQRCode, int param);
    }

    //variáveis de controle de conexão
    private static boolean conexaoAberta = false;
    private static int tipo;
    private static String modelo;
    private static String conexao;
    private static int parametro;
    private static final Scanner scanner = new Scanner(System.in);

    private static String capturarEntrada(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    // função de configuração de conexão com a impressora, obrigadoria para o resto do código funcionar
    public static void configurarConexao() {
        if (!conexaoAberta) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Digite o tipo de conexão (ex: 1 para USB, 2 para serial, etc.): ");
            tipo = scanner.nextInt();
            System.out.println("Digite o modelo (ex: i9.): ");
            modelo = scanner.next();
            System.out.println("Digite o tipo de conexão (ex: USB.): ");
            conexao = scanner.next();
            parametro = 0;

        }

    }

    // função que abre a conexão com a impressora, após ela ser configurada
    public static void abrirConexao() {

        //sempre que for chamar uma funçao da biblioteca, usar como abaixo (ImpressoraDLL.INSTANCE.nomeDaFuncao)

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
        }    }

    // função para fechar a conexão com a impressora
    public static void fecharConexao() {
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        } else{
            int retorno = ImpressoraDLL.INSTANCE.FechaConexaoImpressora();

            if(retorno == 0){
                System.out.println("Conexão fechada com sucesso");
            } else {
                System.out.println("Erro. Retorno " + retorno);
            }
        }
    }

    //função que imprime o testo "Teste de impressao"
    public static void imprimirTexto(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        } else{
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoTexto("Teste de impressao", 1, 4, 0);

            if(retorno != 0){
                System.out.println("Erro ao imprimir texto. Código de erro: " + retorno);
            }
        }
    }

    //função para cortar o papel impresso de forma reta
    public static void corte(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.Corte(3);

            if(retorno != 0){
                System.out.println("Erro ao cortar. Código de erro: " + retorno);
            }
        }
    }

    //função que imprime QR code
    public static void imprimirQRcode(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoQRCode("Teste de impressao", 6, 4);

            if(retorno != 0){
                System.out.println("Erro ao imprimir QR Code. Código de erro: " + retorno);
            }
        }
    }

    //função que imprime código de barras
    public static void imprimirCodigoDeBarras(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoCodigoBarras(8, "{A012345678912", 100, 2, 3);

            if(retorno != 0){
                System.out.println("Erro ao imprimir codigo de barras. Código de erro: " + retorno);
            }
        }
    }

    // função que avança o papel sempre que algo for ser impresso
    public static void avancaPapel(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.AvancaPapel(2);

            if(retorno != 0){
                System.out.println("Erro ao avancar papel. Código de erro: " + retorno);
            }
        }
    }

    //função que abre a gaveta da impressora elgin
    public static void abreGavetaElgin(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.AbreGavetaElgin();

            if(retorno != 0){
                System.out.println("Erro ao abrir gaveta Elgin. Código de erro: " + retorno);
            }
        }
    }

    //função que abre a gaveta da impressora
    public static void abreGaveta(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.AbreGaveta(1, 5, 10);

            if(retorno != 0){
                System.out.println("Erro ao abrir gaveta. Código de erro: " + retorno);
            }
        }
    }

    //função que aciona sinal sonoro da Impressora
    public static void sinalSonoro(){
        if (!conexaoAberta){
            System.out.println("Não há conexão em aberto");
        }else {
            int retorno = ImpressoraDLL.INSTANCE.SinalSonoro(4, 5, 4);

            if(retorno != 0){
                System.out.println("Erro ao acionar sinal sonoro. Código de erro: " + retorno);
            }
        }
    }

    //função que imprime o XMLSAT
    public static void impressaoXMLSAT() {
        if (!conexaoAberta) {
            System.out.println("Não há conexão em aberto");
        } else {
            String dados = "path=C:\\Users\\garcia_victor\\Downloads\\Java-Aluno EM\\Java-Aluno EM\\XMLSAT.xml";

            int retorno = ImpressoraDLL.INSTANCE.ImprimeXMLSAT(dados, 0);

            if (retorno != 0) {
                System.out.println("Erro ao imprimir XML SAT: " + retorno);
            }
        }
    }

    //função que imprime o cancelamento do XMLSAT
    public static void impressaoXMLCancelSat(){
        if (!conexaoAberta) {
            System.out.println("Não há conexão em aberto");
        } else {
            String dados = "path=C:\\Users\\garcia_victor\\Downloads\\Java-Aluno EM\\Java-Aluno EM\\CANC_SAT.xml";
            String assQRCode = "Q5DLkpdRijIRGY6YSSNsTWK1TztHL1vD0V1Jc4spo/CEUqICEb9SFy82ym8EhBRZjbh3btsZhF+sjHqEMR159i4agru9x6KsepK/q0E2e5xlU5cv3m1woYfgHyOkWDNcSdMsS6bBh2Bpq6s89yJ9Q6qh/J8YHi306ce9Tqb/drKvN2XdE5noRSS32TAWuaQEVd7u+TrvXlOQsE3fHR1D5f1saUwQLPSdIv01NF6Ny7jZwjCwv1uNDgGZONJdlTJ6p0ccqnZvuE70aHOI09elpjEO6Cd+orI7XHHrFCwhFhAcbalc+ZfO5b/+vkyAHS6CYVFCDtYR9Hi5qgdk31v23w==";

            int retorno = ImpressoraDLL.INSTANCE.ImprimeXMLCancelamentoSAT(dados, assQRCode, 0);

            if (retorno != 0) {
                System.out.println("Erro ao imprimir Cancelamento de XML SAT: " + retorno);
            }
        }
    }

    //função do menu, que é acionada enquanto o código estiver rodando
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n*************************************************");
            System.out.println("**************** MENU IMPRESSORA *******************");
            System.out.println("*************************************************\n");

            System.out.println("1  - Configurar Conexao");
            System.out.println("2  - Abrir Conexao");
            System.out.println("3  - Impressao Texto");
            System.out.println("4  - Impressao QRCode");
            System.out.println("5  - Impressao Cod Barras");
            System.out.println("6  - Impressao XML SAT");
            System.out.println("7  - Impressao XML Canc SAT");
            System.out.println("8  - Abrir Gaveta Elgin");
            System.out.println("9  - Abrir Gaveta");
            System.out.println("10  - Sinal Sonoro");
            System.out.println("0  - Fechar Conexao e Sair");



            String escolha = capturarEntrada("\nDigite a opção desejada: ");

            if (escolha.equals("0")) {
                fecharConexao();
                System.out.println("Programa encerrado.");
                break;
            }

            //switch case para todas as opções do menu
            switch (escolha) {
                case "1":
                   configurarConexao();
                   break;
                case "2":
                    abrirConexao();
                    break;
                case "3":
                    ImpressoraDLL.INSTANCE.LimpaBufferModoPagina();
                    imprimirTexto();
                    avancaPapel();
                    corte();
                    break;
                case "4":
                    imprimirQRcode();
                    avancaPapel();
                    corte();
                    break;
                case "5":
                    imprimirCodigoDeBarras();
                    avancaPapel();
                    corte();
                    break;
                case "6":
                    impressaoXMLSAT();
                    avancaPapel();
                    corte();
                    break;
                case "7":
                    impressaoXMLCancelSat();
                    avancaPapel();
                    corte();
                    break;
                case "8":
                    abreGavetaElgin();
                    break;
                case "9":
                    abreGaveta();
                    break;
                case "10":
                    sinalSonoro();
                    break;
                default:
                    System.out.println("OPÇÃO INVÁLIDA");
            }
        }

        scanner.close();
    }

    private static String lerArquivoComoString(String path) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        byte[] data = fis.readAllBytes();
        fis.close();
        return new String(data, StandardCharsets.UTF_8);
    }
}