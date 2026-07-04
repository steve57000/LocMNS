package edu.steve.java_spring.service.loan;

import edu.steve.java_spring.model.Loan;
import java.util.List;

public interface LoanService {
    List<Loan> findAllLoans();
    Loan findLoanById(Integer id);
    Loan createLoan(Loan loan);
    Loan updateLoan(Integer id, Loan loan);
    boolean deleteLoan(Integer id);

    // Nouvelles méthodes
    List<Loan> findLoansByBorrowerId(Integer borrowerId);
    List<Loan> findLoansByManagerId(Integer managerId);

    // Ou une seule méthode fusionnée :
    // List<Loan> findLoansByUserId(Integer userId);
}
