package io.reactivex.rxjava3.internal.util;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gxl;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public enum ArrayListSupplier implements gxl<List<Object>>, g98<Object, List<Object>> {
    INSTANCE;

    public static <T, O> g98<O, List<T>> asFunction() {
        return INSTANCE;
    }

    public static <T> gxl<List<T>> asSupplier() {
        return INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.g98
    public List<Object> apply(Object obj) {
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.gxl
    public List<Object> get() {
        return new ArrayList();
    }
}
