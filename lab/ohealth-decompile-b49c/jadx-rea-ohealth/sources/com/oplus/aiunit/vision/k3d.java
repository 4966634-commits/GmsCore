package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.browser.trusted.sharing.ShareTarget;
import java.io.File;
import java.util.Map;

/* loaded from: classes2.dex */
public class k3d {
    public String a = ShareTarget.METHOD_POST;
    public String b;
    public Map<String, String> c;
    public Map<String, String> d;
    public String e;
    public File f;
    public j3d g;

    public k3d a(Map<String, String> map) {
        if (this.c == null) {
            this.c = new ArrayMap();
        }
        this.c.putAll(map);
        return this;
    }

    public File b() {
        return this.f;
    }

    public Map<String, String> c() {
        return this.c;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = ShareTarget.METHOD_POST;
        }
        return this.a;
    }

    public j3d f() {
        return this.g;
    }

    public Map<String, String> g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public void i(File file) {
        this.f = file;
    }

    public void j(String str) {
        this.a = str;
    }

    public k3d k(j3d j3dVar) {
        this.g = j3dVar;
        return this;
    }

    public k3d l(String str) {
        this.b = str;
        return this;
    }
}
