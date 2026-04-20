package mandos;

public class MandoAC extends Mando implements ControlVelocidad {

	//ATRIBUTOS
	private MODOAC modo = MODOAC.FRIO;
	private int temperatura = 24;
	private int velocidad = 0;
	
	private enum MODOAC{
		FRIO, CALOR
	}
	
	//CONSTRUCTOR
	public MandoAC(String modelo, double precio) {
		super(modelo, precio);
	}
	
	//GETTERS Y SETTERS
	public void setTemperatura(int temperatura) {
		if(temperatura >15 && temperatura < 30) {
			this.temperatura = temperatura;
		}
	}
	public int getTemperatura() {
		return temperatura;
	}
	
	//MÉTODOS
	public void cambiarModo() {
		if(modo == MODOAC.FRIO) modo = MODOAC.CALOR;
		else modo = MODOAC.FRIO;
	}
	
	

	@Override
	public int subirVelocidad() {
		if(velocidad !=5) velocidad++;
		return velocidad;
	}

	@Override
	public int bajarVelocidad() {
		if(velocidad != 0) velocidad--;
		return velocidad;
	}
	
	@Override
	public String toString() {
		return String.format("Propiedades del mando de aire acondicionado:\nModelo: %s\nPrecio: %.2f\nEstado: %s\nModo: %s\nVelocidad: %d\n",
				super.modelo, super.precio, super.estado ? "ON" : "OFF", modo == MODOAC.FRIO ? "Frío" : "Calor", velocidad);
	}

}
