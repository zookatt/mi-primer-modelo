# Ejercicio: Modelado de una Persona

## Descripción

En este ejercicio se ha modelado el concepto de una **Persona** mediante una clase en Java.

La clase contiene los siguientes atributos:

- Nombre.
- Apellido.
- Documento de identidad.
- Año de nacimiento.
- Edad.

La edad no se introduce al crear la persona, sino que se calcula automáticamente a partir del año de nacimiento mediante el método `calculateAge()`, tal y como indica el enunciado.

Para inicializar los atributos se ha implementado un constructor que recibe los datos necesarios para crear una nueva persona.

---

## Estructura del proyecto

El proyecto está compuesto principalmente por dos clases:

- **Person.java**: contiene el modelo de la persona, sus atributos, el constructor, el método para calcular la edad y los getters.
- **PersonTest.java**: contiene las pruebas unitarias realizadas con JUnit para comprobar el correcto funcionamiento de la clase.

---

## Tests realizados

Se han realizado pruebas para comprobar:

- Que el constructor inicializa correctamente todos los atributos.
- Que la edad se calcula correctamente a partir del año de nacimiento.

Con estos tests se alcanza el porcentaje mínimo de cobertura solicitado en el ejercicio.

---

## Tecnologías utilizadas

- Java
- Maven
- JUnit 5

---

# Diagrama de clases

![Diagrama de clase](docs/images/class-person-diagram.png)

---

# Cobertura de tests

![Cobertura de tests](docs/images/test-coverage.png)

---

## Entregables

Este repositorio incluye:

- Código fuente de la clase `Person`.
- Tests unitarios.
- Diagrama de clases.
- Captura de la cobertura de los tests obtenida desde Visual Studio Code.
