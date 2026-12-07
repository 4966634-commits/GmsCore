package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/lob;", "", "<init>", "()V", "", "widgetId", "Lcom/oplus/aiunit/vision/qnm;", "template", "", "b", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/qnm;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/qnm;", "c", "(Ljava/lang/String;)V", "", "Ljava/util/Map;", "templates", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaEditTemplateStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditTemplateStore.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditTemplateStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
/* loaded from: classes2.dex */
public final class lob {

    @NotNull
    public static final lob a = new lob();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, qnm> templates = new LinkedHashMap();
    public static final int c = 8;

    @Nullable
    public final qnm a(@Nullable String widgetId) {
        if (widgetId == null) {
            return null;
        }
        if (StringsKt.isBlank(widgetId)) {
            widgetId = null;
        }
        if (widgetId != null) {
            return templates.get(widgetId);
        }
        return null;
    }

    public final void b(@NotNull String widgetId, @NotNull qnm template) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(template, "template");
        templates.put(widgetId, template);
    }

    public final void c(@Nullable String widgetId) {
        if (widgetId == null) {
            return;
        }
        templates.remove(widgetId);
    }
}
