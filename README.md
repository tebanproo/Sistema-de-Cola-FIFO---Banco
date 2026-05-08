Sistema de Cola FIFO - Banco

Descripción
Este proyecto es una aplicación en Java que simula el sistema de atención de clientes en una ventanilla de banco, utilizando una estructura de datos FIFO (First In, First Out).

Los clientes se atienden en el mismo orden en que llegan, implementando una cola con la interfaz `Queue` de Java.

<img width="1394" height="921" alt="Captura de pantalla 2026-05-07 200429" src="https://github.com/user-attachments/assets/a44eafc0-eb5e-450b-ace3-6a53084c3242" />
<img width="1470" height="966" alt="Captura de pantalla 2026-05-07 200025" src="https://github.com/user-attachments/assets/1c05efd2-aeeb-4d80-af30-88e7cdbcc69e" />

Funcionalidades

- Agregar cliente a la cola (encolar)
- Atender cliente (desencolar)
- Ver el siguiente cliente en espera
- Mostrar todos los clientes en la cola
- Consultar cantidad de clientes en espera
- Vaciar la cola
- Menú interactivo en consola



Estructura del proyecto

src/

├── modelo/

│ └── Cliente.java

│

├── controlador/

│ └── ColaBanco.java

│

├── vista/

│ └── Main.java

---

°Ejecución del programa

°Requisitos
- Java JDK 11 o superior

°Compilar
bash
javac vista/Main.java

°Ejecutar: 
java vista.Main


°Implementación FIFO

Se utilizó la interfaz Queue<Cliente> junto con la clase LinkedList de Java.

offer() → Agrega un cliente al final de la cola

poll() → Atiende (elimina) el primer cliente

peek() → Consulta el siguiente cliente sin eliminarlo

Esto garantiza que el primer cliente en entrar sea el primero en ser atendido.

°Pruebas

Se realizaron pruebas básicas para validar:

-Inserción de clientes.

-Atención en orden correcto.

-Verificación de cola vacía.

-Tamaño de la cola.

Diagrama de clases UML:
https://lucid.app/lucidchart/53a5a037-9139-48d4-8439-fc88cdd6b513/edit?viewport_loc=-201%2C-1296%2C1782%2C818%2C0_0&invitationId=inv_06569452-3126-4346-965a-64046c5d3d03

Autor
Quelber Esteban Rincon Martinez

