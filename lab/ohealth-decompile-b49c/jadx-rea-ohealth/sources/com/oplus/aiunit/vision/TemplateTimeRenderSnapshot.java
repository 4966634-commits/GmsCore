package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/i2n;", "", "", "mode", "entryStyleId", "", "Lcom/oplus/aiunit/vision/h2n;", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMode", "b", "getEntryStyleId", "c", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.i2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTimeRenderSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String entryStyleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateTimeRenderItemSnapshot> items;

    public TemplateTimeRenderSnapshot(@NotNull String mode, @Nullable String str, @NotNull List<TemplateTimeRenderItemSnapshot> items) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(items, "items");
        this.mode = mode;
        this.entryStyleId = str;
        this.items = items;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTimeRenderSnapshot)) {
            return false;
        }
        TemplateTimeRenderSnapshot templateTimeRenderSnapshot = (TemplateTimeRenderSnapshot) other;
        return Intrinsics.areEqual(this.mode, templateTimeRenderSnapshot.mode) && Intrinsics.areEqual(this.entryStyleId, templateTimeRenderSnapshot.entryStyleId) && Intrinsics.areEqual(this.items, templateTimeRenderSnapshot.items);
    }

    public int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        String str = this.entryStyleId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateTimeRenderSnapshot(mode=" + this.mode + ", entryStyleId=" + this.entryStyleId + ", items=" + this.items + ")";
    }
}
