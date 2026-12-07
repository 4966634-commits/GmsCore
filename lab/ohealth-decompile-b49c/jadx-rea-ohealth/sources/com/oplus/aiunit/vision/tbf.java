package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.AssessmentRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/tbf;", "Lcom/oplus/aiunit/vision/up9;", "", "isFirstItem", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "recordData", "<init>", "(ZLcom/heytap/databaseengine/model/AssessmentRecord;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "()Lcom/heytap/databaseengine/model/AssessmentRecord;", "c", "isQuicklyCheckupV2Data", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class tbf implements up9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isFirstItem;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AssessmentRecord recordData;

    public tbf(boolean z, @NotNull AssessmentRecord recordData) {
        Intrinsics.checkNotNullParameter(recordData, "recordData");
        this.isFirstItem = z;
        this.recordData = recordData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AssessmentRecord getRecordData() {
        return this.recordData;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsFirstItem() {
        return this.isFirstItem;
    }

    public final boolean c() {
        return this.recordData.getVersion().intValue() >= 3;
    }
}
