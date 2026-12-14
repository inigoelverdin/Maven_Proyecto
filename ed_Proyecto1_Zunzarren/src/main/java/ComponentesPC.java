import java.util.Objects;

public class ComponentesPC {

	
	private String codigoReferencia;
	private String modelo;
	private String categoria;
	private double precioBase;
	private int stock;
	private boolean reacondicionado;
	
	
	public ComponentesPC() {
		
	}
	
	public ComponentesPC(String codigoReferencia, String modelo, String categoria, double precioBase, int stock, boolean reacondicionado) {
		this.codigoReferencia = codigoReferencia;
		this.modelo = modelo;
		this.categoria = categoria;
		this.precioBase = precioBase;
		this.stock = stock;
		this.reacondicionado = reacondicionado;
		
		
				
	}

	public String getCodigoReferencia() {
		return codigoReferencia;
	}

	public void setCodigoReferencia(String codigoReferencia) {
		this.codigoReferencia = codigoReferencia;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public boolean isReacondicionado() {
		return reacondicionado;
	}

	public void setReacondicionado(boolean reacondicionado) {
		this.reacondicionado = reacondicionado;
	}
	
	//Metodos
	public int calcularMesesGarantia() {
		int garantia;
		switch(this.categoria) {
		case "CPU":
			garantia = 36;
			break;
		case "GPU":
			garantia = 36;
			break;
		case "RAM":
			garantia = 60;
			break;
		case "PLACA":
			garantia = 24;
			default:
				System.out.println("Otras garantias");
				garantia = 12;
				break;
		}
		return garantia;
	}
	//public double calculaPrecioFinal() {

	//	    if() {}
	    


	public boolean procesarVenta(int cantidad) {
		if(cantidad <=0) {
			System.out.println("ERROR");
			return false;
			}if(cantidad > this.stock) {
				System.out.println("No hay unidades suficientes" + this.getStock());
				return false;
			}
			if(cantidad >0 && cantidad <= this.stock) {
				//Operaciones
				return true;
			}
			if(this.stock <= 3){
				System.out.println("Stock bajo minimos");
			}
			return false;
			
		}

	@Override
	public int hashCode() {
		return Objects.hash(codigoReferencia, modelo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ComponentesPC other = (ComponentesPC) obj;
		return Objects.equals(codigoReferencia, other.codigoReferencia) && Objects.equals(modelo, other.modelo);
	}

	@Override
	public String toString() {
		return "ComponentesPC [codigoReferencia=" + codigoReferencia + ", modelo=" + modelo + ", categoria=" + categoria
				+ ", precioBase=" + precioBase + ", stock=" + stock + ", reacondicionado=" + reacondicionado + "]";
	}


	

	
	
	
	
	
	
}

