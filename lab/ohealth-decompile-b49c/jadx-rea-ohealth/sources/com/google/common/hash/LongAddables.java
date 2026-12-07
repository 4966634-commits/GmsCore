package com.google.common.hash;

import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.hxl;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class LongAddables {
    public static final hxl<h3b> a;

    public static final class PureJavaLongAddable extends AtomicLong implements h3b {
        private PureJavaLongAddable() {
        }

        @Override // com.oplus.aiunit.vision.h3b
        public void add(long j) {
            getAndAdd(j);
        }

        @Override // com.oplus.aiunit.vision.h3b
        public void increment() {
            getAndIncrement();
        }

        @Override // com.oplus.aiunit.vision.h3b
        public long sum() {
            return get();
        }

        public /* synthetic */ PureJavaLongAddable(a aVar) {
            this();
        }
    }

    public class a implements hxl<h3b> {
        @Override // com.oplus.aiunit.vision.hxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h3b get() {
            return new LongAdder();
        }
    }

    public class b implements hxl<h3b> {
        @Override // com.oplus.aiunit.vision.hxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h3b get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        hxl<h3b> bVar;
        try {
            new LongAdder();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        a = bVar;
    }

    public static h3b a() {
        return a.get();
    }
}
