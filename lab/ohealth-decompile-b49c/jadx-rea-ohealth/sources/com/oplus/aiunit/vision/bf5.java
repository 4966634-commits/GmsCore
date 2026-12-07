package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zhm;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* loaded from: classes9.dex */
public class bf5 implements gqh {
    public static final Logger f = Logger.getLogger(run.class.getName());
    public final fvp a;
    public final Executor b;
    public final pz0 c;
    public final o07 d;
    public final zhm e;

    public bf5(Executor executor, pz0 pz0Var, fvp fvpVar, o07 o07Var, zhm zhmVar) {
        this.b = executor;
        this.c = pz0Var;
        this.a = fvpVar;
        this.d = o07Var;
        this.e = zhmVar;
    }

    public static /* synthetic */ Object b(bf5 bf5Var, eun eunVar, i07 i07Var) {
        bf5Var.d.F(eunVar, i07Var);
        bf5Var.a.a(eunVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final bf5 bf5Var, final eun eunVar, uun uunVar, i07 i07Var) {
        bf5Var.getClass();
        try {
            dun dunVar = bf5Var.c.get(eunVar.b());
            if (dunVar == null) {
                String str = String.format("Transport backend '%s' is not registered", eunVar.b());
                f.warning(str);
                uunVar.a(new IllegalArgumentException(str));
            } else {
                final i07 i07VarB = dunVar.b(i07Var);
                bf5Var.e.v(new zhm.a() { // from class: com.oplus.aiunit.vision.af5
                    @Override // com.oplus.aiunit.vision.zhm.a
                    public final Object execute() {
                        return bf5.b(this.a, eunVar, i07VarB);
                    }
                });
                uunVar.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            uunVar.a(e);
        }
    }

    @Override // com.oplus.aiunit.vision.gqh
    public void a(final eun eunVar, final i07 i07Var, final uun uunVar) {
        this.b.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ze5
            @Override // java.lang.Runnable
            public final void run() {
                bf5.c(this.i, eunVar, uunVar, i07Var);
            }
        });
    }
}
