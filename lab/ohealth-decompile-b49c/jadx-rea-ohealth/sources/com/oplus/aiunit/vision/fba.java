package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/fba;", "", "<init>", "()V", "", "d", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "", "c", "()J", "b", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class fba {
    public final boolean a() {
        long jC = c();
        long jB = b();
        f2b.o("InsightNotifyLimit", "canSendNotify canSendStartTime:" + jC + ", canSendEndTime:" + jB + ", curTime:" + System.currentTimeMillis());
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (jC <= jCurrentTimeMillis && jCurrentTimeMillis <= jB) {
            z = true;
        }
        f2b.o("InsightNotifyLimit", "canSendNotify backResult:" + z);
        return z;
    }

    public final long b() {
        LocalDateTime localDateTimeAtTime = LocalDate.now().atTime(22, 0, 0);
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtTime, "atTime(...)");
        return z45.y(localDateTimeAtTime);
    }

    public final long c() {
        long jA = sba.a();
        LocalDateTime localDateTimeAtTime = LocalDate.now().atTime(6, 0);
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtTime, "atTime(...)");
        long jY = z45.y(localDateTimeAtTime);
        LocalDateTime localDateTimeAtTime2 = LocalDate.now().atTime(11, 0, 0);
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtTime2, "atTime(...)");
        long jY2 = z45.y(localDateTimeAtTime2);
        return (jY > jA || jA > jY2) ? jY2 : jA;
    }

    public final void d() {
        f2b.o("InsightNotifyLimit", "saveBedTime:" + System.currentTimeMillis());
        sba.d0(System.currentTimeMillis());
    }
}
