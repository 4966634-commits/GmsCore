package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.graphics.RectF;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.MoveImgToEditor;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SaveTemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SmartLayoutCalculate;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.SLReq;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.co2;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.oq7;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/umh;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/umh;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$runSmartLayoutChain$2", f = "ImageNormalTabFragment.kt", i = {}, l = {1088}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$runSmartLayoutChain$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SLRsp>, Object> {
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ TemplateImageItem $hydrated;
    final /* synthetic */ boolean $isSmart;
    final /* synthetic */ TemplateTimeState $primaryTime;
    final /* synthetic */ String $rootDir;
    final /* synthetic */ RectF $timeRect;
    final /* synthetic */ List<TimeStyleChoice> $timeStyles;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$runSmartLayoutChain$2(Proto.DeviceInfo deviceInfo, boolean z, TemplateTimeState templateTimeState, TemplateImageItem templateImageItem, String str, List<TimeStyleChoice> list, RectF rectF, Continuation<? super ImageNormalTabFragment$runSmartLayoutChain$2> continuation) {
        super(2, continuation);
        this.$deviceInfo = deviceInfo;
        this.$isSmart = z;
        this.$primaryTime = templateTimeState;
        this.$hydrated = templateImageItem;
        this.$rootDir = str;
        this.$timeStyles = list;
        this.$timeRect = rectF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$runSmartLayoutChain$2(this.$deviceInfo, this.$isSmart, this.$primaryTime, this.$hydrated, this.$rootDir, this.$timeStyles, this.$timeRect, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        co2 co2Var = new co2(new MoveImgToEditor(), new SmartLayoutCalculate(), new oq7(), new dh6(), new SaveTemplateImageItem());
        Proto.DeviceInfo deviceInfo = this.$deviceInfo;
        Intrinsics.checkNotNull(deviceInfo);
        SLReq sLReq = new SLReq(this.$hydrated, this.$rootDir, deviceInfo, this.$timeStyles, false, null, null, this.$isSmart ? null : this.$primaryTime.getTimeStyleId(), this.$timeRect, null, 624, null);
        this.label = 1;
        Object objA = co2Var.a(sLReq, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SLRsp> continuation) {
        return ((ImageNormalTabFragment$runSmartLayoutChain$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
