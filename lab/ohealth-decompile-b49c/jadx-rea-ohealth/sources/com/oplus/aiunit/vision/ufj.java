package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\f\u0010\u0010R\"\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0012\u0010\u0010R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0010R\"\u0010\u001b\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0010R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0015\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/ufj;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ofj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ofj;", "()Lcom/oplus/aiunit/vision/ofj;", "g", "(Lcom/oplus/aiunit/vision/ofj;)V", "curSleepTimeData", "", "b", "I", "getBeforeSleepInTime", "()I", "(I)V", "beforeSleepInTime", "c", "getBeforeSleepOutTime", "beforeSleepOutTime", "d", "getCurSleepInTime", "e", "curSleepInTime", "getCurSleepOutTime", "f", "curSleepOutTime", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "Ljava/util/List;", "getCurList", "()Ljava/util/List;", "(Ljava/util/List;)V", "curList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ufj {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ofj curSleepTimeData;

    /* renamed from: b, reason: from kotlin metadata */
    public int beforeSleepInTime;

    /* renamed from: c, reason: from kotlin metadata */
    public int beforeSleepOutTime;

    /* renamed from: d, reason: from kotlin metadata */
    public int curSleepInTime;

    /* renamed from: e, reason: from kotlin metadata */
    public int curSleepOutTime;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<SleepDataStat> curList = new ArrayList();

    @Nullable
    /* renamed from: a, reason: from getter */
    public final ofj getCurSleepTimeData() {
        return this.curSleepTimeData;
    }

    public final void b(int i) {
        this.beforeSleepInTime = i;
    }

    public final void c(int i) {
        this.beforeSleepOutTime = i;
    }

    public final void d(@NotNull List<SleepDataStat> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.curList = list;
    }

    public final void e(int i) {
        this.curSleepInTime = i;
    }

    public final void f(int i) {
        this.curSleepOutTime = i;
    }

    public final void g(@Nullable ofj ofjVar) {
        this.curSleepTimeData = ofjVar;
    }
}
