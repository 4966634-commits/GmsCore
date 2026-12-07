package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/yfj;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/p6j;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/p6j;", "()Lcom/oplus/aiunit/vision/p6j;", "b", "(Lcom/oplus/aiunit/vision/p6j;)V", "sleepLawBean", "Lcom/oplus/aiunit/vision/eej;", "Lcom/oplus/aiunit/vision/eej;", "getSleepStandardBean", "()Lcom/oplus/aiunit/vision/eej;", "c", "(Lcom/oplus/aiunit/vision/eej;)V", "sleepStandardBean", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class yfj {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public p6j sleepLawBean;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public SleepStandardBean sleepStandardBean;

    @Nullable
    /* renamed from: a, reason: from getter */
    public final p6j getSleepLawBean() {
        return this.sleepLawBean;
    }

    public final void b(@Nullable p6j p6jVar) {
        this.sleepLawBean = p6jVar;
    }

    public final void c(@Nullable SleepStandardBean sleepStandardBean) {
        this.sleepStandardBean = sleepStandardBean;
    }
}
