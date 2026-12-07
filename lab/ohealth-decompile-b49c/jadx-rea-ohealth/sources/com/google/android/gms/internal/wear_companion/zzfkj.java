package com.google.android.gms.internal.wear_companion;

import android.util.Base64;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class zzfkj {
    public static String zza(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Byte data can not be null");
        }
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b : bArr) {
            sb.append("0123456789ABCDEF".charAt((b >> 4) & 15));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
        return sb.toString();
    }

    public static byte[] zzb(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("String length should be even");
        }
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((zzi(str.charAt(i)) << 4) | zzi(str.charAt(i + 1)));
        }
        return bArr;
    }

    public static byte[] zzc(String str) {
        return Base64.decode(str, 2);
    }

    public static String zzd(String str) {
        return Base64.encodeToString(zzb(str), 2);
    }

    public static String zze(String str) {
        if (str != null) {
            return zza(zzc(str));
        }
        throw new IllegalArgumentException("String can not be null");
    }

    public static String zzf(String str) throws IllegalArgumentException {
        if (str == null) {
            return null;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String zzg(String str) throws IllegalArgumentException {
        try {
            return new String(Base64.decode(str, 2), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String zzh(String str, int i) {
        return (str == null || i <= 0) ? "" : str.length() > i ? str.substring(0, i) : str;
    }

    private static int zzi(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        throw new RuntimeException("invalid hex char '" + c + "'");
    }
}
