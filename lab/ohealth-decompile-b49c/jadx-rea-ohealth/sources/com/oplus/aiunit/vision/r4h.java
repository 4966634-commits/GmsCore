package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0003R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/r4h;", "", "<init>", "()V", "Lkotlinx/coroutines/CompletableDeferred;", "", "b", "()Lkotlinx/coroutines/CompletableDeferred;", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CompletableDeferred;", "pending", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class r4h {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public volatile CompletableDeferred<Unit> pending;

    public final void a() {
        CompletableDeferred<Unit> completableDeferred = this.pending;
        if (completableDeferred != null) {
            Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
        }
        this.pending = null;
    }

    @NotNull
    public final CompletableDeferred<Unit> b() {
        CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.pending = completableDeferredCompletableDeferred$default;
        return completableDeferredCompletableDeferred$default;
    }

    public final void c() {
        CompletableDeferred<Unit> completableDeferred = this.pending;
        if (completableDeferred != null) {
            completableDeferred.complete(Unit.INSTANCE);
        }
        this.pending = null;
    }
}
