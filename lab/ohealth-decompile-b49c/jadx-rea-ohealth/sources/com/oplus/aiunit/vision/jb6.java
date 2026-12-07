package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;

/* loaded from: classes7.dex */
public class jb6 {
    public zpi a;
    public int b;
    public boolean c = false;
    public mxe d = new zt7();

    public jb6(int i, zpi zpiVar) {
        this.b = i;
        this.a = zpiVar;
    }

    public zpi a(List<zpi> list, boolean z) {
        return this.d.b(list, b(z));
    }

    public zpi b(boolean z) {
        zpi zpiVar = this.a;
        if (zpiVar == null) {
            return null;
        }
        return z ? zpiVar.c() : zpiVar;
    }

    public int c() {
        return this.b;
    }

    public Rect d(zpi zpiVar) {
        return this.d.d(zpiVar, this.a);
    }

    public void e(mxe mxeVar) {
        this.d = mxeVar;
    }
}
