package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJI\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/aqp;", "", "<init>", "()V", "", "firmwareSupports", "isLinkage", "", "matchedColor", "timeColor", "defaultTintColor", "forceTintColor", "b", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "isLinkageTemplate", "slotIsLinkage", "slotWidgetId", "focusMatchedColor", "", "matchedColorByWidgetId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetTintRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetTintRules.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/color/WidgetTintRules\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
/* loaded from: classes2.dex */
public final class aqp {

    @NotNull
    public static final aqp a = new aqp();

    @Nullable
    public final String a(boolean isLinkageTemplate, boolean slotIsLinkage, @Nullable String slotWidgetId, @Nullable String focusMatchedColor, @NotNull Map<String, String> matchedColorByWidgetId) {
        String str;
        Intrinsics.checkNotNullParameter(matchedColorByWidgetId, "matchedColorByWidgetId");
        if (isLinkageTemplate || slotIsLinkage) {
            if (focusMatchedColor == null || StringsKt.isBlank(focusMatchedColor)) {
                return null;
            }
            return focusMatchedColor;
        }
        if (slotWidgetId == null || StringsKt.isBlank(slotWidgetId) || Intrinsics.areEqual(slotWidgetId, "0")) {
            slotWidgetId = null;
        }
        if (slotWidgetId != null && (str = matchedColorByWidgetId.get(slotWidgetId)) != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        if (focusMatchedColor == null || StringsKt.isBlank(focusMatchedColor)) {
            return null;
        }
        return focusMatchedColor;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001a  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(boolean firmwareSupports, boolean isLinkage, @Nullable String matchedColor, @Nullable String timeColor, @Nullable String defaultTintColor, @Nullable String forceTintColor) {
        if (forceTintColor != null) {
            if (StringsKt.isBlank(forceTintColor)) {
                forceTintColor = null;
            }
            if (forceTintColor != null) {
                return forceTintColor;
            }
        }
        if (defaultTintColor == null) {
            defaultTintColor = "#FFFFFF";
        } else {
            if (StringsKt.isBlank(defaultTintColor)) {
                defaultTintColor = null;
            }
            if (defaultTintColor == null) {
            }
        }
        if (firmwareSupports) {
            if (!isLinkage) {
                matchedColor = timeColor;
            }
            if (matchedColor != null) {
                String str = StringsKt.isBlank(matchedColor) ? null : matchedColor;
                if (str != null) {
                    return str;
                }
            }
        }
        return defaultTintColor;
    }
}
