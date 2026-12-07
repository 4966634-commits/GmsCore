package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/q3e;", "", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "background", DownloadService.KEY_FOREGROUND, "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "e", "()Z", "id", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;)Z", "d", "f", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.q3e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackLayerAssignment {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PackLayerComponentId> background;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PackLayerComponentId> foreground;

    /* JADX WARN: Multi-variable type inference failed */
    public PackLayerAssignment(@NotNull List<? extends PackLayerComponentId> background, @NotNull List<? extends PackLayerComponentId> foreground) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        this.background = background;
        this.foreground = foreground;
    }

    public final boolean a(@NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.background.contains(id) || this.foreground.contains(id);
    }

    @NotNull
    public final List<PackLayerComponentId> b() {
        return this.background;
    }

    @NotNull
    public final List<PackLayerComponentId> c() {
        return this.foreground;
    }

    public final boolean d(@NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.background.contains(id);
    }

    public final boolean e() {
        return !this.foreground.isEmpty();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackLayerAssignment)) {
            return false;
        }
        PackLayerAssignment packLayerAssignment = (PackLayerAssignment) other;
        return Intrinsics.areEqual(this.background, packLayerAssignment.background) && Intrinsics.areEqual(this.foreground, packLayerAssignment.foreground);
    }

    public final boolean f(@NotNull PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.foreground.contains(id);
    }

    public int hashCode() {
        return (this.background.hashCode() * 31) + this.foreground.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackLayerAssignment(background=" + this.background + ", foreground=" + this.foreground + ")";
    }
}
