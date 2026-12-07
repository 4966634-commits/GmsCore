package com.heytap.wearable.watch.clock.model;

import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "Ljava/io/Serializable;", "cityId", "", "timezoneId", "", "cityName", "gmtOffsetDisplay", "utcOffsetSeconds", "firstLetter", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getCityId", "()I", "getTimezoneId", "()Ljava/lang/String;", "getCityName", "getGmtOffsetDisplay", "getUtcOffsetSeconds", "getFirstLetter", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class TimeZoneCityItem implements Serializable {
    private final int cityId;

    @NotNull
    private final String cityName;

    @NotNull
    private final String firstLetter;

    @NotNull
    private final String gmtOffsetDisplay;

    @NotNull
    private final String timezoneId;
    private final int utcOffsetSeconds;

    public TimeZoneCityItem(int i, @NotNull String timezoneId, @NotNull String cityName, @NotNull String gmtOffsetDisplay, int i2, @NotNull String firstLetter) {
        Intrinsics.checkNotNullParameter(timezoneId, "timezoneId");
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        Intrinsics.checkNotNullParameter(gmtOffsetDisplay, "gmtOffsetDisplay");
        Intrinsics.checkNotNullParameter(firstLetter, "firstLetter");
        this.cityId = i;
        this.timezoneId = timezoneId;
        this.cityName = cityName;
        this.gmtOffsetDisplay = gmtOffsetDisplay;
        this.utcOffsetSeconds = i2;
        this.firstLetter = firstLetter;
    }

    public static /* synthetic */ TimeZoneCityItem copy$default(TimeZoneCityItem timeZoneCityItem, int i, String str, String str2, String str3, int i2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = timeZoneCityItem.cityId;
        }
        if ((i3 & 2) != 0) {
            str = timeZoneCityItem.timezoneId;
        }
        if ((i3 & 4) != 0) {
            str2 = timeZoneCityItem.cityName;
        }
        if ((i3 & 8) != 0) {
            str3 = timeZoneCityItem.gmtOffsetDisplay;
        }
        if ((i3 & 16) != 0) {
            i2 = timeZoneCityItem.utcOffsetSeconds;
        }
        if ((i3 & 32) != 0) {
            str4 = timeZoneCityItem.firstLetter;
        }
        int i4 = i2;
        String str5 = str4;
        return timeZoneCityItem.copy(i, str, str2, str3, i4, str5);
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

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getGmtOffsetDisplay() {
        return this.gmtOffsetDisplay;
    }

    /* renamed from: component5, reason: from getter */
    public final int getUtcOffsetSeconds() {
        return this.utcOffsetSeconds;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getFirstLetter() {
        return this.firstLetter;
    }

    @NotNull
    public final TimeZoneCityItem copy(int cityId, @NotNull String timezoneId, @NotNull String cityName, @NotNull String gmtOffsetDisplay, int utcOffsetSeconds, @NotNull String firstLetter) {
        Intrinsics.checkNotNullParameter(timezoneId, "timezoneId");
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        Intrinsics.checkNotNullParameter(gmtOffsetDisplay, "gmtOffsetDisplay");
        Intrinsics.checkNotNullParameter(firstLetter, "firstLetter");
        return new TimeZoneCityItem(cityId, timezoneId, cityName, gmtOffsetDisplay, utcOffsetSeconds, firstLetter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeZoneCityItem)) {
            return false;
        }
        TimeZoneCityItem timeZoneCityItem = (TimeZoneCityItem) other;
        return this.cityId == timeZoneCityItem.cityId && Intrinsics.areEqual(this.timezoneId, timeZoneCityItem.timezoneId) && Intrinsics.areEqual(this.cityName, timeZoneCityItem.cityName) && Intrinsics.areEqual(this.gmtOffsetDisplay, timeZoneCityItem.gmtOffsetDisplay) && this.utcOffsetSeconds == timeZoneCityItem.utcOffsetSeconds && Intrinsics.areEqual(this.firstLetter, timeZoneCityItem.firstLetter);
    }

    public final int getCityId() {
        return this.cityId;
    }

    @NotNull
    public final String getCityName() {
        return this.cityName;
    }

    @NotNull
    public final String getFirstLetter() {
        return this.firstLetter;
    }

    @NotNull
    public final String getGmtOffsetDisplay() {
        return this.gmtOffsetDisplay;
    }

    @NotNull
    public final String getTimezoneId() {
        return this.timezoneId;
    }

    public final int getUtcOffsetSeconds() {
        return this.utcOffsetSeconds;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.cityId) * 31) + this.timezoneId.hashCode()) * 31) + this.cityName.hashCode()) * 31) + this.gmtOffsetDisplay.hashCode()) * 31) + Integer.hashCode(this.utcOffsetSeconds)) * 31) + this.firstLetter.hashCode();
    }

    @NotNull
    public String toString() {
        return "TimeZoneCityItem(cityId=" + this.cityId + ", timezoneId=" + this.timezoneId + ", cityName=" + this.cityName + ", gmtOffsetDisplay=" + this.gmtOffsetDisplay + ", utcOffsetSeconds=" + this.utcOffsetSeconds + ", firstLetter=" + this.firstLetter + ")";
    }
}
