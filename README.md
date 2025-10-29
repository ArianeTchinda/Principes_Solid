# INF4067 - Application des Principes SOLID en Java

Ce projet contient les **implémentations des cinq principes SOLID** étudiés en cours d’INF4067 :
1. **S**ingle Responsibility Principle (SRP)
2. **O**pen/Closed Principle (OCP)
3. **L**iskov Substitution Principle (LSP)
4. **I**nterface Segregation Principle (ISP)
5. **D**ependency Inversion Principle (DIP)

Chaque principe est illustré par deux versions :
-  **Mauvaise version** : code qui ne respecte pas le principe.
-  **Version corrigée** : code refactoré selon le principe SOLID correspondant.

---

## Structure du projet

le dossier INF4067 contient deux sous dossiers dans le src : mauvaiseversion( avec a l'intérieur tous les principes) et versioncorigée ( avec a l'intérieur tous les principes)

Chaque dossier contient :
- Les classes Java (`.java`)
- Un fichier `Main.java` pour exécuter et tester la version correspondante.



 ## Compilation
Depuis la racine du projet :
```bash
javac inf4067/MauvaiseVersion/**/**/*.java
javac inf4067/VersionCorrigee/**/**/*.java
