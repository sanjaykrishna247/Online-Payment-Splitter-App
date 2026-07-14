package com.examly.springapp.controller;
import com.examly.springapp.dto.request.GroupExpenseRequest;
import com.examly.springapp.dto.request.GroupRequest;
import com.examly.springapp.dto.response.GroupResponse;
import com.examly.springapp.dto.response.UserResponse;
import com.examly.springapp.model.Expense;
import com.examly.springapp.model.Group;
import com.examly.springapp.model.GroupMember;
import com.examly.springapp.model.User;
import com.examly.springapp.service.GroupService;
import com.examly.springapp.service.UserService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    @Autowired
    private GroupService groupService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<GroupResponse> createGroup(Authentication authentication,
                                                      @Valid @RequestBody GroupRequest request) {
        User owner = userService.getByEmail(authentication.getName());
        Group group = groupService.createGroup(request.getName(), owner, request.getMemberEmails());
        return new ResponseEntity<>(toGroupResponse(group), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GroupResponse>> getMyGroups(Authentication authentication) {
        User user = userService.getByEmail(authentication.getName());
        List<GroupResponse> groups = groupService.getGroupsForUser(user).stream()
                .map(this::toGroupResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(groups);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupResponse> getGroup(@PathVariable Long id) {
        return ResponseEntity.ok(toGroupResponse(groupService.getGroupById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupResponse> updateGroup(@PathVariable Long id,
                                                      @Valid @RequestBody GroupRequest request) {
        return ResponseEntity.ok(toGroupResponse(groupService.updateGroup(id, request.getName())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GroupResponse> archiveGroup(@PathVariable Long id) {
        return ResponseEntity.ok(toGroupResponse(groupService.archiveGroup(id)));
    }
    @PostMapping("/{groupId}/expenses")
    public ResponseEntity<Expense> addGroupExpense(
            @PathVariable Long groupId,
            @RequestBody GroupExpenseRequest request,
            Authentication authentication) {

        User payer = userService.getByEmail(authentication.getName());
        Expense expense = groupService.addGroupExpense(groupId, request, payer);
        return new ResponseEntity<>(expense, HttpStatus.CREATED);
    }

    private GroupResponse toGroupResponse(Group group) {
        List<UserResponse> members = groupService.getMembers(group).stream()
                .map(GroupMember::getUser)
                .map(u -> new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getRole().name()))
                .collect(Collectors.toList());

        return new GroupResponse(
                group.getId(),
                group.getName(),
                group.getOwner().getName(),
                group.isArchived(),
                members
        );
    }
}
