package model;

public class InteractionEvent {

    private final int eventId;
    private final String eventType;
    private final double eventTime;

    public InteractionEvent(int eventId, String eventType, double eventTime) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.eventTime = eventTime;
    }

    public int getEventId() {
        return eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public double getEventTime() {
        return eventTime;
    }
}