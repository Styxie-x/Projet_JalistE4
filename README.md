# JaList

JaList est un REPL Java pour manipuler des listes de chaînes et des chaînes.
Une commande seule range son résultat dans une variable temporaire. Une
affectation permet de choisir le nom de la variable.

## Compiler et lancer

Avec le JDK 27 et Maven, depuis la racine du dépôt :

```sh
cd jalist
mvn package
java -jar target/jalist.jar
```

On peut aussi exécuter un script avec `java -jar target/jalist.jar < test.script`.

## Exemple

```text
$a = append [] "b" "a" "x y"
$b = sort $a
len $b
/vars
/save variables.txt
/load variables.txt
/quit
```

`$a` garde son ordre initial. `$b` contient les mêmes éléments triés.
Les listes s'écrivent entre crochets, les chaînes entre guillemets, les
entiers en décimal et les noms de variables commencent par `$`.

## Commandes

| Commande | Effet |
| --- | --- |
| `empty_list` | Crée une liste vide. |
| `len` | Renvoie la longueur. |
| `append`, `concat` | Ajoutent ou concatènent des valeurs. `concat` seul renvoie une liste vide. |
| `sort`, `shuffle` | Trient ou mélangent les éléments. |
| `repeat`, `rotate` | Répètent une valeur ou la décalent vers la gauche. Une rotation négative décale vers la droite. |
| `swap`, `sub` | Échangent deux positions ou extraient un intervalle. Les indices commencent à 0 et la borne de fin de `sub` est exclue. |
| `find` | Renvoie le premier indice trouvé ou -1. |
| `uniq` | Garde la première occurrence de chaque élément. |
| `lcp` | Renvoie la longueur du plus long préfixe commun. |
| `intersect` | Garde les éléments du premier argument présents dans tous les autres, dans leur ordre initial. |

Les commandes de transformation acceptent des listes et des chaînes.
Pour les chaînes, les indices et les longueurs comptent les points de code Unicode.

`/help` liste les commandes et `/help <commande>` explique leur syntaxe.
`/vars` affiche les variables. `/save <fichier>` écrit la table et
`/load <fichier>` la remplace par celle du fichier après lecture.
`/quit` termine la session.
