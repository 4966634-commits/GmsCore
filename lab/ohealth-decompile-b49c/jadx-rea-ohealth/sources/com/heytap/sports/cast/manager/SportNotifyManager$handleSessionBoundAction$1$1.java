package com.heytap.sports.cast.manager;

import android.os.Bundle;
import com.heytap.sports.cast.watch.protocol.SportWatchBridge;
import com.oplus.aiunit.vision.RecordingStateSnapshot;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.t2k;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportNotifyManager$handleSessionBoundAction$1$1", f = "SportNotifyManager.kt", i = {}, l = {614}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportNotifyManager$handleSessionBoundAction$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ Bundle $extras;
    final /* synthetic */ boolean $isFloatSwitch;
    final /* synthetic */ long $sessionId;
    int label;
    final /* synthetic */ SportNotifyManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportNotifyManager$handleSessionBoundAction$1$1(SportNotifyManager sportNotifyManager, long j, String str, Bundle bundle, boolean z, Continuation<? super SportNotifyManager$handleSessionBoundAction$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sportNotifyManager;
        this.$sessionId = j;
        this.$action = str;
        this.$extras = bundle;
        this.$isFloatSwitch = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long j, SportNotifyManager sportNotifyManager, RecordingStateSnapshot recordingStateSnapshot, String str, Bundle bundle, boolean z) {
        Pair pair;
        boolean zA = s.a(j, sportNotifyManager.n2().l(), sportNotifyManager.n2().e(), recordingStateSnapshot);
        CastSessionToken castSessionTokenO = (!zA || recordingStateSnapshot == null) ? null : sportNotifyManager.m2().o(j);
        if (!zA) {
            f2b.v("SportNotifyManager", "drop cold session-bound action after C10: requested=" + j + ", queried=" + recordingStateSnapshot);
            StringBuilder sb = new StringBuilder();
            sb.append("queried=");
            sb.append(recordingStateSnapshot);
            pair = TuplesKt.to("drop_c10_recover", sb.toString());
        } else if (recordingStateSnapshot == null) {
            pair = TuplesKt.to("drop_c10_null", "");
        } else if (castSessionTokenO == null) {
            pair = TuplesKt.to("drop_restore_null", "");
        } else {
            sportNotifyManager.exerciseActive = true;
            sportNotifyManager.isPaused = recordingStateSnapshot.getIsPaused();
            sportNotifyManager.lastSportStatus = sportNotifyManager.isPaused ? 1 : 0;
            sportNotifyManager.currentTrackSportMode = recordingStateSnapshot.getSportType();
            sportNotifyManager.terminalLatched = false;
            sportNotifyManager.castRouter.e(recordingStateSnapshot);
            sportNotifyManager.n2().h(castSessionTokenO.getSessionId());
            sportNotifyManager.surfaceCoordinator.c(castSessionTokenO.getSessionId());
            sportNotifyManager.H0(sportNotifyManager.aodTransportCoordinator.a(castSessionTokenO.getSessionId()));
            f2b.o("SportNotifyManager", "restored cold control session via C10: token=" + castSessionTokenO);
            sportNotifyManager.K1(str, bundle);
            pair = TuplesKt.to("dispatch_after_c10", "token=" + castSessionTokenO);
        }
        sportNotifyManager.U2(z, j, (String) pair.component1(), (String) pair.component2());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportNotifyManager$handleSessionBoundAction$1$1(this.this$0, this.$sessionId, this.$action, this.$extras, this.$isFloatSwitch, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportWatchBridge sportWatchBridge = this.this$0.watchBridge;
            this.label = 1;
            obj = sportWatchBridge.M0(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final RecordingStateSnapshot recordingStateSnapshot = (RecordingStateSnapshot) obj;
        t2k t2kVar = this.this$0.coroutineRuntime;
        final long j = this.$sessionId;
        final SportNotifyManager sportNotifyManager = this.this$0;
        final String str = this.$action;
        final Bundle bundle = this.$extras;
        final boolean z = this.$isFloatSwitch;
        t2kVar.c(new Function0() { // from class: com.heytap.sports.cast.manager.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager$handleSessionBoundAction$1$1.invokeSuspend$lambda$0(j, sportNotifyManager, recordingStateSnapshot, str, bundle, z);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportNotifyManager$handleSessionBoundAction$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
