package com.oplus.aiunit.vision;

import com.heytap.health.settings.watch.preferences.dragutils.DragItemBean;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class nk6 {
    public int a;
    public List<DragItemBean> b;

    public nk6() {
    }

    public List<DragItemBean> a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public String toString() {
        return "DragItemListResult{mResultCode=" + this.a + ", mDragItemBeans=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }

    public nk6(int i, List<DragItemBean> list) {
        this.a = i;
        this.b = list;
    }
}
