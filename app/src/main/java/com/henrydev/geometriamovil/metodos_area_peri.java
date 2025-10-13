package com.henrydev.geometriamovil;

public class metodos_area_peri {
    public metodos_area_peri(){

    }

    //Metodos para Cuadrado
    public float area_cuadrado(float lado){
        return (float) Math.pow(lado,2);
    }

    public float peri_cuadrado(float lado ){
        return (float) 4*lado;
    }

    //Metodos para Rectangulo
    public float area_rectangulo(float base,float altura){
        return (float) base*altura;
    }

    public float peri_rectangulo(float base,float altura){
        return (float) 2*(base+altura);
    }

    //Metodos para Circulo
    float pi=(float) 3.1416;
    public float area_circulo(float radio){
        return (float) (pi*(radio*radio));
    }

    public float peri_circulo(float radio){
        return (float) (2*pi*radio);
    }

    //Metodos para Pentagono
    public float area_pentagono(float lado, float apotema){
        return (float) ((5*lado*apotema)/2);
    }

    public float peri_pentagono(float lado){
        return (float) 5*lado;
    }

    //Metodos para Triangulo
    public float area_triangulo( float a, float b, float c){
        float s=peri_triangulo(a,b,c);
        return (float) (Math.sqrt(s*(s-a)*(s-b)*(s-c)));
    }

    public float peri_triangulo(float a, float b, float c){
        return (float) (a+b+c)/2;
    }
}
