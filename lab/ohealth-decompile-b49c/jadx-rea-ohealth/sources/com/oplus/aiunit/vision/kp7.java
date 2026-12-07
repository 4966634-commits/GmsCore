package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/kp7;", "", "<init>", "()V", "Ljava/io/InputStream;", "inputStream", "", TtmlNode.START, "", DBDataCollection.COUNT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/InputStream;JI)[B", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class kp7 {

    @NotNull
    public static final kp7 a = new kp7();

    @JvmStatic
    @NotNull
    public static final byte[] a(@NotNull InputStream inputStream, long start, int count) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        long jSkip = 0;
        while (jSkip < start) {
            try {
                jSkip += inputStream.skip(start - jSkip);
            } finally {
            }
        }
        byte[] bArr = new byte[count];
        int i = 0;
        int i2 = count;
        while (i < count) {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                break;
            }
            i += i3;
            i2 -= i3;
        }
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, 0, i);
        CloseableKt.closeFinally(inputStream, null);
        return bArrCopyOfRange;
    }
}
