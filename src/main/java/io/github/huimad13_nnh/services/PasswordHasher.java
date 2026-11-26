package io.github.huimad13_nnh.services;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

// PBKDF2 có sẵn trong JDK, khỏi thêm spring-security-crypto
public final class PasswordHasher {
	private static final int ITERATIONS = 210_000;
	private static final SecureRandom RANDOM = new SecureRandom();

	private PasswordHasher() {
	}

	public static String hash(String raw) {
		byte[] salt = new byte[16];
		RANDOM.nextBytes(salt);
		Base64.Encoder b64 = Base64.getEncoder();
		return b64.encodeToString(salt) + ":" + b64.encodeToString(pbkdf2(raw, salt));
	}

	public static boolean matches(String raw, String stored) {
		String[] parts = stored.split(":");
		if (parts.length != 2) return false;
		Base64.Decoder b64 = Base64.getDecoder();
		return MessageDigest.isEqual(pbkdf2(raw, b64.decode(parts[0])), b64.decode(parts[1]));
	}

	private static byte[] pbkdf2(String raw, byte[] salt) {
		try {
			PBEKeySpec spec = new PBEKeySpec(raw.toCharArray(), salt, ITERATIONS, 256);
			return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
		} catch (Exception e) {
			throw new IllegalStateException(e);
		}
	}
}
