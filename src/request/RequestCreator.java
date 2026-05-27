package request;

abstract class RequestCreator {
    public abstract SupportRequest createRequest();

    public void processRequest() {
        SupportRequest request = createRequest();
        request.send();
    }
}