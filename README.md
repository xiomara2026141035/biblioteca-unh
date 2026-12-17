# Sistema de préstamos de biblioteca

Proyecto del curso **Herramientas Tecnológicas** – Universidad Nacional de Huancavelica.
Docente: Ing. Enrique Grimaldo Huaylinos.

## Integrantes
- Ccente Laura, Yak Yuri
- Chanca Martínez, Ruth Xiomara
- Ircañaopa Quispe, Shirley Katherina

## Funciones
Registrar libros y usuarios, prestar, devolver y listar libros disponibles (datos en memoria).

## Cómo ejecutar (Java 21 y Maven)
```bash
mvn verify
java -jar target/biblioteca-1.0.0.jar
```

## Forma de trabajo: GitHub Flow
1. `git switch main` y `git pull`
2. `git switch -c feature/nombre-corto`
3. `git add .` y `git commit -m "feat: descripción"`
4. `git push -u origin feature/nombre-corto`
5. Abrir un pull request; otro integrante lo revisa.
6. Integrar solo si el CI está en verde y borrar la rama.

## CI
`.github/workflows/ci.yml` compila y ejecuta las pruebas en cada push o pull request a `main`.
