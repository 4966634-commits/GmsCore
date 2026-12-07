package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/iwk;", "", "Lkotlin/Function0;", "", "clock", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "e", "()Z", "requestExpand", "d", "(Z)Z", "", "c", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function0;", "b", "Ljava/lang/Long;", "windowStartedAtMs", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportViewRecordTransientStrongRemindPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportViewRecordTransientStrongRemindPolicy.kt\ncom/heytap/sports/cast/notification/SportViewRecordTransientStrongRemindPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
/* loaded from: classes7.dex */
public final class iwk {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Long> clock;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Long windowStartedAtMs;

    public iwk(@NotNull Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
    }

    public static final long b() {
        return System.currentTimeMillis();
    }

    public final void c() {
        this.windowStartedAtMs = null;
    }

    public final boolean d(boolean requestExpand) {
        long jLongValue;
        if (!requestExpand && this.windowStartedAtMs == null) {
            return false;
        }
        long jLongValue2 = this.clock.invoke().longValue();
        if (!requestExpand) {
            Long l = this.windowStartedAtMs;
            return l != null && jLongValue2 - l.longValue() < 5000;
        }
        Long l2 = this.windowStartedAtMs;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            this.windowStartedAtMs = Long.valueOf(jLongValue2);
            jLongValue = jLongValue2;
        }
        return jLongValue2 - jLongValue < 5000;
    }

    public final boolean e() {
        return true;
    }

    public /* synthetic */ iwk(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.hwk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(iwk.b());
            }
        } : function0);
    }
}
