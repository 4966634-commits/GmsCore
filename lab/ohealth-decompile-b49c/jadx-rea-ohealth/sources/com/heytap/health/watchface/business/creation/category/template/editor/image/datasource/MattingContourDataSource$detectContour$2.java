package com.heytap.health.watchface.business.creation.category.template.editor.image.datasource;

import android.graphics.Bitmap;
import android.graphics.Path;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ContourRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.client.MattingClient;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import com.oplus.aiunit.vision.yr6;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.datasource.MattingContourDataSource$detectContour$2", f = "MattingContourDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nMattingContourDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingContourDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource$detectContour$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,446:1\n295#2:447\n296#2:449\n1#3:448\n*S KotlinDebug\n*F\n+ 1 MattingContourDataSource.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/datasource/MattingContourDataSource$detectContour$2\n*L\n58#1:447\n58#1:449\n*E\n"})
/* loaded from: classes2.dex */
public final class MattingContourDataSource$detectContour$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
    final /* synthetic */ ContourRequest $request;
    int label;
    final /* synthetic */ MattingContourDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MattingContourDataSource$detectContour$2(ContourRequest contourRequest, MattingContourDataSource mattingContourDataSource, Continuation<? super MattingContourDataSource$detectContour$2> continuation) {
        super(2, continuation);
        this.$request = contourRequest;
        this.this$0 = mattingContourDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MattingContourDataSource$detectContour$2(this.$request, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0235  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.graphics.Path] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.graphics.Path] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapN;
        List listG;
        ?? r02;
        List list;
        Object next;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String localPath = this.$request.getLocalPath();
        Bitmap origin = this.$request.getOrigin();
        int width = origin.getWidth();
        int height = origin.getHeight();
        yr6 yr6Var = yr6.a;
        yr6Var.d("MattingContourDataSource", "detectContour input path=" + localPath + " size=" + width + "x" + height);
        MattingClient mattingClientK = (width <= 0 || height <= 0) ? null : this.this$0.k();
        if (mattingClientK == null) {
            yr6Var.c("MattingContourDataSource", "detectContour abort path=" + localPath + " size=" + width + "x" + height);
            return this.this$0.j(width, height);
        }
        try {
            List listProcess$default = MattingClient.process$default(mattingClientK, origin, null, 2, null);
            if (listProcess$default == null) {
                listProcess$default = CollectionsKt.emptyList();
            }
            Iterator it = listProcess$default.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Bitmap bitmap = ((MattingResult) next).getBitmap();
                if (bitmap == null || bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    break;
                }
            }
            MattingResult mattingResult = (MattingResult) next;
            if (mattingResult == null) {
                bitmapN = null;
                list = null;
                str = listProcess$default.isEmpty() ? "emptySubjects" : "noValidSubjectBitmap";
                r02 = 0;
            } else {
                bitmapN = this.this$0.n(mattingResult, width, height);
                try {
                    listG = this.this$0.g(mattingResult);
                    try {
                        ?? H = this.this$0.h(listG == null ? CollectionsKt.emptyList() : listG);
                        try {
                            List list2 = listG;
                            if (list2 != null) {
                                str = list2.isEmpty() ? "contourEmpty" : null;
                                list = listG;
                                r02 = H;
                            } else {
                                list = listG;
                                r02 = H;
                            }
                        } catch (Exception e) {
                            e = e;
                            str = H;
                            String str = str;
                            str = "exception err=" + e.getMessage();
                            r02 = str;
                            list = listG;
                            yr6 yr6Var2 = yr6.a;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (r02 != 0) {
                            }
                            if (list != null) {
                            }
                            Path path = r02;
                            Bitmap bitmap2 = bitmapN;
                            yr6Var2.d("MattingContourDataSource", "detectContour output elapsed=" + jCurrentTimeMillis2 + "ms failReason=" + str + " pathEmpty=" + z + " coordCount=" + size + " path=" + localPath + " size=" + width + "x" + height + " dof=" + yr6Var2.a(bitmapN) + " ");
                            return new DetectResult(null, null, null, new TemplateImageItem(null, null, null, null, null, null, null, null, origin, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, bitmap2, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -257, -32769, 3, null), null, null, path, width, height, list, null, !this.$request.getIsDof() ? this.$request.getOrigin() : bitmap2, 1079, null);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    listG = null;
                }
            }
        } catch (Exception e4) {
            e = e4;
            bitmapN = null;
            listG = null;
        }
        yr6 yr6Var22 = yr6.a;
        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis;
        boolean z = r02 != 0 || r02.isEmpty();
        int size = list != null ? list.size() : 0;
        Path path2 = r02;
        Bitmap bitmap22 = bitmapN;
        yr6Var22.d("MattingContourDataSource", "detectContour output elapsed=" + jCurrentTimeMillis22 + "ms failReason=" + str + " pathEmpty=" + z + " coordCount=" + size + " path=" + localPath + " size=" + width + "x" + height + " dof=" + yr6Var22.a(bitmapN) + " ");
        return new DetectResult(null, null, null, new TemplateImageItem(null, null, null, null, null, null, null, null, origin, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, bitmap22, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -257, -32769, 3, null), null, null, path2, width, height, list, null, !this.$request.getIsDof() ? this.$request.getOrigin() : bitmap22, 1079, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((MattingContourDataSource$detectContour$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
