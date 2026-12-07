package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/e3a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ujb;", "decoded", "", "screenWidth", "screenHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ujb;II)Lcom/oplus/aiunit/vision/ujb;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class e3a {

    @NotNull
    public static final e3a a = new e3a();

    @NotNull
    public final ujb a(@NotNull ujb decoded, int screenWidth, int screenHeight) {
        Intrinsics.checkNotNullParameter(decoded, "decoded");
        if (screenWidth <= 0 || screenHeight <= 0) {
            return decoded;
        }
        int width = decoded.getWidth();
        int i = decoded.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.HEIGHT java.lang.String();
        if (width <= screenWidth && i <= screenHeight) {
            return decoded;
        }
        int i2 = width > screenWidth ? screenWidth : width;
        int i3 = i > screenHeight ? screenHeight : i;
        int i4 = (width - i2) / 2;
        int i5 = (i - i3) / 2;
        int i6 = width * 4;
        int i7 = i2 * 4;
        byte[] bArr = new byte[i3 * i7];
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = ((i5 + i8) * i6) + (i4 * 4);
            ArraysKt.copyInto(decoded.getPixelData(), bArr, i8 * i7, i9, i9 + i7);
        }
        return new ujb(i2, i3, decoded.getFormat(), bArr, decoded.getPremul());
    }
}
