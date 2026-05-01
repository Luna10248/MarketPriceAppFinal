#  MarketPrice Lushi - Lubumbashi

**MarketPrice Lushi** est une application Android moderne conçue pour aider les ménages de Lubumbashi (RDC) à relever et comparer les prix des produits de première nécessité. L'objectif est de renforcer le pouvoir d'achat en offrant une transparence totale sur les prix pratiqués dans les différents points de vente de la ville.

## Fonctionnalités Principales

-  **Liste des Produits** : Visualisation claire des articles avec photos, prix, boutiques et localisations.
-  **Recherche & Filtrage** : Recherche instantanée et tri par prix (croissant/décroissant) ou par ordre alphabétique.
-  **Comparateur Intelligent** : Regroupement automatique des produits identiques pour identifier l'offre la moins chère en un coup d'œil.
-  **Détails Complets** : Informations détaillées incluant le poids, la date d'expiration et la commune.
-  **Contribution Communautaire** : Possibilité d'ajouter ou de modifier des prix pour maintenir la base de données à jour.
-  **Synchronisation Temps Réel** : Données hébergées sur le cloud pour un accès instantané partout.

## 🛠 Stack Technique

- **Langage** : Kotlin
- **Interface** : Jetpack Compose (Material Design 3)
- **Architecture** : MVVM (Model-View-ViewModel)
- **Backend** : Supabase (PostgreSQL & Storage)
- **Gestion d'images** : Coil
- **Asynchronisme** : Kotlin Coroutines & Flow

## Aperçu de l'application

| Liste des produits | Comparateur | Détails |
|-------|-------|-------|
| ![Capture 1](screenshots/screen1.png) | ![Capture 2](screenshots/screen2.png) | ![Capture 3](screenshots/screen3.png) |

*(Note : Remplacez les liens ci-dessus par vos propres captures d'écran après les avoir ajoutées au dépôt)*

## Installation et Compilation

Pour compiler et tester l'application localement :

1. **Cloner le dépôt** :
   ```bash
   git clone https://github.com/VOTRE_NOM_UTILISATEUR/MarketPriceAppFinal.git
   ```
2. **Ouvrir le projet** :
   Lancez **Android Studio** et ouvrez le dossier du projet.
3. **Configuration** :
   Assurez-vous d'avoir les clés API Supabase configurées dans le fichier `SupabaseClient.kt`.
4. **Lancer l'application** :
   Connectez un appareil physique ou utilisez un émulateur (API 24 minimum) et cliquez sur **Run**.

---
##  Vidéo de Présentation
[Cliquez ici pour voir la vidéo de présentation](https://drive.google.com/file/d/1RXjbeAk0P9EgMQQgs_zg8kRBF7qNhNRm/view?usp=sharing)

---
Développé avec amour pour la ville de Lubumbashi.
