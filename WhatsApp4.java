package whatsapp.com;

public class WhatsApp4 extends WhatsApp3{
	
	@Override
	public void message() {
		super.message();
		System.out.println("Message Deleting for Everyone is Supported");
	}
	
	@Override
	public void call() {
		super.call();
		System.out.println("Screen Sharing is Added");
	}
	
	@Override
	public void status() {
		super.status();
		System.out.println("Videos also Upload for status");
	}

}
