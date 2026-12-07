package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\fB/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0012¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/wj8;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "strName", "picIdx", "<init>", "(IIII)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getWidth", "b", "getHeight", "c", "getStrName", "d", "getPicIdx", "e", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wj8, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class GroupPictureInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int strName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int picIdx;

    public GroupPictureInfo() {
        this(0, 0, 0, 0, 15, null);
    }

    public final void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.h(this.width);
        writer.h(this.height);
        writer.f(this.strName);
        writer.f(this.picIdx);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupPictureInfo)) {
            return false;
        }
        GroupPictureInfo groupPictureInfo = (GroupPictureInfo) other;
        return this.width == groupPictureInfo.width && this.height == groupPictureInfo.height && this.strName == groupPictureInfo.strName && this.picIdx == groupPictureInfo.picIdx;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.strName)) * 31) + Integer.hashCode(this.picIdx);
    }

    @NotNull
    public String toString() {
        return "GroupPictureInfo(width=" + this.width + ", height=" + this.height + ", strName=" + this.strName + ", picIdx=" + this.picIdx + ")";
    }

    public GroupPictureInfo(int i, int i2, int i3, int i4) {
        this.width = i;
        this.height = i2;
        this.strName = i3;
        this.picIdx = i4;
    }

    public /* synthetic */ GroupPictureInfo(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 65535 : i3, (i5 & 8) != 0 ? 0 : i4);
    }
}
