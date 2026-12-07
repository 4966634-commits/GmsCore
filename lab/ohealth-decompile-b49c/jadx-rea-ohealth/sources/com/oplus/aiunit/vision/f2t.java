package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class f2t {
    public String a = null;

    @Nullable
    public Boolean b = null;

    @Nullable
    public Boolean c = null;

    public /* synthetic */ f2t(byte[] bArr) {
    }

    public final f2t a(String str) {
        this.a = str;
        return this;
    }

    public final f2t b(boolean z) {
        this.b = Boolean.valueOf(z);
        return this;
    }

    public final f2t c(boolean z) {
        this.c = Boolean.valueOf(z);
        return this;
    }

    public final t3t d() {
        Boolean bool = this.b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.c != null) {
            return new t3t(this.a, bool.booleanValue(), false, false, this.c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
