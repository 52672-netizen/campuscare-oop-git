package ticket;

public abstract class Ticket {
    protected int ticketId;
    protected String title, description, location, status;

    public Ticket(int id, String title, String desc, String loc) {
        this.ticketId = id;
        this.title = title;
        this.description = desc;
        this.location = loc;
        this.status = "New";
    }

    public abstract double priorityScore();

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() { return status; }

    public int getId() { return ticketId; }
}
