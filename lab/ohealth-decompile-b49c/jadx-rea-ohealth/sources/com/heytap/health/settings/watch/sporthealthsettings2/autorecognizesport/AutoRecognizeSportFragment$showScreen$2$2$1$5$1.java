package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport;

import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.oplus.aiunit.vision.bwk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportFragment$showScreen$2$2$1$5$1", f = "AutoRecognizeSportUI.kt", i = {0}, l = {103}, m = "invokeSuspend", n = {"currentSportType"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class AutoRecognizeSportFragment$showScreen$2$2$1$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ bwk $it;
    final /* synthetic */ COUISwitchWithDividerPreference $this_switchWithDivider;
    Object L$0;
    int label;
    final /* synthetic */ AutoRecognizeSportFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRecognizeSportFragment$showScreen$2$2$1$5$1(AutoRecognizeSportFragment autoRecognizeSportFragment, bwk bwkVar, COUISwitchWithDividerPreference cOUISwitchWithDividerPreference, Continuation<? super AutoRecognizeSportFragment$showScreen$2$2$1$5$1> continuation) {
        super(2, continuation);
        this.this$0 = autoRecognizeSportFragment;
        this.$it = bwkVar;
        this.$this_switchWithDivider = cOUISwitchWithDividerPreference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoRecognizeSportFragment$showScreen$2$2$1$5$1(this.this$0, this.$it, this.$this_switchWithDivider, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object next;
        bwk bwkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<bwk> listB = this.this$0.q0().X().b();
            bwk bwkVar2 = this.$it;
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((bwk) next).getDetail().getTitle(), bwkVar2.getDetail().getTitle())) {
                    break;
                }
            }
            bwk bwkVar3 = (bwk) next;
            bwk bwkVar4 = bwkVar3 == null ? this.$it : bwkVar3;
            AutoRecognizeSportViewModel autoRecognizeSportViewModelQ0 = this.this$0.q0();
            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.L$0 = bwkVar4;
            this.label = 1;
            Object objG0 = autoRecognizeSportViewModelQ0.G0(fragmentActivityRequireActivity, bwkVar4, this);
            if (objG0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            bwkVar = bwkVar4;
            obj = objG0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bwkVar = (bwk) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.$this_switchWithDivider.setSummary(bwkVar.e());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AutoRecognizeSportFragment$showScreen$2$2$1$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
