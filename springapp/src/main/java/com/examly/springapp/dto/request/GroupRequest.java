package com.examly.springapp.dto.request;

import javax.validation.constraints.NotBlank;
import java.util.List;

public class GroupRequest {

    @NotBlank(message = "Group name cannot be blank")
    private String name;

    private List<String> memberEmails;

    public GroupRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<String> getMemberEmails() { return memberEmails; }
    public void setMemberEmails(List<String> memberEmails) {
        this.memberEmails = memberEmails;
    }
}
