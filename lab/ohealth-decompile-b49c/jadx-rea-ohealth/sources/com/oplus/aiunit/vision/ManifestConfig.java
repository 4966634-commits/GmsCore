package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.accessory.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u000fR.\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u0004R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010(\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0007R\"\u00100\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010\u0004\"\u0004\b\u001c\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/r8b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "aodStyle", "b", "getPreview", "preview", "d", "style", "Ljava/lang/String;", "getName", "name", "Lcom/oplus/aiunit/vision/vqa;", "e", "Lcom/oplus/aiunit/vision/vqa;", "getWatchfaceName", "()Lcom/oplus/aiunit/vision/vqa;", "f", "(Lcom/oplus/aiunit/vision/vqa;)V", "watchfaceName", "Z", "getHasVideo", "()Z", "setHasVideo", "(Z)V", "hasVideo", "g", "I", "getWfType", "wfType", CmcdData.STREAMING_FORMAT_HLS, "getUuid", "(Ljava/lang/String;)V", Constants.EXTRA_UUID, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.r8b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ManifestConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("aodStyle")
    @NotNull
    private List<? extends List<? extends Object>> aodStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("preview")
    @NotNull
    private final List<Object> preview;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("style")
    @NotNull
    private List<? extends List<? extends Object>> style;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("name")
    @NotNull
    private final String name;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("watchfaceName")
    @NotNull
    private LangDesc watchfaceName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("hasVideo")
    private boolean hasVideo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @SerializedName("wfType")
    private final int wfType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @SerializedName("UUID")
    @NotNull
    private String uuid;

    @NotNull
    public final List<List<Object>> a() {
        return this.aodStyle;
    }

    @NotNull
    public final List<List<Object>> b() {
        return this.style;
    }

    public final void c(@NotNull List<? extends List<? extends Object>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.aodStyle = list;
    }

    public final void d(@NotNull List<? extends List<? extends Object>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.style = list;
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestConfig)) {
            return false;
        }
        ManifestConfig manifestConfig = (ManifestConfig) other;
        return Intrinsics.areEqual(this.aodStyle, manifestConfig.aodStyle) && Intrinsics.areEqual(this.preview, manifestConfig.preview) && Intrinsics.areEqual(this.style, manifestConfig.style) && Intrinsics.areEqual(this.name, manifestConfig.name) && Intrinsics.areEqual(this.watchfaceName, manifestConfig.watchfaceName) && this.hasVideo == manifestConfig.hasVideo && this.wfType == manifestConfig.wfType && Intrinsics.areEqual(this.uuid, manifestConfig.uuid);
    }

    public final void f(@NotNull LangDesc langDesc) {
        Intrinsics.checkNotNullParameter(langDesc, "<set-?>");
        this.watchfaceName = langDesc;
    }

    public int hashCode() {
        return (((((((((((((this.aodStyle.hashCode() * 31) + this.preview.hashCode()) * 31) + this.style.hashCode()) * 31) + this.name.hashCode()) * 31) + this.watchfaceName.hashCode()) * 31) + Boolean.hashCode(this.hasVideo)) * 31) + Integer.hashCode(this.wfType)) * 31) + this.uuid.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManifestConfig(aodStyle=" + this.aodStyle + ", preview=" + this.preview + ", style=" + this.style + ", name=" + this.name + ", watchfaceName=" + this.watchfaceName + ", hasVideo=" + this.hasVideo + ", wfType=" + this.wfType + ", uuid=" + this.uuid + ")";
    }
}
