package whatsapp.com;

public class WhatsApp3 extends WhatsApp2{
	
	@Override
public void message() {
		super.message();
		System.out.println("blue tick is Supported");
	}
	@Override
	public void call() {
		super.call();
		System.out.println("Video call is Supported");
		
	}
	
	public void status() {
		System.out.println("Uploading Status");
	}

}
