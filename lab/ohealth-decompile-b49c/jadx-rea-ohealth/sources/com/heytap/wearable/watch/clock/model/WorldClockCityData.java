package com.heytap.wearable.watch.clock.model;

import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "Ljava/io/Serializable;", "cityId", "", "timezoneId", "", "cityName", "utcOffsetSeconds", "sortPos", "<init>", "(ILjava/lang/String;Ljava/lang/String;II)V", "getCityId", "()I", "getTimezoneId", "()Ljava/lang/String;", "getCityName", "getUtcOffsetSeconds", "getSortPos", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class WorldClockCityData implements Serializable {
    private final int cityId;

    @NotNull
    private final String cityName;
    private final int sortPos;

    @NotNull
    private final String timezoneId;
    private final int utcOffsetSeconds;

    public WorldClockCityData(int i, @NotNull String timezoneId, @NotNull String cityName, int i2, int i3) {
        Intrinsics.checkNotNullParameter(timezoneId, "timezoneId");
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        this.cityId = i;
        this.timezoneId = timezoneId;
        this.cityName = cityName;
        this.utcOffsetSeconds = i2;
        this.sortPos = i3;
    }

    public static /* synthetic */ WorldClockCityData copy$default(WorldClockCityData worldClockCityData, int i, String str, String str2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = worldClockCityData.cityId;
        }
        if ((i4 & 2) != 0) {
            str = worldClockCityData.timezoneId;
        }
        if ((i4 & 4) != 0) {
            str2 = worldClockCityData.cityName;
        }
        if ((i4 & 8) != 0) {
            i2 = worldClockCityData.utcOffsetSeconds;
        }
        if ((i4 & 16) != 0) {
            i3 = worldClockCityData.sortPos;
        }
        int i5 = i3;
        String str3 = str2;
        return worldClockCityData.copy(i, str, str3, i2, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCityId() {
        return this.cityId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTimezoneId() {
        return this.timezoneId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCityName() {
        return this.cityName;
    }

    /* renamed from: component4, reason: from getter */
    public final int getUtcOffsetSeconds() {
        return this.utcOffsetSeconds;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSortPos() {
        return this.sortPos;
    }

    @NotNull
    public final WorldClockCityData copy(int cityId, @NotNull String timezoneId, @NotNull String cityName, int utcOffsetSeconds, int sortPos) {
        Intrinsics.checkNotNullParameter(timezoneId, "timezoneId");
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        return new WorldClockCityData(cityId, timezoneId, cityName, utcOffsetSeconds, sortPos);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorldClockCityData)) {
            return false;
        }
        WorldClockCityData worldClockCityData = (WorldClockCityData) other;
        return this.cityId == worldClockCityData.cityId && Intrinsics.areEqual(this.timezoneId, worldClockCityData.timezoneId) && Intrinsics.areEqual(this.cityName, worldClockCityData.cityName) && this.utcOffsetSeconds == worldClockCityData.utcOffsetSeconds && this.sortPos == worldClockCityData.sortPos;
    }

    public final int getCityId() {
        return this.cityId;
    }

    @NotNull
    public final String getCityName() {
        return this.cityName;
    }

    public final int getSortPos() {
        return this.sortPos;
    }

    @NotNull
    public final String getTimezoneId() {
        return this.timezoneId;
    }

    public final int getUtcOffsetSeconds() {
        return this.utcOffsetSeconds;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.cityId) * 31) + this.timezoneId.hashCode()) * 31) + this.cityName.hashCode()) * 31) + Integer.hashCode(this.utcOffsetSeconds)) * 31) + Integer.hashCode(this.sortPos);
    }

    @NotNull
    public String toString() {
        return "WorldClockCityData(cityId=" + this.cityId + ", timezoneId=" + this.timezoneId + ", cityName=" + this.cityName + ", utcOffsetSeconds=" + this.utcOffsetSeconds + ", sortPos=" + this.sortPos + ")";
    }

    public /* synthetic */ WorldClockCityData(int i, String str, String str2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, str, str2, i2, (i4 & 16) != 0 ? 0 : i3);
    }
}
