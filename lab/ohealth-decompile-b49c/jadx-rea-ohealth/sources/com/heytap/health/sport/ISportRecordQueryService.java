package com.heytap.health.sport;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.oplus.aiunit.vision.SportRecordEndSummary;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/sport/ISportRecordQueryService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "Lcom/oplus/aiunit/vision/dkk;", "K1", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Lcom/oplus/aiunit/vision/dkk;", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface ISportRecordQueryService extends IProvider {
    @NotNull
    SportRecordEndSummary K1(@NotNull Context context, @NotNull TrackMetadataStat record);
}
