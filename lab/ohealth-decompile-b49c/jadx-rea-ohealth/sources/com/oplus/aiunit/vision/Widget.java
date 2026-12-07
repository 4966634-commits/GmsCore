package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0007R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u0011R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/bpp;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "id", "b", "c", "(I)V", "providerId", "Z", "getChangeProviderEnabled", "()Z", "changeProviderEnabled", "d", "getChangeStyleEnabled", "changeStyleEnabled", "e", "getProviderMode", "setProviderMode", "providerMode", "", "f", "Ljava/util/List;", "getCoordinates", "()Ljava/util/List;", "setCoordinates", "(Ljava/util/List;)V", "coordinates", "g", "getSize", "setSize", "size", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bpp, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class Widget {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("mId")
    private final int id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("mProviderId")
    private int providerId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("mChangeProviderEnabled")
    private final boolean changeProviderEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("mChangeStyleEnabled")
    private final boolean changeStyleEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("mProviderMode")
    private int providerMode;

    /* renamed from: f, reason: from kotlin metadata */
    @SerializedName("mCoordinates")
    @NotNull
    private List<String> coordinates;

    /* renamed from: g, reason: from kotlin metadata */
    @SerializedName("mSizes")
    @NotNull
    private List<String> size;

    /* renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: b, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    public final void c(int i) {
        this.providerId = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Widget)) {
            return false;
        }
        Widget widget = (Widget) other;
        return this.id == widget.id && this.providerId == widget.providerId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + Integer.hashCode(this.providerId);
    }

    @NotNull
    public String toString() {
        return "Widget(providerMode=" + this.providerMode + ", changeStyleEnabled=" + this.changeStyleEnabled + ", changeProviderEnabled=" + this.changeProviderEnabled + ", providerId=" + this.providerId + ", id=" + this.id + ")";
    }
}
