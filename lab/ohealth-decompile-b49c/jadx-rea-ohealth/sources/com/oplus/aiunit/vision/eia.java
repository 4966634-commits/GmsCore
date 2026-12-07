package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.hjc;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00060\u0011R\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/eia;", "", "<init>", "()V", "", "data", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Z", "byteArray", "Lcom/oplus/aiunit/vision/hjc;", "c", "([B)Lcom/oplus/aiunit/vision/hjc;", "mpfInfo", "entryByteArray", "Ljava/nio/ByteOrder;", "byteOrder", "Lcom/oplus/aiunit/vision/hjc$b;", "b", "(Lcom/oplus/aiunit/vision/hjc;[BLjava/nio/ByteOrder;)Lcom/oplus/aiunit/vision/hjc$b;", "olive-decoder"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class eia {

    @NotNull
    public static final eia a = new eia();

    public final boolean a(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length < 4) {
            return false;
        }
        byte[] bArr = new byte[4];
        System.arraycopy(data, 0, bArr, 0, 4);
        return Arrays.equals(bArr, ijc.a.b());
    }

    public final hjc.b b(hjc mpfInfo, byte[] entryByteArray, ByteOrder byteOrder) {
        hjc.b bVar = new hjc.b(mpfInfo);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(entryByteArray);
        byte[] bArr = new byte[4];
        byteBufferWrap.get(bArr, 0, 4);
        bVar.g(ArraysKt.sliceArray(bArr, RangesKt.until(1, 4)));
        byte[] bArr2 = new byte[4];
        byteBufferWrap.get(bArr2, 0, 4);
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        bVar.f(kn0.b(bArr2, Intrinsics.areEqual(byteOrder, byteOrder2)));
        byte[] bArr3 = new byte[4];
        byteBufferWrap.get(bArr3, 0, 4);
        bVar.e(kn0.b(bArr3, Intrinsics.areEqual(byteOrder, byteOrder2)));
        byte[] bArr4 = new byte[2];
        byteBufferWrap.get(bArr4, 0, 2);
        bVar.c(kn0.c(bArr4, Intrinsics.areEqual(byteOrder, byteOrder2)));
        byte[] bArr5 = new byte[2];
        byteBufferWrap.get(bArr5, 0, 2);
        bVar.d(kn0.c(bArr5, Intrinsics.areEqual(byteOrder, byteOrder2)));
        return bVar;
    }

    @Nullable
    public final hjc c(@NotNull byte[] byteArray) {
        ByteOrder byteOrder;
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        if (!a(byteArray)) {
            return null;
        }
        hjc hjcVar = new hjc();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(ArraysKt.sliceArray(byteArray, RangesKt.until(4, byteArray.length)));
        byte[] bArr = new byte[4];
        byteBufferWrap.get(bArr, 0, 4);
        ijc ijcVar = ijc.a;
        if (Arrays.equals(bArr, ijcVar.c())) {
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        } else if (Arrays.equals(bArr, ijcVar.a())) {
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        }
        byte[] bArr2 = new byte[4];
        byteBufferWrap.get(bArr2, 0, 4);
        int iB = kn0.b(bArr2, Intrinsics.areEqual(byteBufferWrap.order(), ByteOrder.LITTLE_ENDIAN));
        ByteOrder byteOrderOrder = byteBufferWrap.order();
        Intrinsics.checkNotNullExpressionValue(byteOrderOrder, "byteBuffer.order()");
        hjcVar.b(new hjc.MPFHeader(hjcVar, byteOrderOrder, iB));
        hjc.d dVar = new hjc.d(hjcVar);
        dVar.a(byteBufferWrap.getShort());
        int i = iB + 2;
        int iB2 = 0;
        int iB3 = 0;
        while (true) {
            byte[] bArrA = new byte[2];
            byteBufferWrap.get(bArrA, 0, 2);
            ByteOrder byteOrderOrder2 = byteBufferWrap.order();
            byteOrder = ByteOrder.LITTLE_ENDIAN;
            if (Intrinsics.areEqual(byteOrderOrder2, byteOrder)) {
                bArrA = kn0.a(bArrA);
            }
            ijc ijcVar2 = ijc.a;
            if (!Arrays.equals(bArrA, ijcVar2.e())) {
                if (!Arrays.equals(bArrA, ijcVar2.g())) {
                    if (!Arrays.equals(bArrA, ijcVar2.d())) {
                        if (!Arrays.equals(bArrA, ijcVar2.f())) {
                            if (!Arrays.equals(bArrA, ijcVar2.h())) {
                                break;
                            }
                            byte[] bArr3 = new byte[10];
                            byteBufferWrap.get(bArr3, 0, 10);
                            i += 12;
                            dVar.f(bArr3);
                        } else {
                            byte[] bArr4 = new byte[10];
                            byteBufferWrap.get(bArr4, 0, 10);
                            i += 12;
                            dVar.c(bArr4);
                        }
                    } else {
                        byte[] bArr5 = new byte[10];
                        byteBufferWrap.get(bArr5, 0, 10);
                        i += 12;
                        iB2 = kn0.b(ArraysKt.sliceArray(bArr5, RangesKt.until(6, 10)), Intrinsics.areEqual(byteBufferWrap.order(), byteOrder));
                        dVar.b(iB2);
                    }
                } else {
                    byte[] bArr6 = new byte[10];
                    byteBufferWrap.get(bArr6, 0, 10);
                    i += 12;
                    iB3 = kn0.b(ArraysKt.sliceArray(bArr6, RangesKt.until(6, 10)), Intrinsics.areEqual(byteBufferWrap.order(), byteOrder));
                    dVar.d(iB3);
                }
            } else {
                byte[] bArr7 = new byte[10];
                byteBufferWrap.get(bArr7, 0, 10);
                i += 12;
                dVar.g(kn0.d(bArr7, 6, 4, Charsets.US_ASCII));
            }
        }
        byteBufferWrap.position(byteBufferWrap.position() - 2);
        byte[] bArr8 = new byte[4];
        byteBufferWrap.get(bArr8, 0, 4);
        dVar.e(kn0.b(bArr8, Intrinsics.areEqual(byteBufferWrap.order(), byteOrder)));
        hjcVar.c(dVar);
        hjc.MPFValue mPFValue = new hjc.MPFValue(hjcVar);
        ArrayList arrayList = new ArrayList();
        byteBufferWrap.position(byteBufferWrap.position() + (iB2 - (i + 4)));
        int i2 = 0;
        while (i2 < iB3) {
            i2++;
            byte[] bArr9 = new byte[16];
            byteBufferWrap.get(bArr9, 0, 16);
            ByteOrder byteOrderOrder3 = byteBufferWrap.order();
            Intrinsics.checkNotNullExpressionValue(byteOrderOrder3, "byteBuffer.order()");
            arrayList.add(b(hjcVar, bArr9, byteOrderOrder3));
        }
        mPFValue.b(arrayList);
        hjcVar.d(mPFValue);
        return hjcVar;
    }
}
