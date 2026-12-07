package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.sleep.bean.SleepBloodDayBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\nR.\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b%\u0010&R$\u0010-\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b\u001b\u0010*\"\u0004\b+\u0010,R\"\u00104\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b/\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/tij;", "", "", "curDayStartTime", "curDayEndTime", "<init>", "(JJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "value", "c", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "()Lcom/heytap/databaseengine/model/snore/OsaResultBean;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengine/model/snore/OsaResultBean;)V", "osaResultBean", "Lcom/heytap/health/sleep/bean/SleepBloodDayBean;", "d", "Lcom/heytap/health/sleep/bean/SleepBloodDayBean;", "()Lcom/heytap/health/sleep/bean/SleepBloodDayBean;", "j", "(Lcom/heytap/health/sleep/bean/SleepBloodDayBean;)V", "sleepBloodDayBean", "Lcom/oplus/aiunit/vision/kjj;", "e", "Lcom/oplus/aiunit/vision/kjj;", "f", "()Lcom/oplus/aiunit/vision/kjj;", "setSnoreDbDayBean", "(Lcom/oplus/aiunit/vision/kjj;)V", "snoreDbDayBean", "", "Lcom/oplus/aiunit/vision/ykj;", "Ljava/util/List;", "g", "()Ljava/util/List;", "snoreFrgList", "Lcom/heytap/databaseengine/model/SleepIndex;", "Lcom/heytap/databaseengine/model/SleepIndex;", "()Lcom/heytap/databaseengine/model/SleepIndex;", "k", "(Lcom/heytap/databaseengine/model/SleepIndex;)V", "sleepIndex", "", CmcdData.STREAMING_FORMAT_HLS, "I", "()I", CmcdData.STREAM_TYPE_LIVE, "(I)V", "totalSleepTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class tij {

    /* renamed from: a, reason: from kotlin metadata */
    public final long curDayStartTime;

    /* renamed from: b, reason: from kotlin metadata */
    public final long curDayEndTime;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public OsaResultBean osaResultBean;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public SleepBloodDayBean sleepBloodDayBean;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public kjj snoreDbDayBean;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<ykj> snoreFrgList = new ArrayList();

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public SleepIndex sleepIndex;

    /* renamed from: h, reason: from kotlin metadata */
    public int totalSleepTime;

    public tij(long j, long j2) {
        this.curDayStartTime = j;
        this.curDayEndTime = j2;
    }

    /* renamed from: a, reason: from getter */
    public final long getCurDayEndTime() {
        return this.curDayEndTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getCurDayStartTime() {
        return this.curDayStartTime;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final OsaResultBean getOsaResultBean() {
        return this.osaResultBean;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final SleepBloodDayBean getSleepBloodDayBean() {
        return this.sleepBloodDayBean;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final SleepIndex getSleepIndex() {
        return this.sleepIndex;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final kjj getSnoreDbDayBean() {
        return this.snoreDbDayBean;
    }

    @NotNull
    public final List<ykj> g() {
        return this.snoreFrgList;
    }

    /* renamed from: h, reason: from getter */
    public final int getTotalSleepTime() {
        return this.totalSleepTime;
    }

    public final void i(@Nullable OsaResultBean osaResultBean) {
        this.osaResultBean = osaResultBean;
        this.snoreDbDayBean = new kjj(osaResultBean, this.curDayStartTime, this.curDayEndTime);
    }

    public final void j(@Nullable SleepBloodDayBean sleepBloodDayBean) {
        this.sleepBloodDayBean = sleepBloodDayBean;
    }

    public final void k(@Nullable SleepIndex sleepIndex) {
        this.sleepIndex = sleepIndex;
    }

    public final void l(int i) {
        this.totalSleepTime = i;
    }
}
