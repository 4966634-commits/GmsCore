package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzcm;

/* loaded from: classes3.dex */
public final class xzq extends a1r {
    public String a;
    public zzcm b;
    public byte c;

    @Override // com.oplus.aiunit.vision.a1r
    public final a1r a(zzcm zzcmVar) {
        if (zzcmVar == null) {
            throw new NullPointerException("Null filePurpose");
        }
        this.b = zzcmVar;
        return this;
    }

    @Override // com.oplus.aiunit.vision.a1r
    public final a1r b(boolean z) {
        this.c = (byte) (this.c | 1);
        return this;
    }

    @Override // com.oplus.aiunit.vision.a1r
    public final e1r c() {
        if (this.c == 3 && this.a != null && this.b != null) {
            return new c0r(this.a, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" fileOwner");
        }
        if ((this.c & 1) == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if ((this.c & 2) == 0) {
            sb.append(" skipChecks");
        }
        if (this.b == null) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:" + String.valueOf(sb));
    }

    @Override // com.oplus.aiunit.vision.a1r
    public final a1r d(boolean z) {
        this.c = (byte) (this.c | 2);
        return this;
    }

    public final a1r e(String str) {
        this.a = str;
        return this;
    }
}
