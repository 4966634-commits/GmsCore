package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/da9;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/fa9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "d", "(Ljava/util/List;)V", "labelList", "", "b", "J", "()J", "e", "(J)V", "timestamp", "", "c", "I", "()I", "f", "(I)V", "warningCount", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.da9, reason: from toString */
/* loaded from: classes11.dex */
public final class HeartRateWarnDayBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public List<HeartRateWarnLabelBean> labelList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long timestamp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int warningCount;

    @NotNull
    public final List<HeartRateWarnLabelBean> a() {
        return this.labelList;
    }

    /* renamed from: b, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: c, reason: from getter */
    public final int getWarningCount() {
        return this.warningCount;
    }

    public final void d(@NotNull List<HeartRateWarnLabelBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.labelList = list;
    }

    public final void e(long j) {
        this.timestamp = j;
    }

    public final void f(int i) {
        this.warningCount = i;
    }

    @NotNull
    public String toString() {
        return "HeartRateWarnDayBean(labelList=" + this.labelList + ", timestamp=" + this.timestamp + ", warningCount=" + this.warningCount + ")";
    }
}
