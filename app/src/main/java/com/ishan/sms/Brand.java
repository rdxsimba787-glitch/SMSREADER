package com.ishan.sms;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * SMS READER - Ishan
 *
 * The credit line is NOT stored as plain text anywhere (not in XML, not in strings).
 * It is AES-256 encrypted, and the key is derived from this app's package name, so
 * changing the package name also breaks decryption. The decrypted text is checked
 * against a SHA-256 hash, and the app refuses to work if the check fails.
 *
 * OPTIONAL (recommended for release): set CERT to the SHA-256 of your release signing
 * certificate (lowercase hex, no colons). A re-signed / repackaged APK will then be rejected.
 */
public final class Brand {
    private Brand() {}

    private static final String SALT = "ISHAN::SMS::READER::v1";
    private static final String IV = "V75VV+RUHfgfbSNys23gXg==";
    private static final String CT = "w45I6LzyRjMbmkKEB3z1FwGMJapVBzcGx+RHkK9BzpE=";
    private static final String H1 = "030a86112ae2a3eb";
    private static final String H2 = "32a8fe31c0f25f22";
    private static final String H3 = "6ef9c5b2fe406143";
    private static final String H4 = "bed3fae67df124b1";

    /** Your release certificate SHA-256 (see README). Empty = certificate check disabled. */
    private static final String CERT = "";

    /** The decrypted credit line, or null if anything was tampered with. */
    public static String text(Context ctx) {
        try {
            byte[] key = MessageDigest.getInstance("SHA-256").digest((ctx.getPackageName() + SALT).getBytes("UTF-8"));
            Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
            c.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"),
                    new IvParameterSpec(Base64.decode(IV, Base64.NO_WRAP)));
            String s = new String(c.doFinal(Base64.decode(CT, Base64.NO_WRAP)), "UTF-8");
            String h = hex(MessageDigest.getInstance("SHA-256").digest(s.getBytes("UTF-8")));
            return h.equals(H1 + H2 + H3 + H4) ? s : null;
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean valid(Context ctx) {
        return text(ctx) != null && certOk(ctx);
    }

    @SuppressWarnings("deprecation")
    private static boolean certOk(Context ctx) {
        if (CERT.isEmpty()) return true;
        if ((ctx.getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0) return true;
        try {
            PackageManager pm = ctx.getPackageManager();
            Signature sig = null;
            if (Build.VERSION.SDK_INT >= 28) {
                android.content.pm.SigningInfo si = pm.getPackageInfo(ctx.getPackageName(),
                        PackageManager.GET_SIGNING_CERTIFICATES).signingInfo;
                if (si != null && si.getApkContentsSigners().length > 0) sig = si.getApkContentsSigners()[0];
            } else {
                Signature[] sigs = pm.getPackageInfo(ctx.getPackageName(), PackageManager.GET_SIGNATURES).signatures;
                if (sigs != null && sigs.length > 0) sig = sigs[0];
            }
            return sig != null && hex(MessageDigest.getInstance("SHA-256").digest(sig.toByteArray())).equals(CERT);
        } catch (Exception e) {
            return false;
        }
    }

    private static String hex(byte[] b) {
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x", x));
        return sb.toString();
    }
}
