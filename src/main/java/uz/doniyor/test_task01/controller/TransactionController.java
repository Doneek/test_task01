package uz.doniyor.test_task01.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.doniyor.test_task01.base.BaseURI;
import uz.doniyor.test_task01.dto.req.ReqPerformTransaction;
import uz.doniyor.test_task01.dto.req.ReqTransactionList;
import uz.doniyor.test_task01.dto.res.ResPerformTransaction;
import uz.doniyor.test_task01.dto.res.ResTransactionList;
import uz.doniyor.test_task01.entity.TransactionEntity;
import uz.doniyor.test_task01.service.TransactionService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(BaseURI.API + BaseURI.TRANSACTION)
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping(BaseURI.CREATE)
    public ResponseEntity<ResPerformTransaction> create(@RequestBody ReqPerformTransaction request) {
        return ResponseEntity.ok(transactionService.performTransaction(request));
    }

    @PostMapping(BaseURI.LIST)
    public ResponseEntity<ResTransactionList> list(@RequestBody ReqTransactionList request) {
        return ResponseEntity.ok(transactionService.getTransactions(request));
    }
}
