# Taller-de-nivelacion
Le presentamos por parte de Bayron Daniel Saldaña y Janner Mauricio Quintero el Trabajo de programacion ll grupo 411

## Contenido

- Calculadora Basica
- Contador de Vocales y Consonantes
- Invertir una Cadena

## GIT
1 ¿Qué es un repositorio en Git y cómo se diferencia de un proyecto "normal"?

R- Es un directorio que contiene varios archivos de un proyectoguarda objetos, commits, ramas y configuraciones como un contenedor.
a diferencia de uno normal, no solo es una carpeta de archivos, un repositorio git almacena todo el historial del proyecto, permitiendo revertir a versiones anteriores.

2 ¿Cuáles son las tres áreas principales de Git (working directory, staging area/index y repository) y qué papel cumple cada una?

R-Working Directory: El area donde se encuentran los archivos del proyecto en su estado actual (Editas, Agregas y Eliminas archivos).

Stating Area/Index: Es un area de espera intermedia donde colocas los cambios que quieres incluir en tu proximo commit. Usas [git add] para mover los archivos de tu directorio de trabajo a esta área.

Repository: Es la base de datos de Git, ubicada en la carpeta [.git]. Contiene todos los commits, ramas y la historia del proyecto.

3 ¿Cómo representa Git los cambios internamente? (objetos blob, tree, commit y tag).

R- Git representa los cambios a traves de una base de datos de objetos, donde cada uno tiene un identificador unico;
Blob (representa el contenido de un archivo), Tree (Representa un directorio o carpeta), Commit (Es una "Instantanea" del proyecto en un momento especifico), Tag (Es un puntero inmutable "Estatico" a u commit especifico, usado para marcar puntos importantes en la historia).

4 ¿Cómo se crea un commit y qué información almacena un objeto commit?

R- Un commit se crea con el comando git commit. Primero, debes haber preparado los cambios en el área de staging con git add.
Un objeto commit almacena:

-Un puntero al objeto tree que representa la instantánea del proyecto.

-Uno o más punteros a su(s) commit(s) padre(s).

-El autor y la fecha del commit.

-El mensaje del commit.

5 ¿Cuál es la diferencia entre git pull y git fetch?

R- git pull: Es una combinacion de git fetch y git mare. Descarga los cambios del repositorio remoto y automaticamente los fusiona a tu rama de trabajo local

git fetch: descarga los commit, archivos y refs (ramas, etc.) del repositorio, pero no los integra a ru rama de trabajo local.

6 ¿Qué es un branch (rama) en Git y cómo Git gestiona los punteros a commits?

R- Es un puntero movil y ligero a un commit. Se gestiona de la siguiente manera:
"HEAD" que es un puntero especial que apunta a la rama en laq ue te encuentras
master / main que son punteros a los commit mas recientes de las ramas principales. Cuando haces un nuevo commit, Git crea un objeto commit y mueve automaticamnete el puntero de la rama actual y el puntero HEAD

7 ¿Cómo se realiza un merge y qué conflictos pueden surgir? ¿Cómo se resuelven?

R- Se realiza con el comando git merge "Nombre-rama". Git combina las historia de 2 ramas diferentes en una nueva.
Los conflictos del merge, surgen cuando 2 ramas tenen cambios en la misma linea de codigo o un archivo ha sio borrado en una rama y modificado en otra.
La solucion, debe editarse manualmente el archivo con el conflicto. Git marca las secciones en conflicto con <<<<<<<,======= y >>>>>>>. Debes borrar estas marcas, elegir el codigo final que quieres mantener, guardar el archivo y luego usar git add <archivo> y git commit para finalizar el merge.

8 ¿Cómo funciona el área de staging (git add) y qué pasa si omito este paso?

R- toma cambios de los archivos en el directorio de trabajo y los coloca en el area de staging. Permite seleccionar que cambios especificos quieres incluir en el proximo commit. Omitiendo el git add, el git commit no incluira los cambios que has hecho en tus archivos.

9 ¿Qué es el archivo .gitignore y cómo influye en el seguimiento de archivos?

R- Es un archivo de texto en el que enumeras los archivos dierctos que Git debe ignorar. Influye en el seguimiento de archivos poruqe Git no rasteara, pedira que agreges, ni incluira en un commit a ninguno de los archivos que coicidan con los patrones listados en este archivo.

10 ¿Cuál es la diferencia entre un “commit amend” (--amend) y un nuevo commit?
R-

11 ¿Cómo se utiliza git stash y en qué escenarios es útil?
R-

12 ¿Qué mecanismos ofrece Git para deshacer cambios (por ejemplo, git reset, git revert, git checkout)?
R-

13 ¿Cómo funciona la configuración de remotos (origin, upstream) y qué comandos uso para gestión de forks?
R-

14 ¿Cómo puedo inspeccionar el historial de commits (por ejemplo, git log, git diff, git show)?
R-

## Preguntas de Programación:

15 ¿Cuáles son los tipos de datos primitivos en Java?
R-

16 ¿Cómo funcionan las estructuras de control de flujo como if, else, switch y bucles en Java?
R-

17 ¿Por qué es importante usar nombres significativos para variables y métodos?
R-

18 ¿Qué es la Programación Orientada a Objetos (POO)?
R-

19 ¿Cuáles son los cuatro pilares de la Programación Orientada a Objetos?
R-

20 ¿Qué es la herencia en POO y cómo se utiliza en Java?
R-

21 ¿Qué son los modificadores de acceso y cuáles son los más comunes en Java?
R-

22 ¿Qué es una variable de entorno y por qué son importantes para Java o la programación en general?
R-
