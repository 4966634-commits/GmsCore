package ti;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.aiunit.vision.au9;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lin;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.tka;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.zoh;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class a {
    public static Map<String, String> a(Context context, String str, boolean z) throws NoSuchAlgorithmException, InvalidKeyException {
        boolean zB = zoh.INSTANCE.b(context);
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strB = lin.a(jf8.a()).b();
        String strValueOf2 = String.valueOf(tg0.e);
        Context applicationContext = context.getApplicationContext();
        String str2 = tg0.o;
        String strC = c(context, uy6.a(applicationContext, str2), strReplace, strValueOf, strB, str, strValueOf2, zB);
        TreeMap treeMap = new TreeMap();
        treeMap.put("appid", uy6.a(context.getApplicationContext(), str2));
        treeMap.put("nonce", strReplace);
        treeMap.put("timestamp", strValueOf);
        boolean zEqualsIgnoreCase = "oneplus".equalsIgnoreCase(au9.b().a());
        f2b.c("HttpSignatureUtil", "getHeadersMap oneplus is " + zEqualsIgnoreCase);
        if (zEqualsIgnoreCase && z) {
            treeMap.put("account-type", "ONE_PLUS");
        }
        boolean z2 = (TextUtils.isEmpty(strB) || "-1".equals(strB)) ? false : true;
        if (z2 && z && !zB) {
            treeMap.put(zzfjs.zzad, strB);
        }
        if (zB) {
            treeMap.put("store-mode", "1");
        }
        f2b.o("HttpSignatureUtil", "getHeadersMap timeStamp=" + strValueOf + " hasToken=" + z2 + " signature=" + strC + " needToken=" + z);
        treeMap.put("mobile-unique-id", xim.i());
        treeMap.put("signature", strC.replaceAll("\\s*", ""));
        treeMap.put("versionName", tg0.d);
        treeMap.put("app-version", strValueOf2);
        treeMap.put("app-key-version", tka.d());
        treeMap.put("process-name", c0f.a());
        treeMap.put("Accept-Language", bra.d());
        f2b.c("HttpSignatureUtil", "getHeadersMap map=" + treeMap);
        return treeMap;
    }

    public static String b(String str, String str2, String str3, String str4, String str5, boolean z) {
        TreeMap treeMap = new TreeMap();
        StringBuilder sb = new StringBuilder();
        treeMap.put("appid", str);
        treeMap.put("nonce", str2);
        treeMap.put("timestamp", str3);
        if (!TextUtils.isEmpty(str4) && !"-1".equals(str4) && !z) {
            treeMap.put(zzfjs.zzad, str4);
        }
        if (z) {
            treeMap.put("store-mode", "1");
        }
        treeMap.put("app-version", str5);
        for (Map.Entry entry : treeMap.entrySet()) {
            String str6 = (String) entry.getKey();
            String str7 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str7)) {
                sb.append(str6);
                sb.append(zzfjs.zzaO);
                sb.append(str7);
                sb.append(SmartXAxisRenderer.STR);
            }
        }
        return sb.length() > 1 ? sb.deleteCharAt(sb.length() - 1).toString() : "";
    }

    public static String c(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z) throws NoSuchAlgorithmException, InvalidKeyException {
        String strB;
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            String strA = uy6.a(context.getApplicationContext(), tg0.m);
            Charset charset = StandardCharsets.UTF_8;
            mac.init(new SecretKeySpec(strA.getBytes(charset), mac.getAlgorithm()));
            if (TextUtils.isEmpty(str5)) {
                strB = b(str, str2, str3, str4, str6, z);
            } else {
                strB = b(str, str2, str3, str4, str6, z) + str5.replaceAll("\\s*", "");
            }
            f2b.c("HttpSignatureUtil", "message: " + strB + ", sha256_HMAC: " + Arrays.toString(mac.doFinal(strB.getBytes(charset))));
            return Base64.encodeToString(mac.doFinal(strB.getBytes(charset)), 0);
        } catch (InvalidKeyException e) {
            f2b.g("HttpSignatureUtil", "getSignatureHeaderString() InvalidKeyException e = " + e.getMessage());
            return "";
        } catch (NoSuchAlgorithmException e2) {
            f2b.g("HttpSignatureUtil", "getSignatureHeaderString() NoSuchAlgorithmException e = " + e2.getMessage());
            return "";
        }
    }
}
