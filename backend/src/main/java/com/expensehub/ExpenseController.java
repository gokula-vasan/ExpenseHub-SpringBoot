package com.expensehub;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/expenses")
public class ExpenseController {
 private final ExpenseService service; ExpenseController(ExpenseService service){this.service=service;}
 private Long uid(Jwt jwt){return Long.valueOf(jwt.getSubject());}
 @GetMapping public List<Dtos.ExpenseView> list(@AuthenticationPrincipal Jwt jwt){return service.list(uid(jwt));}
 @GetMapping("/summary") public Dtos.Summary summary(@AuthenticationPrincipal Jwt jwt){return service.summary(uid(jwt));}
 @GetMapping("/{id}") public Dtos.ExpenseView get(@AuthenticationPrincipal Jwt jwt,@PathVariable Long id){return service.get(uid(jwt),id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Dtos.ExpenseView create(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody Dtos.ExpenseInput r){return service.create(uid(jwt),r);}
 @PutMapping("/{id}") public Dtos.ExpenseView update(@AuthenticationPrincipal Jwt jwt,@PathVariable Long id,@Valid @RequestBody Dtos.ExpenseInput r){return service.update(uid(jwt),id,r);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@AuthenticationPrincipal Jwt jwt,@PathVariable Long id){service.delete(uid(jwt),id);}
}
