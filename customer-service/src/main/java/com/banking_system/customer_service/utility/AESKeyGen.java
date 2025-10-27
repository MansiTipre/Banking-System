package com.banking_system.customer_service.utility;

import javax.crypto.KeyGenerator;
import java.util.Base64;

public class AESKeyGen {
    public static void main(String[] args) throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256); // 256-bit AES key
        byte[] key = keyGen.generateKey().getEncoded();
        String base64Key = Base64.getEncoder().encodeToString(key);
        System.out.println(base64Key);
    }
}
