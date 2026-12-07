package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/graphics/Bitmap;", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "b", "(Landroid/graphics/Bitmap;II)[B", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ic5 {
    public static final byte[] b(Bitmap bitmap, int i, int i2) {
        byte[] bArr = new byte[bitmap.getRowBytes() * i2];
        bitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr));
        if (bitmap.getRowBytes() == i) {
            return bArr;
        }
        byte[] bArr2 = new byte[i * i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int rowBytes = bitmap.getRowBytes() * i3;
            ArraysKt.copyInto(bArr, bArr2, i3 * i, rowBytes, rowBytes + i);
        }
        return bArr2;
    }
}
