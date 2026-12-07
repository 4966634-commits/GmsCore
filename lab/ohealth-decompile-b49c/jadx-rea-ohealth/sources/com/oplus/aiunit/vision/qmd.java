package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class qmd {
    public final List<iw9> a;
    public ws b;
    public e22 c;
    public x85 d;

    public static final class a {
        public static final qmd a = new qmd();
    }

    public static qmd c() {
        return a.a;
    }

    public void a(Uri uri, String str) {
        if (this.a.isEmpty()) {
            f2b.g("OperationProxyFactory", "please register interceptor first");
            return;
        }
        int i = 0;
        while (i < this.a.size()) {
            int i2 = i + 1;
            if (i2 < this.a.size()) {
                this.a.get(i).a(this.a.get(i2));
            }
            i = i2;
        }
        this.a.get(0).c(uri, str, null);
    }

    public void b(Uri uri, String str, Intent intent) {
        if (this.a.isEmpty()) {
            f2b.g("OperationProxyFactory", "please register interceptor first");
            return;
        }
        int i = 0;
        while (i < this.a.size()) {
            int i2 = i + 1;
            if (i2 < this.a.size()) {
                this.a.get(i).a(this.a.get(i2));
            }
            i = i2;
        }
        this.a.get(0).c(uri, str, intent);
    }

    public qmd() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new ws();
        this.c = new e22();
        this.d = new x85();
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
    }
}
