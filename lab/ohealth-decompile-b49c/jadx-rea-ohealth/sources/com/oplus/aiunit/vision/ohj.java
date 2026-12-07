package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ohj;", "", "Lcom/oplus/aiunit/vision/mhj;", "request", "Lcom/oplus/aiunit/vision/nhj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/mhj;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface ohj {
    @Nullable
    Object a(@NotNull SmartTimeStyleMatchRequest smartTimeStyleMatchRequest, @NotNull Continuation<? super SmartTimeStyleMatchResult> continuation);
}
