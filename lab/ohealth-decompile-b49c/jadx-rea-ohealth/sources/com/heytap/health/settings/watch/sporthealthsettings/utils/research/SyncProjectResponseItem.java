package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectResponseItem;", "", "joinTime", "", "projectCode", "", "state", "", "updateTime", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "getJoinTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProjectCode", "()Ljava/lang/String;", "getState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUpdateTime", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)Lcom/heytap/health/settings/watch/sporthealthsettings/utils/research/SyncProjectResponseItem;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class SyncProjectResponseItem {
    public static final int $stable = 0;

    @Nullable
    private final Long joinTime;

    @Nullable
    private final String projectCode;

    @Nullable
    private final Integer state;

    @Nullable
    private final Long updateTime;

    public SyncProjectResponseItem(@Nullable Long l, @Nullable String str, @Nullable Integer num, @Nullable Long l2) {
        this.joinTime = l;
        this.projectCode = str;
        this.state = num;
        this.updateTime = l2;
    }

    public static /* synthetic */ SyncProjectResponseItem copy$default(SyncProjectResponseItem syncProjectResponseItem, Long l, String str, Integer num, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = syncProjectResponseItem.joinTime;
        }
        if ((i & 2) != 0) {
            str = syncProjectResponseItem.projectCode;
        }
        if ((i & 4) != 0) {
            num = syncProjectResponseItem.state;
        }
        if ((i & 8) != 0) {
            l2 = syncProjectResponseItem.updateTime;
        }
        return syncProjectResponseItem.copy(l, str, num, l2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getJoinTime() {
        return this.joinTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getProjectCode() {
        return this.projectCode;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getState() {
        return this.state;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Long getUpdateTime() {
        return this.updateTime;
    }

    @NotNull
    public final SyncProjectResponseItem copy(@Nullable Long joinTime, @Nullable String projectCode, @Nullable Integer state, @Nullable Long updateTime) {
        return new SyncProjectResponseItem(joinTime, projectCode, state, updateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncProjectResponseItem)) {
            return false;
        }
        SyncProjectResponseItem syncProjectResponseItem = (SyncProjectResponseItem) other;
        return Intrinsics.areEqual(this.joinTime, syncProjectResponseItem.joinTime) && Intrinsics.areEqual(this.projectCode, syncProjectResponseItem.projectCode) && Intrinsics.areEqual(this.state, syncProjectResponseItem.state) && Intrinsics.areEqual(this.updateTime, syncProjectResponseItem.updateTime);
    }

    @Nullable
    public final Long getJoinTime() {
        return this.joinTime;
    }

    @Nullable
    public final String getProjectCode() {
        return this.projectCode;
    }

    @Nullable
    public final Integer getState() {
        return this.state;
    }

    @Nullable
    public final Long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        Long l = this.joinTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.projectCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.state;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.updateTime;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SyncProjectResponseItem(joinTime=" + this.joinTime + ", projectCode=" + this.projectCode + ", state=" + this.state + ", updateTime=" + this.updateTime + ")";
    }
}
