package pojos;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Cifrado {
	public static String getSHA1(String texto) {
		MessageDigest digest;
		
		try {
			digest = MessageDigest.getInstance("SHA-1");
			digest.reset();
			digest.update(texto.getBytes("utf8"));
			
			String.format("%40x", new BigInteger(1, digest.digest())).toUpperCase();
		} catch (NoSuchAlgorithmException e) {
			System.out.println(e.getMessage());
		} catch (UnsupportedEncodingException e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	public static String getSal(int size) {
		char[] chars = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
						'a', 'b', 'c', 'd', 'e', 'f'};
		StringBuilder sb = new StringBuilder();
		while (size-- > 0)
			sb.append(chars[(int)(Math.random() * chars.length)]);
		
		return sb.toString();
	}
	
	public static String getSal() {
		return getSal(6);
	}
	
	public static String getHashRobusto(String texto) {
		String sal = getSal();
		String sha1 = getSHA1(texto);
		String salSha1 = sal + sha1;
		String salSha1Cifrado = getSHA1(salSha1);
		
		return sal + salSha1Cifrado;
		
	}
	
}
