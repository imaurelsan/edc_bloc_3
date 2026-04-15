# Conslusion du projet 

## Les points forts :

Dans les points forts, nous pourrions noter que l'API est facile à utiliser. Avec un nombre faible d'endpoints, nous sommes en capacité de gérer un système de réservation pour une bibliothèque.

## Les limites de l'outil de suivie.

Premièrement, nous pouvons constater que dans l'état actuel, l'API ne retourne pas d'erreurs normalisées qui permettraient de mettre en place un client API robuste et lui aussi normalisé.
Une amélioration serait de normaliser la gestion des erreurs avec le code erreur HTTP ainsi qu'un message explicatif.

Nous pouvons aussi remarquer quelques fragilités dans le code qui pourraient poser problème plus tard. Les services ne disposent pas d'interfaces. Aucun contrat n'est exposé de la part des services, ce qui peut mener à des problèmes.
Nous pouvons corriger ça en ajoutant une interface par service et en implémentant cette interface dans le service lui-même.

Notre code est aussi fragile sur un autre point. Il s'agit du manque de tests de non-régression. Nous pourrions casser une fonctionnalité en en modifiant une autre sans nous en rendre compte. Par exemple, la modification de la fonction isNotGet(). Cette fonction est utilisée à plusieurs reprises dans le code. Nous pourrions casser un autre service ou une autre fonction dans notre code en la modifiant.

Nous pouvons également noter que notre code ne dispose pas de numéro de version. Il est difficile alors d'organiser les développements ainsi que les nouvelles releases.

Notre projet manque de sécurité. Les mots de passe des utilisateurs sont sauvegardés en clair dans la base de données, ce qui expose à une faille cryptographique. De plus, l'API dispose d'une fonction login, mais cette dernière ne renvoie pas de token JWT afin d'authentifier ses requêtes futures. Donc n'importe qui peut utiliser les endpoints de réservation de livres par exemple. Cet exemple est valable pour le reste de l'application.

Pour finir, il pourrait être bien de mettre en place une intégration continue basée sur les tests écrits et un déploiement continu. 

