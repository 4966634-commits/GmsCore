package com.heytap.sports.cast.watch.protocol;

import com.heytap.sports.cast.watch.protocol.b;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.watch.protocol.SportWatchBridge$requestSessionRecheck$1", f = "SportWatchBridge.kt", i = {}, l = {1008}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportWatchBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportWatchBridge.kt\ncom/heytap/sports/cast/watch/protocol/SportWatchBridge$requestSessionRecheck$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1312:1\n1#2:1313\n*E\n"})
/* loaded from: classes7.dex */
public final class SportWatchBridge$requestSessionRecheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Job> $job;
    final /* synthetic */ String $reason;
    int label;
    final /* synthetic */ SportWatchBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportWatchBridge$requestSessionRecheck$1(SportWatchBridge sportWatchBridge, Ref.ObjectRef<Job> objectRef, String str, Continuation<? super SportWatchBridge$requestSessionRecheck$1> continuation) {
        super(2, continuation);
        this.this$0 = sportWatchBridge;
        this.$job = objectRef;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportWatchBridge$requestSessionRecheck$1(this.this$0, this.$job, this.$reason, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Job job2;
        Job job3;
        Job job4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SportWatchBridge sportWatchBridge = this.this$0;
                this.label = 1;
                obj = sportWatchBridge.F0(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ScreenMirrorSportProto.ExerciseStateResponse exerciseStateResponse = (ScreenMirrorSportProto.ExerciseStateResponse) obj;
            Job job5 = this.this$0.reconnectQueryJob;
            Job job6 = this.$job.element;
            if (job6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job2 = null;
            } else {
                job2 = job6;
            }
            if (job5 == job2) {
                Job job7 = this.$job.element;
                if (job7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("job");
                    job4 = null;
                } else {
                    job4 = job7;
                }
                if (job4.isActive() && !this.this$0.reconnectStopped) {
                    if (exerciseStateResponse == null) {
                        this.this$0.z0("[1.10] session recheck unknown (timeout/parse), keep state: reason=" + this.$reason);
                        return Unit.INSTANCE;
                    }
                    a aVar = a.a;
                    if (!aVar.D(exerciseStateResponse).getIsRecording()) {
                        exerciseStateResponse = null;
                    }
                    SportSessionStartSnapshot sportSessionStartSnapshotF = exerciseStateResponse != null ? aVar.F(exerciseStateResponse) : null;
                    this.this$0.y0("[1.10] session recheck result: reason=" + this.$reason + ", snapshot=" + sportSessionStartSnapshotF);
                    this.this$0.onEvent.invoke(new b.ReconnectSessionSnapshot(sportSessionStartSnapshotF));
                }
            }
            Job job8 = this.this$0.reconnectQueryJob;
            Job job9 = this.$job.element;
            if (job9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job3 = null;
            } else {
                job3 = job9;
            }
            if (job8 == job3) {
                this.this$0.reconnectQueryJob = null;
            }
            return Unit.INSTANCE;
        } finally {
            Job job10 = this.this$0.reconnectQueryJob;
            Job job11 = this.$job.element;
            if (job11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job = null;
            } else {
                job = job11;
            }
            if (job10 == job) {
                this.this$0.reconnectQueryJob = null;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportWatchBridge$requestSessionRecheck$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
