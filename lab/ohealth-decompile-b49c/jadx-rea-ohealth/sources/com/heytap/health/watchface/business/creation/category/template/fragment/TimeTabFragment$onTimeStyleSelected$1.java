package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.fragment.app.FragmentActivity;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.oplus.aiunit.vision.w0h;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.TimeTabFragment$onTimeStyleSelected$1", f = "TimeTabFragment.kt", i = {0}, l = {731}, m = "invokeSuspend", n = {"host"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class TimeTabFragment$onTimeStyleSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ TimeTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeTabFragment$onTimeStyleSelected$1(TimeTabFragment timeTabFragment, Continuation<? super TimeTabFragment$onTimeStyleSelected$1> continuation) {
        super(2, continuation);
        this.this$0 = timeTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeTabFragment$onTimeStyleSelected$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        BaseActivity baseActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baseActivity = (BaseActivity) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (baseActivity != null) {
                    baseActivity.closeDialogLoading();
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                if (baseActivity != null) {
                    baseActivity.closeDialogLoading();
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        FragmentActivity activity = this.this$0.getActivity();
        BaseActivity baseActivity2 = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity2 != null) {
            baseActivity2.showDialogLoading(w0h.j(R$string.watch_face_video_ai_matting));
        }
        try {
            TemplateEditViewModel templateEditViewModelP0 = this.this$0.p0();
            String strK2 = this.this$0.K2();
            this.L$0 = baseActivity2;
            this.label = 1;
            if (templateEditViewModelP0.w1(strK2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            baseActivity = baseActivity2;
            if (baseActivity != null) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            BaseActivity baseActivity3 = baseActivity2;
            th = th3;
            baseActivity = baseActivity3;
            if (baseActivity != null) {
            }
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeTabFragment$onTimeStyleSelected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
