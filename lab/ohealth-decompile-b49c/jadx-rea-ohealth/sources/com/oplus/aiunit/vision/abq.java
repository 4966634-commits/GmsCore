package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.apache.commons.codec.CharEncoding;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes6.dex */
public class abq {
    public static Pair<String, String> a(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKey secretKeyJ = j(str);
            if (secretKeyJ == null) {
                return null;
            }
            cipher.init(1, secretKeyJ);
            return new Pair<>(Base64.encodeToString(cipher.doFinal(bArr), 2), Base64.encodeToString(cipher.getIV(), 2));
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1018");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return null;
        }
    }

    public static String b(Context context, String str, String str2) throws NoSuchAlgorithmException {
        Signature[] signatureArr;
        try {
            signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1011 ");
            sb.append(e.getMessage());
            Log.e("IDHelper", sb.toString() != null ? e.getMessage() : e.getLocalizedMessage());
            signatureArr = null;
        }
        if (signatureArr == null) {
            return null;
        }
        for (Signature signature : signatureArr) {
            if ("SHA1".equals(str2)) {
                byte[] byteArray = signature.toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest == null) {
                        return null;
                    }
                    byte[] bArrDigest = messageDigest.digest(byteArray);
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb2.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    return sb2.toString();
                } catch (NoSuchAlgorithmException e2) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("1012 ");
                    sb3.append(e2.getMessage());
                    Log.e("IDHelper", sb3.toString() != null ? e2.getMessage() : e2.getLocalizedMessage());
                    return null;
                }
            }
        }
        return null;
    }

    public static String c(Context context, String str, HashMap<String, gbq> map) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        long j;
        if (map.isEmpty() || !map.containsKey(str)) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("cache", 0);
                if (map.containsKey("GUID")) {
                    j = 0;
                } else {
                    String string = sharedPreferences.getString("GUID", null);
                    long j2 = sharedPreferences.getLong("GUID_TIME", 0L);
                    j = 0;
                    String string2 = sharedPreferences.getString("GUID_IV", null);
                    if (string != null && j2 != 0 && string2 != null) {
                        try {
                            byte[] bArrG = g("StdIdAppKey", string, string2);
                            if (bArrG != null) {
                                map.put("GUID", new gbq(new String(bArrG, CharEncoding.ISO_8859_1), j2));
                            }
                        } catch (UnsupportedEncodingException e) {
                            Log.e("IDHelper", e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
                        }
                    }
                }
                if (!map.containsKey("APID")) {
                    String string3 = sharedPreferences.getString("APID", null);
                    long j3 = j;
                    long j4 = sharedPreferences.getLong("APID_TIME", j3);
                    String string4 = sharedPreferences.getString("APID_IV", null);
                    if (string3 != null && j4 != j3 && string4 != null) {
                        try {
                            byte[] bArrG2 = g("StdIdAppKey", string3, string4);
                            if (bArrG2 != null) {
                                map.put("APID", new gbq(new String(bArrG2, CharEncoding.ISO_8859_1), j4));
                            }
                        } catch (UnsupportedEncodingException e2) {
                            Log.e("IDHelper", e2.getMessage() != null ? e2.getMessage() : e2.getLocalizedMessage());
                        }
                    }
                }
                if (!map.containsKey("DUID")) {
                    String string5 = sharedPreferences.getString("DUID", null);
                    long j5 = sharedPreferences.getLong("DUID_TIME", 0L);
                    if (string5 != null && j5 != 0) {
                        map.put("DUID", new gbq(string5, j5));
                    }
                }
                if (!map.containsKey("AUID")) {
                    String string6 = sharedPreferences.getString("AUID", null);
                    long j6 = sharedPreferences.getLong("AUID_TIME", 0L);
                    if (string6 != null && j6 != 0) {
                        map.put("AUID", new gbq(string6, j6));
                    }
                }
            } catch (IllegalStateException e3) {
                StringBuilder sb = new StringBuilder();
                sb.append("1020:");
                sb.append(e3.getMessage());
                Log.e("IDHelper", sb.toString() != null ? e3.getMessage() : e3.getLocalizedMessage());
            }
        }
        if (map.containsKey(str)) {
            gbq gbqVar = map.get(str);
            if (gbqVar.a(str)) {
                return gbqVar.a;
            }
        }
        return "";
    }

    public static String d(String str) {
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception e) {
            hbq.a("4025: " + e.toString());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(Context context, gbq gbqVar, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (gbqVar == null || str.equals("OUID") || str.equals("OUID_STATUS") || str == "OUID" || str == "OUID_STATUS") {
            return;
        }
        try {
            char c = 0;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("cache", 0).edit();
            int iHashCode = str.hashCode();
            if (iHashCode != 2015626) {
                if (iHashCode != 2020431) {
                    if (iHashCode != 2109804) {
                        c = (iHashCode == 2199177 && str.equals("GUID")) ? (char) 1 : (char) 65535;
                    } else if (str.equals("DUID")) {
                        c = 3;
                    }
                } else if (str.equals("AUID")) {
                    c = 2;
                }
            } else if (!str.equals("APID")) {
            }
            if (c == 0) {
                Pair<String, String> pairA = a("StdIdAppKey", gbqVar.a.getBytes());
                if (pairA != null) {
                    editorEdit.putString("APID", (String) pairA.first);
                    editorEdit.putLong("APID_TIME", gbqVar.b);
                    editorEdit.putString("APID_IV", (String) pairA.second);
                }
            } else if (c == 1) {
                Pair<String, String> pairA2 = a("StdIdAppKey", gbqVar.a.getBytes());
                if (pairA2 != null) {
                    editorEdit.putString("GUID", (String) pairA2.first);
                    editorEdit.putLong("GUID_TIME", gbqVar.b);
                    editorEdit.putString("GUID_IV", (String) pairA2.second);
                }
            } else if (c == 2) {
                editorEdit.putString("AUID", gbqVar.a);
                editorEdit.putLong("AUID_TIME", gbqVar.b);
            } else if (c == 3) {
                editorEdit.putString("DUID", gbqVar.a);
                editorEdit.putLong("DUID_TIME", gbqVar.b);
            }
            editorEdit.apply();
        } catch (IllegalStateException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1019:");
            sb.append(e.getMessage());
            Log.e("IDHelper", sb.toString() != null ? e.getMessage() : e.getLocalizedMessage());
        }
    }

    public static boolean f(Context context, String str) {
        return Build.VERSION.SDK_INT > 29 || h(context, "android").equals(h(context, str));
    }

    public static byte[] g(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            byte[] bArrDecode2 = Base64.decode(str3, 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArrDecode2);
            SecretKey secretKeyJ = j(str);
            if (secretKeyJ == null) {
                return null;
            }
            cipher.init(2, secretKeyJ, gCMParameterSpec);
            return cipher.doFinal(bArrDecode);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1015:");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h(Context context, String str) throws PackageManager.NameNotFoundException, IOException, CertificateException {
        Signature[] signatureArr;
        ArrayList arrayList = new ArrayList();
        if (str == null || context == null || str.length() == 0) {
            signatureArr = null;
        } else {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
                if (packageInfo != null) {
                    signatureArr = packageInfo.signatures;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (signatureArr == null) {
            return "";
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            for (Signature signature : signatureArr) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
                try {
                    byte[] encoded = ((X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream)).getEncoded();
                    StringBuffer stringBuffer = new StringBuffer(encoded.length);
                    for (byte b : encoded) {
                        String hexString = Integer.toHexString(((char) b) & 255);
                        if (hexString.length() < 2) {
                            stringBuffer.append(0);
                        }
                        stringBuffer.append(hexString.toUpperCase());
                    }
                    String string = stringBuffer.toString();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                        messageDigest.update(string.getBytes());
                        String str2 = String.format("%032x", new BigInteger(1, messageDigest.digest()));
                        if (!arrayList.contains(str2)) {
                            arrayList.add(str2);
                        }
                        byteArrayInputStream.close();
                    } catch (NoSuchAlgorithmException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                } catch (Throwable th) {
                    byteArrayInputStream.close();
                    throw th;
                }
            }
            if (arrayList.isEmpty()) {
                return "";
            }
            Collections.sort(arrayList);
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArr) {
                sb.append(str3);
                sb.append(Consistents.CONTACT_DOS);
            }
            String strSubstring = sb.toString().substring(0, sb.toString().length() - 1);
            return TextUtils.isEmpty(strSubstring) ? "" : strSubstring.length() > 32 ? strSubstring.substring(0, 32) : strSubstring;
        } catch (IOException | CertificateException unused2) {
            return "";
        }
    }

    public static SecretKey i(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            Log.e("IDHelper", "generateSecretKey, alias:" + str);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            return keyGenerator.generateKey();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1017:");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return null;
        }
    }

    public static SecretKey j(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry(str, null);
            secretKey = entry != null ? ((KeyStore.SecretKeyEntry) entry).getSecretKey() : null;
            return secretKey == null ? i(str) : secretKey;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1016:");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
            return secretKey;
        }
    }

    public static long k(String str) {
        str.getClass();
        switch (str) {
            case "APID":
            case "GUID":
                return 259200000L;
            case "AUID":
                return 604800000L;
            case "DUID":
                return 86400000L;
            case "OUID":
            case "OUID_STATUS":
                return SDKConfig.ACCOUNT_INTERVAL_TIME;
            default:
                return 0L;
        }
    }
}
