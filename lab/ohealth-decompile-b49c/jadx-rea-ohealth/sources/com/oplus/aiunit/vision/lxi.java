package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/lxi;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qfj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qfj;", "b", "()Lcom/oplus/aiunit/vision/qfj;", "d", "(Lcom/oplus/aiunit/vision/qfj;)V", "sleepTimeComparedBean", "Lcom/oplus/aiunit/vision/abj;", "Lcom/oplus/aiunit/vision/abj;", "()Lcom/oplus/aiunit/vision/abj;", "c", "(Lcom/oplus/aiunit/vision/abj;)V", "sleepScoreComparedBean", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class lxi {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public qfj sleepTimeComparedBean;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public abj sleepScoreComparedBean;

    @Nullable
    /* renamed from: a, reason: from getter */
    public final abj getSleepScoreComparedBean() {
        return this.sleepScoreComparedBean;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final qfj getSleepTimeComparedBean() {
        return this.sleepTimeComparedBean;
    }

    public final void c(@Nullable abj abjVar) {
        this.sleepScoreComparedBean = abjVar;
    }

    public final void d(@Nullable qfj qfjVar) {
        this.sleepTimeComparedBean = qfjVar;
    }
}
