
Bugs détectés dans le code original

Exercice 1 - Palindrome
- Ligne `j++; i--;` doit être `i++; j--;` (boucle infinie ou crash)

Exercice 2 - Anagram
- `for (int i = 0; i <= s1.length(); i++)` → doit être `i < s1.length()`

Exercice 3 - BinarySearch
- `while (low < high)` → doit être `while (low <= high)`

Exercice 5 - RomanNumeral
- `for (int i = 0; i <= symbols.length; i++)` → `i < symbols.length`
- `while (n > values[i])` → `while (n >= values[i])`

Exercice 6 - FizzBuzz
- `if (n <= 1)` → doit être `if (n < 1)` (le nombre 1 doit renvoyer "1")

J’ai créé les fichiers de corrigés