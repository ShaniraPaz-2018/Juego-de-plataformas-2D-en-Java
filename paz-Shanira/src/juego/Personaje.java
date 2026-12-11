package juego;

import entorno.Entorno;
import entorno.Herramientas;
import java.awt.Image;
import java.awt.image.ImageObserver;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class Personaje {
    double x;
    double y;
    double ancho;
    double alto;
    boolean direccion = false; // false = izquierda, true = derecha
    Image imagenIzq;
    Image imagenDer;
    double escala;
    double velocidad;
    int contadorSalto;
    boolean estaSaltando = false;
    boolean estaApoyado;
    boolean tocoTecho;
    Entorno entorno;
    private List<Fuego> bolasDeFuego;
    private List<Tortuga> Tortugas;

    public Personaje(double x, double y, Entorno e) {
        this.x = x;
        this.y = y;
        this.direccion = false;
        this.imagenIzq = Herramientas.cargarImagen("caballeroIzq.png");
        this.imagenDer = Herramientas.cargarImagen("caballeroDer.png");
        contadorSalto = 0;
        this.escala =0.08;
        this.velocidad = 1.5;
        this.estaApoyado = false;
        this.tocoTecho = false;
        this.entorno = e;
        this.ancho = imagenDer.getWidth(null)*escala;
        this.alto =  imagenDer.getHeight(null)*escala; 
        bolasDeFuego = new ArrayList<>();

    }

    public void mostrar() {
        if (this.direccion) {
            this.entorno.dibujarImagen(this.imagenDer, this.x, this.y, 0.0, this.escala);
        } else {
            this.entorno.dibujarImagen(this.imagenIzq, this.x, this.y, 0.0, this.escala);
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
    	if ( this.estaSaltando) {
    		y=y-6;
    		contadorSalto ++;
    	}
    	if (contadorSalto == 30) {
    		estaSaltando = false;
    		contadorSalto = 0;
    	}
    }

    
    public void movArriba() {
    	
    		y--;
    	
    }
    
    public void saltoDerecha(int repeticiones) {
    	
    	for(int i=0;i<10;i++) {
    	moverDerecha();
    	movArriba();
    	}
    }
    
    public void saltoizquierda(int repeticiones) {
    	
    	for(int i=0;i<10;i++) {
    	moverIzquierda();
    	movArriba();
    	}
    }
    
    public void cancelarSalto() {
    	this.estaSaltando = false;
    }
    
    public void disparo() {
    	
    	Fuego nuevaBola = new Fuego(this.x, this.y, direccion);
        bolasDeFuego.add(nuevaBola);
    	
    }
    
    public void actualizarBolasDeFuego() {
        for (Fuego bola : bolasDeFuego) {
            if (bola.estaActiva()) {
                bola.mover();
                bola.mostrar(entorno);
            }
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
