package com.heytap.health.health.family;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "Ljava/io/Serializable;", "ssoid", "", "dayTime", "", "<init>", "(Ljava/lang/String;J)V", "getSsoid", "()Ljava/lang/String;", "getDayTime", "()J", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class FamilyMoreDataDetailConfigBean implements Serializable {
    private final long dayTime;

    @NotNull
    private final String ssoid;

    public FamilyMoreDataDetailConfigBean(@NotNull String ssoid, long j) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
        this.dayTime = j;
    }

    public static /* synthetic */ FamilyMoreDataDetailConfigBean copy$default(FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = familyMoreDataDetailConfigBean.ssoid;
        }
        if ((i & 2) != 0) {
            j = familyMoreDataDetailConfigBean.dayTime;
        }
        return familyMoreDataDetailConfigBean.copy(str, j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSsoid() {
        return this.ssoid;
    }

    /* renamed from: component2, reason: from getter */
    public final long getDayTime() {
        return this.dayTime;
    }

    @NotNull
    public final FamilyMoreDataDetailConfigBean copy(@NotNull String ssoid, long dayTime) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        return new FamilyMoreDataDetailConfigBean(ssoid, dayTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyMoreDataDetailConfigBean)) {
            return false;
        }
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = (FamilyMoreDataDetailConfigBean) other;
        return Intrinsics.areEqual(this.ssoid, familyMoreDataDetailConfigBean.ssoid) && this.dayTime == familyMoreDataDetailConfigBean.dayTime;
    }

    public final long getDayTime() {
        return this.dayTime;
    }

    @NotNull
    public final String getSsoid() {
        return this.ssoid;
    }

    public int hashCode() {
        return (this.ssoid.hashCode() * 31) + Long.hashCode(this.dayTime);
    }

    @NotNull
    public String toString() {
        return "FamilyMoreDataDetailConfigBean(ssoid=" + this.ssoid + ", dayTime=" + this.dayTime + ")";
    }
}
