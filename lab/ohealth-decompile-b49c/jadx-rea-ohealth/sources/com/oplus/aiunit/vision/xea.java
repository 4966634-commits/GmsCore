package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.fxg;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0003:\u0001\u0007J$\u0010\u0007\u001a\u00028\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/fxg;", "Req", "", "Rsp", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface xea<Req extends fxg, Rsp> {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0004*\u00020\u00032\u00020\u0003J\u000f\u0010\u0005\u001a\u00028\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00028\u00032\b\b\u0002\u0010\u0005\u001a\u00028\u0002H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/xea$a;", "Lcom/oplus/aiunit/vision/fxg;", "Req", "", "Rsp", "request", "()Lcom/oplus/aiunit/vision/fxg;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/fxg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a<Req extends fxg, Rsp> {
        @Nullable
        Object a(@NotNull Req req, @NotNull Continuation<? super Rsp> continuation);

        @NotNull
        Req request();
    }

    @Nullable
    Object a(@NotNull a<Req, Rsp> aVar, @NotNull Continuation<? super Rsp> continuation);
}
