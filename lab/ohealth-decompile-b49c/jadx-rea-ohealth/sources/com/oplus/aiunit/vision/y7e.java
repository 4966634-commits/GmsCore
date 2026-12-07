package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.ParamPackage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/y7e;", "", "<init>", "()V", "Lcom/oplus/aiunit/core/ParamPackage;", "applyParam", "()Lcom/oplus/aiunit/core/ParamPackage;", "clone", "()Lcom/oplus/aiunit/vision/y7e;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class y7e {
    public static final int PERFORMANCE_CPU = 0;
    public static final int PERFORMANCE_GPU = 1;

    @NotNull
    public abstract ParamPackage applyParam();

    @NotNull
    public y7e clone() {
        return this;
    }
}
