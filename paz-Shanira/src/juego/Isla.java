package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Isla {
	double x;
	double y;
	double ancho;
	double alto;
	double escala;
	//boolean direccion = false; // false = izquierda, true = derecha
	Image imagenIsla;
    Entorno entorno;   
    
    public Isla(double x, double y, Entorno e ) {
    	this.x = x;
    	this.escala =0.6;
    	this.y = y;
        this.imagenIsla = Herramientas.cargarImagen("islaI.png");
        this.ancho =imagenIsla.getWidth(null)*escala; 
        this.alto = imagenIsla.getHeight(null)*escala;
        
        this.entorno = e;
    }
    
    public void mostrar() {
        entorno.dibujarImagen(this.imagenIsla, this.x, this.y, 0.0, this.escala); // Dibuja la isla en su posición
    }
    
    public double getBordeDer() {
    	return this.x +(this.ancho/2);
    }
    public double getBordeIzq() {
    	return this.x -(this.ancho/2);
    }
    public double getBordeSup() {
    	return this.y -(this.alto/2);
    }
    public double getBordeInf() {
    	return this.y +(this.alto/2);
    }
    
}
