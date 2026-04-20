package mandos;

public class MandoAspiradora extends Mando implements ControlVelocidad {

	//ATRIBUTOS
	private int velocidad = 0;
	
	//CONSTRUCTOR
	public MandoAspiradora(String modelo, double precio) {
		super(modelo, precio);
	}

	//MÉTODOS
	@Override
	public int subirVelocidad() {
		if(velocidad !=3) velocidad++;
		return velocidad;
	}
	
	@Override
	public int bajarVelocidad() {
		if(velocidad != 0) velocidad--;
		return velocidad;
	}
	
	@Override
	public String toString() {
		return String.format("Propiedades del mando de aspiradora:\nModelo: %s\nPrecio: %.2f\nEstado: %s\nVelocidad: %d\n",
				super.modelo, super.precio, super.estado ? "ON" : "OFF", velocidad);
	}

}
