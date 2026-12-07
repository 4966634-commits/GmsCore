package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public abstract class z5<T> {
    public T a;

    public o6p a() {
        return (o6p) this;
    }

    public T b() {
        return this.a;
    }

    public abstract int c();

    public boolean d() {
        return this instanceof o6p;
    }

    public boolean equals(Object obj) {
        return Integer.valueOf(c()).equals(Integer.valueOf(((z5) obj).c()));
    }

    public int hashCode() {
        return c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AbsBean{data=");
        sb.append((b() == null || !(b() instanceof UserDeviceInfo)) ? this.a : ((UserDeviceInfo) b()).getMac());
        sb.append(", type=");
        sb.append(c());
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
