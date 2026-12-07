package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes9.dex */
public final class ax0 extends gj1 {
    public final List<l1b> a;

    public ax0(List<l1b> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.a = list;
    }

    @Override // com.oplus.aiunit.vision.gj1
    @NonNull
    public List<l1b> c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gj1) {
            return this.a.equals(((gj1) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.a + "}";
    }
}
