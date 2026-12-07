package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0013B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R,\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/h;", "", "", "timeoutMs", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "scheduleTimeout", "cancelTimeout", "<init>", "(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "onTimeoutReveal", "b", "(Lkotlin/jvm/functions/Function0;)V", "", "e", "()Z", "d", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "Lkotlin/jvm/functions/Function2;", "c", "Lkotlin/jvm/functions/Function0;", "Z", "scheduled", "awaitingReveal", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class h {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final long timeoutMs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<Long, Function0<Unit>, Unit> scheduleTimeout;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> cancelTimeout;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean scheduled;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean awaitingReveal;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/h$a;", "", "<init>", "()V", "", "isCourseProjection", "isCourseActivityForeground", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZ)Z", "", "COURSE_ENTRY_REVEAL_TIMEOUT_MS", "J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.floatwindow.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(boolean isCourseProjection, boolean isCourseActivityForeground) {
            return isCourseProjection && isCourseActivityForeground;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(long j, @NotNull Function2<? super Long, ? super Function0<Unit>, Unit> scheduleTimeout, @NotNull Function0<Unit> cancelTimeout) {
        Intrinsics.checkNotNullParameter(scheduleTimeout, "scheduleTimeout");
        Intrinsics.checkNotNullParameter(cancelTimeout, "cancelTimeout");
        this.timeoutMs = j;
        this.scheduleTimeout = scheduleTimeout;
        this.cancelTimeout = cancelTimeout;
    }

    public static final Unit c(h hVar, Function0 function0) {
        hVar.scheduled = false;
        if (!hVar.awaitingReveal) {
            return Unit.INSTANCE;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void b(@NotNull final Function0<Unit> onTimeoutReveal) {
        Intrinsics.checkNotNullParameter(onTimeoutReveal, "onTimeoutReveal");
        d();
        this.awaitingReveal = true;
        this.scheduled = true;
        this.scheduleTimeout.invoke(Long.valueOf(this.timeoutMs), new Function0() { // from class: com.oplus.aiunit.vision.nz7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.floatwindow.h.c(this.i, onTimeoutReveal);
            }
        });
    }

    public final void d() {
        this.awaitingReveal = false;
        if (this.scheduled) {
            this.scheduled = false;
            this.cancelTimeout.invoke();
        }
    }

    public final boolean e() {
        if (!this.awaitingReveal) {
            return false;
        }
        d();
        return true;
    }

    public /* synthetic */ h(long j, Function2 function2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 400L : j, function2, function0);
    }
}
