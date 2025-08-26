public class Main {
    public static void main(String[] args) {
        SendButtonClass sendButtonClass = new SendButtonClass();
        ForwardButtonClass forwardButtonClass = new ForwardButtonClass();


        sendButtonClass.setCaption("send");
        sendButtonClass.onButtonHover();
        sendButtonClass.setMessage("hello there, I'm currently learning java programming partnered with Amazon 🥰✌️ ");
        sendButtonClass.setIntendedMessageToSend("odetolaazeezat2021@gmail.com");
        sendButtonClass.buttonPress();

        forwardButtonClass.setCaption("forward");
        forwardButtonClass.onButtonHover();
        forwardButtonClass.setMessage("Hello world! ");
        forwardButtonClass.setUserToForwardTo("Nigerian citizens");
        forwardButtonClass.buttonPress();
    }
}