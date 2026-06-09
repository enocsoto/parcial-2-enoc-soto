# Biblioteca Personal Introducción a la Programación.
Desarrolo Web
Parcial 2 Enoc Soto Arenilla

App de consola en Java para guardar, listar, buscar y eliminar libros de una biblioteca personal.

Para ejecutarlo:

```bash
java -jar dist/biblioteca-personal.jar
```

## Cómo abrirlo en Eclipse

1. File → Import → Existing Projects into Workspace
2. Elegí la carpeta del proyecto
3. Abrí `BibliotecaControlador.java` y Run As → Java Application

## menu 
1. Agregar libro (título, autor, año, género)
2. Listar libros
3. Buscar por título
4. Eliminar por título
5. Salir

Si se ingresa letras donde va un número, muestra un error y te pide el dato otra vez.

## Estructura

- `modelo` — clase `Libro`
- `servicio` — clase `Biblioteca`
- `biblioteca` — menú principal (`BibliotecaControlador`)
