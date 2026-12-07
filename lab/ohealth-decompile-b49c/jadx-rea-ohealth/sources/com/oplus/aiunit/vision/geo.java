package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.xea;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/geo;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class geo implements xea<SLReq, SLRsp> {
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    public Object a(@NotNull xea.a<SLReq, SLRsp> aVar, @NotNull Continuation<? super SLRsp> continuation) {
        SLReq sLReq = (SLReq) aVar.request();
        return sLReq.getTimeSide() == null ? new SLRsp(sLReq.getImageItem(), null) : new SLRsp(sLReq.getImageItem(), sLReq.getMatchedTimeStyleId());
    }
}
