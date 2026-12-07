package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public abstract class x5l {

    public static class b extends x5l {
        public volatile boolean a;

        public b() {
            super();
        }

        @Override // com.oplus.aiunit.vision.x5l
        public void b(boolean z) {
            this.a = z;
        }

        @Override // com.oplus.aiunit.vision.x5l
        public void c() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    public static x5l a() {
        return new b();
    }

    public abstract void b(boolean z);

    public abstract void c();

    public x5l() {
    }
}
