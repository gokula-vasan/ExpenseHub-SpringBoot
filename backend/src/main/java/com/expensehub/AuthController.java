package com.expensehub;
import java.time.Instant;
import java.util.*;
import java.nio.charset.StandardCharsets;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder passwords; private final JwtEncoder jwt;
 AuthController(UserRepository users,PasswordEncoder passwords,JwtEncoder jwt){this.users=users;this.passwords=passwords;this.jwt=jwt;}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
 public Map<String,String> register(@Valid @RequestBody Dtos.Register r){String email=r.email().trim().toLowerCase(Locale.ROOT);if(users.findByEmail(email).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");if(r.password().getBytes(StandardCharsets.UTF_8).length>72)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Password exceeds 72 UTF-8 bytes");users.save(new User(r.name().trim(),email,passwords.encode(r.password())));return Map.of("message","Registration successful");}
 @PostMapping("/login") public Dtos.LoginResult login(@Valid @RequestBody Dtos.Login r){User u=users.findByEmail(r.email().trim().toLowerCase(Locale.ROOT)).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));if(!passwords.matches(r.password(),u.password))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials");Instant now=Instant.now();JwtClaimsSet claims=JwtClaimsSet.builder().subject(u.id.toString()).issuedAt(now).expiresAt(now.plusSeconds(86400)).build();String token=jwt.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(),claims)).getTokenValue();return new Dtos.LoginResult(token,"Bearer",new Dtos.UserView(u.id,u.name,u.email));}
}
