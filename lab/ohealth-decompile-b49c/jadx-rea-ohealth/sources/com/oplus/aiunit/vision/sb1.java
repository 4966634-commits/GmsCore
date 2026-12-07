package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.ModuleType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/sb1;", "", "Lcom/heytap/health/health/insight/ModuleType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/health/insight/ModuleType;", "", "Lcom/oplus/aiunit/vision/r51;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface sb1 {
    @NotNull
    ModuleType a();

    @Nullable
    Object b(@NotNull Continuation<? super List<? extends r51>> continuation);
}
