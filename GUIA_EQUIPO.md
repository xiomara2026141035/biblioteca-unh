# Guía para subir el proyecto en equipo

Quien crea el repositorio agrega a los otros dos en Settings > Collaborators.
Para que se vea el aporte de cada uno, suban en este orden, cada quien desde su cuenta.

1. **Base (main):** pom.xml, .gitignore, .github/, README.md, GUIA_EQUIPO.md
2. **feature/registro-libros** (Yak Yuri): Validar.java, Libro.java
3. **feature/registro-usuarios** (Ruth): Usuario.java
4. **feature/prestamos** (Shirley): Biblioteca.java, App.java, BibliotecaTest.java

Primer envío (solo la base):
```bash
git init -b main
git add pom.xml .gitignore .github README.md GUIA_EQUIPO.md
git commit -m "chore: estructura inicial y CI"
git remote add origin https://github.com/USUARIO/biblioteca-unh.git
git push -u origin main
```
Los otros dos clonan el repositorio y copian sus archivos en las mismas carpetas.
Integren cada pull request antes de empezar el siguiente.

Después, protejan `main` en Settings > Rules (pull request, 1 aprobación y check `build`)
y creen la etiqueta final: `git tag -a v1.0.0 -m "Entrega"` y `git push origin v1.0.0`.
