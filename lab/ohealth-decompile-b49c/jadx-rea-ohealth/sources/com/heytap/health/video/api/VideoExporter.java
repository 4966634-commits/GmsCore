package com.heytap.health.video.api;

import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.ib7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JN\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042$\b\u0002\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/video/api/VideoExporter;", "", "Lcom/oplus/aiunit/vision/ib7;", "R", "Lcom/oplus/aiunit/vision/eb7;", "request", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "onProgress", "b", "(Lcom/oplus/aiunit/vision/eb7;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface VideoExporter {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object a(VideoExporter videoExporter, eb7 eb7Var, Function2 function2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: export");
        }
        if ((i & 2) != 0) {
            function2 = new VideoExporter$export$1(null);
        }
        return videoExporter.b(eb7Var, function2, continuation);
    }

    @Nullable
    <R extends ib7> Object b(@NotNull eb7<? extends R> eb7Var, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super R> continuation);
}
