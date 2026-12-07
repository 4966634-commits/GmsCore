package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.heytap.health.settings.watch.preferences.dragutils.DragItemBean;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class ok6 {
    public int a;
    public DragItemBean b;

    public ok6(int i) {
        this.a = i;
    }

    public DragItemBean a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ok6)) {
            return super.equals(obj);
        }
        ok6 ok6Var = (ok6) obj;
        if (a() == null && ok6Var.a() == null && ok6Var.b() == b()) {
            return true;
        }
        return ok6Var.b() == b() && a().equals(ok6Var.a());
    }

    public String toString() {
        return "DragItemTypeBean{type=" + this.a + ", mDragItemBeans=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }

    public ok6(int i, DragItemBean dragItemBean) {
        this.a = i;
        this.b = dragItemBean;
    }
}
