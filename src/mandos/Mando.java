package mandos;

public abstract class Mando{

	//ATRIBUTOS
	protected String modelo = "Por definir";
	protected double precio = 100;
	protected boolean estado = false;
	
	//CONSTRUCTOR

	public Mando(String modelo, double precio) {
		setModelo(modelo);
		setPrecio(precio);
	}
	
	//GETTERS Y SETTERS
	public void setModelo(String modelo) {
		if(!modelo.equals("")) this.modelo = modelo;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public void setPrecio(double precio) {
		if(precio>=0) this.precio = precio;
	}
	
	public double getPrecio() {
		return precio;
	}
	
	public boolean getEstado() {
		return estado;
	}
	
	
	//MÉTODOS
	public void powerSwitch() {
		if(estado) estado = false;
		else estado = true;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if(!(obj instanceof Mando)) return false;
		Mando obj1 = (Mando) obj;
		if(modelo.equals(obj1.modelo)) return true;
		else return false;
		
	}
	
}
