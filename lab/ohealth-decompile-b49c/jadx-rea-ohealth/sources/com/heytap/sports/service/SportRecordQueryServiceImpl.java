package com.heytap.sports.service;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.sport.ISportRecordQueryService;
import com.oplus.aiunit.vision.SportRecordEndSummary;
import com.oplus.aiunit.vision.fkk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Route(path = "/sports/SportRecordQueryService")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/service/SportRecordQueryServiceImpl;", "Lcom/heytap/health/sport/ISportRecordQueryService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "Lcom/oplus/aiunit/vision/dkk;", "K1", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Lcom/oplus/aiunit/vision/dkk;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportRecordQueryServiceImpl implements ISportRecordQueryService {
    @Override // com.heytap.health.sport.ISportRecordQueryService
    @NotNull
    public SportRecordEndSummary K1(@NotNull Context context, @NotNull TrackMetadataStat record) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        return fkk.a.c(context, record);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
