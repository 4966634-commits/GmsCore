package com.heytap.sports.cast.watch.reverse;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.cast.watch.protocol.CastFailureReason;
import com.heytap.sports.cast.watch.reverse.a;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import com.oplus.aiunit.vision.ReverseStartRequest;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.x3h;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u0014J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R$\u00107\u001a\u0002012\u0006\u00102\u001a\u0002018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u0010<\u001a\u0004\u0018\u00010\u000e2\b\u00102\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R(\u0010B\u001a\u0004\u0018\u00010=2\b\u00102\u001a\u0004\u0018\u00010=8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;", "", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "endpoint", "Lcom/oplus/aiunit/vision/x3h;", "gateway", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function1;", "Lcom/heytap/sports/cast/watch/reverse/a;", "", "onEvent", "<init>", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;Lcom/oplus/aiunit/vision/x3h;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/y3h;", "request", "Lkotlinx/coroutines/Job;", "q", "(Lcom/oplus/aiunit/vision/y3h;)Lkotlinx/coroutines/Job;", "j", "()V", "", "currentAttempt", "r", "(JLcom/oplus/aiunit/vision/y3h;)Lkotlinx/coroutines/Job;", "Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "reason", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/y3h;Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;)V", TtmlNode.TAG_P, "()J", "", "o", "(J)Z", "k", "", "resCode", CmcdData.OBJECT_TYPE_MANIFEST, "(I)Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "n", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "b", "Lcom/oplus/aiunit/vision/x3h;", "c", "Lkotlinx/coroutines/CoroutineScope;", "d", "Lkotlin/jvm/functions/Function1;", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartState;", "value", "e", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartState;", "getState", "()Lcom/heytap/sports/cast/watch/reverse/ReverseStartState;", "state", "f", "Lcom/oplus/aiunit/vision/y3h;", "getPendingRequest", "()Lcom/oplus/aiunit/vision/y3h;", "pendingRequest", "Lcom/oplus/aiunit/vision/wok;", "g", "Lcom/oplus/aiunit/vision/wok;", "getSessionSnapshot", "()Lcom/oplus/aiunit/vision/wok;", "sessionSnapshot", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/Job;", "requestJob", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "attemptId", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ReverseStartTransactionCoordinator {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CastEndpoint endpoint;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final x3h gateway;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<a, Unit> onEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public ReverseStartState state;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ReverseStartRequest pendingRequest;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public SportSessionStartSnapshot sessionSnapshot;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Job requestJob;

    /* renamed from: i, reason: from kotlin metadata */
    public long attemptId;

    /* JADX WARN: Multi-variable type inference failed */
    public ReverseStartTransactionCoordinator(@NotNull CastEndpoint endpoint, @NotNull x3h gateway, @NotNull CoroutineScope scope, @NotNull Function1<? super a, Unit> onEvent) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(gateway, "gateway");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        this.endpoint = endpoint;
        this.gateway = gateway;
        this.scope = scope;
        this.onEvent = onEvent;
        this.state = ReverseStartState.IDLE;
    }

    public final void j() {
        this.attemptId++;
        k();
        this.pendingRequest = null;
        this.sessionSnapshot = null;
        this.state = ReverseStartState.IDLE;
    }

    public final void k() {
        Job job = this.requestJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.requestJob = null;
    }

    public final void l(ReverseStartRequest request, CastFailureReason reason) {
        this.pendingRequest = null;
        this.sessionSnapshot = null;
        this.state = ReverseStartState.IDLE;
        this.onEvent.invoke(new a.Failed(request, reason));
    }

    public final CastFailureReason m(int resCode) {
        CastFailureReason castFailureReasonH = com.heytap.sports.cast.watch.protocol.a.a.h(resCode);
        return castFailureReasonH == null ? CastFailureReason.UNKNOWN : castFailureReasonH;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final CastEndpoint getEndpoint() {
        return this.endpoint;
    }

    public final boolean o(long currentAttempt) {
        return currentAttempt == this.attemptId;
    }

    public final long p() {
        k();
        this.sessionSnapshot = null;
        this.state = ReverseStartState.WAITING_SESSION_START;
        long j = this.attemptId + 1;
        this.attemptId = j;
        this.pendingRequest = null;
        return j;
    }

    @NotNull
    public final Job q(@NotNull ReverseStartRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        long jP = p();
        this.pendingRequest = request;
        return r(jP, request);
    }

    public final Job r(long currentAttempt, ReverseStartRequest request) {
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.LAZY, new ReverseStartTransactionCoordinator$startSport$job$1(this, request, currentAttempt, null), 1, null);
        this.requestJob = jobLaunch$default;
        jobLaunch$default.start();
        return jobLaunch$default;
    }
}
