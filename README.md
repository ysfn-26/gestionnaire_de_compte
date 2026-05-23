# Gestionnaire de Compte Bancaire 🏦

Projet Java d'apprentissage modélisant un système de gestion bancaire simple pour mettre en pratique les concepts fondamentaux de la programmation orientée objet (POO), en particulier l'**héritage**, l'**encapsulation** et l'**accès aux attributs**.

## 🚀 Architecture du Projet

Le projet applique le concept d'héritage à travers une structure simplifiée sans packages, où toutes les classes se situent directement dans le répertoire des sources :

- **`BankAccount`** : Classe parente principale qui encapsule les attributs communs à tous les comptes (`account` pour le numéro de compte et `balance` pour le solde).
- **`CheckingAccount`** : Classe fille représentant un compte courant doté d'une limite de découvert autorisé (`limit`).
- **`SavingsAccount`** : Classe fille représentant un compte d'épargne avec un taux d'intérêt (`interestRate`).
- **`COD`** (Certificat de Dépôt) : Classe fille représentant un dépôt à terme bloqué sur une durée spécifique en mois (`durationMonths`).
- **`Main`** : Point d'entrée de l'application servant à instancier les objets et valider le bon fonctionnement du code.

## 📦 Importation et Exécution

### Depuis un IDE (IntelliJ IDEA, Eclipse, VS Code)
1. Clonez ce dépôt GitHub sur votre machine locale.
2. Ouvrez votre IDE et sélectionnez **"Ouvrir"** ou **"Importer un projet"**.
3. Choisissez le dossier racine `gestionnaire-de-compte`.
4. Accédez au fichier `src/Main.java`, faites un clic droit et sélectionnez **"Run 'Main'"**.

### Depuis le Terminal
Naviguez directement dans le dossier `src/` de votre projet, puis exécutez les lignes suivantes :

```bash
# Compilation de toutes les classes Java simultanément
javac *.java

# Exécution de l'application
java Main
