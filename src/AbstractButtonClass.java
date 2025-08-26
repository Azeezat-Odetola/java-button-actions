interface ButtonPress {
    void buttonPress();
    void onButtonHover();
}

abstract class AbstractButtonClass {
    String caption;

    public void setCaption(String caption){
        this.caption = caption;
    }

}


class SendButtonClass extends AbstractButtonClass implements ButtonPress{
    String message;
    String userToSendTo;

    public void setMessage(String message){
        this.message = message;
    }
    public void setIntendedMessageToSend(String userToSendTo){
        this.userToSendTo = userToSendTo;
    }
    public void onButtonHover(){
        System.out.println("Hovering over the send button.");
    }
    public void buttonPress(){
        System.out.println("Sending your message..." + message + " to " + userToSendTo);
    }

}


class ForwardButtonClass extends AbstractButtonClass implements ButtonPress{
    String message;
    String userToForwardTo;

    public void setMessage(String message){
        this.message = message;
    }
    public void setUserToForwardTo(String userToForwardTo){
        this.userToForwardTo = userToForwardTo;
    }
    @Override
    public void onButtonHover() {
        System.out.println("Hovering over the forward button.");
    }
    public void buttonPress(){
        System.out.println("Forwarding your message... " + message + " to " + userToForwardTo);

    }
}
