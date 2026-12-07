package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0004R\u001a\u0010!\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0007R\"\u0010$\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u001a\u0004\b\f\u0010\u0007\"\u0004\b\u0015\u0010#R\u001a\u0010&\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b\u0011\u0010\u0007R\u001a\u0010)\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u0004R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b+\u0010\u0018¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/gl3;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "getChangeProviderEnabled", "()Z", "changeProviderEnabled", "b", "getChangeStyleEnabled", "changeStyleEnabled", "", "c", "Ljava/util/List;", "getCoordinates", "()Ljava/util/List;", "coordinates", "d", "Ljava/lang/String;", "getFixedColor", "fixedColor", "e", "I", "getId", "id", "f", "(I)V", "providerId", "g", "providerMode", CmcdData.STREAMING_FORMAT_HLS, "getWidget", "widget", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getSizes", "sizes", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gl3, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ComplicationConfigs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("mChangeProviderEnabled")
    private final boolean changeProviderEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("mChangeStyleEnabled")
    private final boolean changeStyleEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("mCoordinates")
    @NotNull
    private final List<Integer> coordinates;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("mFixedColor")
    @NotNull
    private final String fixedColor;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("mId")
    private final int id;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("mProviderId")
    private int providerId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @SerializedName("mProviderMode")
    private final int providerMode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @SerializedName("widget")
    @NotNull
    private final String widget;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @SerializedName("mSizes")
    @NotNull
    private final List<Integer> sizes;

    /* renamed from: a, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    /* renamed from: b, reason: from getter */
    public final int getProviderMode() {
        return this.providerMode;
    }

    public final void c(int i) {
        this.providerId = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComplicationConfigs)) {
            return false;
        }
        ComplicationConfigs complicationConfigs = (ComplicationConfigs) other;
        return this.changeProviderEnabled == complicationConfigs.changeProviderEnabled && this.changeStyleEnabled == complicationConfigs.changeStyleEnabled && Intrinsics.areEqual(this.coordinates, complicationConfigs.coordinates) && Intrinsics.areEqual(this.fixedColor, complicationConfigs.fixedColor) && this.id == complicationConfigs.id && this.providerId == complicationConfigs.providerId && this.providerMode == complicationConfigs.providerMode && Intrinsics.areEqual(this.widget, complicationConfigs.widget) && Intrinsics.areEqual(this.sizes, complicationConfigs.sizes);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.changeProviderEnabled) * 31) + Boolean.hashCode(this.changeStyleEnabled)) * 31) + this.coordinates.hashCode()) * 31) + this.fixedColor.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + Integer.hashCode(this.providerId)) * 31) + Integer.hashCode(this.providerMode)) * 31) + this.widget.hashCode()) * 31) + this.sizes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ComplicationConfigs(changeProviderEnabled=" + this.changeProviderEnabled + ", changeStyleEnabled=" + this.changeStyleEnabled + ", coordinates=" + this.coordinates + ", fixedColor=" + this.fixedColor + ", id=" + this.id + ", providerId=" + this.providerId + ", providerMode=" + this.providerMode + ", widget=" + this.widget + ", sizes=" + this.sizes + ")";
    }
}
