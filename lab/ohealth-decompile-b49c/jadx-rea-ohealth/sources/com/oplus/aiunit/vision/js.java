package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public class js implements yo9 {
    public static aq9 c;
    public static kji d;
    public int a = 0;
    public boolean b = false;

    public class a implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;

        public a(Context context, String str) {
            this.i = context;
            this.j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            js jsVar = js.this;
            jsVar.g(true, jsVar.b, this.i, this.j);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            js jsVar = js.this;
            jsVar.g(false, jsVar.b, null, null);
        }
    }

    public js(aq9 aq9Var, kji kjiVar) {
        c = aq9Var;
        d = kjiVar;
    }

    @Override // com.oplus.aiunit.vision.yo9
    public void a(Context context) {
        if (c == null) {
            return;
        }
        String simpleName = ((Activity) context).getClass().getSimpleName();
        zbn.a(new a(context, simpleName));
        this.b = false;
        y2b y2bVar = new y2b("activity_lifecycle", simpleName + " start ", (byte) 4, null, null, null);
        kji kjiVar = d;
        if (kjiVar != null) {
            kjiVar.t(y2bVar, e());
        } else {
            c.a(y2bVar, e());
        }
    }

    @Override // com.oplus.aiunit.vision.yo9
    public void b(Context context) {
        if (c == null) {
            return;
        }
        Activity activity = (Activity) context;
        y2b y2bVar = new y2b("activity_lifecycle", activity.getClass().getSimpleName() + " stop ", (byte) 4, null, null, null);
        kji kjiVar = d;
        if (kjiVar != null) {
            kjiVar.t(y2bVar, e());
        } else {
            c.a(y2bVar, e());
        }
        this.b = f(activity);
        zbn.a(new b());
    }

    public int e() {
        return 104;
    }

    public final boolean f(Activity activity) {
        return activity.getChangingConfigurations() != 0;
    }

    public final void g(boolean z, boolean z2, Context context, String str) {
        if (c == null) {
            return;
        }
        if (!z) {
            int i = this.a - 1;
            this.a = i;
            if (i == 0 || z2) {
                y2b y2bVar = new y2b("session", "session end", (byte) 4, null, null, null);
                kji kjiVar = d;
                if (kjiVar != null) {
                    kjiVar.t(y2bVar, e());
                    return;
                } else {
                    c.a(y2bVar, e());
                    return;
                }
            }
            return;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        if (i2 != 0 || z2) {
            return;
        }
        y2b y2bVar2 = new y2b("session", "session start", (byte) 4, null, null, null);
        kji kjiVar2 = d;
        if (kjiVar2 != null) {
            kjiVar2.t(y2bVar2, e());
        } else {
            c.a(y2bVar2, e());
        }
        try {
            y2b y2bVar3 = new y2b("Network_Info", fa1.c(), (byte) 4, null, null, null);
            kji kjiVar3 = d;
            if (kjiVar3 != null) {
                kjiVar3.t(y2bVar3, 104);
            } else {
                c.a(y2bVar3, 103);
            }
        } catch (Exception unused) {
        }
    }
}
