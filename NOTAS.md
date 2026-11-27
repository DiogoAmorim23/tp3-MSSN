# TPC3 - Exercicios feitos

Exercicios escolhidos: A1, B1, C1, D3 e (exercicio livre) A3.

## Como correr

Java (Processing), a partir da pasta do projeto:

    javac -encoding UTF-8 -cp "lib/core-4.5.6.jar" -d bin src/setup/*.java src/tools/*.java src/fractals/*.java src/chaos/*.java
    java -cp "lib/core-4.5.6.jar;bin" setup.ProcessingSetup

Para escolher a app, comentar/descomentar a linha certa no main do ProcessingSetup.java.

Python (pasta python):

    python A1_orbitas_logistica.py
    python A3_efeito_borboleta.py
    python D3_orbitas_z.py

## A1 - Funcao logistica (python/A1_orbitas_logistica.py)

Os valores de r foram encontrados com o diagrama de bifurcacao (bifurcation_diagram.py),
fazendo zoom nas zonas certas. O script desenha a trajetoria de cada caso (x0 = 0.2)
e confirma o periodo depois de 5000 iteracoes.

| Caso | r |
|---|---|
| a) ponto fixo = 0 | 0.8 |
| b) ponto fixo diferente de 0 | 2.8 (x tende para 1 - 1/r = 0.643) |
| c) periodo 2 | 3.2 |
| d) periodo 4 | 3.5 |
| e) periodo 8 | 3.56 |
| f) periodo 3 | 3.83 |
| g) periodo 5 | 3.74 |
| h) periodo 6 | 3.845 |
| i) caos | 3.9 |

Para r < 1 a populacao morre (x vai para 0). Entre 1 e 3 vai para um ponto fixo.
A partir de r = 3 o periodo vai duplicando (2, 4, 8, ...) ate aparecer o caos perto de r = 3.57.
Dentro da zona caotica existem "janelas" com periodo, como a de periodo 3 (r perto de 3.83),
a de periodo 5 (r perto de 3.74) e a de periodo 6 (r perto de 3.845, duplicacao da de periodo 3).

## A3 - Efeito borboleta (python/A3_efeito_borboleta.py)

O efeito borboleta quer dizer que num sistema caotico uma diferenca muito pequena nas
condicoes iniciais acaba por dar resultados completamente diferentes ao fim de algum tempo.
O nome vem da ideia de que o bater de asas de uma borboleta podia mudar o tempo noutro lado do mundo.

No script usamos r = 4 e duas condicoes iniciais: 0.2 e 0.2000001 (diferenca de 0.0000001).
No inicio as duas trajetorias sao iguais, mas a diferenca vai crescendo (no grafico em escala
logaritmica cresce quase em linha reta, ou seja, de forma exponencial) e por volta da iteracao 20
as trajetorias ja nao tem nada a ver uma com a outra. Isto mostra que, no caos, nao da para
prever o futuro a longo prazo, mesmo sendo a equacao simples e deterministica.

## B1 - Jogo do Caos (src/chaos/ChaosGameApp.java)

Os vertices A, B e C estao em coordenadas do mundo (usando a classe SubPlot).
O ponto inicial e o centro do triangulo. Em cada frame sorteiam-se 500 vertices e o ponto
vai para o meio entre ele e o vertice sorteado. Cada ponto e pintado com a cor do vertice
sorteado (vermelho = A, verde = B, azul = C). A tecla r reinicia.

Resultado: apesar de os vertices serem escolhidos ao acaso, aparece sempre o Triangulo de
Sierpinski. Os pontos de cada cor ficam no sub-triangulo do vertice correspondente,
porque andar metade do caminho para um vertice leva sempre o ponto para o triangulo
mais pequeno desse vertice. O meio nunca e pintado. Os primeiros 20 pontos nao sao pintados
porque ainda nao chegaram ao atrator.

## C1 - L-Systems (src/fractals/LSystemFractaisApp.java)

Usa as classes LSystem, Rule e Turtle feitas na aula. Tecla 1 = Koch, tecla 2 = Sierpinski,
clique do rato = proxima geracao (maximo 6).

Curva de Koch:
- Axioma: F
- Regra: F -> F-F++F-F
- Angulo: 60 graus
- Cada segmento passa a ter 4 segmentos 3 vezes mais pequenos (o passo da turtle e multiplicado por 1/3).
- Dimensao fractal = log(4)/log(3) = 1.26

Triangulo de Sierpinski:
- Axioma: F-G-G
- Regras: F -> F-G+F+G-F, G -> GG
- Angulo: 120 graus
- Em cada geracao o passo da turtle e multiplicado por 1/2.
- Dimensao fractal = log(3)/log(2) = 1.58

Nota: nas classes do repositorio havia erros de escrita que nao deixavam compilar
(Strubg em vez de String, Subplot em vez de SubPlot, campo rules em vez de ruleset). Foram so corrigidos esses erros.

## D3 - Orbitas de z -> z^2 + C (python/D3_orbitas_z.py)

Comecando em z0 = 0 (como na ferramenta):

| Orbita | C | O que acontece |
|---|---|---|
| a) Divergente | 0.5 + 0.5i | o modulo de z cresce sem parar (C fora do conjunto de Mandelbrot) |
| b) Ponto fixo | 0.2 + 0.2i | z converge para 0.142 + 0.279i (C dentro do cardioide principal) |
| c) Periodica | -0.12 + 0.75i | z repete 3 valores (C dentro do bolbo de periodo 3, o "coelho de Douady") |
| d) Caotica | -1.85 | z fica limitado entre -2 e 2 mas nunca se repete |

O script desenha as orbitas para confirmar estes valores, que tambem se podem testar na ferramenta.
