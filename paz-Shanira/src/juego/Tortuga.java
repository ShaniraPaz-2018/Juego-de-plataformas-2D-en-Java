package juego;

import java.awt.Image;
import java.util.Random;

import entorno.Entorno;
import entorno.Herramientas;

public class Tortuga {
	double x;
    double y;
    double ancho;
    double alto;
    boolean direccion = false; // false = izquierda, true = derecha
    int islaActual;
    Image TortugaIzq;
    Image TortugaDer;
    double escala;
    double velocidad;    
    boolean estaApoyado;
    boolean estaEnBordeDerecho=false;
    boolean estaEnBordeIzquierdo=false;
    Entorno entorno;
    Random random=new Random();
    

    public Tortuga(Entorno e) {
    	
        this.x=random.nextDouble(10, 500);
        this.y = 1;
        this.direccion = true;
        this.TortugaIzq = Herramientas.cargarImagen("TortugaIzq.png");
        this.TortugaDer = Herramientas.cargarImagen("TortugaDer.png");        
        this.escala =0.05;
        this.velocidad = 1.5;
        this.estaApoyado = false;
        this.entorno = e;
        this.ancho = TortugaDer.getWidth(null)*escala;
        this.alto =  TortugaDer.getHeight(null)*escala;       

    }
    
    public void islaActual(Isla[] islas) {
    	
    	if(estaApoyado==true) {
    		
    		
    	}
    }
    
    public void mostrar() {
        if (this.direccion) {
            this.entorno.dibujarImagen(this.TortugaDer, this.x, this.y, 0.0, this.escala);
        } else {
            this.entorno.dibujarImagen(this.TortugaIzq, this.x, this.y, 0.0, this.escala);
        }        
    }
    
    
    public void moverDerecha() {
        if(this.x +this.velocidad<this.entorno.ancho()){
            this.x +=this.velocidad;
        	this.direccion = true;
        }
    }

    public void moverIzquierda() {
        if(this.x -this.velocidad>0) {
        	this.x -= this.velocidad;
        	this.direccion = false;	
        	
        }
    }
    public void movVertical() {
    	if ( !this.estaApoyado) {
    		y=y+2;
    	} 
    	
    }
    
    public void movimiento(Isla[] isla) {
    	int contador = 0;
		estaApoyado = false;
        for ( Isla i: isla) {
        	
        	if (pisandoIsla( i )){
        		estaApoyado = true;
        		islaActual=contador;}
        	contador++;
        
        }}
		
	public void mover(Isla[] isla) {
		
       
        if(estaApoyado) {
		
        	if (cambioDerecha( isla[islaActual] )){
        		moverDerecha();
        		 estaEnBordeIzquierdo=true;
        		 estaEnBordeDerecho=false;}
        	
        	else if (cambioIzquierda( isla[islaActual] )){
        		moverIzquierda();
        		estaEnBordeDerecho=true;
        		estaEnBordeIzquierdo=false;}
        	
        	else if(estaEnBordeDerecho) {moverIzquierda();}
        	else if(estaEnBordeIzquierdo) {moverDerecha();}
        	else {moverDerecha();}
        	
        	}}
	
	
    
	
	private boolean pisandoIsla( Isla i) {
        return (Math.abs(getBordeInf() - i.getBordeSup()) < 2  // Diferencia mínima entre el borde inferior del personaje y el borde superior de la isla
                && getBordeDer() > i.getBordeIzq()  // El borde derecho del personaje está sobre la isla
               && getBordeIzq() < i.getBordeDer()); // El borde izquierdo del personaje está sobre la isla
    }
	
	private boolean cambioDerecha( Isla i) {
        return (getBordeDer()-3 <= i.getBordeIzq()
        		);  // Diferencia mínima entre el borde inferior del personaje y el borde superior de la isla
                
    }
	private boolean cambioIzquierda( Isla i) {
        return (getBordeIzq()+3 >= i.getBordeDer()
        		);  // Diferencia mínima entre el borde inferior del personaje y el borde superior de la isla
                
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
