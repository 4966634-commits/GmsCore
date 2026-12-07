package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class l85 implements w2h {
    public ylf a;
    public List<v2h> b = new ArrayList();

    public l85(ylf ylfVar) {
        this.a = ylfVar;
    }

    @Override // com.oplus.aiunit.vision.w2h
    public void a(v2h v2hVar) {
        this.b.add(v2hVar);
    }

    public m2h b(xk1 xk1Var) {
        this.b.clear();
        try {
            ylf ylfVar = this.a;
            m2h m2hVarD = ylfVar instanceof fkc ? ((fkc) ylfVar).d(xk1Var) : ylfVar.b(xk1Var);
            this.a.reset();
            return m2hVarD;
        } catch (Exception unused) {
            this.a.reset();
            return null;
        } catch (Throwable th) {
            this.a.reset();
            throw th;
        }
    }

    public m2h c(j6b j6bVar) {
        return b(e(j6bVar));
    }

    public List<v2h> d() {
        return new ArrayList(this.b);
    }

    public xk1 e(j6b j6bVar) {
        return new xk1(new co9(j6bVar));
    }
}
