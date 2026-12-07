package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J=\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/m2n;", "", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qnm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface m2n {
    static /* synthetic */ TemplateTimeState b(m2n m2nVar, qnm qnmVar, TemplateTimeState templateTimeState, Integer num, Integer num2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve");
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        return m2nVar.a(qnmVar, templateTimeState, num, num2);
    }

    @Nullable
    TemplateTimeState a(@Nullable qnm template, @Nullable TemplateTimeState timeState, @Nullable Integer width, @Nullable Integer height);
}
