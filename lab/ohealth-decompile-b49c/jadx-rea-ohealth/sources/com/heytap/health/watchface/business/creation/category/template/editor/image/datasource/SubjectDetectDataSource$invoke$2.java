package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.SubjectDetectDataSource;
import com.oplus.aiunit.smartlayout.data.SmartLayoutRspData;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/SubjectDetectDataSource$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.SubjectDetectDataSource$invoke$2", f = "SubjectDetectDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SubjectDetectDataSource$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SubjectDetectDataSource.Result>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ SubjectDetectDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubjectDetectDataSource$invoke$2(Bitmap bitmap, SubjectDetectDataSource subjectDetectDataSource, Continuation<? super SubjectDetectDataSource$invoke$2> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = subjectDetectDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubjectDetectDataSource$invoke$2(this.$bitmap, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        yr6 yr6Var = yr6.a;
        yr6Var.d("SubjectDetectDataSource", "invoke begin input=" + yr6Var.a(this.$bitmap) + " recycled=" + this.$bitmap.isRecycled());
        if (this.$bitmap.isRecycled() || this.$bitmap.getWidth() <= 0 || this.$bitmap.getHeight() <= 0) {
            yr6Var.c("SubjectDetectDataSource", "invoke invalid bitmap input=" + yr6Var.a(this.$bitmap));
            return null;
        }
        SmartLayoutRspData smartLayoutRspDataD = this.this$0.d(this.$bitmap);
        if (smartLayoutRspDataD == null) {
            yr6Var.c("SubjectDetectDataSource", "invoke sdk response null input=" + yr6Var.a(this.$bitmap));
            return null;
        }
        if (smartLayoutRspDataD.getCode() != 0) {
            yr6Var.c("SubjectDetectDataSource", "invoke sdk failed input=" + yr6Var.a(this.$bitmap) + " code=" + smartLayoutRspDataD.getCode() + " msg=" + smartLayoutRspDataD.getErrorMsg());
            return null;
        }
        SubjectDetectDataSource.Result resultH = this.this$0.h(smartLayoutRspDataD, this.$bitmap.getWidth(), this.$bitmap.getHeight());
        this.this$0.f(resultH);
        yr6Var.d("SubjectDetectDataSource", "invoke done input=" + yr6Var.a(this.$bitmap) + " code=0 pairs=" + resultH.c().size() + " faceCount=" + smartLayoutRspDataD.getFaceCount());
        return resultH;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SubjectDetectDataSource.Result> continuation) {
        return ((SubjectDetectDataSource$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
