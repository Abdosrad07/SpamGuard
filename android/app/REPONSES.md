|Methode |URL | Corps envoyé (JSON) | Code HTTP recu | Reponse (JSON)|
| GET | /api/sante |  | |{"statut":"ok"}|
| GET | /api/modele | || {"algorithme": "Naive Bayes", "exactitude": 0.9874,"precision_spam": 0.9927,"rappel_spam": 0.9128,"f1_spam": 0.951,"nb_entrainement": 4459,"nb_test": 1115, "date_entrainement": "2026-11-11 19:17"}|
| POST | /api/analyser| {"bonjour, ca va?": "string"}||{"spam": true,"label": "string", "probabilite_spam": 0}|
| POST | /api/analyser avec un texte vide |{ "string": "string"}||{ "spam": true,"label": "string","probabilite_spam": 0}|

Repérez dans le projet Android les fichiers qui correspondent à ces routes : 
quelle interface Java décrit les appels ? ApiService
 Quelle classe Java correspond à la réponse de /api/analyser ? ReponseAnalyse.java

Test sans le `/` final dans l'URL de base Retrofit :
`java.lang.IllegalArgumentException: baseUrl must end in /: https://spamguard.sikapal.org`

L'exemple d'arnaque renvoie `spam: true` et `probabilite_spam: 1.0` ; la carte rouge
« Arnaque probable » doit donc s'afficher.