package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public final class ox0 extends l0f {
    public final Integer a;

    public ox0(@Nullable Integer num) {
        this.a = num;
    }

    @Override // com.oplus.aiunit.vision.l0f
    @Nullable
    public Integer a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l0f)) {
            return false;
        }
        l0f l0fVar = (l0f) obj;
        Integer num = this.a;
        return num == null ? l0fVar.a() == null : num.equals(l0fVar.a());
    }

    public int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.a + "}";
    }
}
