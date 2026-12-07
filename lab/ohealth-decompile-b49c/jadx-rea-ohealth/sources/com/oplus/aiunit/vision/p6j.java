package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u001a\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0012\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/p6j;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "g", "()I", "n", "(I)V", "score", "b", CmcdData.STREAMING_FORMAT_HLS, "beforeScore", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "beforeSleepInTime", "d", "j", "beforeSleepOutTime", "e", CmcdData.STREAM_TYPE_LIVE, "curSleepInTime", "f", CmcdData.OBJECT_TYPE_MANIFEST, "curSleepOutTime", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "Ljava/util/List;", "()Ljava/util/List;", "k", "(Ljava/util/List;)V", "curList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class p6j {

    /* renamed from: a, reason: from kotlin metadata */
    public int score;

    /* renamed from: b, reason: from kotlin metadata */
    public int beforeScore;

    /* renamed from: c, reason: from kotlin metadata */
    public int beforeSleepInTime;

    /* renamed from: d, reason: from kotlin metadata */
    public int beforeSleepOutTime;

    /* renamed from: e, reason: from kotlin metadata */
    public int curSleepInTime;

    /* renamed from: f, reason: from kotlin metadata */
    public int curSleepOutTime;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<SleepMainData> curList = new ArrayList();

    /* renamed from: a, reason: from getter */
    public final int getBeforeScore() {
        return this.beforeScore;
    }

    /* renamed from: b, reason: from getter */
    public final int getBeforeSleepInTime() {
        return this.beforeSleepInTime;
    }

    /* renamed from: c, reason: from getter */
    public final int getBeforeSleepOutTime() {
        return this.beforeSleepOutTime;
    }

    @NotNull
    public final List<SleepMainData> d() {
        return this.curList;
    }

    /* renamed from: e, reason: from getter */
    public final int getCurSleepInTime() {
        return this.curSleepInTime;
    }

    /* renamed from: f, reason: from getter */
    public final int getCurSleepOutTime() {
        return this.curSleepOutTime;
    }

    /* renamed from: g, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    public final void h(int i) {
        this.beforeScore = i;
    }

    public final void i(int i) {
        this.beforeSleepInTime = i;
    }

    public final void j(int i) {
        this.beforeSleepOutTime = i;
    }

    public final void k(@NotNull List<SleepMainData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.curList = list;
    }

    public final void l(int i) {
        this.curSleepInTime = i;
    }

    public final void m(int i) {
        this.curSleepOutTime = i;
    }

    public final void n(int i) {
        this.score = i;
    }
}
