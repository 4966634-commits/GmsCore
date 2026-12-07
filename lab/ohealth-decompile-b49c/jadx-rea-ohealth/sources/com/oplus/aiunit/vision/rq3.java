package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pb3;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes12.dex */
public final class rq3 {
    public static final rq3 b = new rq3(new pb3.a(), pb3.b.a);
    public final ConcurrentMap<String, qq3> a = new ConcurrentHashMap();

    public rq3(qq3... qq3VarArr) {
        for (qq3 qq3Var : qq3VarArr) {
            this.a.put(qq3Var.getMessageEncoding(), qq3Var);
        }
    }

    public static rq3 a() {
        return b;
    }

    public qq3 b(String str) {
        return this.a.get(str);
    }
}
