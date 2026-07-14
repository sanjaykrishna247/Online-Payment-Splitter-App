package com.examly.springapp.repository;

import com.examly.springapp.model.ExpenseSplit;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExpenseSplitRepository extends JpaRepository<ExpenseSplit, Long> {
    List<ExpenseSplit> findByParticipant(User user);
    List<ExpenseSplit> findByExpenseId(Long expenseId);
    List<ExpenseSplit> findByParticipantAndIsSettledFalse(User user);
}
