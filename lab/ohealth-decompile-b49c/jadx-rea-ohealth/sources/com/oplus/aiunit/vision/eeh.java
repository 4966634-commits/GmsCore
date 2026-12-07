package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class eeh {
    public static volatile g98<Callable<fqh>, fqh> a;
    public static volatile g98<fqh, fqh> b;

    public static <T, R> R a(g98<T, R> g98Var, T t) {
        try {
            return g98Var.apply(t);
        } catch (Throwable th) {
            throw u17.a(th);
        }
    }

    public static fqh b(g98<Callable<fqh>, fqh> g98Var, Callable<fqh> callable) {
        fqh fqhVar = (fqh) a(g98Var, callable);
        if (fqhVar != null) {
            return fqhVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static fqh c(Callable<fqh> callable) {
        try {
            fqh fqhVarCall = callable.call();
            if (fqhVarCall != null) {
                return fqhVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw u17.a(th);
        }
    }

    public static fqh d(Callable<fqh> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        g98<Callable<fqh>, fqh> g98Var = a;
        return g98Var == null ? c(callable) : b(g98Var, callable);
    }

    public static fqh e(fqh fqhVar) {
        if (fqhVar == null) {
            throw new NullPointerException("scheduler == null");
        }
        g98<fqh, fqh> g98Var = b;
        return g98Var == null ? fqhVar : (fqh) a(g98Var, fqhVar);
    }
}
