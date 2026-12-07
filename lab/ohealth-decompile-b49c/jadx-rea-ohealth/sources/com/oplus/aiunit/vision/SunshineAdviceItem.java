package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/stl;", "", "", "hour", "uvIndex", "temperature", "", "weather", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.stl, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class SunshineAdviceItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int hour;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer uvIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer temperature;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String weather;

    public SunshineAdviceItem(int i, @Nullable Integer num, @Nullable Integer num2, @NotNull String weather) {
        Intrinsics.checkNotNullParameter(weather, "weather");
        this.hour = i;
        this.uvIndex = num;
        this.temperature = num2;
        this.weather = weather;
    }

    /* renamed from: a, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getTemperature() {
        return this.temperature;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getUvIndex() {
        return this.uvIndex;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getWeather() {
        return this.weather;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SunshineAdviceItem)) {
            return false;
        }
        SunshineAdviceItem sunshineAdviceItem = (SunshineAdviceItem) other;
        return this.hour == sunshineAdviceItem.hour && Intrinsics.areEqual(this.uvIndex, sunshineAdviceItem.uvIndex) && Intrinsics.areEqual(this.temperature, sunshineAdviceItem.temperature) && Intrinsics.areEqual(this.weather, sunshineAdviceItem.weather);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.hour) * 31;
        Integer num = this.uvIndex;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.temperature;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.weather.hashCode();
    }

    @NotNull
    public String toString() {
        return "SunshineAdviceItem(hour=" + this.hour + ", uvIndex=" + this.uvIndex + ", temperature=" + this.temperature + ", weather=" + this.weather + ")";
    }
}
