package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public abstract class ocn {
    public static final ocn a = new a();

    public class a extends ocn {
        @Override // com.oplus.aiunit.vision.ocn
        public long a() {
            return System.nanoTime();
        }
    }

    public static ocn b() {
        return a;
    }

    public abstract long a();
}
