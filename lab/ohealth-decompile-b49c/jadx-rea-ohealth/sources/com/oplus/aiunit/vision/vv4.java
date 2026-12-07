package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes10.dex */
public abstract class vv4<T> {
    public void a() {
        gp4.a("DataCallback", "[onFail]");
    }

    public void b(List<T> list) {
        gp4.a("DataCallback", "[onSuccess] t:" + list.toString());
    }
}
