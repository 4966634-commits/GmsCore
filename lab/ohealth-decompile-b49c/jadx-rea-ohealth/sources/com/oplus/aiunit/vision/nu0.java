package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class nu0 {
    public String a;
    public int b;
    public byte[] c;
    public long d;
    public Map<String, cee> e;
    public String f;

    public nu0(String str, int i, byte[] bArr) {
        this.a = str;
        this.b = i;
        this.c = bArr;
    }

    public boolean a(String str, String str2) {
        cee ceeVar = this.e.get(str);
        if (ceeVar != null) {
            return ceeVar.a(str2);
        }
        return false;
    }

    public int b() {
        return this.b;
    }

    public byte[] c() {
        return this.c;
    }

    public String d() {
        return this.f;
    }

    public void e() {
        this.e = new ConcurrentHashMap();
        for (String str : vim.c(new String(this.c), ";")) {
            int iIndexOf = str.indexOf(Consistents.CONTACT_DOS);
            if (iIndexOf != -1) {
                String strSubstring = str.substring(0, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (TextUtils.equals(strSubstring, "epona") || TextUtils.equals(strSubstring, "tingle")) {
                    this.e.put(strSubstring, new cee(strSubstring2));
                    v1e.b("Package : " + this.a + " Permission : type [" + strSubstring + "] -" + vim.c(strSubstring2, Consistents.CONTACT_DOS));
                }
            }
        }
    }

    public boolean f() {
        return System.currentTimeMillis() - this.d > nz3.a;
    }

    public void g(String str) {
        this.f = str;
    }

    public void h() {
        this.d = System.currentTimeMillis();
    }
}
