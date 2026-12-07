package com.heytap.health.watchface.business.creation.category.template.install;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.Key;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateStickerSnapshotState;", "Ljava/io/Serializable;", "id", "", "path", "scale", "", Key.ROTATION, "centerX", "centerY", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFFF)V", "getId", "()Ljava/lang/String;", "getPath", "getScale", "()F", "getRotation", "getCenterX", "getCenterY", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateStickerSnapshotState implements Serializable {
    public static final int $stable = 0;
    private final float centerX;
    private final float centerY;

    @NotNull
    private final String id;

    @NotNull
    private final String path;
    private final float rotation;
    private final float scale;

    public TemplateStickerSnapshotState() {
        this(null, null, 0.0f, 0.0f, 0.0f, 0.0f, 63, null);
    }

    public static /* synthetic */ TemplateStickerSnapshotState copy$default(TemplateStickerSnapshotState templateStickerSnapshotState, String str, String str2, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateStickerSnapshotState.id;
        }
        if ((i & 2) != 0) {
            str2 = templateStickerSnapshotState.path;
        }
        if ((i & 4) != 0) {
            f = templateStickerSnapshotState.scale;
        }
        if ((i & 8) != 0) {
            f2 = templateStickerSnapshotState.rotation;
        }
        if ((i & 16) != 0) {
            f3 = templateStickerSnapshotState.centerX;
        }
        if ((i & 32) != 0) {
            f4 = templateStickerSnapshotState.centerY;
        }
        float f5 = f3;
        float f6 = f4;
        return templateStickerSnapshotState.copy(str, str2, f, f2, f5, f6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component3, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* renamed from: component4, reason: from getter */
    public final float getRotation() {
        return this.rotation;
    }

    /* renamed from: component5, reason: from getter */
    public final float getCenterX() {
        return this.centerX;
    }

    /* renamed from: component6, reason: from getter */
    public final float getCenterY() {
        return this.centerY;
    }

    @NotNull
    public final TemplateStickerSnapshotState copy(@NotNull String id, @NotNull String path, float scale, float rotation, float centerX, float centerY) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        return new TemplateStickerSnapshotState(id, path, scale, rotation, centerX, centerY);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateStickerSnapshotState)) {
            return false;
        }
        TemplateStickerSnapshotState templateStickerSnapshotState = (TemplateStickerSnapshotState) other;
        return Intrinsics.areEqual(this.id, templateStickerSnapshotState.id) && Intrinsics.areEqual(this.path, templateStickerSnapshotState.path) && Float.compare(this.scale, templateStickerSnapshotState.scale) == 0 && Float.compare(this.rotation, templateStickerSnapshotState.rotation) == 0 && Float.compare(this.centerX, templateStickerSnapshotState.centerX) == 0 && Float.compare(this.centerY, templateStickerSnapshotState.centerY) == 0;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.path.hashCode()) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotation)) * 31) + Float.hashCode(this.centerX)) * 31) + Float.hashCode(this.centerY);
    }

    @NotNull
    public String toString() {
        return "TemplateStickerSnapshotState(id=" + this.id + ", path=" + this.path + ", scale=" + this.scale + ", rotation=" + this.rotation + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ")";
    }

    public TemplateStickerSnapshotState(@NotNull String id, @NotNull String path, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        this.id = id;
        this.path = path;
        this.scale = f;
        this.rotation = f2;
        this.centerX = f3;
        this.centerY = f4;
    }

    public /* synthetic */ TemplateStickerSnapshotState(String str, String str2, float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 1.0f : f, (i & 8) != 0 ? 0.0f : f2, (i & 16) != 0 ? -1.0f : f3, (i & 32) != 0 ? -1.0f : f4);
    }
}
