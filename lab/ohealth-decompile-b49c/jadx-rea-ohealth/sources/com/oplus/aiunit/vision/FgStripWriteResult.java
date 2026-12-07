package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/wk7;", "", "Ljava/io/File;", "file", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "stripHeight", "<init>", "(Ljava/io/File;IILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "I", "c", "getHeight", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wk7, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FgStripWriteResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final File file;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer stripHeight;

    public FgStripWriteResult(@NotNull File file, int i, int i2, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.width = i;
        this.height = i2;
        this.stripHeight = num;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getStripHeight() {
        return this.stripHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FgStripWriteResult)) {
            return false;
        }
        FgStripWriteResult fgStripWriteResult = (FgStripWriteResult) other;
        return Intrinsics.areEqual(this.file, fgStripWriteResult.file) && this.width == fgStripWriteResult.width && this.height == fgStripWriteResult.height && Intrinsics.areEqual(this.stripHeight, fgStripWriteResult.stripHeight);
    }

    public int hashCode() {
        int iHashCode = ((((this.file.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31;
        Integer num = this.stripHeight;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "FgStripWriteResult(file=" + this.file + ", width=" + this.width + ", height=" + this.height + ", stripHeight=" + this.stripHeight + ")";
    }
}
