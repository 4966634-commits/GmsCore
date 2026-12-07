package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.l22;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0016*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\" \u0010\u001f\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/zvh;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "c", "(Lcom/oplus/aiunit/vision/zvh;I[BII)Z", "Lcom/oplus/aiunit/vision/l22;", "", "newline", "", "d", "(Lcom/oplus/aiunit/vision/l22;J)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/opd;", "options", "selectTruncated", "e", "(Lcom/oplus/aiunit/vision/l22;Lcom/oplus/aiunit/vision/opd;Z)I", "Lcom/oplus/aiunit/vision/l22$a;", "unsafeCursor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/l22;Lcom/oplus/aiunit/vision/l22$a;)Lcom/oplus/aiunit/vision/l22$a;", "[B", "b", "()[B", "getHEX_DIGIT_BYTES$annotations", "()V", "HEX_DIGIT_BYTES", "okio"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "-Buffer")
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1730:1\n112#1,20:1753\n112#1,20:1786\n112#1:1806\n114#1,18:1808\n112#1,20:1826\n74#2:1731\n74#2:1732\n74#2:1733\n74#2:1734\n74#2:1735\n74#2:1736\n74#2:1737\n74#2:1738\n74#2:1739\n74#2:1740\n74#2:1741\n74#2:1742\n83#2:1743\n83#2:1744\n77#2:1745\n77#2:1746\n77#2:1747\n77#2:1748\n77#2:1749\n77#2:1750\n77#2:1751\n77#2:1752\n86#2:1773\n89#2:1775\n74#2:1776\n74#2:1777\n74#2:1778\n74#2:1779\n74#2:1780\n74#2:1781\n74#2:1782\n74#2:1783\n74#2:1784\n74#2:1785\n89#2:1807\n86#2:1846\n1#3:1774\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n*L\n415#1:1753,20\n1292#1:1786,20\n1323#1:1806\n1323#1:1808,18\n1357#1:1826,20\n178#1:1731\n202#1:1732\n321#1:1733\n326#1:1734\n349#1:1735\n350#1:1736\n351#1:1737\n352#1:1738\n358#1:1739\n359#1:1740\n360#1:1741\n361#1:1742\n385#1:1743\n386#1:1744\n392#1:1745\n393#1:1746\n394#1:1747\n395#1:1748\n396#1:1749\n397#1:1750\n398#1:1751\n399#1:1752\n427#1:1773\n888#1:1775\n906#1:1776\n908#1:1777\n912#1:1778\n914#1:1779\n918#1:1780\n920#1:1781\n924#1:1782\n926#1:1783\n946#1:1784\n949#1:1785\n1336#1:1807\n1676#1:1846\n*E\n"})
/* loaded from: classes12.dex */
public final class a {

    @NotNull
    public static final byte[] a = n2q.a("0123456789abcdef");

    @NotNull
    public static final l22.a a(@NotNull l22 l22Var, @NotNull l22.a unsafeCursor) {
        Intrinsics.checkNotNullParameter(l22Var, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        l22.a aVarG = e.g(unsafeCursor);
        if (aVarG.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarG.buffer = l22Var;
        aVarG.readWrite = true;
        return aVarG;
    }

    @NotNull
    public static final byte[] b() {
        return a;
    }

    public static final boolean c(@NotNull zvh segment, int i, @NotNull byte[] bytes, int i2, int i3) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i4 = segment.limit;
        byte[] bArr = segment.data;
        while (i2 < i3) {
            if (i == i4) {
                segment = segment.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
                Intrinsics.checkNotNull(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i = segment.com.heytap.health.band.cities.CityBean.POS java.lang.String;
                i4 = segment.limit;
            }
            if (bArr[i] != bytes[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @NotNull
    public static final String d(@NotNull l22 l22Var, long j) throws EOFException {
        Intrinsics.checkNotNullParameter(l22Var, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (l22Var.o0(j2) == 13) {
                String strQ = l22Var.q(j2);
                l22Var.skip(2L);
                return strQ;
            }
        }
        String strQ2 = l22Var.q(j);
        l22Var.skip(1L);
        return strQ2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int e(@NotNull l22 l22Var, @NotNull opd options, boolean z) {
        int i;
        int i2;
        zvh zvhVar;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(l22Var, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        zvh zvhVar2 = l22Var.head;
        if (zvhVar2 != null) {
            byte[] bArr = zvhVar2.data;
            int i5 = zvhVar2.com.heytap.health.band.cities.CityBean.POS java.lang.String;
            int i6 = zvhVar2.limit;
            int[] iArrE = options.getTrie();
            zvh zvhVar3 = zvhVar2;
            int i7 = -1;
            int i8 = 0;
            loop0: while (true) {
                int i9 = i8 + 1;
                int i10 = iArrE[i8];
                int i11 = i8 + 2;
                int i12 = iArrE[i9];
                if (i12 != -1) {
                    i7 = i12;
                }
                if (zvhVar3 == null) {
                    break;
                }
                if (i10 >= 0) {
                    i = i5 + 1;
                    int i13 = bArr[i5] & 255;
                    int i14 = i11 + i10;
                    while (i11 != i14) {
                        if (i13 == iArrE[i11]) {
                            i2 = iArrE[i11 + i10];
                            if (i == i6) {
                                zvhVar3 = zvhVar3.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
                                Intrinsics.checkNotNull(zvhVar3);
                                i = zvhVar3.com.heytap.health.band.cities.CityBean.POS java.lang.String;
                                bArr = zvhVar3.data;
                                i6 = zvhVar3.limit;
                                if (zvhVar3 == zvhVar2) {
                                    zvhVar3 = null;
                                }
                            }
                            if (i2 < 0) {
                            }
                        } else {
                            i11++;
                        }
                    }
                    break loop0;
                }
                int i15 = i11 + (i10 * (-1));
                while (true) {
                    int i16 = i5 + 1;
                    int i17 = i11 + 1;
                    if ((bArr[i5] & 255) != iArrE[i11]) {
                        break loop0;
                    }
                    boolean z2 = i17 == i15;
                    if (i16 == i6) {
                        Intrinsics.checkNotNull(zvhVar3);
                        zvh zvhVar4 = zvhVar3.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
                        Intrinsics.checkNotNull(zvhVar4);
                        i4 = zvhVar4.com.heytap.health.band.cities.CityBean.POS java.lang.String;
                        byte[] bArr2 = zvhVar4.data;
                        i3 = zvhVar4.limit;
                        if (zvhVar4 != zvhVar2) {
                            zvhVar = zvhVar4;
                            bArr = bArr2;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr2;
                            zvhVar = null;
                        }
                    } else {
                        zvhVar = zvhVar3;
                        i3 = i6;
                        i4 = i16;
                    }
                    if (z2) {
                        i2 = iArrE[i17];
                        i = i4;
                        i6 = i3;
                        zvhVar3 = zvhVar;
                        break;
                    }
                    i5 = i4;
                    i6 = i3;
                    zvhVar3 = zvhVar;
                    i11 = i17;
                }
                if (i2 < 0) {
                    return i2;
                }
                i8 = -i2;
                i5 = i;
            }
        } else {
            return z ? -2 : -1;
        }
    }

    public static /* synthetic */ int f(l22 l22Var, opd opdVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return e(l22Var, opdVar, z);
    }
}
