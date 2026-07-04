package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LoanDao extends JpaRepository<Loan, Integer> {
    // Emprunts où l'utilisateur est emprunteur
    List<Loan> findByBorrower_UserId(Integer borrowerId);

    // Emprunts où l'utilisateur est manager
    List<Loan> findByManager_UserId(Integer managerId);

    // (Optionnel) les deux à la fois
    List<Loan> findByBorrower_UserIdOrManager_UserId(Integer borrowerId, Integer managerId);

    /**
     * Renvoie la liste des equipmentId des prêts actifs à la date passée en paramètre.
     * Un prêt est actif si :
     *  - loanDate <= date
     *  - et (returnDate est null OU returnDate >= date)
     */
    @Query("""
        SELECT l.equipment.equipmentId
          FROM Loan l
         WHERE l.loanDate   <= :date
           AND (l.returnDate IS NULL OR l.returnDate >= :date)
    """)
    List<Integer> findLoanedEquipmentIds(@Param("date") LocalDateTime date);
}
