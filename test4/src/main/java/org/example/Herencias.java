package org.example;


//@override le dices a Java que se asegure de que estoy redefiniendo una función de arriba
//super llama a la clase de arriba
//Funciones normales, no se pueden modificar hacia bajo en las herencias (con final)
//Funciones virtuales, se pueden modificar(no hace falta poner nada en Java)
//Funciones abstractas, no se definen en el momento, sino en las funciones de bajo en la herencia.
// Y no se puede hacer un new de la clase que la contenga
// abstract class Shape{
// Abstract void draw()}



public class Herencias {

    public static void sayHello(){}
}


//Hacer una jerarquia de clases donde esté Shape
// draw, getName, getX, getY,getWidth, getHeight y sus set
//
// - ShapeImpl - Circle,Rectangle