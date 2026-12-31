# Vérification de la version 1.0.5

## Vérifications automatisées réussies
- [x] HTML autonome et asset Android strictement identiques.
- [x] Syntaxe JavaScript validée par Node.
- [x] 15 affirmations initiales, identifiants uniques et 15 illustrations locales distinctes.
- [x] Migration des anciennes illustrations génériques.
- [x] Studio vocal, sélection photo, sauvegarde locale IndexedDB et copies internes présents.
- [x] Export/import JSON avec reconstruction des blobs audio ; les données base64 temporaires sont retirées après import.
- [x] Chiffrement externe facultatif AES-GCM, clé dérivée PBKDF2 et phrase secrète non stockée.
- [x] Navigation mobile à cinq accès principaux avec menu hamburger vers les pages secondaires.
- [x] Restauration par fusion sans remplacement global de l'état local.
- [x] Écran obligatoire de licence, essai 168 h, activation par code, vérification Worker et validation locale ECDSA.
- [x] Tolérance hors ligne 48 h, revalidation au retour en ligne/reprise et mode consultation seule.
- [x] PIN local 4 chiffres, dérivation PBKDF2 salée, limitation après 5 erreurs.
- [x] Pont biométrique Android natif via BiometricPrompt ; le PIN reste disponible en secours.
- [x] Synchronisation D1 opt-in, révisions, empreintes et traitement explicite des conflits.
- [x] R2 pièces jointes séparées et désactivées par défaut ; aucune pièce jointe n'est envoyée dans le snapshot D1.
- [x] Build Release réussi via GitHub Actions.
- [x] APK : package com.restaurationcapillaire.foisuivi, versionCode 5, versionName 1.0.5, minSdk 29, targetSdk 35.
- [x] Signature APK v2 vérifiée, un signataire ; certificat SHA-256 19da9112b320b4e2513a8ee642be9bcd538a4a51748a3f709b21a84361b4afe1.
- [x] Secrets de signature existants chargés sans changement.
- [x] Compatibilité de mise à jour v1.0.4 vérifiée : applicationId et certificat identiques ; IndexedDB conserve DB_NAME=foi-suivi-db, DB_VERSION=1 et STORE=items. Les données locales sont conservées lors d’une mise à jour directe de la v1.0.4 vers la v1.0.5.
- [x] Archive APK/HTML/sources/checksums produite et testée (ZIP sans erreur).
- [x] Archive source contient gradlew, gradle-wrapper.jar et gradle-wrapper.properties (Gradle 8.9) ; intégrité ZIP vérifiée.
- [x] Tests dynamiques locaux : chiffrement/déchiffrement AES-GCM, rejet d’une phrase secrète erronée, validation ECDSA, rejet d’une signature altérée et d’un autre identifiant d’installation.
- [x] Scripts de non-régression exécutés depuis l’archive source extraite : PASS.
- [x] SHA-256 APK : c41fced14921a99cc7caa9fe59c0fc6759722c6ae7e279453363897627edf1a5.
- [x] SHA-256 HTML : 5124ccee2126d5ba3ea1daf2c3b497004041150242e75b0595db1816de74dbe0.
- [x] SHA-256 sources : c812d91f7797ed8b2eff886e7e0036e9ae079aa0bb7a9e4ef755eb774834cc48.

## Contrôles réels encore requis
- [ ] Enregistrer et activer CAPILLAIRE dans le Worker ; le produit n'est pas encore déclaré dans le Worker.
- [ ] Démarrer un vrai essai 7 jours et vérifier l'expiration côté serveur.
- [ ] Tester une activation par code valide et un code invalide.
- [ ] Tester le renouvellement du jeton Cloud et la synchronisation D1 sur une licence active.
- [ ] Tester conflit de révision et fusion sur deux installations réelles.
- [ ] Synchronisation des pièces jointes R2 : non intégrée dans cette version.
- [ ] Vérifier sur téléphone physique la disponibilité et le déverrouillage biométrique, ainsi que le parcours PIN de secours.
- [ ] Installer l'APK sur téléphone Android 10+ et tester le lancement, la navigation et la conservation des données.
- [ ] Tester permission microphone, enregistrement, lecture et arrêt.
- [ ] Tester import photo, export/import JSON, restauration après fermeture forcée et redémarrage.
- [ ] Tester le HTML autonome dans un navigateur mobile.

Conclusion : la compilation, les contrôles source et la signature sont confirmés. La version n'est pas encore certifiée fonctionnellement sur appareil ni intégralement AppForge V3 tant que les points ci-dessus ne sont pas validés.