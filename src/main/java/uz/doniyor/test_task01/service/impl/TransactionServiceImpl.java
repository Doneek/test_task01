package uz.doniyor.test_task01.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.doniyor.test_task01.dto.req.ReqPerformTransaction;
import uz.doniyor.test_task01.dto.req.ReqTransactionList;
import uz.doniyor.test_task01.dto.res.ResPerformTransaction;
import uz.doniyor.test_task01.dto.res.ResTransactionList;
import uz.doniyor.test_task01.entity.TransactionEntity;
import uz.doniyor.test_task01.repo.TransactionRepo;
import uz.doniyor.test_task01.service.TransactionService;
import uz.doniyor.test_task01.service.UserService;

import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final UserService userService;
    private final TransactionRepo repo;

    @Override
    public ResPerformTransaction performTransaction(ReqPerformTransaction request) {

        var userOpt = userService.findByUsername(request.getUsername());

        if (userOpt.isEmpty()) {
            return new ResPerformTransaction(false, "User not found");
        }

        var user = userOpt.get();
        var amount = request.getAmount();

        if ("CREDIT".equalsIgnoreCase(request.getType())) {
            user.setBalance(user.getBalance() + amount);
        } else if ("DEBIT".equalsIgnoreCase(request.getType())) {
            if (user.getBalance() < amount) {
                return new ResPerformTransaction(false, "Not enough money");
            }
            user.setBalance(user.getBalance() - amount);
        } else {
            return new ResPerformTransaction(false, "Incorrect transaction type");
        }

        userService.save(user);

        var transaction = new TransactionEntity();
        transaction.setAmount(amount);
        transaction.setType(request.getType().toUpperCase());
        transaction.setDetails(request.getDetails());
        transaction.setUser(user);

        repo.saveAndFlush(transaction);

        return new ResPerformTransaction(true, "Success");

    }

    @Override
    public ResTransactionList getTransactions(ReqTransactionList request) {
        List<TransactionEntity> transactions;

        if (request.getUserId() != null) {
            transactions = repo.findByUser_Identifier(request.getUserId());
        } else if (request.getFrom() != null && request.getTo() != null) {
            transactions = repo.findByCreatedAtBetween(request.getFrom(), request.getTo());
        } else {
            transactions = repo.findAll();
        }

        return ResTransactionList.of(transactions);
    }
}
