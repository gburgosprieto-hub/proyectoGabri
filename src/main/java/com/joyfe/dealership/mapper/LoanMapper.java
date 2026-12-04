package com.joyfe.dealership.mapper;

import com.joyfe.dealership.dto.LoanResponse;
import com.joyfe.dealership.model.Book;
import com.joyfe.dealership.model.Loan;
import com.joyfe.dealership.model.Member;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan, Book book, Member member) {
        return new LoanResponse(loan.id(), loan.isbn(), book.getTitle(), member.id(), member.name(),
                loan.loanDate(), loan.dueDate(), loan.returnDate(), loan.status());
    }
}
