package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zhm;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public class zup {
    public final Executor a;
    public final o07 b;
    public final fvp c;
    public final zhm d;

    public zup(Executor executor, o07 o07Var, fvp fvpVar, zhm zhmVar) {
        this.a = executor;
        this.b = o07Var;
        this.c = fvpVar;
        this.d = zhmVar;
    }

    public static /* synthetic */ Object a(zup zupVar) {
        Iterator<eun> it = zupVar.b.K().iterator();
        while (it.hasNext()) {
            zupVar.c.a(it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: com.oplus.aiunit.vision.xup
            @Override // java.lang.Runnable
            public final void run() {
                zup zupVar = this.i;
                zupVar.d.v(new zhm.a() { // from class: com.oplus.aiunit.vision.yup
                    @Override // com.oplus.aiunit.vision.zhm.a
                    public final Object execute() {
                        return zup.a(zupVar);
                    }
                });
            }
        });
    }
}
