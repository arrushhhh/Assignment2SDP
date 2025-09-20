public abstract class Logistics {
    public final void planDelivery() {
        Transport transport = createTransport();
        prepareTransport(transport);
        transport.deliver();
    }

    protected abstract Transport createTransport();

    private void prepareTransport(Transport transport) {
        System.out.println("Preparing transport" + transport.getClass().getSimpleName());
    }
}
