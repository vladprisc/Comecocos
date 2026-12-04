package paquete1;
import java.util.Random;
import java.util.Scanner;


public class Partida {
	private Tablero tablero;
	private Fantasma fantasma;
	private Comecocos comecocos;
	private int puntuacion;
	private int vidas;
	private int [][] movimientos;
	private Random random;
	
	public Partida () {
		this.comecocos = new Comecocos();
		this.fantasma = new Fantasma();
		this.tablero = new Tablero();
		this.puntuacion = 0;
		this.vidas = 3;
		this.movimientos = new int[][] {
			{-1,0},{1,0},{0,-1},{0,1}
		};
		this.random = new Random();
	}

	public Tablero getTablero() {
		return tablero;
	}

	public void setTablero(Tablero tablero) {
		this.tablero = tablero;
	}

	public Fantasma getFantasma() {
		return fantasma;
	}

	public void setFantasma(Fantasma fantasma) {
		this.fantasma = fantasma;
	}

	public Comecocos getComecocos() {
		return comecocos;
	}

	public void setComecocos(Comecocos comecocos) {
		this.comecocos = comecocos;
	}

	public int getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}

	public int getVidas() {
		return vidas;
	}

	public void setVidas(int vidas) {
		this.vidas = vidas;
	}
	
	
	public char pedirTecla() {
		String teclasvalidas = "WASDwasd";
		boolean tvalida = false;
		Scanner ScannerTecla = new Scanner(System.in);
		while (tvalida == false) {
		System.out.println("Introduce W/A/S/D para moverte o cualquier otra tecla si quieres salir.");
		char tecla = ScannerTecla.next().toCharArray()[0];
		ScannerTecla.nextLine();
		if (tecla.length > 1) {
		System.out.println("Introduce una única opción, por favor.");
		tvalida = false;
		}
		else {
			tvalida = true;
		};
		}
		return tecla;
	}
	
	
	public int[] moverJugador(char tecla) {
		int[] movimiento; 
		if (tecla == 'W' || tecla == 'w') {
			movimiento = movimientos[0];
		}
		if (tecla == 'A' || tecla == 'a') {
			movimiento = movimientos[2];
		}
		if (tecla == 'S' || tecla == 's') {
			movimiento = movimientos[1];
		}
		if (tecla == 'D' || tecla == 'd') {
			movimiento = movimientos[3];
		}
		else {
			movimiento = new int [] {0,0};
		}
		return movimiento;
		}
	
	
	public int moverFantasma(Tablero tablero, Fantasma fantasma) {
		int filaFantasma = fantasma.getFantasma_x();
		int colFantasma = fantasma.getFantasma_y();
		int numAleatorio = this.random.nextInt();
		
		for (int[] movimiento : this.movimientos) {
			int nuevaFilaF = filaFantasma + movimiento[0];
			int nuevaColF = colFantasma + movimiento[1];
			
			if (tablero.getTablero()[nuevaFilaF][nuevaColF] != '#') {
				filaFantasma = nuevaFilaF;
				colFantasma = nuevaColF;
				break;
				}
			}
		return 0;
		}
	
	
	public int comprobarColisiones(Comecocos comecocos, Tablero tablero, int[] movimiento) {
		int filaPac = comecocos.getPac_x();
		int colPac = comecocos.getPac_y();
			
		int nuevaFilaC = filaPac + movimiento[0];
		int nuevaColC = colPac + movimiento[1];
			
		if (tablero.getTablero()[nuevaFilaC][nuevaColC] != '#') {
			comecocos.setPac_x(nuevaFilaC);
			comecocos.setPac_y(nuevaColC);				
			}
		return 0;
		}
	
	
	public int comprobarPacmanFantasma(Comecocos comecocos, Fantasma fantasma) {
		int filaPac = comecocos.getPac_x();
		int colPac = comecocos.getPac_y();
		int filaFantasma = fantasma.getFantasma_x();
		int colFantasma = fantasma.getFantasma_y();
		if (filaPac == filaFantasma && colPac == colFantasma) {
			this.vidas--;
			System.out.println("¡El fantasma te ha atrapado!");
			comecocos.setPac_x(1);
			comecocos.setPac_y(1);
			fantasma.setFantasma_x(10);
			fantasma.setFantasma_y(10);
			}
		return this.vidas;
		}
}