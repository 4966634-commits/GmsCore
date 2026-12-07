package com.oplus.aiunit.vision.result.picture;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/BoxInfo;", "", "p1", "Lcom/oplus/aiunit/vision/result/picture/PointInfo;", "p2", "conf", "", "(Lcom/oplus/aiunit/vision/result/picture/PointInfo;Lcom/oplus/aiunit/vision/result/picture/PointInfo;F)V", "getConf", "()F", "getP1", "()Lcom/oplus/aiunit/vision/result/picture/PointInfo;", "getP2", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class BoxInfo {

    @NotNull
    public final PointInfo a;

    @NotNull
    public final PointInfo b;
    public final float c;

    public BoxInfo(@NotNull PointInfo p1, @NotNull PointInfo p2, float f) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.a = p1;
        this.b = p2;
        this.c = f;
    }

    public static /* synthetic */ BoxInfo copy$default(BoxInfo boxInfo, PointInfo pointInfo, PointInfo pointInfo2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            pointInfo = boxInfo.a;
        }
        if ((i & 2) != 0) {
            pointInfo2 = boxInfo.b;
        }
        if ((i & 4) != 0) {
            f = boxInfo.c;
        }
        return boxInfo.copy(pointInfo, pointInfo2, f);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PointInfo getA() {
        return this.a;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PointInfo getB() {
        return this.b;
    }

    /* renamed from: component3, reason: from getter */
    public final float getC() {
        return this.c;
    }

    @NotNull
    public final BoxInfo copy(@NotNull PointInfo p1, @NotNull PointInfo p2, float conf) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return new BoxInfo(p1, p2, conf);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxInfo)) {
            return false;
        }
        BoxInfo boxInfo = (BoxInfo) other;
        return Intrinsics.areEqual(this.a, boxInfo.a) && Intrinsics.areEqual(this.b, boxInfo.b) && Float.compare(this.c, boxInfo.c) == 0;
    }

    public final float getConf() {
        return this.c;
    }

    @NotNull
    public final PointInfo getP1() {
        return this.a;
    }

    @NotNull
    public final PointInfo getP2() {
        return this.b;
    }

    public int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return this.a + Consistents.SPLIT_DOS + this.b + Consistents.SPLIT_DOS + this.c;
    }
}
