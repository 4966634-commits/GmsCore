package com.oplus.aiunit.vision;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0013B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R,\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/b08;", "", "", "idleMs", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "scheduleTimeout", "cancelTimeout", "<init>", "(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "", "c", "()Z", "onIdleCollapse", "d", "(Lkotlin/jvm/functions/Function0;)V", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "Z", "scheduled", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b08 {
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final long idleMs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<Long, Function0<Unit>, Unit> scheduleTimeout;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> cancelTimeout;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean scheduled;

    /* JADX WARN: Multi-variable type inference failed */
    public b08(long j, @NotNull Function2<? super Long, ? super Function0<Unit>, Unit> scheduleTimeout, @NotNull Function0<Unit> cancelTimeout) {
        Intrinsics.checkNotNullParameter(scheduleTimeout, "scheduleTimeout");
        Intrinsics.checkNotNullParameter(cancelTimeout, "cancelTimeout");
        this.idleMs = j;
        this.scheduleTimeout = scheduleTimeout;
        this.cancelTimeout = cancelTimeout;
    }

    public static final Unit e(b08 b08Var, Function0 function0) {
        b08Var.scheduled = false;
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void b() {
        if (this.scheduled) {
            this.scheduled = false;
            this.cancelTimeout.invoke();
        }
    }

    /* renamed from: c, reason: from getter */
    public final boolean getScheduled() {
        return this.scheduled;
    }

    public final void d(@NotNull final Function0<Unit> onIdleCollapse) {
        Intrinsics.checkNotNullParameter(onIdleCollapse, "onIdleCollapse");
        b();
        this.scheduled = true;
        this.scheduleTimeout.invoke(Long.valueOf(this.idleMs), new Function0() { // from class: com.oplus.aiunit.vision.a08
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b08.e(this.i, onIdleCollapse);
            }
        });
    }

    public /* synthetic */ b08(long j, Function2 function2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 5000L : j, function2, function0);
    }
}
