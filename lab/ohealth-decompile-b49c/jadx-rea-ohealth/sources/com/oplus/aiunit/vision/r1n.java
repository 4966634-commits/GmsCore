package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "index", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)Ljava/lang/String;", "previewIndex", "b", "(I)Ljava/lang/String;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleContract.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateSmartTimeStyleContractKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes2.dex */
public final class r1n {
    @NotNull
    public static final String a(@NotNull TemplateImageItem item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        String widgetId = item.getWidgetId();
        if (widgetId != null) {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId != null) {
                return "widget:" + widgetId;
            }
        }
        String relatedId = item.getRelatedId();
        if (relatedId != null) {
            if (StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            if (relatedId != null) {
                return "related:" + relatedId;
            }
        }
        String dataSourceId = item.getDataSourceId();
        if (dataSourceId != null) {
            if (StringsKt.isBlank(dataSourceId)) {
                dataSourceId = null;
            }
            if (dataSourceId != null) {
                return "dataSource:" + dataSourceId;
            }
        }
        String sourceUri = item.getSourceUri();
        if (sourceUri != null) {
            if (StringsKt.isBlank(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null) {
                return "uri:" + sourceUri;
            }
        }
        String userImagePath = item.getUserImagePath();
        if (userImagePath != null) {
            if (StringsKt.isBlank(userImagePath)) {
                userImagePath = null;
            }
            if (userImagePath != null) {
                return "user:" + userImagePath;
            }
        }
        String presetImagePath = item.getPresetImagePath();
        if (presetImagePath != null) {
            String str = StringsKt.isBlank(presetImagePath) ? null : presetImagePath;
            if (str != null) {
                return "preset:" + str;
            }
        }
        return "index:" + i;
    }

    @NotNull
    public static final String b(int i) {
        return "preview:" + i;
    }
}
