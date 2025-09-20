package uz.doniyor.test_task01.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.doniyor.test_task01.base.BaseURI;
import uz.doniyor.test_task01.dto.req.ReqUserCreate;
import uz.doniyor.test_task01.dto.req.ReqUserUpdate;
import uz.doniyor.test_task01.dto.res.ResUserCreate;
import uz.doniyor.test_task01.dto.res.ResUserInfo;
import uz.doniyor.test_task01.dto.res.ResUserList;
import uz.doniyor.test_task01.dto.res.ResUserUpdate;
import uz.doniyor.test_task01.service.UserService;

@RestController
@RequestMapping(BaseURI.API + BaseURI.USER)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(BaseURI.CREATE)
    public ResponseEntity<ResUserCreate> create(@RequestBody ReqUserCreate requets) {
        return ResponseEntity.ok(userService.createUser(requets));
    }

    @PostMapping(BaseURI.UPDATE + "/{userId}")
    public ResponseEntity<ResUserUpdate> update(@PathVariable String userId, @RequestBody ReqUserUpdate request) {
        return ResponseEntity.ok(userService.updateUser(userId, request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ResUserInfo> getUserById(@PathVariable String userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @GetMapping(BaseURI.LIST)
    public ResponseEntity<ResUserList> usersList() {
        return ResponseEntity.ok(userService.getUserList());
    }

}
