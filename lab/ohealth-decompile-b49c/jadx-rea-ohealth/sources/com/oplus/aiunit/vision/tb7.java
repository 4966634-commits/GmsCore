package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/tb7;", "", "<init>", "()V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "fps", "", "allIntra", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIZ)I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class tb7 {

    @NotNull
    public static final tb7 a = new tb7();

    public final int a(int width, int height, int fps, boolean allIntra) {
        return (int) RangesKt.coerceIn((long) (RangesKt.coerceAtLeast(width, 1) * RangesKt.coerceAtLeast(height, 1) * RangesKt.coerceAtLeast(fps, 1) * (allIntra ? 1.0d : 0.25d)), 500000L, 24000000L);
    }
}
