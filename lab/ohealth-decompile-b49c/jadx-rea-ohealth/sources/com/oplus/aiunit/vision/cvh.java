package com.oplus.aiunit.vision;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class cvh {
    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                sb.append("0");
            }
            sb.append(Long.toString(bArr[i] & 255, 16));
        }
        return sb.toString();
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            Log.e("SecurityUtils", "log zip file is null");
            return bArr;
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static String c(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(str.getBytes("UTF-8"), mac.getAlgorithm()));
            return a(mac.doFinal(bArr));
        } catch (Exception e) {
            throw new RuntimeException("HMAC-SHA1 encode error", e);
        }
    }

    public static String d(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (String str : arrayList) {
            sb.append(str);
            sb.append(zzfjs.zzaO);
            sb.append(map.get(str));
            sb.append(SmartXAxisRenderer.STR);
        }
        return sb.toString().substring(0, sb.length() - 1);
    }

    public static String e(String str, String str2, long j, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, mw9 mw9Var) throws NoSuchAlgorithmException, InvalidKeyException {
        HashMap map = new HashMap();
        map.put("specificId", str);
        map.put("reportReason", str2);
        map.put("ts", String.valueOf(j));
        map.put("businessVersion", ll0.f(ll0.b()));
        map.put("protocolVersion", "3");
        map.put("errorCode", String.valueOf(i));
        map.put("subType", str3);
        map.put("brand", h66.f());
        map.put("model", Build.MODEL);
        map.put("osVersion", h66.e());
        map.put("romVersion", h66.c());
        map.put("androidVersion", Build.VERSION.RELEASE);
        map.put(DBTableConstants.UserBoundDeviceTable.IMEI, str4.replace("%23", "#"));
        map.put("openId", str5.replace("%23", "#"));
        map.put("tracePkg", str6);
        map.put("program", str7);
        if (!TextUtils.isEmpty(str8)) {
            map.put("fileName", str8);
        }
        if (!TextUtils.isEmpty(str9)) {
            map.put("errorMsg", str9);
        }
        String str12 = str10 + File.separator + str8;
        String strD = d(map);
        mw9Var.d("NearX-HLog", "签名生成空格替换前参数: " + strD + "url: " + str12);
        String strReplaceAll = strD.replaceAll(" ", "_");
        String strC = c(b(strReplaceAll.getBytes(), fp7.b(str12)), str11);
        mw9Var.d("NearX-HLog", "签名生成空格替换后参数: " + strReplaceAll + "url: " + str12 + "\n sign: " + strC);
        return strC;
    }
}
