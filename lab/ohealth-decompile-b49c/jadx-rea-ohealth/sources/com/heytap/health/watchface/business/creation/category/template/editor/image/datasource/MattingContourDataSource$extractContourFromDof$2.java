package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import android.graphics.Bitmap;
import android.graphics.Path;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.yr6;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource$extractContourFromDof$2", f = "MattingContourDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MattingContourDataSource$extractContourFromDof$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
    final /* synthetic */ Bitmap $dofBitmap;
    final /* synthetic */ int $originHeight;
    final /* synthetic */ int $originWidth;
    int label;
    final /* synthetic */ MattingContourDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MattingContourDataSource$extractContourFromDof$2(int i, int i2, Bitmap bitmap, MattingContourDataSource mattingContourDataSource, Continuation<? super MattingContourDataSource$extractContourFromDof$2> continuation) {
        super(2, continuation);
        this.$originWidth = i;
        this.$originHeight = i2;
        this.$dofBitmap = bitmap;
        this.this$0 = mattingContourDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MattingContourDataSource$extractContourFromDof$2(this.$originWidth, this.$originHeight, this.$dofBitmap, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        List listP = (this.$originWidth <= 0 || this.$originHeight <= 0 || this.$dofBitmap.isRecycled() || this.$dofBitmap.getWidth() <= 0 || this.$dofBitmap.getHeight() <= 0) ? null : this.this$0.p(this.$dofBitmap, this.$originWidth, this.$originHeight);
        Path pathH = this.this$0.h(listP == null ? CollectionsKt.emptyList() : listP);
        yr6 yr6Var = yr6.a;
        yr6Var.d("MattingContourDataSource", "extractContourFromDof elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms dof=" + yr6Var.a(this.$dofBitmap) + " origin=" + this.$originWidth + "x" + this.$originHeight + " points=" + (listP != null ? listP.size() : 0) + " pathEmpty=" + (pathH == null || pathH.isEmpty()));
        return new DetectResult(null, null, null, new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, this.$dofBitmap, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -32769, 3, null), null, null, pathH, this.$originWidth, this.$originHeight, listP, null, this.$dofBitmap, 1079, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((MattingContourDataSource$extractContourFromDof$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
