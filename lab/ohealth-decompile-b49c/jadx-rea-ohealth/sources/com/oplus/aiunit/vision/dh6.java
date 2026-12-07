package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateGuideLine;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.xea;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/dh6;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "Lcom/oplus/aiunit/vision/kb6;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/mdn;", "Lcom/oplus/aiunit/vision/mdn;", "timeContourOverlapChecker", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSmartLayoutChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/DofChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1563#2:256\n1634#2,3:257\n*S KotlinDebug\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/DofChecker\n*L\n177#1:256\n177#1:257,3\n*E\n"})
/* loaded from: classes2.dex */
public final class dh6 implements xea<SLReq, SLRsp> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final mdn timeContourOverlapChecker = new mdn();

    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    public Object a(@NotNull xea.a<SLReq, SLRsp> aVar, @NotNull Continuation<? super SLRsp> continuation) {
        SLReq sLReq = (SLReq) aVar.request();
        if (sLReq.getImageItem().isMulti()) {
            return aVar.a(sLReq, continuation);
        }
        TemplateImageItem imageItem = sLReq.getImageItem();
        DetectResult detectResult = sLReq.getDetectResult();
        Path contourPath = detectResult != null ? detectResult.getContourPath() : null;
        RectF matchedTimeRect = sLReq.getMatchedTimeRect();
        List<DisplayGuideLine> listB = b(imageItem.getGuideLines());
        if (contourPath == null || contourPath.isEmpty() || matchedTimeRect == null || matchedTimeRect.isEmpty()) {
            imageItem = TemplateImageItem.copy$default(imageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        } else if (imageItem.getDofEnabled()) {
            if (imageItem.getContentScale() == 0.0f) {
                throw new IllegalStateException(("contentScale=0 is invalid at DofChecker widgetId=" + imageItem.getWidgetId()).toString());
            }
            Path path = new Path();
            Matrix matrix = new Matrix();
            matrix.postScale(imageItem.getContentScale(), imageItem.getContentScale());
            matrix.postTranslate(imageItem.getContentTranslateX(), imageItem.getContentTranslateY());
            contourPath.transform(matrix, path);
            imageItem = TemplateImageItem.copy$default(imageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, !mdn.c(this.timeContourOverlapChecker, matchedTimeRect, path, listB, 0.0f, 8, null), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        }
        return aVar.a(SLReq.b(sLReq, imageItem, null, null, null, false, null, null, null, null, null, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, null), continuation);
    }

    public final List<DisplayGuideLine> b(List<TemplateGuideLine> list) {
        List<TemplateGuideLine> listTake = CollectionsKt.take(list, 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (TemplateGuideLine templateGuideLine : listTake) {
            arrayList.add(new DisplayGuideLine(templateGuideLine.getStartX(), templateGuideLine.getStartY(), templateGuideLine.getEndX(), templateGuideLine.getEndY()));
        }
        return arrayList;
    }
}
