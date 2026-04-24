package whatsapp.com;

public class WhatsApp2 extends WhatsApp1{
	@Override
	public void message() {
		super.message();
		System.out.println("Double tick is Supported");
	}
	public void call() {
		System.out.println("Voice call is Supported");
	}

}
