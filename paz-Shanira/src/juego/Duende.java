package juego;
import entorno.Entorno;
import entorno.Herramientas;
import java.awt.Image;
import java.awt.image.ImageObserver;
@SuppressWarnings("unused")
public class Duende {

	    double x;
	    double y;
	    double ancho;
	    double alto;
	    boolean direccion = false; // false = izquierda, true = derecha
	    Image imagenIzq;
	    Image imagenDer;
	    double escala;
	    double velocidad;
	    boolean estaApoyado;
	    Entorno entorno;

	    public Duende(double x, double y, Entorno e) {
	        this.x = x;
	        this.y = y;
	        this.direccion = false;
	        this.imagenIzq = Herramientas.cargarImagen("gnomoIzq.png");
	        this.imagenDer = Herramientas.cargarImagen("gnomoDer.png");
	        
	        this.escala =0.15;
	        this.velocidad = 0.5;
	        this.estaApoyado = false;
	        this.entorno = e;
	        this.ancho = imagenDer.getWidth(null)*escala;
	        this.alto =  imagenDer.getHeight(null)*escala;
	        

	    }
	    


		public void mostrar() {
		    if (this.direccion) {
		        this.entorno.dibujarImagen(this.imagenDer, this.x, this.y, 0.0, this.escala);
		    } else {
		        this.entorno.dibujarImagen(this.imagenIzq, this.x, this.y, 0.0, this.escala);
		    }
		    
		}
		public void movimiento(Isla[] isla) {
			
			estaApoyado = false;
	        for ( Isla i: isla) {
	        	if (pisandoIsla( i )){
	        		estaApoyado = true;
	        	}
	        }
			
			
		}
		
		private boolean pisandoIsla( Isla i) {
	        return (Math.abs(getBordeInf() - i.getBordeSup()) < 2  // Diferencia mínima entre el borde inferior del personaje y el borde superior de la isla
	                && getBordeDer() > i.getBordeIzq()  // El borde derecho del personaje está sobre la isla
	               && getBordeIzq() < i.getBordeDer()); // El borde izquierdo del personaje está sobre la isla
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
			if ( this.estaApoyado==false) {
				y=y+2;
			}
			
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



