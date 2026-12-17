# Camada

Editor de imagem no navegador, no estilo do Photoshop. É um arquivo HTML único, sem build e sem servidor: abra o `index.html` no navegador ou hospede no GitHub Pages.

## Recursos

- **Remover fundo** automático, com tolerância e suavização da borda ajustáveis e prévia ao vivo
- **Restaurar**: pincel que traz de volta os pixels originais, pra refinar o recorte
- **Camadas**: visibilidade, opacidade, 16 modos de mesclagem, renomear, reordenar arrastando, duplicar, mesclar e achatar
- **Separar objetos em camadas**: cada objeto isolado por transparência vira uma camada
- **Seleção**: laço à mão livre, varinha mágica, inverter, apagar, seleção → nova camada
- **Ferramentas**: pincel, borracha, balde de tinta, texto, conta-gotas, mover, mão
- **Abrir**: PNG, JPG, WebP e PSD (com camadas), por arquivo, arrastar e soltar, ou colar (Ctrl+V)
- **Exportar**: PNG transparente, JPG, PSD com camadas, ou só a camada ativa
- Desfazer/refazer (30 passos), zoom com pinça ou Ctrl + roda

## Atalhos

| Tecla | Ação |
|---|---|
| V B E R | Mover, Pincel, Borracha, Restaurar |
| L W G | Laço, Varinha mágica, Balde |
| T I H | Texto, Conta-gotas, Mão |
| `[` `]` | Diminuir / aumentar o pincel |
| Espaço | Mão temporária |
| Ctrl+Z / Ctrl+Shift+Z | Desfazer / refazer |
| Ctrl+A / Ctrl+D / Ctrl+Shift+I | Selecionar tudo / desmarcar / inverter |
| Delete | Apagar seleção |
| Ctrl+J | Seleção → nova camada |
| Ctrl+0 / Ctrl+1 | Ajustar à tela / 100% |
| Ctrl+O / Ctrl+S | Abrir / exportar PNG |

## Limitações

A remoção de fundo usa a cor da borda da imagem (k-means + preenchimento por inundação), não IA. Funciona muito bem em fundo liso; em fundo complexo, refine com a Borracha e o Restaurar.

## Dependências

- [ag-psd](https://github.com/Agamnentzar/ag-psd) 34.2.3 (via jsDelivr, carregado só ao abrir ou exportar PSD)
- Fonte Geist (Google Fonts)

Tudo roda localmente no navegador; nenhuma imagem é enviada para servidor.
