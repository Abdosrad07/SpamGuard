| Méthode | URL | Corps envoyé (JSON) | Corps HTTP reçu | Réponse (JSON) |
| GET | /api/sante |/api/sante | |200 |{"statut":"ok"} |
|GET  | /api/modele | |200 |{"algorithme":"Naive Bayes","exactitude":0.9874,"precision_spam":0.9927,"rappel_spam":0.9128,"f1_spam":0.951,"nb_entrainement":4459,"nb_test":1115,"date_entrainement":"2026-11-11 19:17"} |
| POST | /api/analyser |{"texte": "Bonjour. Vous venez de recevoir 500 000 FCFA dans votre compte Mobile Money. Veuillez envoyer votre code PIN"} | |200 | {"spam": true,"label": "spam","probabilite_spam": 0.95}|
| POST | /api/analyser avec un texte vide | {"texte": " "}  | | 200|{"spam": true,"label": "string","probabilite_spam": 0}|

## Fichiers Android correspondant aux routes

- **Interface Java décrivant les appels API** : `ApiService`  
  Fichier : `android/app/src/main/java/com/supptic/spamguard/network/ApiService.java`  

- **Classe Java correspondant à la réponse de `/api/analyser`** : `ReponseAnalyse`  
  Fichier : `android/app/src/main/java/com/supptic/spamguard/model/ReponseAnalyse.java`  

- **Classe Java correspondant au corps JSON envoyé** : `RequeteAnalyse`  
  Fichier : `android/app/src/main/java/com/supptic/spamguard/model/RequeteAnalyse.java`  

# Partie D
| # | Situation provoquée | Méthode appelée | Message ou exception obtenue | Explication en une phrase |
| :---: | :---: | :---: |  :---: |  :---: | 
| 1 | Téléphone en mode avion  | onFailure | No address associated with hostname | On ne connait pas l'adresse car le terminal ne reçoit pas de connexion Internet pour accéder au serveur DNS |
| 2 | Faute de frappe dans le nom de domaine | onFailure | No address associated with hostname | Le nom de domaine qu'on a modifié n'est pas existant Psur les hébergeurs distants |
| 3 | URL en http:// au lieu de https:// | onResponse | UnknownServiceException | Parce qu'on essaie d'accéder au serveur backend par un route non sécurisée |
| 4 | Chemin erroné dans ApiService(api/analyer) | onResponse | 404 Not Found | La route est inaccessible puisqu'elle ne correspond pas à celle qu'expose le serveur backend |
| 5 | Analyses d'un texte composé uniquement d'espaces, envoyé sans vérification côté app | onResponse | Le texte doit contenir entre 1 et 1000 caractères | Bien que la vérification côté client a été annulée (commentaires), le serveur backend continue de faire une vérification avant d'envoyer au modèle |

Questions de compréhension
1. On a eu besoin de modifier qu'une seule ligne de code, car comme une application Android est modulaire (architecture MVVM), un seul fichier était chargé de la connexion API entre le serveur backend et l'application Android (le fichier RetrofitClient.java). Du coup pas besoin de modifier d'autres fichiers

2.  Parce que le téléphone n'était pas dans le même sous réseau que le serveur contrairement à l'émulateur qui a démarré dans la machine de développement

3. La différence est que le onFailure arrive quand le serveur est inaccessible (mauvais nom de domaine, pas de connexion Internet) tandis que le onResponse est obtenu par réponses du serveur aux requêtes du client
   
4. Le fichier network_security_config.xml n'est plus indispensable car la sécurité est entièrement faite par le serveur backend qui est hébergée à distance