package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Fuego {
	private double x;
	private double y;
	private double velocidad;
	private boolean activa;
	Entorno entorno;
	private Image bola;
	
	 public Fuego(double x2, double y2, boolean direccion) {
	        this.x = x2;
	        this.y = y2;
	        this.velocidad = direccion ? 5 : -5;  // Dirección a la derecha o izquierda
	        this.activa = true;
	        bola= Herramientas.cargarImagen("fuego.png");
	    }

	    public void mover() {
	        x += velocidad;
	        // condiciones para desactivar la bola si sale de los límites 
	        if(x<=0) {activa=false;}
	        if(x>=800) {activa=false;}
	    }

	    public boolean estaActiva() {
	        return activa;
	    }

	    public void mostrar(Entorno entorno) {
	    	
	    	entorno.dibujarImagen(bola, x, y, velocidad,0.25);
	    }
}
