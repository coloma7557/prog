package org.example;

public class MyList<T> {
    private T[] elements;
    private int size;

    public MyList(){
        this.elements = (T[]) new Object[10];
        this.size = 0;
    }

    //Función tamaño
    public int size(){
        return this.size;
    }
    //Función clear
    public void clear(){
         this.elements = (T[]) new Object[10];
         this.size = 0;
    }
    //Función get
    public T get(int index){
        if(index < 0 || index >= this.size)
            return null;

        return this.elements[index];
    }

    //Función set
    public void set(int index, T element){
        if(index >= this.size || index < 0)
            return;
        this.elements[index] = element;
    }

    //Función clone
    private T[] cloneT(T[] a) {
        T[] tempArray = (T[]) new Object[a.length * 2];
        for (int i = 0; i < a.length; i++) {
            tempArray[i] = a[i];
        }
        return tempArray;
    }

    //Función add
    public void add(T element){
        if(this.elements.length == this.size)
            this.elements = this.cloneT(this.elements);
        this.elements[this.size] = element;
        this.size++;
    }

    //Función indexOf

    public int indexOf(T element){

        for(int i = 0; i < this.size; i++){
            if(this.elements[i].equals(element))
                return i;
        }
        return -1;
    }

    //Función boleean si existe
    public boolean exists(T element){
        if(this.indexOf(element) != -1)
            return true;
        return false;
    }

    //Funcion removeIndex
    public void removeIndex(int index){
        if(index < 0 || index >= this.size)
            return;
        for (int i = index; i < this.size - 1; i++) {
            this.elements[i] = this.elements[i + 1];
        }
        this.elements[this.size - 1] = null;
        this.size--;
    }

    //función removeElement
    public void removeElement(T element) {
        int index = this.indexOf(element);
        if (index != -1) {
            this.removeIndex(index);
        }
    }
}


