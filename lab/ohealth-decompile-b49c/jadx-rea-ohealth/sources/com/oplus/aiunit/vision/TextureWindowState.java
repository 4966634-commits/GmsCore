package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/i9n;", "", "", "visibleWidth", "visibleHeight", "panX", "panY", "<init>", "(FFFF)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFF)Lcom/oplus/aiunit/vision/i9n;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", UserInfo.SEX_FEMALE, "f", "()F", "b", "e", "c", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.i9n, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class TextureWindowState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float visibleWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float visibleHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float panX;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float panY;

    public TextureWindowState() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public static /* synthetic */ TextureWindowState b(TextureWindowState textureWindowState, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = textureWindowState.visibleWidth;
        }
        if ((i & 2) != 0) {
            f2 = textureWindowState.visibleHeight;
        }
        if ((i & 4) != 0) {
            f3 = textureWindowState.panX;
        }
        if ((i & 8) != 0) {
            f4 = textureWindowState.panY;
        }
        return textureWindowState.a(f, f2, f3, f4);
    }

    @NotNull
    public final TextureWindowState a(float visibleWidth, float visibleHeight, float panX, float panY) {
        return new TextureWindowState(visibleWidth, visibleHeight, panX, panY);
    }

    /* renamed from: c, reason: from getter */
    public final float getPanX() {
        return this.panX;
    }

    /* renamed from: d, reason: from getter */
    public final float getPanY() {
        return this.panY;
    }

    /* renamed from: e, reason: from getter */
    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextureWindowState)) {
            return false;
        }
        TextureWindowState textureWindowState = (TextureWindowState) other;
        return Float.compare(this.visibleWidth, textureWindowState.visibleWidth) == 0 && Float.compare(this.visibleHeight, textureWindowState.visibleHeight) == 0 && Float.compare(this.panX, textureWindowState.panX) == 0 && Float.compare(this.panY, textureWindowState.panY) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final float getVisibleWidth() {
        return this.visibleWidth;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.visibleWidth) * 31) + Float.hashCode(this.visibleHeight)) * 31) + Float.hashCode(this.panX)) * 31) + Float.hashCode(this.panY);
    }

    @NotNull
    public String toString() {
        return "TextureWindowState(visibleWidth=" + this.visibleWidth + ", visibleHeight=" + this.visibleHeight + ", panX=" + this.panX + ", panY=" + this.panY + ")";
    }

    public TextureWindowState(float f, float f2, float f3, float f4) {
        this.visibleWidth = f;
        this.visibleHeight = f2;
        this.panX = f3;
        this.panY = f4;
    }

    public /* synthetic */ TextureWindowState(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }
}
