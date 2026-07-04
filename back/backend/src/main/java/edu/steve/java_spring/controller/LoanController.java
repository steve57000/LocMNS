package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.Loan;
import edu.steve.java_spring.model.Users;
import edu.steve.java_spring.security.CurrentUser;
import edu.steve.java_spring.security.CustomUserDetails;
import edu.steve.java_spring.service.loan.LoanService;
import edu.steve.java_spring.service.user_role.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;
    private final UserRoleService userRoleService;

    @Autowired
    public LoanController(LoanService loanService, UserRoleService userRoleService) {
        this.loanService = loanService;
        this.userRoleService = userRoleService;
    }

    /**
     * Récupérer tous les emprunts :
     * - si l’utilisateur est à un « petit » niveau (≤2), on ne lui renvoie que ses propres emprunts
     * - sinon on renvoie tout
     */
    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans(@CurrentUser CustomUserDetails userDetails) {
        Users currentUser = userDetails.getUser();
        Integer userId = currentUser.getUserId();
        int roleLevel = userRoleService.getUserHighestRoleLevel(userId);

        List<Loan> loans;
        if (roleLevel <= 2) {
            // utilisateur «lambda» → ses seuls emprunts
            loans = loanService.findLoansByBorrowerId(userId);
        } else {
            // manager / admin → tout voir
            loans = loanService.findAllLoans();
        }

        return ResponseEntity.ok(loans);
    }

    /** Récupérer un emprunt par son id */
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Integer id) {
        Loan loan = loanService.findLoanById(id);
        return loan != null
                ? ResponseEntity.ok(loan)
                : ResponseEntity.notFound().build();
    }

    /** Créer un nouvel emprunt */
    @PostMapping
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        Loan created = loanService.createLoan(loan);
        return ResponseEntity.ok(created);
    }

    /** Mettre à jour un emprunt existant */
    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(@PathVariable Integer id, @RequestBody Loan loan) {
        Loan updated = loanService.updateLoan(id, loan);
        return updated != null
                ? ResponseEntity.ok(updated)
                : ResponseEntity.notFound().build();
    }

    /** Supprimer un emprunt */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Integer id) {
        return loanService.deleteLoan(id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
