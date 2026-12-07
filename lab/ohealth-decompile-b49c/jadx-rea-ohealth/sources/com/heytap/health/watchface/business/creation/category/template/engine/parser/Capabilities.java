package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/Capabilities;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "dof", "videoDof", "frameSplit", "<init>", "(ZZZZ)V", "getBackgroundColor", "()Z", "getDof", "getVideoDof", "getFrameSplit", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class Capabilities {
    public static final int $stable = 0;

    @SerializedName(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)
    private final boolean backgroundColor;

    @SerializedName("dof")
    private final boolean dof;

    @SerializedName("frameSplit")
    private final boolean frameSplit;

    @SerializedName("videoDof")
    private final boolean videoDof;

    public Capabilities() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ Capabilities copy$default(Capabilities capabilities, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = capabilities.backgroundColor;
        }
        if ((i & 2) != 0) {
            z2 = capabilities.dof;
        }
        if ((i & 4) != 0) {
            z3 = capabilities.videoDof;
        }
        if ((i & 8) != 0) {
            z4 = capabilities.frameSplit;
        }
        return capabilities.copy(z, z2, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getBackgroundColor() {
        return this.backgroundColor;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDof() {
        return this.dof;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getVideoDof() {
        return this.videoDof;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getFrameSplit() {
        return this.frameSplit;
    }

    @NotNull
    public final Capabilities copy(boolean backgroundColor, boolean dof, boolean videoDof, boolean frameSplit) {
        return new Capabilities(backgroundColor, dof, videoDof, frameSplit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Capabilities)) {
            return false;
        }
        Capabilities capabilities = (Capabilities) other;
        return this.backgroundColor == capabilities.backgroundColor && this.dof == capabilities.dof && this.videoDof == capabilities.videoDof && this.frameSplit == capabilities.frameSplit;
    }

    public final boolean getBackgroundColor() {
        return this.backgroundColor;
    }

    public final boolean getDof() {
        return this.dof;
    }

    public final boolean getFrameSplit() {
        return this.frameSplit;
    }

    public final boolean getVideoDof() {
        return this.videoDof;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.backgroundColor) * 31) + Boolean.hashCode(this.dof)) * 31) + Boolean.hashCode(this.videoDof)) * 31) + Boolean.hashCode(this.frameSplit);
    }

    @NotNull
    public String toString() {
        return "Capabilities(backgroundColor=" + this.backgroundColor + ", dof=" + this.dof + ", videoDof=" + this.videoDof + ", frameSplit=" + this.frameSplit + ")";
    }

    public Capabilities(boolean z, boolean z2, boolean z3, boolean z4) {
        this.backgroundColor = z;
        this.dof = z2;
        this.videoDof = z3;
        this.frameSplit = z4;
    }

    public /* synthetic */ Capabilities(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
    }
}
