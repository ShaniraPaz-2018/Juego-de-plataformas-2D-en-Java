package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego {
    private Entorno entorno;
    private Image fondo;
    private Image personaje;
    private Image imagenIsla;
    private Personaje pep;
    private Isla[] islas;
    private Tortuga tortugas;
    private Duende gnomo;
    private Image casita;
    
    //variables para la posición de la casita
    int casitaX; // Coordenada X de la casita
    int casitaY; // Coordenada Y de la casita
    double escalaCasita=0.18;
    
    // Variables para el temporizador
    private int tiempoRestante; // en segundos
    private long tiempoInicio;
    public Juego() {
        this.entorno = new Entorno(this, "Proyecto para TP", 800, 600);
        this.fondo = Herramientas.cargarImagen("fondo.jpg");
        this.casita = Herramientas.cargarImagen("casita.png");
        
        //Coordenadas de la casita
        this.casitaX = 400; 
        this.casitaY = 75; 
        
        this.pep = new Personaje(395, 400, entorno);
        this.islas = new Isla[15];
        int k = 0;
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j <= i; j++) {
                this.islas[k] = new Isla(j * entorno.ancho() / (i + 1), 100 * i, entorno);
                k = k + 1;
            }
        }

        this.tortugas = new Tortuga(entorno);
        this.gnomo = new Duende(entorno.ancho() / 2, 70, entorno);
        
     // Inicializa el temporizador a 90 segundos (1:30 minutos)
        this.tiempoRestante = 90;
        this.tiempoInicio = System.currentTimeMillis();
        
        this.entorno.iniciar();
    }

    public void tick() {
    	long tiempoActual = System.currentTimeMillis();
        int tiempoPasado = (int) ((tiempoActual - tiempoInicio) / 1000);
        tiempoRestante = 100 - tiempoPasado; // Actualiza el tiempo restante

        if (tiempoRestante <= 0) {
            tiempoRestante = 0;
            // Mostrar mensaje de fin de juego
            this.entorno.cambiarFont("Arial", 48, java.awt.Color.RED);
            this.entorno.escribirTexto("¡Tiempo agotado!", 185, 300);
            return; // Termina el método tick para detener el juego
        }

        this.entorno.dibujarImagen(this.fondo, this.entorno.ancho() / 2, this.entorno.alto() / 2, 0.0, 0.75);
        int cont=0;
        String perdidos= String.format("PERDIDOS: "+cont);
        this.entorno.cambiarFont("Arial",18,java.awt.Color.BLACK);
        this.entorno.escribirTexto(perdidos,150,30);
        
        // Mostrar temporizador
        int minutos = tiempoRestante / 60;
        int segundos = tiempoRestante % 60;
        String tiempoTexto = String.format("TIEMPO:"+"%02d:%02d", minutos, segundos);
        if (tiempoRestante > 30) {
            this.entorno.cambiarFont("Arial", 18, java.awt.Color.BLACK);
        } else {
            this.entorno.cambiarFont("Arial", 18, java.awt.Color.RED);
        }
        this.entorno.escribirTexto(tiempoTexto, 10, 30);
      
        
        for (int i = 0; i < this.islas.length; i++) {
            if (this.islas[i] != null) {
                this.islas[i].mostrar();
            }
        }

        tortugas.mostrar();
        tortugas.movimiento(islas);
        tortugas.movVertical();
        tortugas.mover(islas);
        
        


        pep.estaApoyado = false;
        for (Isla i : this.islas) {
            if (pisandoIsla(pep, i)) {
                pep.estaApoyado = true;
            }
            if (tocoTecho(pep, i)) {
                pep.cancelarSalto();
            }
        }

        pep.movVertical();
        this.pep.mostrar();

        if (entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {
            pep.disparo();
        }

        pep.actualizarBolasDeFuego();

        if (entorno.estaPresionada(entorno.TECLA_DERECHA)) {
            pep.moverDerecha();
        }
        if (entorno.estaPresionada(entorno.TECLA_IZQUIERDA)) {
            pep.moverIzquierda();
        }
        if (pep.estaApoyado) {
            if (entorno.sePresiono(entorno.TECLA_ESPACIO)) {
                pep.estaSaltando = true;
                pep.movVertical();
            }
        }

        this.gnomo.mostrar();
        this.gnomo.moverDerecha();
        gnomo.movimiento(islas);
        gnomo.movVertical();

        // Dibujar la casita en las coordenadas especificadas
        this.entorno.dibujarImagen(this.casita, this.casitaX, this.casitaY, 0.0,escalaCasita);
    }

    private boolean pisandoIsla(Personaje pep, Isla i) {
        return (Math.abs(pep.getBordeInf() - i.getBordeSup()) < 2
                && pep.getBordeDer() > i.getBordeIzq()
                && pep.getBordeIzq() < i.getBordeDer());
    }

    private boolean tocoTecho(Personaje pep, Isla i) {
        return (Math.abs(pep.getBordeSup() - i.getBordeInf()) < 2
                && pep.getBordeDer() > i.getBordeIzq()
                && pep.getBordeIzq() < i.getBordeDer());
    }

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        Juego juego = new Juego();
    }

    // Métodos getter y setter para cambiar las coordenadas de la casita
    public void setCoordenadasCasita(int x, int y) {
        this.casitaX = x;
        this.casitaY = y;
    }

	public Image getPersonaje() {
		return personaje;
	}

	public void setPersonaje(Image personaje) {
		this.personaje = personaje;
	}

	public Image getImagenIsla() {
		return imagenIsla;
	}

	public void setImagenIsla(Image imagenIsla) {
		this.imagenIsla = imagenIsla;
	}
}
