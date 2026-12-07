package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class f3h {
    public static <TInput, TResult, TException extends Throwable> TResult a(int i, TInput tinput, m98<TInput, TResult, TException> m98Var, t3h<TInput, TResult> t3hVar) throws Throwable {
        TResult tresultApply;
        if (i < 1) {
            return m98Var.apply(tinput);
        }
        do {
            tresultApply = m98Var.apply(tinput);
            tinput = t3hVar.a(tinput, tresultApply);
            if (tinput == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return tresultApply;
    }
}
