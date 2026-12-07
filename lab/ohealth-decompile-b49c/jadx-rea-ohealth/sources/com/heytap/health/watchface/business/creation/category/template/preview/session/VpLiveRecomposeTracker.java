package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.czm;
import com.oplus.aiunit.vision.hnp;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00152\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u0016\u00102\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00101R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00103R$\u00107\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpLiveRecomposeTracker;", "", "<init>", "()V", "Lkotlin/Function0;", "", "listener", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "g", "(Lkotlin/jvm/functions/Function1;)V", "slotIndex", "", "maskRevision", "b", "(IJ)J", "session", "c", "(J)V", "", "d", "()Z", "e", "(I)V", "liveMask", "f", "(IZLjava/lang/Long;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frameSelectionActive", "I", "expectedSlotIndex", "Ljava/lang/Long;", "expectedMaskRevision", "recomposeScheduled", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/CompletableDeferred;", "liveRenderDeferred", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "sessionSeq", "J", "activeSession", "Lkotlin/jvm/functions/Function0;", "onFrameSelectionExit", "j", "Lkotlin/jvm/functions/Function1;", "onFrameSelectionEnter", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VpLiveRecomposeTracker {

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static Long expectedMaskRevision;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static CompletableDeferred<Boolean> liveRenderDeferred;

    /* renamed from: h, reason: from kotlin metadata */
    public static volatile long activeSession;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public static Function0<Unit> onFrameSelectionExit;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public static Function1<? super Integer, Unit> onFrameSelectionEnter;

    @NotNull
    public static final VpLiveRecomposeTracker a = new VpLiveRecomposeTracker();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean frameSelectionActive = new AtomicBoolean(false);

    /* renamed from: c, reason: from kotlin metadata */
    public static int expectedSlotIndex = -1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static AtomicBoolean recomposeScheduled = new AtomicBoolean(false);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final AtomicLong sessionSeq = new AtomicLong(0);
    public static final int k = 8;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, @NotNull Continuation<? super Boolean> continuation) {
        VpLiveRecomposeTracker$awaitLiveRenderComplete$1 vpLiveRecomposeTracker$awaitLiveRenderComplete$1;
        CompletableDeferred<Boolean> completableDeferred;
        if (continuation instanceof VpLiveRecomposeTracker$awaitLiveRenderComplete$1) {
            vpLiveRecomposeTracker$awaitLiveRenderComplete$1 = (VpLiveRecomposeTracker$awaitLiveRenderComplete$1) continuation;
            int i = vpLiveRecomposeTracker$awaitLiveRenderComplete$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                vpLiveRecomposeTracker$awaitLiveRenderComplete$1.label = i - Integer.MIN_VALUE;
            } else {
                vpLiveRecomposeTracker$awaitLiveRenderComplete$1 = new VpLiveRecomposeTracker$awaitLiveRenderComplete$1(this, continuation);
            }
        }
        Object objAwait = vpLiveRecomposeTracker$awaitLiveRenderComplete$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = vpLiveRecomposeTracker$awaitLiveRenderComplete$1.label;
        boolean z = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                if ((j <= 0 || j == activeSession) && frameSelectionActive.get() && (completableDeferred = liveRenderDeferred) != null) {
                    vpLiveRecomposeTracker$awaitLiveRenderComplete$1.L$0 = SpillingKt.nullOutSpilledVariable(completableDeferred);
                    vpLiveRecomposeTracker$awaitLiveRenderComplete$1.J$0 = j;
                    vpLiveRecomposeTracker$awaitLiveRenderComplete$1.label = 1;
                    objAwait = completableDeferred.await(vpLiveRecomposeTracker$awaitLiveRenderComplete$1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(false);
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
            boolean zBooleanValue = ((Boolean) objAwait).booleanValue();
            hnp.a("VpLiveRecomposeTracker", "awaitLiveRenderComplete slot=" + expectedSlotIndex + " completed=" + zBooleanValue + " scheduled=" + recomposeScheduled.get());
            z = zBooleanValue;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            hnp.g("VpLiveRecomposeTracker", "awaitLiveRenderComplete failed slot=" + expectedSlotIndex + " err=" + e2);
        }
        return Boxing.boxBoolean(z);
    }

    public final long b(int slotIndex, long maskRevision) {
        CompletableDeferred<Boolean> completableDeferred = liveRenderDeferred;
        if (completableDeferred != null && !completableDeferred.isCompleted()) {
            completableDeferred.complete(Boolean.FALSE);
        }
        long jIncrementAndGet = sessionSeq.incrementAndGet();
        activeSession = jIncrementAndGet;
        frameSelectionActive.set(true);
        expectedSlotIndex = slotIndex;
        expectedMaskRevision = Long.valueOf(maskRevision);
        recomposeScheduled.set(false);
        liveRenderDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        czm.a.a();
        hnp.a("VpLiveRecomposeTracker", "enterFrameSelection slot=" + slotIndex + " maskRev=" + maskRevision + " session=" + jIncrementAndGet);
        Function1<? super Integer, Unit> function1 = onFrameSelectionEnter;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(slotIndex));
        }
        return jIncrementAndGet;
    }

    public final void c(long session) {
        if (session > 0 && session != activeSession) {
            hnp.a("VpLiveRecomposeTracker", "exitFrameSelection skip stale session=" + session + " active=" + activeSession);
            return;
        }
        frameSelectionActive.set(false);
        expectedSlotIndex = -1;
        expectedMaskRevision = null;
        recomposeScheduled.set(false);
        CompletableDeferred<Boolean> completableDeferred = liveRenderDeferred;
        if (completableDeferred != null && !completableDeferred.isCompleted()) {
            completableDeferred.complete(Boolean.FALSE);
        }
        liveRenderDeferred = null;
        czm.a.b();
        Function0<Unit> function0 = onFrameSelectionExit;
        if (function0 != null) {
            function0.invoke();
        }
        hnp.a("VpLiveRecomposeTracker", "exitFrameSelection session=" + session);
    }

    public final boolean d() {
        return frameSelectionActive.get();
    }

    public final void e(int slotIndex) {
        if (frameSelectionActive.get() && slotIndex == expectedSlotIndex) {
            recomposeScheduled.set(true);
            hnp.a("VpLiveRecomposeTracker", "liveRecomposeScheduled slot=" + slotIndex);
        }
    }

    public final void f(int slotIndex, boolean liveMask, @Nullable Long maskRevision) {
        Long l;
        if (frameSelectionActive.get() && slotIndex == expectedSlotIndex) {
            if (maskRevision != null && (l = expectedMaskRevision) != null && !Intrinsics.areEqual(maskRevision, l)) {
                hnp.a("VpLiveRecomposeTracker", "liveRenderComplete skip stale slot=" + slotIndex + " rev=" + maskRevision + " expected=" + expectedMaskRevision);
                return;
            }
            CompletableDeferred<Boolean> completableDeferred = liveRenderDeferred;
            if (completableDeferred == null || completableDeferred.isCompleted()) {
                return;
            }
            completableDeferred.complete(Boolean.TRUE);
            hnp.a("VpLiveRecomposeTracker", "liveRenderComplete slot=" + slotIndex + " rev=" + maskRevision);
        }
    }

    public final void g(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        onFrameSelectionEnter = listener;
    }

    public final void h(@Nullable Function0<Unit> listener) {
        onFrameSelectionExit = listener;
    }

    public final int i(@NotNull String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(pageId, (CharSequence) "PageId"));
        if (intOrNull == null || intOrNull.intValue() <= 0) {
            return 0;
        }
        return intOrNull.intValue() - 1;
    }
}
