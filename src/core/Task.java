package core;

import java.time.LocalDateTime;
import java.util.List;

import jsonParser.annotations.JsonOrder;

public class Task {
    @JsonOrder(value = 1)
    private long id;
    @JsonOrder(value = 2)
    private String description;
    @JsonOrder(value = 3)
    private Status status;
    @JsonOrder(value = 4)
    private LocalDateTime createdAt;
    @JsonOrder(value = 5)
    private LocalDateTime updatedAt;
    
    public Task() {}
    public Task(String description, long id) {
        this.id = id;
        this.description = description;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }

    @Override
    public String toString() {
        return (this.status + ", "
                + this.id + ", "
                + this.description + ", "
                + this.createdAt.toString() + ", "
                + ((this.updatedAt == null) ? "null" : this.updatedAt.toString()));
    }

    public void printInfo() {
        String[] created = createdAt.toString().split("T");
        String updateString = "";
        if (updatedAt != null){
            String[] updated = updatedAt.toString().split("T");
            updateString = """
                    Last modification at:
                    \tDate: %s
                    \tTime: %s
                    """.formatted(updated[0], updated[1].split("\\.")[0]);
        }

        System.out.println("""
                Task "%s" (ID: %d):
                    Status: %s
                    Created at:
                        Date: %s
                        Time: %s
                    %s
                """.formatted(description,
                    id,
                    status.compareString(),
                    created[0], created[1].split("\\.")[0],
                    updateString));
    }

    public List<String> getFieldNames() {
        return List.of("status", "id", "description", "createdAt", "updatedAt");
    }
    public long getId() {
        return id;
    }
    public String getDescription() {
        return description;
    }
    public Status getStatus() {
        return status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }    
    public void setStatus(Status status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
}
