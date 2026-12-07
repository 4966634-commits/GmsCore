package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/qui;", "", "", "type", "Lcom/oplus/aiunit/vision/r3j;", "sleepFrgBean", "<init>", "(ILcom/oplus/aiunit/vision/r3j;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "()I", "setType", "(I)V", "Lcom/oplus/aiunit/vision/r3j;", "()Lcom/oplus/aiunit/vision/r3j;", "setSleepFrgBean", "(Lcom/oplus/aiunit/vision/r3j;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class qui {

    /* renamed from: a, reason: from kotlin metadata */
    public int type;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public r3j sleepFrgBean;

    public qui(int i, @NotNull r3j sleepFrgBean) {
        Intrinsics.checkNotNullParameter(sleepFrgBean, "sleepFrgBean");
        this.type = i;
        this.sleepFrgBean = sleepFrgBean;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final r3j getSleepFrgBean() {
        return this.sleepFrgBean;
    }

    /* renamed from: b, reason: from getter */
    public final int getType() {
        return this.type;
    }
}
