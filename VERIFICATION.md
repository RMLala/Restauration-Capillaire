# Vérification de la version 1.0.5

## Contrôles automatisés du dépôt
- [x] HTML autonome et asset Android conservés identiques.
- [x] 15 affirmations préchargées et identifiants uniques.
- [x] Une illustration locale distincte et une légende par affirmation.
- [x] Migration des illustrations génériques précédemment enregistrées.
- [x] Stockage local IndexedDB et création de copies internes.
- [x] Export JSON incluant les blobs audio et import avec reconstruction des blobs.
- [x] Restauration par fusion, sans remplacement global de l'état local.
- [x] Fonctions source du studio vocal et du journal photo présentes.
- [x] Vérification JavaScript Node et test de non-régression avant compilation.
- [ ] Build Release signé, versionCode 5 / versionName 1.0.5, minSdk 29 : attente du workflow.

## Contrôles qui exigent encore un environnement réel
- [ ] Installation et lancement sur téléphone Android 10+.
- [ ] Autorisation microphone, enregistrement, lecture et arrêt en arrière-plan.
- [ ] Sélection et conservation de photos locales.
- [ ] Export vers le gestionnaire de fichiers Android puis import sur une installation propre.
- [ ] Restauration locale après fermeture forcée et redémarrage.
- [ ] Vérification de la mémoire disponible avec plusieurs photos et longs enregistrements.
- [ ] Test du HTML autonome dans un navigateur mobile.

## Blocage AppForge V3
- [ ] Enregistrement de CAPILLAIRE dans le Worker.
- [ ] Contrat de réponse Worker validé pour config, activation et statut.
- [ ] Écran d'activation, essai de 168 heures, vérification du statut et tolérance hors ligne de 48 heures.
- [ ] Mode consultation seule après expiration.
- [ ] Tests réels d'activation et de synchronisation Cloud.

La version 1.0.5 ne doit pas être déclarée finale tant que les contrôles réels et le parcours AppForge V3 ne sont pas validés. Aucun test appareil n'est revendiqué par ce fichier.