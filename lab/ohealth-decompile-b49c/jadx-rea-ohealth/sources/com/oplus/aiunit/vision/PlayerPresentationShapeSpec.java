package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.model.PlayerPresentationShape;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/hpe;", "", "Lcom/heytap/health/video/model/PlayerPresentationShape;", "shape", "", "cornerRadiusPx", "<init>", "(Lcom/heytap/health/video/model/PlayerPresentationShape;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/model/PlayerPresentationShape;", "b", "()Lcom/heytap/health/video/model/PlayerPresentationShape;", UserInfo.SEX_FEMALE, "()F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.hpe, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PlayerPresentationShapeSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PlayerPresentationShape shape;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float cornerRadiusPx;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerPresentationShapeSpec() {
        this(null, 0.0f, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final float getCornerRadiusPx() {
        return this.cornerRadiusPx;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PlayerPresentationShape getShape() {
        return this.shape;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerPresentationShapeSpec)) {
            return false;
        }
        PlayerPresentationShapeSpec playerPresentationShapeSpec = (PlayerPresentationShapeSpec) other;
        return this.shape == playerPresentationShapeSpec.shape && Float.compare(this.cornerRadiusPx, playerPresentationShapeSpec.cornerRadiusPx) == 0;
    }

    public int hashCode() {
        return (this.shape.hashCode() * 31) + Float.hashCode(this.cornerRadiusPx);
    }

    @NotNull
    public String toString() {
        return "PlayerPresentationShapeSpec(shape=" + this.shape + ", cornerRadiusPx=" + this.cornerRadiusPx + ")";
    }

    public PlayerPresentationShapeSpec(@NotNull PlayerPresentationShape shape, float f) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.shape = shape;
        this.cornerRadiusPx = f;
    }

    public /* synthetic */ PlayerPresentationShapeSpec(PlayerPresentationShape playerPresentationShape, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PlayerPresentationShape.RECT : playerPresentationShape, (i & 2) != 0 ? 0.0f : f);
    }
}
