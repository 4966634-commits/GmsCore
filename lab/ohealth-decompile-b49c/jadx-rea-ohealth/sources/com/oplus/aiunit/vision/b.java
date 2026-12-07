package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0010\" \u0010\u0018\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lokio/ByteString;", "Lcom/oplus/aiunit/vision/l22;", "buffer", "", TypedValues.CycleType.S_WAVE_OFFSET, "byteCount", "", "d", "(Lokio/ByteString;Lcom/oplus/aiunit/vision/l22;II)V", "", "c", "e", "(C)I", "", CmcdData.STREAMING_FORMAT_SS, "codePointCount", "([BI)I", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[C", "f", "()[C", "getHEX_DIGIT_CHARS$annotations", "()V", "HEX_DIGIT_CHARS", "okio"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "-ByteString")
@SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utf8.kt\nokio/Utf8\n*L\n1#1,363:1\n131#1,2:369\n133#1,9:372\n68#2:364\n74#2:365\n74#2:367\n74#2:368\n68#2:396\n74#2:408\n1#3:366\n1#3:371\n212#4,7:381\n122#4:388\n219#4,5:389\n122#4:394\n226#4:395\n228#4:397\n397#4,2:398\n122#4:400\n400#4,6:401\n127#4:407\n406#4:409\n122#4:410\n407#4,13:411\n122#4:424\n422#4:425\n122#4:426\n425#4:427\n230#4,3:428\n440#4,3:431\n122#4:434\n443#4:435\n127#4:436\n446#4,10:437\n127#4:447\n456#4:448\n122#4:449\n457#4,4:450\n127#4:454\n461#4:455\n122#4:456\n462#4,14:457\n122#4:471\n477#4,2:472\n122#4:474\n481#4:475\n122#4:476\n484#4:477\n234#4,3:478\n500#4,3:481\n122#4:484\n503#4:485\n127#4:486\n506#4,2:487\n127#4:489\n510#4,10:490\n127#4:500\n520#4:501\n122#4:502\n521#4,4:503\n127#4:507\n525#4:508\n122#4:509\n526#4,4:510\n127#4:514\n530#4:515\n122#4:516\n531#4,15:517\n122#4:532\n547#4,2:533\n122#4:535\n550#4,2:536\n122#4:538\n554#4:539\n122#4:540\n557#4:541\n241#4:542\n122#4:543\n242#4,5:544\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n*L\n329#1:369,2\n329#1:372,9\n67#1:364\n68#1:365\n258#1:367\n259#1:368\n348#1:396\n348#1:408\n329#1:371\n348#1:381,7\n353#1:388\n348#1:389,5\n353#1:394\n348#1:395\n348#1:397\n348#1:398,2\n353#1:400\n348#1:401,6\n348#1:407\n348#1:409\n353#1:410\n348#1:411,13\n353#1:424\n348#1:425\n353#1:426\n348#1:427\n348#1:428,3\n348#1:431,3\n353#1:434\n348#1:435\n348#1:436\n348#1:437,10\n348#1:447\n348#1:448\n353#1:449\n348#1:450,4\n348#1:454\n348#1:455\n353#1:456\n348#1:457,14\n353#1:471\n348#1:472,2\n353#1:474\n348#1:475\n353#1:476\n348#1:477\n348#1:478,3\n348#1:481,3\n353#1:484\n348#1:485\n348#1:486\n348#1:487,2\n348#1:489\n348#1:490,10\n348#1:500\n348#1:501\n353#1:502\n348#1:503,4\n348#1:507\n348#1:508\n353#1:509\n348#1:510,4\n348#1:514\n348#1:515\n353#1:516\n348#1:517,15\n353#1:532\n348#1:533,2\n353#1:535\n348#1:536,2\n353#1:538\n348#1:539\n353#1:540\n348#1:541\n348#1:542\n353#1:543\n348#1:544,5\n*E\n"})
/* loaded from: classes12.dex */
public final class b {

    @NotNull
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0113, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01b5, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a0, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(byte[] bArr, int i) {
        byte b;
        int i2;
        int i3 = 1;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        loop0: while (true) {
            if (i4 >= length) {
                break;
            }
            byte b2 = bArr[i4];
            if (b2 >= 0) {
                int i7 = i6 + 1;
                if (i6 != i) {
                    if ((b2 != 10 && b2 != 13 && ((b2 >= 0 && b2 < 32) || (127 <= b2 && b2 < 160))) || b2 == 65533) {
                        break;
                    }
                    i5 += b2 < 65536 ? i3 : 2;
                    i4 += i3;
                    while (true) {
                        i6 = i7;
                        if (i4 < length && (b = bArr[i4]) >= 0) {
                            i4 += i3;
                            i7 = i6 + 1;
                            if (i6 != i) {
                                if ((b != 10 && b != 13 && ((b >= 0 && b < 32) || (127 <= b && b < 160))) || b == 65533) {
                                    break loop0;
                                }
                                i5 += b < 65536 ? i3 : 2;
                            } else {
                                return i5;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    break;
                }
            } else {
                int i8 = i3;
                if ((b2 >> 5) == -2) {
                    int i9 = i4 + 1;
                    if (length <= i9) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b3 = bArr[i9];
                    if ((b3 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i10 = (b3 ^ ByteCompanionObject.MIN_VALUE) ^ (b2 << 6);
                    if (i10 >= 128) {
                        i2 = i6 + 1;
                        if (i6 != i) {
                            if ((i10 != 10 && i10 != 13 && ((i10 >= 0 && i10 < 32) || (127 <= i10 && i10 < 160))) || i10 == 65533) {
                                break;
                            }
                            i5 += i10 < 65536 ? i8 : 2;
                            Unit unit = Unit.INSTANCE;
                            i4 += 2;
                            i6 = i2;
                            i3 = i8;
                        } else {
                            break;
                        }
                    } else {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                } else if ((b2 >> 4) == -2) {
                    int i11 = i4 + 2;
                    if (length <= i11) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b4 = bArr[i4 + 1];
                    if ((b4 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b5 = bArr[i11];
                    if ((b5 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i12 = ((b5 ^ ByteCompanionObject.MIN_VALUE) ^ (b4 << 6)) ^ (b2 << 12);
                    if (i12 < 2048) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    if (55296 <= i12 && i12 < 57344) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    i2 = i6 + 1;
                    if (i6 != i) {
                        if ((i12 != 10 && i12 != 13 && ((i12 >= 0 && i12 < 32) || (127 <= i12 && i12 < 160))) || i12 == 65533) {
                            break;
                        }
                        i5 += i12 < 65536 ? i8 : 2;
                        Unit unit2 = Unit.INSTANCE;
                        i4 += 3;
                        i6 = i2;
                        i3 = i8;
                    } else {
                        break;
                    }
                } else {
                    if ((b2 >> 3) != -2) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i13 = i4 + 3;
                    if (length <= i13) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b6 = bArr[i4 + 1];
                    if ((b6 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b7 = bArr[i4 + 2];
                    if ((b7 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    byte b8 = bArr[i13];
                    if ((b8 & 192) != 128) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    int i14 = (((b8 ^ ByteCompanionObject.MIN_VALUE) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b2 << 18);
                    if (i14 > 1114111) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    if (55296 <= i14 && i14 < 57344) {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                    if (i14 >= 65536) {
                        i2 = i6 + 1;
                        if (i6 != i) {
                            if ((i14 != 10 && i14 != 13 && ((i14 >= 0 && i14 < 32) || (127 <= i14 && i14 < 160))) || i14 == 65533) {
                                break;
                            }
                            i5 += i14 < 65536 ? i8 : 2;
                            Unit unit3 = Unit.INSTANCE;
                            i4 += 4;
                            i6 = i2;
                            i3 = i8;
                        } else {
                            break;
                        }
                    } else {
                        if (i6 == i) {
                            break;
                        }
                        return -1;
                    }
                }
            }
        }
        return -1;
    }

    public static final void d(@NotNull ByteString byteString, @NotNull l22 buffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.write(byteString.getData(), i, i2);
    }

    public static final int e(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    @NotNull
    public static final char[] f() {
        return a;
    }
}
