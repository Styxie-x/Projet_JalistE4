# Architecture de JaList

`Repl` lit les entrées, sépare le nom de la commande de ses arguments et fait
la recherche dans une des deux maps. Pour une commande classique, il enregistre
la `Value` renvoyée. Une nouvelle commande s'ajoute par une classe qui
implémente `Command` et une entrée dans le constructeur de `Repl`.

`ArgumentParser` découpe les arguments sans séparer les espaces internes aux
guillemets ou aux crochets. Il cherche les variables dans la map et construit
les valeurs littérales. Chaque commande vérifie ensuite le nombre et le type
des arguments dont elle a besoin.

Les listes stockées sont immuables. Les commandes qui réorganisent des éléments
copient les listes avant de les modifier. `Sequence` réunit les opérations
communes aux commandes qui peuvent traiter une liste ou les caractères d'une
chaîne. Ces caractères sont découpés par point de code pour conserver les
caractères représentés par deux unités UTF-16 en Java.

Les méta-commandes implémentent `Metacommand`. `Vars`, `Save` et `Load`
reçoivent la même map. Le fichier de sauvegarde est un fichier Java
`Properties` avec une version, le type de chaque variable et une entrée par
élément de liste. `Load` lit et convertit le fichier entier avant de changer
la map. Ceci permet de garder les variables si la lecture échoue.

Les points à vérifier lors d'un ajout sont la syntaxe des arguments, les
indices hors limites et l'absence de changement sur la valeur d'origine.
