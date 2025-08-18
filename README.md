# Taller-de-nivelacion
Le presentamos por parte de Bayron Daniel Saldaña y Janner Mauricio Quintero el Trabajo de programacion ll grupo 411

## Contenido

- Calculadora Basica
- Contador de Vocales y Consonantes
- Invertir una Cadena

## GIT
**1 ¿Qué es un repositorio en Git y cómo se diferencia de un proyecto "normal"?**

R- Es un directorio que contiene varios archivos de un proyectoguarda objetos, commits, ramas y configuraciones como un contenedor.
a diferencia de uno normal, no solo es una carpeta de archivos, un repositorio git almacena todo el historial del proyecto, permitiendo revertir a versiones anteriores.


**2 ¿Cuáles son las tres áreas principales de Git (working directory, staging area/index y repository) y qué papel cumple cada una?**

R-Working Directory: El area donde se encuentran los archivos del proyecto en su estado actual (Editas, Agregas y Eliminas archivos).

Stating Area/Index: Es un area de espera intermedia donde colocas los cambios que quieres incluir en tu proximo commit. Usas [git add] para mover los archivos de tu directorio de trabajo a esta área.

Repository: Es la base de datos de Git, ubicada en la carpeta [.git]. Contiene todos los commits, ramas y la historia del proyecto.


**3 ¿Cómo representa Git los cambios internamente? (objetos blob, tree, commit y tag).**

R- Git representa los cambios a traves de una base de datos de objetos, donde cada uno tiene un identificador unico;
Blob (representa el contenido de un archivo), Tree (Representa un directorio o carpeta), Commit (Es una "Instantanea" del proyecto en un momento especifico), Tag (Es un puntero inmutable "Estatico" a u commit especifico, usado para marcar puntos importantes en la historia).


**4 ¿Cómo se crea un commit y qué información almacena un objeto commit?**

R- Un commit se crea con el comando git commit. Primero, debes haber preparado los cambios en el área de staging con git add.
Un objeto commit almacena:

-Un puntero al objeto tree que representa la instantánea del proyecto.

-Uno o más punteros a su(s) commit(s) padre(s).

-El autor y la fecha del commit.

-El mensaje del commit.


**5 ¿Cuál es la diferencia entre git pull y git fetch?**

R- git pull: Es una combinacion de git fetch y git mare. Descarga los cambios del repositorio remoto y automaticamente los fusiona a tu rama de trabajo local

git fetch: descarga los commit, archivos y refs (ramas, etc.) del repositorio, pero no los integra a ru rama de trabajo local.


**6 ¿Qué es un branch (rama) en Git y cómo Git gestiona los punteros a commits?**

R- Es un puntero movil y ligero a un commit. Se gestiona de la siguiente manera:
"HEAD" que es un puntero especial que apunta a la rama en laq ue te encuentras
master / main que son punteros a los commit mas recientes de las ramas principales. Cuando haces un nuevo commit, Git crea un objeto commit y mueve automaticamnete el puntero de la rama actual y el puntero HEAD


**7 ¿Cómo se realiza un merge y qué conflictos pueden surgir? ¿Cómo se resuelven?**

R- Se realiza con el comando git merge "Nombre-rama". Git combina las historia de 2 ramas diferentes en una nueva.
Los conflictos del merge, surgen cuando 2 ramas tenen cambios en la misma linea de codigo o un archivo ha sio borrado en una rama y modificado en otra.
La solucion, debe editarse manualmente el archivo con el conflicto. Git marca las secciones en conflicto con <<<<<<<,======= y >>>>>>>. Debes borrar estas marcas, elegir el codigo final que quieres mantener, guardar el archivo y luego usar git add <archivo> y git commit para finalizar el merge.


**8 ¿Cómo funciona el área de staging (git add) y qué pasa si omito este paso?**

R- toma cambios de los archivos en el directorio de trabajo y los coloca en el area de staging. Permite seleccionar que cambios especificos quieres incluir en el proximo commit. Omitiendo el git add, el git commit no incluira los cambios que has hecho en tus archivos.


**9 ¿Qué es el archivo .gitignore y cómo influye en el seguimiento de archivos?**

R- Es un archivo de texto en el que enumeras los archivos dierctos que Git debe ignorar. Influye en el seguimiento de archivos poruqe Git no rasteara, pedira que agreges, ni incluira en un commit a ninguno de los archivos que coicidan con los patrones listados en este archivo.


**10 ¿Cuál es la diferencia entre un “commit amend” (--amend) y un nuevo commit?**

R-git commit --amend: Modifica el ultimo commit. Te permite agregar o eliminar archivos que olvidaste incluir, cambiar el mensaje del commit, o combinar cambios. Básicamente, reemplaza el ultimo commit con uno nuevo que tiene un nuevo identificador SHA-1.


**11 ¿Cómo se utiliza git stash y en qué escenarios es útil?**

R-Necesitas cambiar de rama urgentemente pero no quieres hacer un commit de tus cambios actuales.

Quieres probar una nueva funcionalidad sin perder el progreso en la que estas trabajando.

Quieres hacer un git pull pero tienes cambios locales sin commit que entrarian en conflicto.


**12 ¿Qué mecanismos ofrece Git para deshacer cambios (por ejemplo, git reset, git revert, git checkout)?**

R-git revert <commit-hash>: Crea un nuevo commit que revierte los cambios de un commit anterior. No modifica la historia del proyecto. Es seguro para usar en repositorios publicos.

git reset <commit-hash>: Deshace el historial de commits. git reset --soft deja los cambios en el staging, git reset --mixed los deja en el working directory, y git reset --hard borra los cambios por completo. Es peligroso en ramas compartidas.

git checkout <commit-hash> <file>: Te permite restaurar un archivo a su estado en un commit especifico.


**13 ¿Cómo funciona la configuración de remotos (origin, upstream) y qué comandos uso para gestión de forks?**

R-origin: Es el nombre por defecto del repositorio remoto del que clonaste. Representa el repositorio del que extraes y al que empujas tus cambios.

upstream: Es un nombre de convencion que se usa para referirse al repositorio original del que hiciste un fork.
Para gestion de forks:

git remote add upstream <url>: Para añadir el repositorio original como un remoto llamado upstream.

git fetch upstream: Para descargar los cambios del repositorio original.

git merge upstream/main: Para fusionar los cambios del repositorio original en tu rama local.


**14 ¿Cómo puedo inspeccionar el historial de commits (por ejemplo, git log, git diff, git show)?**

R- git log: Muestra el historial completo de commits de la rama actual. Puedes usar opciones como --oneline para un formato mas corto, --graph para ver las ramas o -p para ver los cambios de cada commit.

git diff: Muestra las diferencias entre dos puntos. git diff muestra los cambios en el working directory que no estan en el staging. git diff --staged muestra los cambios en el staging. git diff <commit1> <commit2> compara dos commits.

git show <commit-hash>: Muestra los metadatos y los cambios introducidos por un commit especifico.


## Preguntas de Programación:


**15 ¿Cuáles son los tipos de datos primitivos en Java?**

R-byte: Entero de 8 bits.

short: Entero de 16 bits.

int: Entero de 32 bits (el más común).

long: Entero de 64 bits.

float: Número de punto flotante de 32 bits.

double: Numero de punto flotante de 64 bits (el mas comun).

char: Caracter Unicode de 16 bits.

boolean: Representa un valor verdadero o falso.


**16 ¿Cómo funcionan las estructuras de control de flujo como if, else, switch y bucles en Java?**

R-if-else: Ejecuta un bloque de codigo si una condicion es verdadera (if) y otro bloque de codigo si la condicion es falsa (else).

switch: Permite seleccionar una de varias alternativas basándose en el valor de una expresion. Es una alternativa mas limpia a una larga serie de if-else if.

Bucles (for, while, do-while): Se utilizan para ejecutar un bloque de codigo repetidamente.

for: Ideal para cuando sabes el numero exacto de iteraciones.

while: Repite un bloque de codigo mientras una condicion es verdadera.

do-while: Similar a while, pero garantiza que el bloque de codigo se ejecute al menos una vez antes de verificar la condicion.


**17 ¿Por qué es importante usar nombres significativos para variables y métodos?**

R-Legibilidad: Un nombre como precioTotal es mucho mas facil de entender que p_t o x.

Mantenimiento: El codigo es mas facil de depurar y modificar si sus componentes tienen nombres que describen su proposito.

Colaboracion: Otros programadores pueden entender tu codigo rapidamente sin necesitar explicaciones adicionales.


**18 ¿Qué es la Programación Orientada a Objetos (POO)?**

R-La POO es un paradigma de programacion que organiza el diseño del software en torno a objetos, en lugar de funciones y logica. Los objetos son instancias de clases que combinan datos (atributos) y comportamiento (métodos) en una sola unidad.


**19 ¿Cuáles son los cuatro pilares de la Programación Orientada a Objetos?**

R-Herencia: Permite que una clase (subclase) herede atributos y metodos de otra clase (superclase), lo que promueve la reutilizacion de codigo.

Encapsulacion: Es el principio de agrupar los datos (atributos) y los metodos que operan sobre esos datos en una sola unidad (la clase), y de ocultar la implementacion interna del objeto al mundo exterior.

Abstraccion: Se enfoca en mostrar solo la información relevante al usuario y ocultar los detalles de implementacion complejos.

Polimorfismo: La capacidad de una misma interfaz, metodo o función de comportarse de manera diferente segun el objeto con el que se este interactuando.


**20 ¿Qué es la herencia en POO y cómo se utiliza en Java?**

R-La herencia es un mecanismo que permite que una clase "clase hija" herede los campos y metodos de otra clase "clase padre". Se usa para crear una relacion "es un" (ej. "Un perro es un animal").
En Java, se utiliza la palabra clave extends para indicar la herencia:
class Perro extends Animal [ ... ]


**21 ¿Qué son los modificadores de acceso y cuáles son los más comunes en Java?**

R- Los modificadores de acceso son palabras clave que establecen la visibilidad y el alcance de las clases, variables, metodos y constructores. Los mas comunes son:

public: Accesible desde cualquier clase.

private: Accesible solo dentro de la misma clase.

protected: Accesible dentro de la misma clase, clases del mismo paquete, y subclases (incluso si estan en otro paquete).

default (sin palabra clave): Accesible solo dentro del mismo paquete.

**22 ¿Qué es una variable de entorno y por qué son importantes para Java o la programación en general?**

R- Una variable de entorno es una variable que existe a nivel del sistema operativo y que almacena informacion para ser utilizada por los programas. No están ligadas a un solo programa, sino que estan disponibles para todos los procesos que se ejecutan.
Son importantes para la programación porque:
La Portabilidad Permiten que el codigo funcione en diferentes sistemas sin modificarlo. Por ejemplo, la ruta a una base de datos puede estar en una variable de entorno en lugar de estar codificada.

