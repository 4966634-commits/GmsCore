package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class clr implements Runnable {
    public final /* synthetic */ int i;
    public final /* synthetic */ String j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ nkr n;

    public clr(nkr nkrVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.i = i;
        this.j = str;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.n = nkrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ror rorVarA = this.n.a.A();
        if (!rorVarA.n()) {
            this.n.t(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (this.n.c == 0) {
            if (this.n.b().R()) {
                this.n.c = 'C';
            } else {
                this.n.c = 'c';
            }
        }
        if (this.n.d < 0) {
            this.n.d = 95001L;
        }
        String strSubstring = "2" + "01VDIWEA?".charAt(this.i) + this.n.c + this.n.d + ":" + nkr.s(true, this.j, this.k, this.l, this.m);
        if (strSubstring.length() > 1024) {
            strSubstring = this.j.substring(0, 1024);
        }
        mpr mprVar = rorVarA.f;
        if (mprVar != null) {
            mprVar.b(strSubstring, 1L);
        }
    }
}
