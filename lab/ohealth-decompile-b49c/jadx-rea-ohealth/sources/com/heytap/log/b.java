package com.heytap.log;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.log.env.cn.cn.AreaEnv;
import com.heytap.log.env.test.test.TestAreaEnv;
import com.oplus.aiunit.vision.cvh;
import com.oplus.aiunit.vision.h66;
import com.oplus.aiunit.vision.ll0;
import com.oplus.aiunit.vision.mw9;
import com.oplus.aiunit.vision.wm0;
import com.oplus.aiunit.vision.z;
import java.net.URLEncoder;
import l80.i;

/* loaded from: classes2.dex */
public class b {
    public static final String a = "com.heytap.log.b";
    public static int[] b = {97, 100, 102, 64, 115, 102, 83, 115, 40, 82, 92, 116, 127, 40, 32, 83, 92, 93, 85, 58, 68, 80, 44, 44};
    public static String c = "";
    public static String d = "222%23";
    public static String e;

    public static String a(String str) {
        try {
            if (TextUtils.isEmpty(c)) {
                c = d + z.b(b, str);
            }
            return (TextUtils.isEmpty(c) || d.equals(c)) ? str : c;
        } catch (Exception unused) {
            return str;
        }
    }

    public static String b(String str) {
        try {
            if (TextUtils.isEmpty(e)) {
                e = d + z.b(b, str);
            }
            if (!TextUtils.isEmpty(e) && !d.equals(e)) {
                return e;
            }
        } catch (Exception unused) {
            Log.e(a, "encry information error !");
        }
        return str;
    }

    public static String c(int i, String str) {
        try {
            if (i != 0) {
                return i != 1 ? i != 2 ? i != 3 ? "" : TestAreaEnv.getHostInternal() : TestAreaEnv.getHostDev() : TestAreaEnv.getHostTest();
            }
            if (TextUtils.isEmpty(str)) {
                str = ll0.a();
            }
            return TextUtils.isEmpty(str) ? "" : ll0.r(str) ? ll0.o(str) ? wm0.a() : ll0.s(str) ? wm0.b() : "" : AreaEnv.getHost();
        } catch (Throwable th) {
            Log.e("NearX-HLog", "makeUploadUrl-->" + th);
            return "";
        }
    }

    public static String d(i iVar) {
        if (iVar == null) {
            return "";
        }
        if (iVar.g() != null) {
            String strA = iVar.g().a();
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
        }
        iVar.m();
        return "";
    }

    public static String e(i.e eVar) {
        if (eVar == null) {
            return "";
        }
        String guid = eVar.getGuid() == null ? "" : eVar.getGuid();
        String strB = eVar.b() == null ? "" : eVar.b();
        String strA = eVar.a() != null ? eVar.a() : "";
        Log.e("HLog", guid + "/" + strB + "/" + strA);
        return guid + "/" + strB + "/" + strA;
    }

    public static String f(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, long j, String str9, String str10, mw9 mw9Var, i iVar, String str11, String str12) {
        if (iVar == null) {
            return "";
        }
        String strReplace = (c(iVar.h(), iVar.w()) + "/usertrace/log/business/report").replace(DBDataCollection.BUSINESS, str);
        String strE = cvh.e(str2, str8, j, i, str5, str11, str12, str6, str7, str3, str4, str9, str10, mw9Var);
        StringBuilder sb = new StringBuilder(strReplace);
        sb.append("?specificId=");
        sb.append(str2);
        sb.append("&reportReason=");
        sb.append(URLEncoder.encode(str8));
        sb.append("&program=");
        sb.append(str7);
        sb.append("&ts=");
        sb.append(j);
        sb.append("&sign=");
        sb.append(strE);
        sb.append("&businessVersion=");
        sb.append(ll0.f(ll0.b()));
        sb.append("&protocolVersion=");
        sb.append("3");
        sb.append("&errorCode=");
        sb.append(i);
        sb.append("&subType=");
        sb.append(str5);
        sb.append("&brand=");
        sb.append(h66.f());
        sb.append("&model=");
        sb.append(Build.MODEL);
        sb.append("&osVersion=");
        sb.append(h66.e());
        sb.append("&romVersion=");
        sb.append(h66.c());
        sb.append("&androidVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append("&imei=");
        sb.append(str11);
        sb.append("&openId=");
        sb.append(str12);
        sb.append("&tracePkg=");
        sb.append(str6);
        if (!TextUtils.isEmpty(str3)) {
            sb.append("&fileName=");
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("&errorMsg=");
            sb.append(str4);
        }
        return sb.toString().replaceAll(" ", "_");
    }

    public static String g(String str, int i, String str2, i iVar) {
        if (iVar == null) {
            return "";
        }
        return ((c(iVar.h(), iVar.w()) + "/usertrace/log/business/levelConfigStatusReport").replace(DBDataCollection.BUSINESS, iVar.c()) + "?traceId=" + str + "&imei=" + a(d(iVar)) + "&openId=" + b(e(iVar.u())) + "&levelStatusCode=" + i + "&levelStatusMsg=" + str2 + "&subBusiness=").replaceAll(" ", "_");
    }

    public static String h(String str, String str2, String str3, int i, String str4, String str5, String str6, i iVar, String str7, String str8) {
        if (iVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder((c(iVar.h(), iVar.w()) + "/usertrace/log/business/upload").replace(DBDataCollection.BUSINESS, str));
        sb.append("?traceId=");
        sb.append(str2);
        sb.append("&businessVersion=");
        sb.append(ll0.f(ll0.b()));
        sb.append("&protocolVersion=");
        sb.append("3");
        sb.append("&errorCode=");
        sb.append(i);
        sb.append("&subType=");
        sb.append(str5);
        sb.append("&brand=");
        sb.append(h66.f());
        sb.append("&model=");
        sb.append(Build.MODEL);
        sb.append("&osVersion=");
        sb.append(h66.e());
        sb.append("&romVersion=");
        sb.append(h66.c());
        sb.append("&androidVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append("&imei=");
        sb.append(str7);
        sb.append("&openId=");
        sb.append(str8);
        sb.append("&tracePkg=");
        sb.append(str6);
        if (!TextUtils.isEmpty(str3)) {
            sb.append("&fileName=");
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("&errorMsg=");
            sb.append(str4);
        }
        return sb.toString().replaceAll(" ", "_");
    }
}
