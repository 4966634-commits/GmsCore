package com.heytap.health.interconnection.weather;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#Jt\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%¨\u0006;"}, d2 = {"Lcom/heytap/health/interconnection/weather/UltravioletItem;", "", "hourth", "", "time", "", "weatherCode", "darkWeatherIcon", "", "weatherIcon", "weatherDesc", "temp", "rainProbability", "uvIndex", "<init>", "(IJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getHourth", "()I", "setHourth", "(I)V", "getTime", "()J", "setTime", "(J)V", "getWeatherCode", "setWeatherCode", "getDarkWeatherIcon", "()Ljava/lang/String;", "setDarkWeatherIcon", "(Ljava/lang/String;)V", "getWeatherIcon", "setWeatherIcon", "getWeatherDesc", "setWeatherDesc", "getTemp", "()Ljava/lang/Integer;", "setTemp", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRainProbability", "setRainProbability", "getUvIndex", "setUvIndex", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/health/interconnection/weather/UltravioletItem;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "device_interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class UltravioletItem {

    @Nullable
    private String darkWeatherIcon;
    private int hourth;

    @Nullable
    private Integer rainProbability;

    @Nullable
    private Integer temp;
    private long time;

    @Nullable
    private Integer uvIndex;
    private int weatherCode;

    @Nullable
    private String weatherDesc;

    @Nullable
    private String weatherIcon;

    public UltravioletItem() {
        this(0, 0L, 0, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ UltravioletItem copy$default(UltravioletItem ultravioletItem, int i, long j, int i2, String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = ultravioletItem.hourth;
        }
        if ((i3 & 2) != 0) {
            j = ultravioletItem.time;
        }
        if ((i3 & 4) != 0) {
            i2 = ultravioletItem.weatherCode;
        }
        if ((i3 & 8) != 0) {
            str = ultravioletItem.darkWeatherIcon;
        }
        if ((i3 & 16) != 0) {
            str2 = ultravioletItem.weatherIcon;
        }
        if ((i3 & 32) != 0) {
            str3 = ultravioletItem.weatherDesc;
        }
        if ((i3 & 64) != 0) {
            num = ultravioletItem.temp;
        }
        if ((i3 & 128) != 0) {
            num2 = ultravioletItem.rainProbability;
        }
        if ((i3 & 256) != 0) {
            num3 = ultravioletItem.uvIndex;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        Integer num6 = num;
        String str4 = str2;
        int i4 = i2;
        return ultravioletItem.copy(i, j, i4, str, str4, str3, num6, num4, num5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getHourth() {
        return this.hourth;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWeatherCode() {
        return this.weatherCode;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getDarkWeatherIcon() {
        return this.darkWeatherIcon;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getWeatherIcon() {
        return this.weatherIcon;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getWeatherDesc() {
        return this.weatherDesc;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getTemp() {
        return this.temp;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getRainProbability() {
        return this.rainProbability;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getUvIndex() {
        return this.uvIndex;
    }

    @NotNull
    public final UltravioletItem copy(int hourth, long time, int weatherCode, @Nullable String darkWeatherIcon, @Nullable String weatherIcon, @Nullable String weatherDesc, @Nullable Integer temp, @Nullable Integer rainProbability, @Nullable Integer uvIndex) {
        return new UltravioletItem(hourth, time, weatherCode, darkWeatherIcon, weatherIcon, weatherDesc, temp, rainProbability, uvIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UltravioletItem)) {
            return false;
        }
        UltravioletItem ultravioletItem = (UltravioletItem) other;
        return this.hourth == ultravioletItem.hourth && this.time == ultravioletItem.time && this.weatherCode == ultravioletItem.weatherCode && Intrinsics.areEqual(this.darkWeatherIcon, ultravioletItem.darkWeatherIcon) && Intrinsics.areEqual(this.weatherIcon, ultravioletItem.weatherIcon) && Intrinsics.areEqual(this.weatherDesc, ultravioletItem.weatherDesc) && Intrinsics.areEqual(this.temp, ultravioletItem.temp) && Intrinsics.areEqual(this.rainProbability, ultravioletItem.rainProbability) && Intrinsics.areEqual(this.uvIndex, ultravioletItem.uvIndex);
    }

    @Nullable
    public final String getDarkWeatherIcon() {
        return this.darkWeatherIcon;
    }

    public final int getHourth() {
        return this.hourth;
    }

    @Nullable
    public final Integer getRainProbability() {
        return this.rainProbability;
    }

    @Nullable
    public final Integer getTemp() {
        return this.temp;
    }

    public final long getTime() {
        return this.time;
    }

    @Nullable
    public final Integer getUvIndex() {
        return this.uvIndex;
    }

    public final int getWeatherCode() {
        return this.weatherCode;
    }

    @Nullable
    public final String getWeatherDesc() {
        return this.weatherDesc;
    }

    @Nullable
    public final String getWeatherIcon() {
        return this.weatherIcon;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.hourth) * 31) + Long.hashCode(this.time)) * 31) + Integer.hashCode(this.weatherCode)) * 31;
        String str = this.darkWeatherIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.weatherIcon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.weatherDesc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.temp;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rainProbability;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.uvIndex;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final void setDarkWeatherIcon(@Nullable String str) {
        this.darkWeatherIcon = str;
    }

    public final void setHourth(int i) {
        this.hourth = i;
    }

    public final void setRainProbability(@Nullable Integer num) {
        this.rainProbability = num;
    }

    public final void setTemp(@Nullable Integer num) {
        this.temp = num;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void setUvIndex(@Nullable Integer num) {
        this.uvIndex = num;
    }

    public final void setWeatherCode(int i) {
        this.weatherCode = i;
    }

    public final void setWeatherDesc(@Nullable String str) {
        this.weatherDesc = str;
    }

    public final void setWeatherIcon(@Nullable String str) {
        this.weatherIcon = str;
    }

    @NotNull
    public String toString() {
        return "UltravioletItem(hourth=" + this.hourth + ", time=" + this.time + ", weatherCode=" + this.weatherCode + ", darkWeatherIcon=" + this.darkWeatherIcon + ", weatherIcon=" + this.weatherIcon + ", weatherDesc=" + this.weatherDesc + ", temp=" + this.temp + ", rainProbability=" + this.rainProbability + ", uvIndex=" + this.uvIndex + ")";
    }

    public UltravioletItem(int i, long j, int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.hourth = i;
        this.time = j;
        this.weatherCode = i2;
        this.darkWeatherIcon = str;
        this.weatherIcon = str2;
        this.weatherDesc = str3;
        this.temp = num;
        this.rainProbability = num2;
        this.uvIndex = num3;
    }

    public /* synthetic */ UltravioletItem(int i, long j, int i2, String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : num, (i3 & 128) != 0 ? null : num2, (i3 & 256) != 0 ? null : num3);
    }
}
