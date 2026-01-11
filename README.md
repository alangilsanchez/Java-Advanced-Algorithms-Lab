Java Advanced Algorithms & Data Structures Lab

Este repositorio contiene una colección de algoritmos de alto rendimiento y estructuras de datos avanzadas implementadas en Java. El proyecto se centra en la eficiencia algorítmica y la validación de la complejidad computacional (Big O notation) mediante benchmarking.

Estructuras de Datos Balanceadas (Self-Balancing Trees)
 **Red-Black Tree**
Implementación completa de un árbol binario de búsqueda autobalanceado.
* **Características:** Operaciones de Inserción y Eliminación (Delete Fixup) con rotaciones complejas.
* **Optimización:** Uso de nodos centinela (`nil`) para reducir la sobrecarga de memoria y errores de punteros.
* **Rendimiento:** Garantiza una complejidad de tiempo de $O(\log n)$ para búsqueda, inserción y borrado.



Teoría de Grafos (Graph Processing Engine)
Un motor genérico para el procesamiento de redes y grafos:
* **Exploración:** Implementación de BFS (Breadth-First Search) y DFS (Depth-First Search).
* **Optimización de Rutas:** Algoritmos de Bellman-Ford (con detección de ciclos negativos) y Algoritmo de Prim para Árboles de Expansión Mínima (MST).
* **Conectividad:** Análisis de Componentes Fuertemente Conectados y Ordenamiento Topológico.



Algoritmos de Ordenamiento & Benchmarking
Análisis comparativo de algoritmos de ordenación mediante pruebas de estrés:
* **QuickSort (Lomuto Partition):** Optimizado para velocidad en el caso promedio.
* **MergeSort:** Implementación estable de "Divide y Vencerás".
* **Benchmarking Suite:** Sistema integrado para generar arreglos aleatorios y promediar el rendimiento empírico (conteo de comparaciones reales).



Tecnologías y Metodologías
- **Lenguaje:** Java 17+
- **Paradigma:** Programación Orientada a Objetos (POO) y Genéricos.