# Restauration Capillaire – Foi & Suivi

Application Android (WebView) et HTML autonome pour organiser un programme personnel de foi, d'observation et de suivi capillaire.

## Fonctionnalités intégrées
- 15 affirmations préchargées, chacune avec une illustration pédagogique individualisée et une explication de ses limites.
- Références bibliques et ressources médicales.
- Studio vocal : enregistrement, écoute, vitesse, volume et playlists.
- Journal photographique local.
- Approches complémentaires distinctes : diagnostic dermatologique, nutrition, soins du cuir chevelu, minoxidil topique et finastéride à discuter avec un professionnel.
- Stockage local IndexedDB, copies de sauvegarde internes, export/import JSON avec enregistrements audio et restauration par fusion.
- Interface responsive avec navigation latérale et navigation mobile.

## Précautions médicales
Les affirmations, la prière et les illustrations ne constituent pas un traitement démontré de l'alopécie et ne garantissent aucune repousse. Les schémas expliquent des mécanismes ou des démarches de suivi ; ils ne prouvent pas qu'une affirmation les modifie. Le diagnostic et les traitements doivent être discutés avec un professionnel de santé. Ne pas modifier un traitement prescrit sans avis médical.

## Livrables et compatibilité
- HTML autonome : index.html.
- Projet Android WebView : minSdk 29 (Android 10+).
- APK Android Release signé : version 1.0.5 / versionCode 5.
- Sources Android complètes dans l'archive de livraison.

## Compilation reproductible
Prérequis : JDK 17, Android SDK (API 35 et Build Tools), Gradle 8.9.
1. Configurer les quatre secrets GitHub Actions existants : KEYSTORE_BASE64, KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD.
2. Ne pas renommer ni remplacer les secrets de signature de l'organisation.
3. Exécuter le workflow .github/workflows/android-release.yml.
4. Le workflow vérifie l'identité du HTML standalone et de l'asset WebView, la syntaxe JavaScript, les 15 illustrations et fonctionnalités sources, la compilation, le minSdk 29 et la signature.

## État AppForge V3
Le code de cette branche doit encore être relié au Worker AppForge V3 pour l'écran d'activation, l'essai de 7 jours, la tolérance hors ligne de 48 heures et le mode consultation seule après expiration. Le productId prévu est CAPILLAIRE, mais son enregistrement côté Worker reste une étape préalable. Aucun essai ni état de licence n'est simulé dans cette version tant que le Worker ne confirme pas la configuration.

## Confidentialité
Les photos, enregistrements et données de suivi sont conservés localement par défaut. Les sauvegardes externes sont déclenchées par l'utilisateur. Ne jamais publier de keystore, mot de passe, jeton ou secret dans le dépôt.