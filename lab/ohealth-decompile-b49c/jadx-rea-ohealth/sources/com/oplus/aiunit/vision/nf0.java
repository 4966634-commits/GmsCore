package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "filePath", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "fillAlpha", "", "b", "(Ljava/lang/String;III)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(III)[B", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class nf0 {
    @NotNull
    public static final byte[] a(int i, int i2, int i3) {
        byte bCoerceIn = (byte) RangesKt.coerceIn(i3, 0, 255);
        int i4 = i * i2 * 4;
        byte[] bArr = new byte[i4];
        for (int i5 = 0; i5 < i4; i5 += 4) {
            bArr[i5 + 3] = bCoerceIn;
        }
        return bArr;
    }

    public static final void b(@NotNull String filePath, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        of0.a(filePath, a(i, i2, i3), i, i2);
    }
}
