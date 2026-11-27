import numpy as np
import matplotlib.pyplot as plt

# Exercicio D3 - orbitas de z na funcao f(z) = z^2 + C
# Comecamos sempre em z0 = 0 (como na ferramenta do enunciado)
# Este script serve para confirmar os valores de C encontrados na ferramenta


def orbita(c, n):
    # devolve a lista z0, z1, ..., z_n
    zs = [0]
    z = 0
    for i in range(n):
        z = z * z + c
        zs.append(z)
        if abs(z) > 10:  # ja divergiu, nao vale a pena continuar
            break
    return np.array(zs)


# casos pedidos: (nome, valor de C)
casos = [
    ("a) divergente", 0.5 + 0.5j),
    ("b) ponto fixo", 0.2 + 0.2j),
    ("c) periodica (periodo 3)", -0.12 + 0.75j),
    ("d) caotica", -1.85 + 0j),
]

n = 200

fig, axs = plt.subplots(2, 2, figsize=(10, 9))
axs = axs.flatten()

for i in range(len(casos)):
    nome, c = casos[i]
    zs = orbita(c, n)

    print(nome, " C =", c)
    print("   ultimos valores:", np.round(zs[-4:], 4))

    axs[i].plot(zs.real, zs.imag, '.-', markersize=4, linewidth=0.5)
    axs[i].plot(0, 0, 'go')  # z0
    axs[i].set_title(nome + "   C = " + str(c))
    axs[i].set_xlabel("Re(z)")
    axs[i].set_ylabel("Im(z)")
    axs[i].set_xlim(-2.5, 2.5)
    axs[i].set_ylim(-2.5, 2.5)
    axs[i].set_aspect('equal')

plt.tight_layout()
plt.show()
