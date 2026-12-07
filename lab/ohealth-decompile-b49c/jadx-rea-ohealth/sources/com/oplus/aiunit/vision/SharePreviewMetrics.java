package com.oplus.aiunit.vision;

import androidx.compose.ui.unit.Dp;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/sei;", "", "Landroidx/compose/ui/unit/Dp;", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "cornerRadius", "<init>", "(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.sei, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SharePreviewMetrics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float cornerRadius;

    public /* synthetic */ SharePreviewMetrics(float f, float f2, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3);
    }

    /* renamed from: a, reason: from getter */
    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    /* renamed from: b, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* renamed from: c, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharePreviewMetrics)) {
            return false;
        }
        SharePreviewMetrics sharePreviewMetrics = (SharePreviewMetrics) other;
        return Dp.m4375equalsimpl0(this.width, sharePreviewMetrics.width) && Dp.m4375equalsimpl0(this.height, sharePreviewMetrics.height) && Dp.m4375equalsimpl0(this.cornerRadius, sharePreviewMetrics.cornerRadius);
    }

    public int hashCode() {
        return (((Dp.m4376hashCodeimpl(this.width) * 31) + Dp.m4376hashCodeimpl(this.height)) * 31) + Dp.m4376hashCodeimpl(this.cornerRadius);
    }

    @NotNull
    public String toString() {
        return "SharePreviewMetrics(width=" + Dp.m4381toStringimpl(this.width) + ", height=" + Dp.m4381toStringimpl(this.height) + ", cornerRadius=" + Dp.m4381toStringimpl(this.cornerRadius) + ")";
    }

    public SharePreviewMetrics(float f, float f2, float f3) {
        this.width = f;
        this.height = f2;
        this.cornerRadius = f3;
    }
}
