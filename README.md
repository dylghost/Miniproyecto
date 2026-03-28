# Sistema de Refugio de Animales

## Estudiante

Dylan Cabrera

## Descripción

Este proyecto consiste en el desarrollo de un sistema de gestión para un refugio de animales utilizando Programación Orientada a Objetos en Java.

El sistema permite:

* Registrar perros y gatos
* Almacenar animales en una colección dinámica (ArrayList)
* Buscar animales por ID
* Mostrar todos los animales
* Cambiar el estado de un animal (Disponible o Adoptado)

## Estructura de Clases

### Animal (abstracta)

Clase base que contiene atributos comunes como id, nombre, edad y estado.
Define métodos abstractos:

* hacerSonido()
* mostrarAccion()

### Perro

Hereda de Animal e implementa los métodos abstractos.

### Gato

Hereda de Animal e implementa los métodos abstractos.

### Refugio

Administra una colección de animales usando ArrayList.
Permite registrar, buscar, mostrar y actualizar animales.

### Main (o App)

Clase principal para ejecutar el programa y probar las funcionalidades.
