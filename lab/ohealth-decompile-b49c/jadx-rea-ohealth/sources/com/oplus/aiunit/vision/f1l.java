package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.data.NetResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/f1l;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/sporthealth/blib/data/NetResult;", "", "Lcom/oplus/aiunit/vision/lka;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/hka;", "b", "()Lcom/oplus/aiunit/vision/hka;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class f1l {
    @NotNull
    public final ocd<NetResult<List<KeepTransSubList>>> a() {
        ocd<NetResult<List<KeepTransSubList>>> ocdVarD0 = ocd.d0(NetResult.newNetResultSuccess(CollectionsKt.emptyList()));
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "just(...)");
        return ocdVarD0;
    }

    @NotNull
    public final KeepHomeStatisticsBean b() {
        return new KeepHomeStatisticsBean(0L, 0L, 0L);
    }

    @Nullable
    public final Object c(@NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(false);
    }
}
