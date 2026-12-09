| Méthode | URL | Corps envoyé (JSON) | Corps HTTP reçu | Réponse (JSON) |
| GET | /api/sante |/api/sante | | |{"statut":"ok"} |
|GET  | /api/modele | | |{"algorithme":"Naive Bayes","exactitude":0.9874,"precision_spam":0.9927,"rappel_spam":0.9128,"f1_spam":0.951,"nb_entrainement":4459,"nb_test":1115,"date_entrainement":"2026-11-11 19:17"} |
| POST | /api/analyser |{"texte": "Bonjour. Vous venez de recevoir 500 000 FCFA dans votre compte Mobile Money. Veuillez envoyer votre code PIN"} | | {"spam": true,"label": "spam","probabilite_spam": 0.95}|
| POST | /api/analyser avec un texte vide | {"texte": " "}  | | {"spam": true,"label": "string","probabilite_spam": 0}|

## Fichiers Android correspondant aux routes

- **Interface Java décrivant les appels API** : `ApiService`  
  Fichier : `android/app/src/main/java/com/supptic/spamguard/network/ApiService.java`  
  Elle décrit notamment : `@POST("api/analyser") Call<ReponseAnalyse> analyser(@Body RequeteAnalyse requete);`

- **Classe Java correspondant à la réponse de `/api/analyser`** : `ReponseAnalyse`  
  Fichier : `android/app/src/main/java/com/supptic/spamguard/model/ReponseAnalyse.java`  
  Elle contient les attributs `spam`, `label` et `probabiliteSpam`, associé au champ JSON `probabilite_spam`.

- **Classe Java correspondant au corps JSON envoyé** : `RequeteAnalyse`  
  Fichier : `android/app/src/main/java/com/supptic/spamguard/model/RequeteAnalyse.java`  
  Elle contient l'attribut `texte`.

# Partie D
| # | Situation provoquée | Méthode appelée | Message ou exception obtenue | Explication en une phrase |
| :---: | :---: | :---: |  :---: |  :---: | 
| 1 | Téléphone en mode avion  | onFailure | No address associated with hostname | On ne connait pas l'adresse car le terminal ne reçoit pas de connexion Internet pour accéder au serveur DNS |
| 2 | Faute de frappe dans le nom de domaine | onFailure | No address associated with hostname | Le nom de domaine qu'on a modifié n'est pas existant sur les hébergeurs distants |
| 3 | URL en http:// au lieu de https:// | onResponse | UnknownServiceException | Parce qu'on essaie d'accéder au serveur backend par un route non sécurisée |
| 4 | Chemin erroné dans ApiService(api/analyer) | onResponse | 404 Not Found | La route est inaccessible puisqu'elle ne correspond pas à celle qu'expose le serveur backend |
| 5 | Analyses d'un texte composé uniquement d'espaces, envoyé sans vérification côté app | onResponse | Le texte doit contenir entre 1 et 1000 caractères | Bien que la vérification côté client a été annulée (commentaires), le serveur backend continue de faire une vérification avant d'envoyer au modèle |
