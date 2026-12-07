package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.camera.core.processing.util.GLUtils;
import java.util.List;

/* loaded from: classes4.dex */
public class xg0 {
    public final String a;
    public final String b;
    public final List<v32> c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final qp5 h;

    public xg0(String str, String str2, List<v32> list, String str3, String str4, String str5, String str6, qp5 qp5Var) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = qp5Var;
    }

    public static xg0 a(Context context, oz9 oz9Var, String str, String str2, List<v32> list, qp5 qp5Var) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = oz9Var.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strB = b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = GLUtils.VERSION_UNKNOWN;
        }
        return new xg0(str, str2, list, strG, packageName, strB, str3, qp5Var);
    }

    public static String b(PackageInfo packageInfo) {
        return Long.toString(packageInfo.getLongVersionCode());
    }
}
