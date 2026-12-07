package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.fxg;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0003B3\u0012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/co2;", "Lcom/oplus/aiunit/vision/fxg;", "Req", "", "Rsp", "", "Lcom/oplus/aiunit/vision/xea;", "interceptors", "<init>", "([Lcom/oplus/aiunit/vision/xea;)V", "req", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/fxg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "[Lcom/oplus/aiunit/vision/xea;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class co2<Req extends fxg, Rsp> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final xea<Req, Rsp>[] interceptors;

    public co2(@NotNull xea<Req, Rsp>... interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
    }

    @Nullable
    public final Object a(@NotNull Req req, @NotNull Continuation<? super Rsp> continuation) {
        return new kmf(ArraysKt.toList(this.interceptors), req, 0, 4, null).a(req, continuation);
    }
}
