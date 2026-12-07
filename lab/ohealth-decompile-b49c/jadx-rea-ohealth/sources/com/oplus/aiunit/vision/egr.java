package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class egr extends fvs {
    public String a;
    public Class b;

    @Override // com.oplus.aiunit.vision.fvs
    public final fvs a(String str) {
        this.a = str;
        return this;
    }

    @Override // com.oplus.aiunit.vision.fvs
    public final yws b() {
        Class cls;
        String str = this.a;
        if (str != null && (cls = this.b) != null) {
            return new qlr(str, cls, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" path");
        }
        if (this.b == null) {
            sb.append(" payloadType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final fvs c(Class cls) {
        this.b = cls;
        return this;
    }
}
