package com.examly.springapp.service;

import com.examly.springapp.dto.request.GroupExpenseRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Expense;
import com.examly.springapp.model.ExpenseSplit;
import com.examly.springapp.model.Group;
import com.examly.springapp.model.GroupMember;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ExpenseRepository;
import com.examly.springapp.repository.ExpenseSplitRepository;
import com.examly.springapp.repository.GroupMemberRepository;
import com.examly.springapp.repository.GroupRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GroupService {

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private GroupMemberRepository groupMemberRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private ExpenseSplitRepository expenseSplitRepository;

    public Group createGroup(String name, User owner) {
        Group group = new Group(name, owner);
        Group saved = groupRepository.save(group);

        GroupMember member = new GroupMember();
        member.setGroup(saved);
        member.setUser(owner);
        member.setOwner(true);
        groupMemberRepository.save(member);

        return saved;
    }

    public Group createGroup(String name, User owner, List<String> memberEmails) {
        Group saved = createGroup(name, owner);

        if (memberEmails != null) {
            for (String email : memberEmails) {
                userRepository.findByEmail(email).ifPresent(member -> {
                    if (!member.getId().equals(owner.getId())
                            && !groupMemberRepository.existsByGroupAndUser(saved, member)) {
                        GroupMember gm = new GroupMember();
                        gm.setGroup(saved);
                        gm.setUser(member);
                        gm.setOwner(false);
                        groupMemberRepository.save(gm);
                    }
                });
            }
        }

        return saved;
    }

    public List<GroupMember> getMembers(Group group) {
        return groupMemberRepository.findByGroup(group);
    }

    public Expense addGroupExpense(Long groupId, GroupExpenseRequest request, User payer) {
        Group group = getGroupById(groupId);

        Expense expense = new Expense();
        expense.setName(request.getName());
        expense.setAmount(request.getAmount().doubleValue());
        expense.setCategory("Group Expense");
        expense.setGroupId(group.getId());
        expense.setPayerUserId(payer.getId());
        expenseRepository.save(expense);

        List<String> participantEmails = request.getParticipantEmails();
        if (participantEmails != null && !participantEmails.isEmpty()) {
            BigDecimal splitAmount = request.getAmount()
                .divide(BigDecimal.valueOf(participantEmails.size()), 2, java.math.RoundingMode.HALF_UP);

            for (String email : participantEmails) {
                User participant = userRepository.findByEmail(email).orElse(null);
                if (participant != null && !participant.getId().equals(payer.getId())) {
                    ExpenseSplit split = new ExpenseSplit();
                    split.setExpense(expense);
                    split.setParticipant(participant);
                    split.setAmountOwed(splitAmount);
                    split.setSettled(false);
                    expenseSplitRepository.save(split);
                }
            }
        }

        return expense;
    }

    public List<Group> getGroupsForUser(User user) {
        return groupMemberRepository.findByUser(user).stream()
                .map(GroupMember::getGroup)
                .collect(Collectors.toList());
    }

    public Group getGroupById(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found with id: " + id));
    }

    public Group updateGroup(Long id, String name) {
        Group group = getGroupById(id);
        group.setName(name);
        return groupRepository.save(group);
    }

    public Group archiveGroup(Long id) {
        Group group = getGroupById(id);
        group.setArchived(true);
        return groupRepository.save(group);
    }
}
