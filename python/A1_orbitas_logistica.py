
import numpy as np
import matplotlib.pyplot as plt

# Exercicio A1
# Para cada caso escolhemos um valor de r e desenhamos a trajetoria x_n
# Os valores de r foram encontrados olhando para o diagrama de bifurcacao
# (bifurcation_diagram.py), fazendo zoom nas zonas certas


def logistic_map(r, x):
    # mesma funcao do ficheiro bifurcation_diagram.py
    return r * x * (1 - x)


def trajetoria(r, x0, n):
    # devolve a lista x0, x1, ..., x_n
    xs = [x0]
    x = x0
    for i in range(n):
        x = logistic_map(r, x)
        xs.append(x)
    return np.array(xs)


def periodo(r, x0=0.2):
    # descobre o periodo da orbita depois de muitas iteracoes
    # devolve 0 se nao encontrar periodo (caos)
    xs = trajetoria(r, x0, 5000)
    ultimos = xs[-200:]
    for p in range(1, 65):
        if abs(ultimos[-1] - ultimos[-1 - p]) < 1e-6:
            return p
    return 0


# casos pedidos no enunciado: (nome, valor de r)
casos = [
    ("a) ponto fixo = 0", 0.8),
    ("b) ponto fixo != 0", 2.8),
    ("c) periodo 2", 3.2),
    ("d) periodo 4", 3.5),
    ("e) periodo 8", 3.56),
    ("f) periodo 3", 3.83),
    ("g) periodo 5", 3.74),
    ("h) periodo 6", 3.845),
    ("i) caos", 3.9),
]

x0 = 0.2
n = 100

fig, axs = plt.subplots(3, 3, figsize=(14, 9))
axs = axs.flatten()

for i in range(len(casos)):
    nome, r = casos[i]
    xs = trajetoria(r, x0, n)
    p = periodo(r, x0)

    if p == 0:
        print(nome, " r =", r, " -> sem periodo (caotico)")
    else:
        print(nome, " r =", r, " -> periodo encontrado:", p)

    axs[i].plot(xs, '.-', markersize=3)
    axs[i].set_title(nome + "   (r = " + str(r) + ")")
    axs[i].set_ylim(0, 1)
    axs[i].set_xlabel("n")
    axs[i].set_ylabel("x")

plt.tight_layout()
plt.show()
