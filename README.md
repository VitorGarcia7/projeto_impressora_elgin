📌 Funcionalidades do Projeto

Este projeto fornece um menu interativo para acessar e executar as principais funções da impressora Elgin por meio da DLL de comunicação. Abaixo estão descritas todas as operações disponíveis.

1. AbreConexaoImpressora

Estabelece a comunicação com a impressora.

Recebe o tipo de conexão (USB, Serial, Ethernet), o modelo do equipamento e parâmetros adicionais.

Retorna um código indicando sucesso ou falha.

2. FechaConexaoImpressora

Encerra a sessão de comunicação aberta com a impressora.

Libera recursos utilizados.

Garante o encerramento correto do canal de comunicação.

3. ImpressaoTexto

Realiza a impressão de um texto simples.

Permite configurar alinhamento, estilo (negrito, itálico, sublinhado) e tamanho da fonte.

4. Corte

Aciona o guillotine cutter da impressora.

Pode realizar corte total ou parcial, conforme o parâmetro informado.

5. ImpressaoQRCode

Gera e imprime um QR Code.

Recebe o conteúdo, tamanho desejado e nível de correção.

Ideal para cupons NFC-e, URLs ou dados de identificação.

6. ImpressaoCodigoBarras

Imprime códigos de barras nos padrões suportados pela impressora.

Permite configurar altura, largura e opção de exibir ou não o texto HRI.

7. AvancaPapel

Avança o papel pela quantidade de linhas especificadas.

Comumente utilizado antes do corte para evitar cortes sobre texto.

8. AbreGaveta

Aciona a gaveta de dinheiro conectada à impressora.

Permite definir o pino de acionamento e o tempo do pulso elétrico.

9. SinalSonoro

Ativa o beep interno da impressora.

Suporta configuração de quantidade e duração dos bipes.

10. ImprimeXMLSAT

Imprime um documento fiscal SAT a partir de um arquivo XML.

Recebe o caminho do arquivo XML e parâmetros adicionais exigidos pela DLL.

11. ImprimeXMLCancelamentoSAT

Imprime um XML SAT de cancelamento.

Requer o caminho do XML e a assinatura do QR Code para validação.

12. Configurar Conexão

Interface para o usuário definir os parâmetros de conexão antes de abrir a impressora:

Tipo de comunicação

Modelo do equipamento

Porta ou método de conexão

13. Abrir Conexão

Realiza a chamada da DLL responsável pela abertura da comunicação.

Impede múltiplas conexões simultâneas.

14. Fechar Conexão

Finaliza a comunicação ativa com a impressora.

Evita tentativas de fechamento quando não há sessão ativa.
