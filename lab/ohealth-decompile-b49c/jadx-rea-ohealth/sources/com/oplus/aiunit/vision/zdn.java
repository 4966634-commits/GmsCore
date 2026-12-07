package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.Clock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/zdn;", "", "<init>", "()V", "", "b", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()J", "Ljava/lang/Object;", "clock", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class zdn {

    /* renamed from: a, reason: from kotlin metadata */
    public static Object clock;
    public static final zdn b = new zdn();

    public final long a() {
        Object obj = clock;
        if (obj == null || !(obj instanceof Clock)) {
            b();
            return System.currentTimeMillis();
        }
        Intrinsics.checkNotNull(obj);
        if (obj != null) {
            return ((Clock) obj).millis();
        }
        throw new NullPointerException("null cannot be cast to non-null type java.time.Clock");
    }

    public final void b() {
        if (clock == null) {
            synchronized (zdn.class) {
                clock = Clock.systemDefaultZone();
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
