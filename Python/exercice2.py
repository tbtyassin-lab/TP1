# Etape 1 : declaration et affichage avec types
entier = 32
decimal = 12.75
texte = "SD-RCC"
booleen = True
print(entier, type(entier), decimal, type(decimal), texte, type(texte), booleen, type(booleen))

# Etape 2 : reaffectation d'une chaine (typage dynamique)
entier = "trente-deux"
print("Apres reaffectation :", entier, type(entier))

# Etape 3 : divisions et modulo
print("7 / 2 =", 7 / 2)
print("7.0 / 2 =", 7.0 / 2)
print("7 // 2 =", 7 // 2)
print("7 % 2 =", 7 % 2)

# Etape 4 : addition au plus grand entier 32 bits (precision arbitraire en Python)
max_int = 2147483647
print("2147483647 + 1 =", max_int + 1)

# Etape 5 : affichage des booleens
print("Booleen :", booleen, "| Inverse :", not booleen)
