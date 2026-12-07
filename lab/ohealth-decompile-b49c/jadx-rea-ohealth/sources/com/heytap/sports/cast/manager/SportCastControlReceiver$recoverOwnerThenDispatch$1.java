package com.heytap.sports.cast.manager;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import com.heytap.sports.cast.watch.lifecycle.SportSwitchManager;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.t2k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportCastControlReceiver$recoverOwnerThenDispatch$1", f = "SportCastControlReceiver.kt", i = {0, 0, 0, 0, 0}, l = {112}, m = "invokeSuspend", n = {"outcome", "detail", "restoredManager", "attempt", "$i$a$-repeat-SportCastControlReceiver$recoverOwnerThenDispatch$1$1"}, s = {"L$0", "L$1", "L$4", "I$2", "I$3"})
/* loaded from: classes7.dex */
public final class SportCastControlReceiver$recoverOwnerThenDispatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ Bundle $extras;
    final /* synthetic */ boolean $isFloatSwitch;
    final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
    final /* synthetic */ t2k $recoveryScope;
    final /* synthetic */ boolean $sessionBound;
    final /* synthetic */ long $sessionId;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ SportCastControlReceiver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportCastControlReceiver$recoverOwnerThenDispatch$1(String str, SportCastControlReceiver sportCastControlReceiver, boolean z, long j, BroadcastReceiver.PendingResult pendingResult, t2k t2kVar, boolean z2, Bundle bundle, Continuation<? super SportCastControlReceiver$recoverOwnerThenDispatch$1> continuation) {
        super(2, continuation);
        this.$action = str;
        this.this$0 = sportCastControlReceiver;
        this.$isFloatSwitch = z;
        this.$sessionId = j;
        this.$pendingResult = pendingResult;
        this.$recoveryScope = t2kVar;
        this.$sessionBound = z2;
        this.$extras = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportCastControlReceiver$recoverOwnerThenDispatch$1(this.$action, this.this$0, this.$isFloatSwitch, this.$sessionId, this.$pendingResult, this.$recoveryScope, this.$sessionBound, this.$extras, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0117: IGET (r6 I:T) = (r10 I:kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object, block:B:33:0x010b */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0113: IGET (r5 I:T) = (r11 I:kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object, block:B:33:0x010b */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:6:0x0028, B:29:0x00cf, B:15:0x005e, B:17:0x0066, B:19:0x007f, B:21:0x0086, B:20:0x0083, B:26:0x00aa, B:30:0x00d1, B:13:0x004e), top: B:35:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #0 {all -> 0x002d, blocks: (B:6:0x0028, B:29:0x00cf, B:15:0x005e, B:17:0x0066, B:19:0x007f, B:21:0x0086, B:20:0x0083, B:26:0x00aa, B:30:0x00d1, B:13:0x004e), top: B:35:0x0008 }] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a8 -> B:29:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00cc -> B:29:0x00cf). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? r11;
        ?? r10;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        long j;
        int i;
        String str;
        int i2;
        Bundle bundle;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                objectRef = new Ref.ObjectRef();
                objectRef.element = "recover_timeout";
                objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                boolean z2 = this.$sessionBound;
                j = this.$sessionId;
                i = 20;
                str = this.$action;
                i2 = 0;
                bundle = this.$extras;
                z = z2;
                if (i2 >= i) {
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$1;
                j = this.J$0;
                z = this.Z$0;
                i = this.I$0;
                bundle = (Bundle) this.L$3;
                str = (String) this.L$2;
                objectRef2 = (Ref.ObjectRef) this.L$1;
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                i2++;
                if (i2 >= i) {
                    f2b.v("SportCastControlReceiver", "drop control after recovery gate timeout: " + this.$action);
                    this.this$0.b(this.$isFloatSwitch, this.$action, this.$sessionId, (String) objectRef.element, (String) objectRef2.element);
                    this.$pendingResult.finish();
                    this.$recoveryScope.b();
                    return Unit.INSTANCE;
                }
                SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
                if (sportNotifyManagerB != null) {
                    objectRef.element = "recover_ok";
                    objectRef2.element = "attempt=" + i2;
                    if (z) {
                        sportNotifyManagerB.y2(j, str, bundle);
                    } else {
                        sportNotifyManagerB.o2(str, bundle);
                    }
                    Unit unit = Unit.INSTANCE;
                    this.this$0.b(this.$isFloatSwitch, this.$action, this.$sessionId, (String) objectRef.element, (String) objectRef2.element);
                    this.$pendingResult.finish();
                    this.$recoveryScope.b();
                    return unit;
                }
                if (i2 < 19) {
                    this.L$0 = objectRef;
                    this.L$1 = objectRef2;
                    this.L$2 = str;
                    this.L$3 = bundle;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(sportNotifyManagerB);
                    this.I$0 = i;
                    this.Z$0 = z;
                    this.J$0 = j;
                    this.I$1 = i2;
                    this.I$2 = i2;
                    this.I$3 = 0;
                    this.label = 1;
                    if (DelayKt.delay(100L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                i2++;
                if (i2 >= i) {
                }
            }
        } catch (Throwable th) {
            this.this$0.b(this.$isFloatSwitch, this.$action, this.$sessionId, (String) r11.element, (String) r10.element);
            this.$pendingResult.finish();
            this.$recoveryScope.b();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportCastControlReceiver$recoverOwnerThenDispatch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
