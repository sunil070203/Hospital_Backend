package com.hms.auth.web;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.auth.model.User;
import com.hms.auth.repo.UserRepository;
import com.hms.auth.security.JwtService;

import lombok.RequiredArgsConstructor;
import lombok.experimental.var;
@RestController @RequestMapping("/auth") @RequiredArgsConstructor
public class AuthController {
  private final UserRepository users;
  private final PasswordEncoder encoder;
  private final JwtService jwt;
  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody User u) {
    u.setPassword(encoder.encode(u.getPassword()));
    return ResponseEntity.ok(users.save(u));
  }
  @PostMapping("/token")
  public ResponseEntity<?> token(@RequestBody Map<String,String> req) {
    var u = users.findByUsername(req.get("username")).orElseThrow();
    if (!encoder.matches(req.get("password"), u.getPassword())) return ResponseEntity.status(401).build();
    String t = jwt.generate(u.getUsername(), Map.of("role", u.getRole()), 24*60*60*1000);
    return ResponseEntity.ok(Map.of("token", t));
  }
  @GetMapping("/validate")
  public ResponseEntity<?> validate(@RequestHeader("Authorization") String auth) {
    try { jwt.parse(auth.replace("Bearer ","")); return ResponseEntity.ok(Map.of("valid", true)); }
    catch (Exception e) { return ResponseEntity.status(401).body(Map.of("valid", false)); }
  }
}
