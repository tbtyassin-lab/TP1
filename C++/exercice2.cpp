#include <iostream>
#include <string>

int main() {
    // Etape 1 : variables elementaires
    int entier = 32;
    double decimal = 12.75;
    std::string texte = "SD-RCC";
    bool booleen = true;
    std::cout << entier << " " << decimal << " " << texte << " " << booleen << std::endl;

    // Etape 2 : typage statique (erreur de compilation si decommentee)
    // entier = "trente-deux"; // Erreur compilation : invalid conversion from 'const char*' to 'int'

    // Etape 3 : divisions et modulo
    std::cout << "7 / 2 = " << (7 / 2) << std::endl;
    std::cout << "7.0 / 2 = " << (7.0 / 2) << std::endl;
    std::cout << "7 % 2 = " << (7 % 2) << std::endl;

    // Etape 4 : depassement 32 bits (int) vs 64 bits (long long)
    int maxInt = 2147483647;
    int debordement = maxInt + 1; // Comportement indefini (UB) en C++ pour int signe
    std::cout << "int 2147483647 + 1 = " << debordement << std::endl;
    long long maxLong = 2147483647LL;
    std::cout << "long long 2147483647 + 1 = " << (maxLong + 1) << std::endl;

    // Etape 5 : affichage booleen sans et avec std::boolalpha
    std::cout << "Sans boolalpha : " << booleen << std::endl;
    std::cout << std::boolalpha << "Avec boolalpha : " << booleen << std::noboolalpha << std::endl;

    return 0;
}

