package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\u000eB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/gfk;", "", "Lkotlin/Function0;", "", "nowMs", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "c", "()V", "", "e", "()Z", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function0;", "b", "J", "ignoreUntilElapsedMs", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class gfk {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Long> nowMs;

    /* renamed from: b, reason: from kotlin metadata */
    public long ignoreUntilElapsedMs;

    public gfk(@NotNull Function0<Long> nowMs) {
        Intrinsics.checkNotNullParameter(nowMs, "nowMs");
        this.nowMs = nowMs;
    }

    public static final long b() {
        return SystemClock.elapsedRealtime();
    }

    public final void c() {
        this.ignoreUntilElapsedMs = this.nowMs.invoke().longValue() + 1000;
    }

    public final void d() {
        this.ignoreUntilElapsedMs = 0L;
    }

    public final boolean e() {
        if (this.nowMs.invoke().longValue() > this.ignoreUntilElapsedMs) {
            return false;
        }
        this.ignoreUntilElapsedMs = 0L;
        return true;
    }

    public /* synthetic */ gfk(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.ffk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(gfk.b());
            }
        } : function0);
    }
}
