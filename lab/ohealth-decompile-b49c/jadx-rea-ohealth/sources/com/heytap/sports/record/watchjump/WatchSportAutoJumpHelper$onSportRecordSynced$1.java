package com.heytap.sports.record.watchjump;

import com.heytap.databaseengine.model.TrackMetadataStat;
import com.oplus.aiunit.vision.AutoJumpRecord;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.watchjump.WatchSportAutoJumpHelper$onSportRecordSynced$1", f = "WatchSportAutoJumpHelper.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class WatchSportAutoJumpHelper$onSportRecordSynced$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $ssoid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchSportAutoJumpHelper$onSportRecordSynced$1(String str, Continuation<? super WatchSportAutoJumpHelper$onSportRecordSynced$1> continuation) {
        super(2, continuation);
        this.$ssoid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchSportAutoJumpHelper$onSportRecordSynced$1(this.$ssoid, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WatchSportAutoJumpHelper watchSportAutoJumpHelper = WatchSportAutoJumpHelper.a;
            String str = this.$ssoid;
            this.label = 1;
            obj = watchSportAutoJumpHelper.r(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TrackMetadataStat trackMetadataStat = (TrackMetadataStat) obj;
        if (trackMetadataStat == null) {
            f2b.o("WatchSportAutoJump", "onSportRecordSynced no watch record in 2h, skip");
            return Unit.INSTANCE;
        }
        WatchSportAutoJumpHelper watchSportAutoJumpHelper2 = WatchSportAutoJumpHelper.a;
        AutoJumpRecord autoJumpRecordS = watchSportAutoJumpHelper2.s(this.$ssoid);
        if (autoJumpRecordS != null && trackMetadataStat.getStartTimestamp() == autoJumpRecordS.getStart() && trackMetadataStat.getEndTimestamp() == autoJumpRecordS.getEnd() && trackMetadataStat.getSportMode() == autoJumpRecordS.getSportMode()) {
            f2b.o("WatchSportAutoJump", "onSportRecordSynced same record, keep SP: " + autoJumpRecordS);
            return Unit.INSTANCE;
        }
        long startTimestamp = trackMetadataStat.getStartTimestamp();
        long endTimestamp = trackMetadataStat.getEndTimestamp();
        String clientDataId = trackMetadataStat.getClientDataId();
        if (clientDataId == null) {
            clientDataId = "";
        }
        AutoJumpRecord autoJumpRecord = new AutoJumpRecord(clientDataId, startTimestamp, endTimestamp, trackMetadataStat.getSportMode(), 0);
        watchSportAutoJumpHelper2.t(this.$ssoid, autoJumpRecord);
        f2b.o("WatchSportAutoJump", "onSportRecordSynced write SP: " + autoJumpRecord);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchSportAutoJumpHelper$onSportRecordSynced$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
