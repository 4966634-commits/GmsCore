package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackReplay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackReplay.kt\ncom/heytap/sports/track/worker/TrackReplay$await$6$4\n*L\n1#1,794:1\n*E\n"})
/* loaded from: classes7.dex */
public final class crn implements Function1<Throwable, Unit> {
    public final /* synthetic */ ValueAnimator i;

    public crn(ValueAnimator valueAnimator) {
        this.i = valueAnimator;
    }

    public final void a(Throwable th) {
        this.i.cancel();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.INSTANCE;
    }
}
