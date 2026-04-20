package mandos;

public class MandoTV extends Mando implements ControlVolumen{

	//ATRIBUTOS
	private int volumen = 0;
	private int canal = 1;
	
	//CONSTRUCTOR
	public MandoTV(String modelo, double precio) {
		super(modelo, precio);
	}
	
	//GETTERS Y SETTERS
	public void setCanal(int canal) {
		if(canal>0) this.canal = canal;
	}
	
	public int getCanal() {
		return canal;
	}
	
	//MÉTODOS
	@Override
	public String toString() {
		return String.format("Propiedades del mando de televisión:\nModelo: %s\nPrecio: %.2f\nEstado: %s\nVolumen: %d\nCanal: %d\n",
				super.modelo, super.precio, super.estado ? "ON" : "OFF", volumen, canal);
	}
	
	@Override
	public int subirVolumen() {
		if(volumen >=95) volumen = 100;
		else volumen += 5;
		return volumen;
	}
	
	@Override
	public int bajarVolumen() {
		if(volumen <=5) volumen = 0;
		else volumen -=5;
		return volumen;
	}

}
