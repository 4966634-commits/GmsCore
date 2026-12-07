package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public class x1f {

    public interface a<T> {
        void accept(T t);
    }

    public static final void a(a<String> aVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aVar.accept(str);
    }
}
