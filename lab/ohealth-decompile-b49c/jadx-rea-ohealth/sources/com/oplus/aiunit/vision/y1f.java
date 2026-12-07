package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.protobuf.StringValue;

/* loaded from: classes2.dex */
public class y1f {

    public interface a<T> {
        void accept(T t);
    }

    public static final void a(a<StringValue> aVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aVar.accept(StringValue.of(str));
    }
}
