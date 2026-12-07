package com.google.common.cache;

import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.i3b;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class LongAddables {
    public static final hxl<i3b> a;

    public static final class PureJavaLongAddable extends AtomicLong implements i3b {
        private PureJavaLongAddable() {
        }

        @Override // com.oplus.aiunit.vision.i3b
        public void add(long j) {
            getAndAdd(j);
        }

        @Override // com.oplus.aiunit.vision.i3b
        public void increment() {
            getAndIncrement();
        }

        @Override // com.oplus.aiunit.vision.i3b
        public long sum() {
            return get();
        }

        public /* synthetic */ PureJavaLongAddable(a aVar) {
            this();
        }
    }

    public class a implements hxl<i3b> {
        @Override // com.oplus.aiunit.vision.hxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public i3b get() {
            return new LongAdder();
        }
    }

    public class b implements hxl<i3b> {
        @Override // com.oplus.aiunit.vision.hxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public i3b get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        hxl<i3b> bVar;
        try {
            new LongAdder();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        a = bVar;
    }

    public static i3b a() {
        return a.get();
    }
}
