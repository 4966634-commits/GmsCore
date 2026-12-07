package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Map;

/* loaded from: classes11.dex */
public class rd {
    public final no9 a;

    @FunctionalInterface
    public interface a<T> {
        Map<String, String> a(T t, long j);
    }

    @FunctionalInterface
    public interface b<T> {
        T execute();
    }

    public rd(no9 no9Var) {
        this.a = no9Var;
    }

    public <T> T a(String str, String str2, Context context, Map<String, String> map, a<T> aVar, b<T> bVar) {
        long startTime = this.a.getStartTime();
        this.a.b(str, str2, context, map);
        T tExecute = bVar.execute();
        long jC = this.a.c(startTime);
        this.a.a(str, str2, context, jC, tExecute, aVar.a(tExecute, jC));
        return tExecute;
    }
}
