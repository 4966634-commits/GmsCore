package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class mu0 {
    public final String a;
    public final int b;
    public final byte[] c;
    public long d;
    public Map<String, bee> e;
    public String f;
    public final String g;

    public mu0(String str, int i, byte[] bArr, String str2) {
        this.a = str;
        this.b = i;
        this.c = bArr;
        this.g = str2;
    }

    public boolean a(String str, String str2) {
        bee beeVar = this.e.get(str);
        if (beeVar != null) {
            return beeVar.a(str2);
        }
        return false;
    }

    public String b() {
        return this.g;
    }

    public int c() {
        return this.b;
    }

    public String d() {
        return this.f;
    }

    public void e() {
        this.e = new ConcurrentHashMap();
        for (String str : wim.c(new String(this.c), ";")) {
            int iIndexOf = str.indexOf(Consistents.CONTACT_DOS);
            if (iIndexOf != -1) {
                String strSubstring = str.substring(0, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (TextUtils.equals(strSubstring, "epona") || TextUtils.equals(strSubstring, "tingle")) {
                    this.e.put(strSubstring, new bee(strSubstring2));
                    w1e.b("Package : " + this.a + " Permission : type [" + strSubstring + "] -" + wim.c(strSubstring2, Consistents.CONTACT_DOS));
                }
            }
        }
    }

    public boolean f() {
        return System.currentTimeMillis() - this.d > lz3.a;
    }

    public void g(String str) {
        this.f = str;
    }

    public void h() {
        this.d = System.currentTimeMillis();
    }
}
