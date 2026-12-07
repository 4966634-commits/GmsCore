package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.fragment.app.FragmentActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelIterator;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.FrameTabFragment$startFrameApplyConsumer$1", f = "FrameTabFragment.kt", i = {1, 1, 1, 1}, l = {79, 84}, m = "invokeSuspend", n = {"item", "host", "screenW", "screenH"}, s = {"L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class FrameTabFragment$startFrameApplyConsumer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FrameTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameTabFragment$startFrameApplyConsumer$1(FrameTabFragment frameTabFragment, Continuation<? super FrameTabFragment$startFrameApplyConsumer$1> continuation) {
        super(2, continuation);
        this.this$0 = frameTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FrameTabFragment$startFrameApplyConsumer$1(this.this$0, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:31|(1:50)|32|33|48|34) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c3, code lost:
    
        if (r6.n0(r7, r8, r9, r10, r11, r12) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cf, code lost:
    
        com.oplus.aiunit.vision.hnp.b("FrameTabFragment", "applyFrameSelection failed id=" + r0.getMessage() + " ");
     */
    /* JADX WARN: Path cross not found for [B:29:0x0086, B:26:0x0077], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:43:0x00ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c3 -> B:43:0x00ee). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        ChannelIterator channelIterator;
        Proto.DeviceInfo deviceInfoS;
        FrameTabFragment$startFrameApplyConsumer$1 frameTabFragment$startFrameApplyConsumer$1;
        Object objHasNext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.this$0.frameRequests.iterator();
            this.L$0 = it;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                frameTabFragment$startFrameApplyConsumer$1 = this;
            } catch (Throwable th) {
                frameTabFragment$startFrameApplyConsumer$1 = this;
                hnp.b("FrameTabFragment", "applyFrameSelection failed id=" + th.getMessage() + " ");
            }
            it = channelIterator;
            this = frameTabFragment$startFrameApplyConsumer$1;
            this.L$0 = it;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
                channelIterator = it;
                obj = objHasNext;
                if (((Boolean) obj).booleanValue()) {
                    return Unit.INSTANCE;
                }
                TemplateFrameItem templateFrameItem = (TemplateFrameItem) channelIterator.next();
                FragmentActivity activity = this.this$0.getActivity();
                TemplateEditActivity templateEditActivity = activity instanceof TemplateEditActivity ? (TemplateEditActivity) activity : null;
                if (templateEditActivity != null && (deviceInfoS = ((TemplateEditPresenter) templateEditActivity.pa()).s()) != null) {
                    int screenWidth = deviceInfoS.getScreenWidth();
                    Proto.DeviceInfo deviceInfoS2 = ((TemplateEditPresenter) templateEditActivity.pa()).s();
                    if (deviceInfoS2 != null) {
                        int screenHeight = deviceInfoS2.getScreenHeight();
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            frameTabFragment$startFrameApplyConsumer$1 = this;
                        }
                        TemplateEditViewModel templateEditViewModelP0 = this.this$0.p0();
                        String strS0 = ((TemplateEditPresenter) templateEditActivity.pa()).S0();
                        this.L$0 = channelIterator;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(templateFrameItem);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(templateEditActivity);
                        this.I$0 = screenWidth;
                        this.I$1 = screenHeight;
                        this.label = 2;
                        frameTabFragment$startFrameApplyConsumer$1 = this;
                    }
                    it = channelIterator;
                    this = frameTabFragment$startFrameApplyConsumer$1;
                    this.L$0 = it;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 1;
                    objHasNext = it.hasNext(this);
                    if (objHasNext != coroutine_suspended) {
                    }
                }
                frameTabFragment$startFrameApplyConsumer$1 = this;
                it = channelIterator;
                this = frameTabFragment$startFrameApplyConsumer$1;
                this.L$0 = it;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                objHasNext = it.hasNext(this);
                if (objHasNext != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        ChannelIterator channelIterator2 = (ChannelIterator) this.L$0;
        ResultKt.throwOnFailure(obj);
        channelIterator = channelIterator2;
        if (((Boolean) obj).booleanValue()) {
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FrameTabFragment$startFrameApplyConsumer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
