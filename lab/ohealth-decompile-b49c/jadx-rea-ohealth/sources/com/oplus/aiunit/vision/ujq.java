package com.oplus.aiunit.vision;

import com.google.android.gms.internal.common.zzah;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class ujq extends hiq {
    public ujq() {
        super(4);
    }

    public final ujq b(Object obj) {
        super.a(obj);
        return this;
    }

    public final ujq c(Iterator it) {
        while (it.hasNext()) {
            super.a(it.next());
        }
        return this;
    }

    public final zzah d() {
        this.c = true;
        return zzah.zzq(this.a, this.b);
    }

    public ujq(int i) {
        super(4);
    }
}
