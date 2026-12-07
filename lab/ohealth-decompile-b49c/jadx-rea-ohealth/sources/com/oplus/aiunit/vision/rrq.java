package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.protogen.App;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
public final class rrq extends qgs {
    public String a;
    public Class b;
    public ImmutableList c;
    public ImmutableList d;
    public f98 e;
    public sks f;
    public byte g;
    public int h;

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs a(String str) {
        this.a = "/lock_screen/data/supported_lock_screen_types";
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs b(boolean z) {
        this.g = (byte) (this.g | 1);
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs c(boolean z) {
        this.g = (byte) (this.g | 2);
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs d(App... appArr) {
        this.c = ImmutableList.copyOf(appArr);
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs e(App... appArr) {
        this.d = ImmutableList.copyOf(appArr);
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs f(f98 f98Var) {
        this.e = f98Var;
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs g(sks sksVar) {
        this.f = sksVar;
        return this;
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final eos h() {
        String str;
        Class cls;
        int i;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        if (this.g == 3 && (str = this.a) != null && (cls = this.b) != null && (i = this.h) != 0 && (immutableList = this.c) != null && (immutableList2 = this.d) != null) {
            return new oyq(str, false, cls, i, false, immutableList, immutableList2, null, this.e, this.f, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" path");
        }
        if ((this.g & 1) == 0) {
            sb.append(" isPathPrefix");
        }
        if (this.b == null) {
            sb.append(" payloadType");
        }
        if (this.h == 0) {
            sb.append(" autoSyncSchedule");
        }
        if ((this.g & 2) == 0) {
            sb.append(" isOnDemandRefreshSupported");
        }
        if (this.c == null) {
            sb.append(" readers");
        }
        if (this.d == null) {
            sb.append(" writers");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.oplus.aiunit.vision.qgs
    public final qgs i(int i) {
        if (i == 0) {
            throw new NullPointerException("Null autoSyncSchedule");
        }
        this.h = i;
        return this;
    }

    public final qgs j(Class cls) {
        this.b = cls;
        return this;
    }
}
