package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/fa9;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "()I", "d", "(I)V", "labelId", "c", DBDataCollection.COUNT, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fa9, reason: from toString */
/* loaded from: classes11.dex */
public final class HeartRateWarnLabelBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int labelId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int count;

    /* renamed from: a, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: b, reason: from getter */
    public final int getLabelId() {
        return this.labelId;
    }

    public final void c(int i) {
        this.count = i;
    }

    public final void d(int i) {
        this.labelId = i;
    }

    @NotNull
    public String toString() {
        return "HeartRateWarnLabelBean(labelId=" + this.labelId + ", count=" + this.count + ")";
    }
}
