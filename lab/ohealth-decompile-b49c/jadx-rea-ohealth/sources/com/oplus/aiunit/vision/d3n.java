package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\b\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "", "timeStyleId", "fontId", "fontWeightId", "colorHex", "Lcom/oplus/aiunit/vision/hen;", "palette", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/hen;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class d3n {
    @NotNull
    public static final TemplateTimeState a(@NotNull TemplateTimeState templateTimeState, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable hen henVar) {
        String fontId;
        Intrinsics.checkNotNullParameter(templateTimeState, "<this>");
        String timeStyleId = str == null ? templateTimeState.getTimeStyleId() : str;
        boolean z = (str == null || Intrinsics.areEqual(str, templateTimeState.getTimeStyleId())) ? false : true;
        if (str2 == null) {
            fontId = (!z || henVar == null) ? templateTimeState.getFontId() : henVar.c(timeStyleId).i(null);
        } else {
            fontId = str2;
        }
        return TemplateTimeState.copy$default(templateTimeState, timeStyleId, fontId, str3 == null ? templateTimeState.getFontWeightId() : str3, str4 == null ? templateTimeState.getColorHex() : str4, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262128, null);
    }

    public static /* synthetic */ TemplateTimeState b(TemplateTimeState templateTimeState, String str, String str2, String str3, String str4, hen henVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return a(templateTimeState, str, str2, str3, str4, henVar);
    }
}
