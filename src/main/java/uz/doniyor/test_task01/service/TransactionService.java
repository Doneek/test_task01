package uz.doniyor.test_task01.service;

import uz.doniyor.test_task01.dto.req.ReqPerformTransaction;
import uz.doniyor.test_task01.dto.req.ReqTransactionList;
import uz.doniyor.test_task01.dto.res.ResPerformTransaction;
import uz.doniyor.test_task01.dto.res.ResTransactionList;

public interface TransactionService {
    ResPerformTransaction performTransaction(ReqPerformTransaction request);

    ResTransactionList getTransactions(ReqTransactionList request);
}
