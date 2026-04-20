package mandos;

public class MandoMinicadena extends Mando implements ControlVolumen{

	//ATRIBUTOS
	private int volumen = 0;
	
	//CONSTRUCTOR
	public MandoMinicadena(String modelo, double precio) {
		super(modelo, precio);
	}

	//MÉTODOS
	@Override
	public int subirVolumen() {
		if(volumen >=90) volumen = 100;
		else volumen += 10;
		return volumen;
	}

	@Override
	public int bajarVolumen() {
		if(volumen <=10) volumen = 0;
		else volumen -=10;
		return volumen;
	}
	
	@Override
	public String toString() {
		return String.format("Propiedades del mando de minicadena:\nModelo: %s\nPrecio: %.2f\nEstado: %s\nVolumen: %d\n",
				super.modelo, super.precio, super.estado ? "ON" : "OFF", volumen);
	}
}
