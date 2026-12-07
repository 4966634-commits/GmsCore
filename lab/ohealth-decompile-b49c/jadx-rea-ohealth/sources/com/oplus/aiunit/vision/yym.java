package com.oplus.aiunit.vision;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/azm;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "(Lcom/oplus/aiunit/vision/azm;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewBlurBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewBlurBackground.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackgroundKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,558:1\n295#2,2:559\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewBlurBackground.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackgroundKt\n*L\n553#1:559,2\n*E\n"})
/* loaded from: classes2.dex */
public final class yym {
    public static final TemplateImageItem b(TemplatePreviewFrame templatePreviewFrame) {
        Object obj = null;
        if (templatePreviewFrame.e().isEmpty()) {
            return null;
        }
        if (!templatePreviewFrame.getIsMultiImage()) {
            return (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e());
        }
        Iterator<T> it = templatePreviewFrame.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!((TemplateImageItem) next).getLocked()) {
                obj = next;
                break;
            }
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) obj;
        return templateImageItem == null ? (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e()) : templateImageItem;
    }
}
