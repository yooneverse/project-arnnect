package com.ssafy.arnnect.common.security;

import org.springframework.stereotype.Component;

@Component
public class PersonalDataCryptoBridge {

    private static PersonalDataCryptoService cryptoService;

    public PersonalDataCryptoBridge(PersonalDataCryptoService cryptoService) {
        PersonalDataCryptoBridge.cryptoService = cryptoService;
    }

    public static PersonalDataCryptoService getCryptoService() {
        if (cryptoService == null) {
            throw new IllegalStateException("PersonalDataCryptoService is not initialized");
        }
        return cryptoService;
    }
}
