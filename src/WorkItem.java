public final class WorkItem {
    private final String id;
    private final String payload;

    public WorkItem(String id, String payload) {
        this.id = id;
        this.payload = payload;
    }

    public String getId() {
        return id;
    }

    public String getPayload() {
        return payload;
    }

    @Override
    public String toString() {
        return "WorkItem{id='" + id + "', payload='" + payload + "'}";
    }
}