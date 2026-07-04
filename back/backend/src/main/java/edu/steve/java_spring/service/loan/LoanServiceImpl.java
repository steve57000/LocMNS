package edu.steve.java_spring.service.loan;

import edu.steve.java_spring.dao.LoanDao;
import edu.steve.java_spring.model.Loan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanDao loanDao;

    @Autowired
    public LoanServiceImpl(LoanDao loanDao) {
        this.loanDao = loanDao;
    }

    @Override
    public List<Loan> findAllLoans() {
        return loanDao.findAll();
    }

    @Override
    public Loan findLoanById(Integer id) {
        return loanDao.findById(id).orElse(null);
    }

    @Override
    public Loan createLoan(Loan loan) {
        return loanDao.save(loan);
    }

    @Override
    public Loan updateLoan(Integer id, Loan loan) {
        if (!loanDao.existsById(id)) {
            return null;
        }
        loan.setLoanId(id);
        return loanDao.save(loan);
    }

    @Override
    public boolean deleteLoan(Integer id) {
        if (!loanDao.existsById(id)) {
            return false;
        }
        loanDao.deleteById(id);
        return true;
    }

    @Override
    public List<Loan> findLoansByBorrowerId(Integer borrowerId) {
        return loanDao.findByBorrower_UserId(borrowerId);
    }

    @Override
    public List<Loan> findLoansByManagerId(Integer managerId) {
        return loanDao.findByManager_UserId(managerId);
    }

    // Si vous préférez une seule méthode :
    // @Override
    // public List<Loan> findLoansByUserId(Integer userId) {
    //     return loanDao.findByBorrower_UserIdOrManager_UserId(userId, userId);
    // }
}
