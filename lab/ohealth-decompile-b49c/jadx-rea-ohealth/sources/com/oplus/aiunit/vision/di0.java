package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/di0;", "", "<init>", "()V", "Lkotlinx/coroutines/CompletableDeferred;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lkotlinx/coroutines/CompletableDeferred;", "d", "c", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "armedAck", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class di0 {

    @NotNull
    public static final di0 a = new di0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<CompletableDeferred<Unit>> armedAck = new AtomicReference<>(null);

    @NotNull
    public final CompletableDeferred<Unit> a() {
        CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        armedAck.set(completableDeferredCompletableDeferred$default);
        return completableDeferredCompletableDeferred$default;
    }

    public final void b() {
        CompletableDeferred<Unit> andSet = armedAck.getAndSet(null);
        if (andSet != null) {
            andSet.complete(Unit.INSTANCE);
        }
    }

    public final void c() {
        CompletableDeferred<Unit> andSet = armedAck.getAndSet(null);
        if (andSet != null) {
            andSet.complete(Unit.INSTANCE);
        }
    }

    public final void d() {
        CompletableDeferred<Unit> andSet = armedAck.getAndSet(null);
        if (andSet != null) {
            andSet.complete(Unit.INSTANCE);
        }
    }
}
