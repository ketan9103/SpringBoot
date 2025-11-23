package my.app2;

public class Controller {
	Service sob;

	public Controller() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Service getSob() {
		return sob;
	}

	public void setSob(Service sob) {
		this.sob = sob;
	}

	@Override
	public String toString() {
		return "Controller [sob=" + sob + "]";
	}
	
	
}
