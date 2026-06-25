package com.ssafy.arnnect.member.domain.entity;

import com.ssafy.arnnect.common.security.PersonalDataCryptoBridge;
import com.ssafy.arnnect.common.security.PersonalDataCryptoService;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Objects;

@Entity
@Table(name = "member")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Member {

    private static final DateTimeFormatter BIRTH_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(name = "member_uuid", nullable = false, length = 36)
    private String memberUuid;

    @Column(name = "name", nullable = false, length = 255)
    private String nameEncrypted;

    @Transient
    private String name;

    @Column(name = "email", nullable = false, length = 64)
    private String emailHash;

    @Column(name = "email_encrypted", length = 512)
    private String emailEncrypted;

    @Transient
    private String email;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "phone", nullable = false, length = 64)
    private String phoneHash;

    @Column(name = "phone_encrypted", length = 512)
    private String phoneEncrypted;

    @Transient
    private String phone;

    @Column(name = "birth", nullable = false, length = 255)
    private String birthEncrypted;

    @Transient
    private LocalDate birth;

    @Column(name = "nickname", nullable = false, length = 50)
    private String nickname;

    @Column(name = "origin_profile_image_name", length = 255)
    private String originProfileImageName;

    @Column(name = "saved_profile_image_name", length = 255)
    private String savedProfileImageName;

    @Column(name = "is_agree", nullable = false)
    private Boolean isAgree;

    @Column(name = "is_deleted")
    private Boolean isDeleted;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, columnDefinition = "ENUM('GENERAL','ARTIST')")
    private UserRole role = UserRole.GENERAL;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    public void encodePassword(String encoded) {
        this.password = encoded;
    }

    public void updateNickname(String nickname) {
        if (nickname != null && !nickname.trim().isEmpty()) {
            this.nickname = nickname;
        }
    }

    public void updateProfileImage(Map<String, String> profileImageName) {
        this.savedProfileImageName = profileImageName.get("saved");
        this.originProfileImageName = profileImageName.get("origin");
    }

    public void deleteMember() {
        this.isDeleted = true;
    }

    @PrePersist
    @PreUpdate
    private void protectSensitiveData() {
        PersonalDataCryptoService cryptoService = PersonalDataCryptoBridge.getCryptoService();

        String resolvedName = cryptoService.normalizeText(
                this.name != null ? this.name : cryptoService.decrypt(this.nameEncrypted)
        );
        String resolvedEmail = cryptoService.normalizeEmail(
                this.email != null ? this.email : resolveLegacyEmail(cryptoService)
        );
        String resolvedPhone = cryptoService.normalizePhone(
                this.phone != null ? this.phone : resolveLegacyPhone(cryptoService)
        );
        LocalDate resolvedBirth = this.birth != null ? this.birth : resolveBirth(cryptoService);

        this.name = Objects.requireNonNull(resolvedName, "name is required");
        this.email = Objects.requireNonNull(resolvedEmail, "email is required");
        this.phone = Objects.requireNonNull(resolvedPhone, "phone is required");
        this.birth = Objects.requireNonNull(resolvedBirth, "birth is required");

        this.nameEncrypted = cryptoService.encrypt(this.name);
        this.emailHash = cryptoService.hashEmail(this.email);
        this.emailEncrypted = cryptoService.encrypt(this.email);
        this.phoneHash = cryptoService.hashPhone(this.phone);
        this.phoneEncrypted = cryptoService.encrypt(this.phone);
        this.birthEncrypted = cryptoService.encrypt(BIRTH_FORMATTER.format(this.birth));
    }

    @PostLoad
    @PostPersist
    @PostUpdate
    private void restoreSensitiveData() {
        PersonalDataCryptoService cryptoService = PersonalDataCryptoBridge.getCryptoService();

        this.name = cryptoService.decrypt(this.nameEncrypted);
        this.email = resolveLegacyEmail(cryptoService);
        this.phone = resolveLegacyPhone(cryptoService);
        this.birth = resolveBirth(cryptoService);
    }

    public boolean requiresSensitiveDataMigration() {
        PersonalDataCryptoService cryptoService = PersonalDataCryptoBridge.getCryptoService();

        return !cryptoService.isEncrypted(this.nameEncrypted)
                || !cryptoService.isEncrypted(this.emailEncrypted)
                || !cryptoService.isEncrypted(this.phoneEncrypted)
                || !cryptoService.isEncrypted(this.birthEncrypted)
                || !Objects.equals(this.emailHash, cryptoService.hashEmail(resolveLegacyEmail(cryptoService)))
                || !Objects.equals(this.phoneHash, cryptoService.hashPhone(resolveLegacyPhone(cryptoService)));
    }

    public String getName() {
        if (this.name == null && this.nameEncrypted != null) {
            this.name = PersonalDataCryptoBridge.getCryptoService().decrypt(this.nameEncrypted);
        }
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        if (this.email == null) {
            this.email = resolveLegacyEmail(PersonalDataCryptoBridge.getCryptoService());
        }
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        if (this.phone == null) {
            this.phone = resolveLegacyPhone(PersonalDataCryptoBridge.getCryptoService());
        }
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getBirth() {
        if (this.birth == null && this.birthEncrypted != null) {
            this.birth = resolveBirth(PersonalDataCryptoBridge.getCryptoService());
        }
        return this.birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    private String resolveLegacyEmail(PersonalDataCryptoService cryptoService) {
        if (this.emailEncrypted != null && !this.emailEncrypted.isBlank()) {
            return cryptoService.normalizeEmail(cryptoService.decrypt(this.emailEncrypted));
        }
        return cryptoService.isSha256Hex(this.emailHash) ? null : cryptoService.normalizeEmail(this.emailHash);
    }

    private String resolveLegacyPhone(PersonalDataCryptoService cryptoService) {
        if (this.phoneEncrypted != null && !this.phoneEncrypted.isBlank()) {
            return cryptoService.normalizePhone(cryptoService.decrypt(this.phoneEncrypted));
        }
        return cryptoService.isSha256Hex(this.phoneHash) ? null : cryptoService.normalizePhone(this.phoneHash);
    }

    private LocalDate resolveBirth(PersonalDataCryptoService cryptoService) {
        if (this.birthEncrypted == null || this.birthEncrypted.isBlank()) {
            return null;
        }
        return LocalDate.parse(cryptoService.decrypt(this.birthEncrypted), BIRTH_FORMATTER);
    }
}
