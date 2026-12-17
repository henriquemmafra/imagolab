# ImagoLab — Imaging Studio

Editor web de imagens médicas e científicas com assistente de comandos, voltado ao ensino e à preparação de figuras.

## Abrir
https://henriquemmafra.github.io/imagolab/

## Recursos desta versão beta
- Importação local de PNG, JPEG, WebP, TIFF baseline sem compressão e DICOM monocromático (8 ou 16 bits, sem compressão).
- Ajustes reversíveis: brilho, contraste, saturação, inversão, espelhamento, rotação, suavização e recorte.
- Anotações com setas, elipses, retângulos e texto.
- Simulações visuais didáticas de vidro fosco, consolidação, derrame pleural, espessamento septal e nódulo.
- Comparação antes/depois, desfazer/refazer e montagem de figuras de dois ou quatro painéis.
- Exportação PNG e TIFF RGB de 8 bits com 300 dpi no cabeçalho.
- Caixa de comandos em português com interpretador local de intenções. Um servidor de IA próprio pode ser conectado opcionalmente; nenhum modelo generativo está embutido nesta versão.
- Processamento no próprio navegador, sem armazenamento no GitHub; limpeza ao fechar/recarregar ou após período configurável de inatividade.

## Modo ImageJ
Botão **ImageJ** (topo) ou **Publicação → Abrir no ImageJ**: roda o ImageJ 1.54u original no navegador via CheerpJ (WebAssembly). Dá TIFF 16 bits, stacks, calibração DICOM, medidas, histograma e macros. Botões: enviar original/editada, abrir arquivo, baixar TIFF, trazer de volta ao ImagoLab.

- `imagej/ij.jar`: compilado do código-fonte oficial (github.com/imagej/ImageJ, 1.54u, domínio público), bytecode Java 8.
- `imagej/bridge.jar` (fonte em `imagej/src/Bridge.java`): ponte mínima JS ↔ ImageJ.
- O motor CheerpJ vem do CDN da Leaning Technologies (precisa de internet). Licença gratuita para projeto pessoal/open-source; uso comercial exige licença deles.
- Plugins do Fiji não estão incluídos.

## Camada (editor com camadas)
Botão **Camada** (topo) ou https://henriquemmafra.github.io/imagolab/camada/ — editor estilo Photoshop: remover fundo deixando transparente, camadas (opacidade, mesclagem, reordenar), separar objetos em camadas, laço, varinha mágica, balde, pincel, borracha, restaurar, texto. Abre e exporta PSD com camadas e PNG transparente. Detalhes em `camada/README.md`.

## Implantação
GitHub Settings → Pages → Deploy from a branch → main → / (root) → Save.

O aplicativo é um único arquivo `index.html`, sem bibliotecas externas nem processo de build.

## Limites
Não é uma distribuição nem reprodução integral do ImageJ/Fiji; é um protótipo independente. DICOM comprimido, multiframe, volumes 3D e TIFF comprimido não são suportados. A simulação é ilustrativa, não gera achados radiológicos clinicamente validados. Imagens simuladas são marcadas nas exportações. Para publicação científica, use imagens de origem identificada e versões anonimizadas, e verifique as exigências específicas da revista.

## Código aberto
Este protótipo não reutiliza código do Fiji/ImageJ.