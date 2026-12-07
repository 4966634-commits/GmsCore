package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/zqj;", "", "<init>", "()V", "", "Lcom/heytap/health/core/widget/charts/data/SnoreLevelData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "snoreLevelDataList", "", "b", "Z", "()Z", "c", "(Z)V", "isEmpty", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class zqj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<SnoreLevelData> snoreLevelDataList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isEmpty = true;

    @NotNull
    public final List<SnoreLevelData> a() {
        return this.snoreLevelDataList;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    public final void c(boolean z) {
        this.isEmpty = z;
    }
}
