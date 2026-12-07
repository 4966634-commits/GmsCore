package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport;

import com.oplus.aiunit.vision.bwk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "toState", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportFragment$showScreen$2$2$1$6", f = "AutoRecognizeSportUI.kt", i = {0, 0}, l = {113}, m = "invokeSuspend", n = {"currentSportType", "toState"}, s = {"L$0", "Z$0"})
/* loaded from: classes11.dex */
public final class AutoRecognizeSportFragment$showScreen$2$2$1$6 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    final /* synthetic */ bwk $it;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AutoRecognizeSportFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRecognizeSportFragment$showScreen$2$2$1$6(AutoRecognizeSportFragment autoRecognizeSportFragment, bwk bwkVar, Continuation<? super AutoRecognizeSportFragment$showScreen$2$2$1$6> continuation) {
        super(2, continuation);
        this.this$0 = autoRecognizeSportFragment;
        this.$it = bwkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AutoRecognizeSportFragment$showScreen$2$2$1$6 autoRecognizeSportFragment$showScreen$2$2$1$6 = new AutoRecognizeSportFragment$showScreen$2$2$1$6(this.this$0, this.$it, continuation);
        autoRecognizeSportFragment$showScreen$2$2$1$6.Z$0 = ((Boolean) obj).booleanValue();
        return autoRecognizeSportFragment$showScreen$2$2$1$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<bwk> listB = this.this$0.q0().X().b();
            bwk bwkVar = this.$it;
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((bwk) next).getDetail().getTitle(), bwkVar.getDetail().getTitle())) {
                    break;
                }
            }
            bwk bwkVar2 = (bwk) next;
            if (bwkVar2 == null) {
                bwkVar2 = this.$it;
            }
            AutoRecognizeSportViewModel autoRecognizeSportViewModelQ0 = this.this$0.q0();
            this.L$0 = SpillingKt.nullOutSpilledVariable(bwkVar2);
            this.Z$0 = z;
            this.label = 1;
            if (autoRecognizeSportViewModelQ0.H0(bwkVar2, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((AutoRecognizeSportFragment$showScreen$2$2$1$6) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
