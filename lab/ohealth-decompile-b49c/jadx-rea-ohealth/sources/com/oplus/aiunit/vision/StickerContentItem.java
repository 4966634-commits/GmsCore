package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.Key;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0015\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/qel;", "", "", "id", "path", "", "scale", Key.ROTATION, "centerX", "centerY", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFFF)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "d", UserInfo.SEX_FEMALE, "f", "()F", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qel, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StickerContentItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("id")
    @NotNull
    private final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("path")
    @NotNull
    private final String path;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("scale")
    private final float scale;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName(Key.ROTATION)
    private final float rotation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @SerializedName("centerX")
    private final float centerX;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @SerializedName("centerY")
    private final float centerY;

    public StickerContentItem() {
        this(null, null, 0.0f, 0.0f, 0.0f, 0.0f, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final float getCenterX() {
        return this.centerX;
    }

    /* renamed from: b, reason: from getter */
    public final float getCenterY() {
        return this.centerY;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: e, reason: from getter */
    public final float getRotation() {
        return this.rotation;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StickerContentItem)) {
            return false;
        }
        StickerContentItem stickerContentItem = (StickerContentItem) other;
        return Intrinsics.areEqual(this.id, stickerContentItem.id) && Intrinsics.areEqual(this.path, stickerContentItem.path) && Float.compare(this.scale, stickerContentItem.scale) == 0 && Float.compare(this.rotation, stickerContentItem.rotation) == 0 && Float.compare(this.centerX, stickerContentItem.centerX) == 0 && Float.compare(this.centerY, stickerContentItem.centerY) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.path.hashCode()) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotation)) * 31) + Float.hashCode(this.centerX)) * 31) + Float.hashCode(this.centerY);
    }

    @NotNull
    public String toString() {
        return "StickerContentItem(id=" + this.id + ", path=" + this.path + ", scale=" + this.scale + ", rotation=" + this.rotation + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ")";
    }

    public StickerContentItem(@NotNull String id, @NotNull String path, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        this.id = id;
        this.path = path;
        this.scale = f;
        this.rotation = f2;
        this.centerX = f3;
        this.centerY = f4;
    }

    public /* synthetic */ StickerContentItem(String str, String str2, float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 1.0f : f, (i & 8) != 0 ? 0.0f : f2, (i & 16) != 0 ? -1.0f : f3, (i & 32) != 0 ? -1.0f : f4);
    }
}
