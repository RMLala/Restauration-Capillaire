# Restauration Capillaire – Foi & Suivi

Application Android WebView (API 29+) et HTML autonome.

## Fonctionnalités
- 15 affirmations préchargées avec 15 illustrations pédagogiques distinctes, une légende et une explication des limites scientifiques.
- Références bibliques, ressources et contenus d'accompagnement.
- Studio vocal : enregistrement, lecture, playlists et réglages audio.
- Journal photographique local.
- Stockage local IndexedDB, copies automatiques locales, export/import JSON avec audio, restauration par fusion et chiffrement externe facultatif AES-GCM avec phrase secrète non conservée.
- Navigation hybride : menu latéral via hamburger et cinq accès mobiles principaux.
- Navigation responsive et interface AppForge Studio.

## Licence AppForge V3
- Écran obligatoire au premier lancement : « Essai gratuit de 7 jours » ou « J’ai un code de licence ».
- Appels Worker : GET /v1/config, POST /v1/trial, POST /v1/activate, POST /v1/status et POST /v1/cloud/token.
- Vérification locale de la signature ECDSA de la preuve de licence.
- PIN local à 4 chiffres, dérivé par PBKDF2 avec sel ; le code n’est jamais stocké ni envoyé. Déverrouillage biométrique natif Android lorsque disponible.
- Tolérance hors ligne de 48 heures depuis la dernière vérification valide.
- Après expiration ou au-delà de la tolérance hors ligne : consultation seule ; consultation, export et restauration locale restent disponibles.
- Identifiant produit prévu : CAPILLAIRE. Il doit être enregistré et activé dans le Worker avant de pouvoir démarrer un essai ou activer une licence.

## AppForge Cloud
- Synchronisation D1 activable explicitement par l'utilisateur ; désactivée par défaut.
- Révision et empreinte de snapshot, fusion des données et détection des conflits ; aucun écrasement silencieux.
- Photos et enregistrements audio restent locaux dans cette version. La synchronisation des pièces jointes R2 est séparée et reste désactivée/non intégrée.
- Aucun compte Cloud, e-mail, mot de passe ou jeton manuel n'est demandé.

## Contenu médical
Les affirmations, la prière et les illustrations ne constituent pas un traitement démontré de l'alopécie et ne garantissent aucune repousse. Les schémas expliquent des mécanismes ou des démarches de suivi ; ils ne prouvent pas qu'une affirmation les modifie. Le diagnostic et les traitements doivent être discutés avec un professionnel de santé. Ne pas modifier un traitement prescrit sans avis médical.

## Identité et assistance
AppForge Studio · Made in Madagascar · lalainaadclick@gmail.com

## Livrables et compatibilité
- HTML autonome : index.html.
- Projet Android WebView : minSdk 29 (Android 10+), targetSdk 35.
- APK Android Release signé : version 1.0.5 / versionCode 5.
- Sources Android API 29 incluses dans l'archive de livraison.

## Compilation
Prérequis : JDK 17 et Android SDK API 35. L’archive source de livraison inclut le Gradle Wrapper 8.9 ; lancer ./gradlew assembleDebug ou ./gradlew assembleRelease. Les quatre secrets GitHub Actions existants doivent rester inchangés : KEYSTORE_BASE64, KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD. Le workflow vérifie la synchronisation HTML, la syntaxe JavaScript, les tests de non-régression, la compilation, le package, le minSdk, la version, la signature Release et l’intégrité de l’archive source.

## Points non certifiés
L'activation réelle de CAPILLAIRE, la synchronisation D1 sur un compte actif, la synchronisation R2 des pièces jointes, le verrouillage PIN/biométrique et les essais sur téléphone physique restent à valider. Ne pas considérer la version finale tant que ces points ne sont pas contrôlés.