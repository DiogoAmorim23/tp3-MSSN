import numpy as np
import matplotlib.pyplot as plt

# Exercicio A3 - efeito borboleta na funcao logistica
# Duas trajetorias com o mesmo r (zona caotica) e condicoes iniciais quase iguais


def logistic_map(r, x):
    # mesma funcao do ficheiro bifurcation_diagram.py
    return r * x * (1 - x)


r = 4.0
n = 60

# condicoes iniciais que so diferem na setima casa decimal
xa = [0.2]
xb = [0.2000001]

for i in range(n):
    xa.append(logistic_map(r, xa[-1]))
    xb.append(logistic_map(r, xb[-1]))

xa = np.array(xa)
xb = np.array(xb)
diferenca = np.abs(xa - xb)

fig, (ax1, ax2) = plt.subplots(2, 1, figsize=(10, 7))

ax1.plot(xa, 'b.-', label="x0 = 0.2")
ax1.plot(xb, 'r.--', label="x0 = 0.2000001")
ax1.set_title("Efeito borboleta (r = 4)")
ax1.set_xlabel("n")
ax1.set_ylabel("x")
ax1.legend()

# escala logaritmica para ver a diferenca a crescer
ax2.semilogy(diferenca, 'k.-')
ax2.set_title("Diferenca entre as duas trajetorias")
ax2.set_xlabel("n")
ax2.set_ylabel("|xa - xb|")

plt.tight_layout()
plt.show()

# mostrar a partir de que iteracao as trajetorias ficam diferentes
for i in range(len(diferenca)):
    if diferenca[i] > 0.1:
        print("As trajetorias separam-se (diferenca > 0.1) na iteracao", i)
        break
