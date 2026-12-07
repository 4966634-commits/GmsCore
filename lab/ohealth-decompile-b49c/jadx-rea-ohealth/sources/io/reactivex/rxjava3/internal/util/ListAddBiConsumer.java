package io.reactivex.rxjava3.internal.util;

import com.oplus.aiunit.vision.mk1;
import java.util.List;

/* loaded from: classes12.dex */
public enum ListAddBiConsumer implements mk1<List, Object, List> {
    INSTANCE;

    public static <T> mk1<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.mk1
    public List apply(List list, Object obj) {
        list.add(obj);
        return list;
    }
}
