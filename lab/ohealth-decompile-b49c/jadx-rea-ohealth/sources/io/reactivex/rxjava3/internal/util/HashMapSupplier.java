package io.reactivex.rxjava3.internal.util;

import com.oplus.aiunit.vision.gxl;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public enum HashMapSupplier implements gxl<Map<Object, Object>> {
    INSTANCE;

    public static <K, V> gxl<Map<K, V>> asSupplier() {
        return INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.gxl
    public Map<Object, Object> get() {
        return new HashMap();
    }
}
