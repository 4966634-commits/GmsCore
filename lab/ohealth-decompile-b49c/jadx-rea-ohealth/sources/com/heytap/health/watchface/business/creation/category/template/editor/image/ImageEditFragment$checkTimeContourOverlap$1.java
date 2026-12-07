package com.heytap.health.watchface.business.creation.category.template.editor.image;

import android.graphics.Path;
import android.graphics.RectF;
import com.heytap.health.watchface.business.creation.category.template.editor.image.widget.OverlaySafetyDetectView;
import com.oplus.aiunit.vision.DisplayGuideLine;
import com.oplus.aiunit.vision.yr6;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$checkTimeContourOverlap$1", f = "ImageEditFragment.kt", i = {1, 1, 1}, l = {601, 613}, m = "invokeSuspend", n = {"contourPath", "timeRect", "guideLines"}, s = {"L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nImageEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$checkTimeContourOverlap$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,677:1\n1#2:678\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageEditFragment$checkTimeContourOverlap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ImageEditFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditFragment$checkTimeContourOverlap$1(ImageEditFragment imageEditFragment, Continuation<? super ImageEditFragment$checkTimeContourOverlap$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditFragment$checkTimeContourOverlap$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RectF rectF;
        List<DisplayGuideLine> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100L, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$2;
            rectF = (RectF) this.L$1;
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (this.this$0.isAdded() || this.this$0.getView() == null || this.this$0.isDetached()) {
                return Unit.INSTANCE;
            }
            boolean z = !zBooleanValue;
            yr6.a.b("ImageEditFragment", "checkTimeContourOverlap overlap=" + zBooleanValue + " dofEnable=" + z + " timeRect=" + rectF + " guideCount=" + list.size());
            this.this$0.getViewModel().u1(z);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (!this.this$0.isAdded() || this.this$0.getView() == null || this.this$0.isDetached()) {
            return Unit.INSTANCE;
        }
        Path path = new Path();
        OverlaySafetyDetectView overlaySafetyDetectView = this.this$0.overlaySafetyDetect;
        OverlaySafetyDetectView overlaySafetyDetectView2 = null;
        if (overlaySafetyDetectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
            overlaySafetyDetectView = null;
        }
        path.set(overlaySafetyDetectView.getDisplayPath());
        if (path.isEmpty()) {
            yr6.a.b("ImageEditFragment", "checkTimeContourOverlap skip empty contour");
            return Unit.INSTANCE;
        }
        OverlaySafetyDetectView overlaySafetyDetectView3 = this.this$0.overlaySafetyDetect;
        if (overlaySafetyDetectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
            overlaySafetyDetectView3 = null;
        }
        RectF rectF2 = new RectF(overlaySafetyDetectView3.getDisplayTimeRect());
        OverlaySafetyDetectView overlaySafetyDetectView4 = this.this$0.overlaySafetyDetect;
        if (overlaySafetyDetectView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlaySafetyDetect");
        } else {
            overlaySafetyDetectView2 = overlaySafetyDetectView4;
        }
        List<DisplayGuideLine> listG = overlaySafetyDetectView2.g();
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        ImageEditFragment$checkTimeContourOverlap$1$overlap$1 imageEditFragment$checkTimeContourOverlap$1$overlap$1 = new ImageEditFragment$checkTimeContourOverlap$1$overlap$1(this.this$0, rectF2, path, listG, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(path);
        this.L$1 = rectF2;
        this.L$2 = listG;
        this.label = 2;
        obj = BuildersKt.withContext(coroutineDispatcher, imageEditFragment$checkTimeContourOverlap$1$overlap$1, this);
        if (obj != coroutine_suspended) {
            rectF = rectF2;
            list = listG;
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            if (this.this$0.isAdded()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageEditFragment$checkTimeContourOverlap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
