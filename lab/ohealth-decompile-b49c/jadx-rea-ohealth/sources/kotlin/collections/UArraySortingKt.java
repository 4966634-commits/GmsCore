package kotlin.collections;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", TtmlNode.LEFT, TtmlNode.RIGHT, "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    /* renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m5344partitionnroSd4(long[] jArr, int i, int i2) {
        long jM5123getsVKNKU = ULongArray.m5123getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m5123getsVKNKU(jArr, i), jM5123getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m5123getsVKNKU(jArr, i2), jM5123getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM5123getsVKNKU2 = ULongArray.m5123getsVKNKU(jArr, i);
                ULongArray.m5128setk8EXiF4(jArr, i, ULongArray.m5123getsVKNKU(jArr, i2));
                ULongArray.m5128setk8EXiF4(jArr, i2, jM5123getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m5345partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM4965getw2LRezQ = UByteArray.m4965getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM4965getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m4965getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m4965getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM4965getw2LRezQ2 = UByteArray.m4965getw2LRezQ(bArr, i);
                UByteArray.m4970setVurrAj0(bArr, i, UByteArray.m4965getw2LRezQ(bArr, i2));
                UByteArray.m4970setVurrAj0(bArr, i2, bM4965getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m5346partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM5228getMh2AYeg = UShortArray.m5228getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM5228getMh2AYeg = UShortArray.m5228getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM5228getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM5228getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m5228getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM5228getMh2AYeg2 = UShortArray.m5228getMh2AYeg(sArr, i);
                UShortArray.m5233set01HTLdE(sArr, i, UShortArray.m5228getMh2AYeg(sArr, i2));
                UShortArray.m5233set01HTLdE(sArr, i2, sM5228getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m5347partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM5044getpVg5ArA = UIntArray.m5044getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m5044getpVg5ArA(iArr, i), iM5044getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m5044getpVg5ArA(iArr, i2), iM5044getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM5044getpVg5ArA2 = UIntArray.m5044getpVg5ArA(iArr, i);
                UIntArray.m5049setVXSXFK8(iArr, i, UIntArray.m5044getpVg5ArA(iArr, i2));
                UIntArray.m5049setVXSXFK8(iArr, i2, iM5044getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m5348quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM5344partitionnroSd4 = m5344partitionnroSd4(jArr, i, i2);
        int i3 = iM5344partitionnroSd4 - 1;
        if (i < i3) {
            m5348quickSortnroSd4(jArr, i, i3);
        }
        if (iM5344partitionnroSd4 < i2) {
            m5348quickSortnroSd4(jArr, iM5344partitionnroSd4, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m5349quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM5345partition4UcCI2c = m5345partition4UcCI2c(bArr, i, i2);
        int i3 = iM5345partition4UcCI2c - 1;
        if (i < i3) {
            m5349quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM5345partition4UcCI2c < i2) {
            m5349quickSort4UcCI2c(bArr, iM5345partition4UcCI2c, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m5350quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM5346partitionAa5vz7o = m5346partitionAa5vz7o(sArr, i, i2);
        int i3 = iM5346partitionAa5vz7o - 1;
        if (i < i3) {
            m5350quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM5346partitionAa5vz7o < i2) {
            m5350quickSortAa5vz7o(sArr, iM5346partitionAa5vz7o, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m5351quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM5347partitionoBK06Vg = m5347partitionoBK06Vg(iArr, i, i2);
        int i3 = iM5347partitionoBK06Vg - 1;
        if (i < i3) {
            m5351quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM5347partitionoBK06Vg < i2) {
            m5351quickSortoBK06Vg(iArr, iM5347partitionoBK06Vg, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m5352sortArraynroSd4(@NotNull long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m5348quickSortnroSd4(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m5353sortArray4UcCI2c(@NotNull byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m5349quickSort4UcCI2c(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m5354sortArrayAa5vz7o(@NotNull short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m5350quickSortAa5vz7o(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m5355sortArrayoBK06Vg(@NotNull int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m5351quickSortoBK06Vg(array, i, i2 - 1);
    }
}
