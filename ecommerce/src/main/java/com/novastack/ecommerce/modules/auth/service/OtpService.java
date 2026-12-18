package com.novastack.ecommerce.modules.auth.service;


import com.novastack.ecommerce.modules.auth.model.OtpCode;
import com.novastack.ecommerce.modules.auth.model.PendingUser;
import com.novastack.ecommerce.modules.auth.repository.OtpRepository;
import com.novastack.ecommerce.modules.auth.repository.PendingUserRepository;
import jakarta.mail.MessagingException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OtpService {

    private static final SecureRandom random = new SecureRandom();

    private final OtpRepository repository;
    private final EmailService emailService;
   private final PendingUserRepository pendingUserRepository;
    private final AuthService authService;


    public OtpService(OtpRepository repository, EmailService emailService, PendingUserRepository pendingUserRepository, AuthService authService) {
        this.repository = repository;
        this.emailService = emailService;
        this.pendingUserRepository = pendingUserRepository;
        this.authService = authService;
    }

    private String generateOtp() {
        int value = random.nextInt(900000) + 100000;

        return String.valueOf(value);
    }

    @Async
    public void createOtp(String email, String templateName) throws MessagingException, IOException {
        String code = generateOtp();
        emailService.sendHtmlEmail(email, "codigo de verificação", code, templateName);
        OtpCode otp = new OtpCode(
                email,
                code,
                LocalDateTime.now().plusMinutes(1)
        );
        repository.save(otp);
    }

    public void deleteOtp(){
        repository.deleteByTime(LocalDateTime.now());
    }

    public void activatePendingUser(String email){
        PendingUser user = this.pendingUserRepository.findByEmail(email);

        authService.activatePendingUser(user);
        return;
    }

    public Boolean verify(String otp, String email) {
        Optional<OtpCode> code = repository.findFirstByEmailOrderByIdDesc(email);


        if(code.isPresent()){
            if(code.get().getOtpHash().equals(otp)){
                return true;
            }

            throw new RuntimeException("codigo incorreto");
        }else{
            throw new RuntimeException("codigo não encontrado no banco de dados");
        }

    }
}