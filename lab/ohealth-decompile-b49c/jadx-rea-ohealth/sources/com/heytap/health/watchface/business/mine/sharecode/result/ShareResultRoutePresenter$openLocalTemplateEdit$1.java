package com.heytap.health.watchface.business.mine.sharecode.result;

import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
import com.oplus.aiunit.vision.bei;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.vei;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.mine.sharecode.result.ShareResultRoutePresenter$openLocalTemplateEdit$1", f = "ShareResultRoutePresenter.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShareResultRoutePresenter$openLocalTemplateEdit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ bei.Entry $entry;
    int label;
    final /* synthetic */ ShareResultRoutePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareResultRoutePresenter$openLocalTemplateEdit$1(AppCompatActivity appCompatActivity, Proto.DeviceInfo deviceInfo, bei.Entry entry, ShareResultRoutePresenter shareResultRoutePresenter, Continuation<? super ShareResultRoutePresenter$openLocalTemplateEdit$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$deviceInfo = deviceInfo;
        this.$entry = entry;
        this.this$0 = shareResultRoutePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareResultRoutePresenter$openLocalTemplateEdit$1(this.$activity, this.$deviceInfo, this.$entry, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShareResultRoutePresenter$openLocalTemplateEdit$1 shareResultRoutePresenter$openLocalTemplateEdit$1;
        Object objD;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateResLaunchHelper templateResLaunchHelper = TemplateResLaunchHelper.a;
            AppCompatActivity appCompatActivity = this.$activity;
            Proto.DeviceInfo deviceInfo = this.$deviceInfo;
            String overrideRootDir = this.$entry.getOverrideRootDir();
            String templateId = this.$entry.getTemplateId();
            this.label = 1;
            shareResultRoutePresenter$openLocalTemplateEdit$1 = this;
            objD = templateResLaunchHelper.d(appCompatActivity, deviceInfo, overrideRootDir, false, templateId, shareResultRoutePresenter$openLocalTemplateEdit$1);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objD = ((Result) obj).getValue();
            shareResultRoutePresenter$openLocalTemplateEdit$1 = this;
        }
        ShareResultRoutePresenter shareResultRoutePresenter = shareResultRoutePresenter$openLocalTemplateEdit$1.this$0;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objD);
        if (thM4892exceptionOrNullimpl == null) {
            vei veiVarT = ShareResultRoutePresenter.T(shareResultRoutePresenter);
            if (veiVarT != null) {
                veiVarT.h3();
            }
        } else {
            hnp.b("ShareResultRoutePresenter", "openLocalTemplateEdit preload failed: " + thM4892exceptionOrNullimpl.getMessage());
            shareResultRoutePresenter.X();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ShareResultRoutePresenter$openLocalTemplateEdit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
