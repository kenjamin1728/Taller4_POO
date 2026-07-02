# Sistema de Colecciones TCG Pokemon - Taller 4 POO

## Integrantes
* **Benjamin Mundaca** - RUT: 22.171.210-2 - Usuario GitHub: [@kenjamin1728]

## Descripción del Proyecto
Sistema que procesa cartas y las muestra en un GUI con las imagenes correspondientes. Genera calculos de poder y permite modificar/agregar/eliminar cartas.

## Estructura del Proyecto
este proyecto implementa la estructura de App/Sistema, un GUI funcional y el conjunto de patrones de diseño Visitor/Strategy/Factory/Singletone.
* `App.java`: Clase principal con la lógica de procesamiento/lectura/sobreescritura/GUI y eliminacion de cartas.
* `Sistema`: Interface que genera los metodos de SistemaImpl.
* `SistemaImpl`: Clase que implementa el interfaz de sistema encargado de recbir y entregar datos primitivos entre este y la app, ademas de la creacion de objetos.
* `Visitor`: Interface que genera los metodos de Visitante.
* `Visitante`: Clase que implementa el interfaz Visitor encargado de visitar los objetos y calcular el poder de las cartas.
* `Carta`: Clase abstracta con los atributos de nombre,rareza y tipo con respectivos getters y setters, ademas de un metodo abstracto llamado acceptar para el funcionamiento del visitor.
* `Pokemon`: Clase que hereda de Carta con los atributos de daño y energias, con los metodos mostrar y aceptar, ademas de sus respectivos getters y setters .
* `Item`: Clase que hereda de Carta con los atributos de bonificacion, con los metodos mostrar y aceptar, ademas de sus respectivos getters y setters.
* `Supporter`: Clase que hereda de Carta con los atributos de efectoxTurno, con los metodos mostrar y aceptar, ademas de sus respectivos getters y setters.
* `Energy`: Clase que hereda de Carta con los atributos de elemento, con los metodos mostrar y aceptar, ademas de sus respectivos getters y setters.
* `Cartafactory`: Clase con metodo abstracto encargado de crear las clases anteriormente mencionadas.
* `Strategy`: Interface que genera el metodo de ordenar.
* `PoderStrategy`: Clase que implementa la interfaz de Strategy y ordena la coleccion por Poder.
* `NombreStrategy`: Clase que implementa la interfaz de Strategy y ordena la coleccion por Nombres.
* `RarezaStrategy`: Clase que implementa la interfaz de Strategy y ordena la coleccion por Rareza.
## Instrucciones de Ejecución
1. Clonar el repositorio.
2. Abrir Eclipse IDE.
3. Importarlo
4. Seleccionar la carpeta del repositorio y finalizar.
5. Ejecutar `App.java`.
