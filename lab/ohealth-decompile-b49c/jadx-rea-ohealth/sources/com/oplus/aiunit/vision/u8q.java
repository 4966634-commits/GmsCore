package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class u8q {
    public boolean a;
    public boolean e;
    public boolean f;
    public String h;
    public String i;
    public String j;
    public boolean c = false;
    public boolean b = false;
    public boolean d = false;
    public boolean g = false;

    public u8q(boolean z) {
        this.a = z;
        this.f = z;
        this.e = z;
    }

    public String a() {
        return this.h;
    }

    public void b(String str) {
        this.h = str;
    }

    public void c(boolean z) {
        this.a = z;
        this.f = z;
        this.e = z;
    }

    public String d() {
        return this.i;
    }

    public void e(String str) {
        this.i = str;
    }

    public String f() {
        return this.j;
    }

    public void g(String str) {
        this.j = str;
    }

    public boolean h() {
        return this.f;
    }

    public boolean i() {
        return this.a;
    }

    public String toString() {
        return "BleReportProfiles [sdkPermission=" + this.a + ", automaticUploadErrorReport=" + this.b + ", automaticUploadActionReport=" + this.c + ", automaticUploadStatisticReport=" + this.d + ", saveErrorReport=" + this.e + ", saveActionReport=" + this.f + ", saveStatisticReport=" + this.g + ", filePath=" + this.h + ", userName=" + this.i + ", appVersion=" + this.j + "]";
    }
}
