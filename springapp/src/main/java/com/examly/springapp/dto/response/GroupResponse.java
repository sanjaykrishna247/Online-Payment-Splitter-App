package com.examly.springapp.dto.response;

import java.util.List;

public class GroupResponse {

    private Long id;
    private String name;
    private String ownerName;
    private boolean isArchived;
    private List<UserResponse> members;

    public GroupResponse() {}

    public GroupResponse(Long id, String name, String ownerName,
                         boolean isArchived, List<UserResponse> members) {
        this.id = id;
        this.name = name;
        this.ownerName = ownerName;
        this.isArchived = isArchived;
        this.members = members;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public boolean isArchived() { return isArchived; }
    public void setArchived(boolean archived) { isArchived = archived; }

    public List<UserResponse> getMembers() { return members; }
    public void setMembers(List<UserResponse> members) { this.members = members; }
}
