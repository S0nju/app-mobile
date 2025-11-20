# Projet GameList

Bienvenue dans ce ReadMe où je vais expliquer toutes les features que j'ai ajoutées en plus de celles qui étaient obligatoires.

### Search Bar

J'ai ajouté une barre de recherche permettant (comme son nom l'indique) de rechercher un jeu dans la liste. La liste se met à jour dès que l'utilisateur commence à écrire dedans. J'ai également ajouté un "queryHint" qui indique le nombre de jeux dans la liste.

### Favoris

J'ai mis en place une fonctionnalité de favoris. Dans le layout d'un jeu, il y a un coeur tout à droite, qui lorsque l'on clique dessus devient rouge, ce qui signifie que le jeu est ajouté dans les favoris.

### Tri par titre et/ou favoris

Il est possible de trier les jeux par ordre alphabétique de titre en cochant la case "Trier par titre". Le tri par favoris se fait de la même manière. Il est possible de cocher les deux cases en même temps.

### Launch Icon

Ce n'est pas une grosse modification mais j'ai changé l'icône de l'application pour la rentre plus agréable et visuelle.

### Menu

Un menu a été ajouté à la barre en haut de l'écran. Il permet de choisir le thème que l'on veut entre "thème clair" et "thème sombre". La couleur de l'écriture ainsi que les icones des favoris sont modifiées afin de les rendre plus lisibles en fonction du thème choisi. 
On peut également changer la langue dans ce menu. J'ai ajouté l'anglais en plus du français.
Je voulais faire en sorte de rajouter la fonction de tri dans ce menu mais je n'ai pas réussi à la faire marcher.

### Boutons Next et Previous

J'ai rajouté des flèches sur la droite et la gauche dans la partie du détail d'un jeu. Cela permet de naviguer entre les différents jeux sans repasser par la liste.

Ce qui n'est pas possible avec ces boutons (pas eu le temps ou pas réussi) :

* Il n'est possible de cliquer sur la flèche "Previous" pour aller sur le premier jeu de la liste sûrement à cause d'une erreur d'index que je n'ai pas réussi à régler.
* Je n'ai pas implémenté le fonctionnement des flèches lorsque les jeux sont triés par titre et/ou favoris. Ces dernières ne fonctionnent correctement seulement lorsque la liste est triée par défaut.


### Bouton Home

Un bouton Home est disponible en bas des détails d'un jeu afin de retourner sur la liste de jeux. Cela évite de devoir cliquer plusieurs fois sur le bouton "Retour" de notre appareil pour retourner au premier élément cliqué.

### Detail fragment scrollable

J'ai fait en sorte la partie "détails" d'un jeu soit scrollable afin de pouvoir défiler si la description est trop grande ou bien lorsque l'on est en mode paysage. (La liste de consoles l'est aussi mais cela est inutile car elle n'est jamais trop grande).

### Traduction

J'ai essayé d'introduire de la traduction anglais/français dans l'application. Cela ne fonctionne que pour la liste de jeux et le menu où j'ai modifié directement les ressources strings.xml. Les Toast ne sont pas traduits.
J'ai essayé de le faire pour les détails d'un jeu mais je n'ai pas réussi à le faire fonctionner car il faudrait utiliser un service traduction comme google afin de traduire le texte dynamique ce qui me paraissait trop complexe.
Pour changer la langue, il faut aller dans les paramètres de l'application et cliquer sur "Changer la langue".

## Améliorations possibles

* Réussir à terminer ce qui ne fonctionne pas actuellement et ajouter la fonctionnalité de tri dans le menu.
* Trouver d'autres fonctionnalités intéressantes à ajouter pour rendre l'application plus complète et agréable à utiliser (par exemple ajouter de nouveaux jeux à partir d'une base de données, ...)
* Améliorer la disposition des éléments dans les détails d'un jeu pour que cela soit adapté à tous les téléphones (avec d'autres contraintes je pense).
* Traduire le texte dynamique (compliqué) et les Toast.