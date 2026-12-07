package com.oplus.aiunit.vision;

import com.heytap.health.sport.location.ILocationSource;

/* loaded from: classes7.dex */
public class j0b {
    public ILocationSource a;

    public static final class a {
        public static final j0b a = new j0b();
    }

    public static j0b a() {
        return a.a;
    }

    public ILocationSource b() {
        return this.a;
    }

    public void c(ILocationSource iLocationSource) {
        if (iLocationSource == null) {
            throw new IllegalArgumentException("locationSource is null");
        }
        this.a = iLocationSource;
    }

    public j0b() {
        this.a = null;
    }
}
