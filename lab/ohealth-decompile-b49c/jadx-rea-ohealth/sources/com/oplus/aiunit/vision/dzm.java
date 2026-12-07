package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/azm;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/azm;)Z", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewFrameVpExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewFrameVpExt.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrameVpExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,8:1\n1761#2,3:9\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewFrameVpExt.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrameVpExtKt\n*L\n7#1:9,3\n*E\n"})
/* loaded from: classes2.dex */
public final class dzm {
    public static final boolean a(@NotNull TemplatePreviewFrame templatePreviewFrame) {
        Intrinsics.checkNotNullParameter(templatePreviewFrame, "<this>");
        List<TemplateImageItem> listE = templatePreviewFrame.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            if (((TemplateImageItem) it.next()).isVideoSlot()) {
                return true;
            }
        }
        return false;
    }
}
