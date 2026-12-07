package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzjlk<T> implements zzjlz<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzjmz.zzt();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzjlg zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzjms zzm;
    private final zzjiu zzn;
    private final zzjlm zzo;
    private final zzjkr zzp;
    private final zzjlb zzq;

    private zzjlk(int[] iArr, Object[] objArr, int i, int i2, zzjlg zzjlgVar, boolean z, int[] iArr2, int i3, int i4, zzjlm zzjlmVar, zzjkr zzjkrVar, zzjms zzjmsVar, zzjiu zzjiuVar, zzjlb zzjlbVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzjlgVar instanceof zzjjo;
        boolean z2 = false;
        if (zzjiuVar != null && (zzjlgVar instanceof zzjjk)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzo = zzjlmVar;
        this.zzp = zzjkrVar;
        this.zzm = zzjmsVar;
        this.zzn = zzjiuVar;
        this.zzg = zzjlgVar;
        this.zzq = zzjlbVar;
    }

    private static boolean zzA(Object obj, int i, zzjlz zzjlzVar) {
        return zzjlzVar.zzl(zzjmz.zzn(obj, i & 1048575));
    }

    private final void zzB(int i, Object obj, zzjni zzjniVar) throws IOException {
        if (obj instanceof String) {
            zzjniVar.zzm(i, (String) obj);
        } else {
            zzjniVar.zzn(i, (zzjhx) obj);
        }
    }

    private final void zzC(Object obj, int i, zzjlu zzjluVar) throws IOException {
        long j = i & 1048575;
        if (zzG(i)) {
            zzjmz.zzo(obj, j, zzjluVar.zzn());
        } else if (this.zzi) {
            zzjmz.zzo(obj, j, zzjluVar.zzm());
        } else {
            zzjmz.zzo(obj, j, zzjluVar.zzq());
        }
    }

    private final int zzD(int i) {
        return this.zzc[i + 1];
    }

    private final int zzE(int i) {
        return this.zzc[i + 2];
    }

    private static int zzF(int i) {
        return (i >>> 20) & 255;
    }

    private static boolean zzG(int i) {
        return (i & 536870912) != 0;
    }

    private static boolean zzH(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzjjo) {
            return ((zzjjo) obj).zzal();
        }
        return true;
    }

    private static void zzI(Object obj) {
        if (!zzH(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double zzJ(Object obj, long j) {
        return ((Double) zzjmz.zzn(obj, j)).doubleValue();
    }

    private static float zzK(Object obj, long j) {
        return ((Float) zzjmz.zzn(obj, j)).floatValue();
    }

    private static int zzL(Object obj, long j) {
        return ((Integer) zzjmz.zzn(obj, j)).intValue();
    }

    private static long zzM(Object obj, long j) {
        return ((Long) zzjmz.zzn(obj, j)).longValue();
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzjmz.zzn(obj, j)).booleanValue();
    }

    private final boolean zzO(Object obj, Object obj2, int i) {
        return zzQ(obj, i) == zzQ(obj2, i);
    }

    private final boolean zzP(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzQ(obj, i) : (i3 & i4) != 0;
    }

    private final boolean zzQ(Object obj, int i) {
        int iZzE = zzE(i);
        long j = iZzE & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzE >>> 20)) & zzjmz.zzd(obj, j)) != 0;
        }
        int iZzD = zzD(i);
        long j2 = iZzD & 1048575;
        switch (zzF(iZzD)) {
            case 0:
                return Double.doubleToRawLongBits(zzjmz.zzl(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzjmz.zzj(obj, j2)) != 0;
            case 2:
                return zzjmz.zzf(obj, j2) != 0;
            case 3:
                return zzjmz.zzf(obj, j2) != 0;
            case 4:
                return zzjmz.zzd(obj, j2) != 0;
            case 5:
                return zzjmz.zzf(obj, j2) != 0;
            case 6:
                return zzjmz.zzd(obj, j2) != 0;
            case 7:
                return zzjmz.zzh(obj, j2);
            case 8:
                Object objZzn = zzjmz.zzn(obj, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzjhx) {
                    return !zzjhx.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzjmz.zzn(obj, j2) != null;
            case 10:
                return !zzjhx.zzb.equals(zzjmz.zzn(obj, j2));
            case 11:
                return zzjmz.zzd(obj, j2) != 0;
            case 12:
                return zzjmz.zzd(obj, j2) != 0;
            case 13:
                return zzjmz.zzd(obj, j2) != 0;
            case 14:
                return zzjmz.zzf(obj, j2) != 0;
            case 15:
                return zzjmz.zzd(obj, j2) != 0;
            case 16:
                return zzjmz.zzf(obj, j2) != 0;
            case 17:
                return zzjmz.zzn(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzR(Object obj, int i) {
        int iZzE = zzE(i);
        long j = 1048575 & iZzE;
        if (j == 1048575) {
            return;
        }
        zzjmz.zze(obj, j, (1 << (iZzE >>> 20)) | zzjmz.zzd(obj, j));
    }

    private final boolean zzS(Object obj, int i, int i2) {
        return zzjmz.zzd(obj, (long) (zzE(i2) & 1048575)) == i;
    }

    private final void zzT(Object obj, int i, int i2) {
        zzjmz.zze(obj, zzE(i2) & 1048575, i);
    }

    private final int zzU(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzV(i, 0);
    }

    private final int zzV(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public static zzjmt zzh(Object obj) {
        zzjjo zzjjoVar = (zzjjo) obj;
        zzjmt zzjmtVar = zzjjoVar.zzc;
        if (zzjmtVar != zzjmt.zza()) {
            return zzjmtVar;
        }
        zzjmt zzjmtVarZzb = zzjmt.zzb();
        zzjjoVar.zzc = zzjmtVarZzb;
        return zzjmtVarZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzjlk zzm(Class cls, zzjld zzjldVar, zzjlm zzjlmVar, zzjkr zzjkrVar, zzjms zzjmsVar, zzjiu zzjiuVar, zzjlb zzjlbVar) throws Throwable {
        int i;
        int iCharAt;
        Throwable th;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        boolean z;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i22;
        String str;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Field fieldZzn;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        int i31;
        Object obj;
        Field fieldZzn2;
        Object obj2;
        Field fieldZzn3;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        if (!(zzjldVar instanceof zzjlt)) {
            throw null;
        }
        zzjlt zzjltVar = (zzjlt) zzjldVar;
        String strZzd = zzjltVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i = i36 + 1;
                if (strZzd.charAt(i36) < 55296) {
                    break;
                }
                i36 = i;
            }
        } else {
            i = 1;
        }
        int i37 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i38 = iCharAt2 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strZzd.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt2 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt2 == 0) {
            i2 = 0;
            i6 = 0;
            iCharAt = 0;
            i5 = 0;
            i7 = 0;
            i4 = 0;
            iArr = zza;
            th = null;
            i3 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt3 = strZzd.charAt(i37);
            if (iCharAt3 >= 55296) {
                int i41 = iCharAt3 & 8191;
                int i42 = 13;
                while (true) {
                    i15 = i40 + 1;
                    cCharAt8 = strZzd.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i15;
                }
                iCharAt3 = i41 | (cCharAt8 << i42);
                i40 = i15;
            }
            int i43 = i40 + 1;
            int iCharAt4 = strZzd.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i14 = i43 + 1;
                    cCharAt7 = strZzd.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i14;
                }
                iCharAt4 = i44 | (cCharAt7 << i45);
                i43 = i14;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strZzd.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i13 = i46 + 1;
                    cCharAt6 = strZzd.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i13;
                }
                iCharAt5 = i47 | (cCharAt6 << i48);
                i46 = i13;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strZzd.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i12 = i49 + 1;
                    cCharAt5 = strZzd.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i12;
                }
                iCharAt6 = i50 | (cCharAt5 << i51);
                i49 = i12;
            }
            int i52 = i49 + 1;
            iCharAt = strZzd.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i11 = i52 + 1;
                    cCharAt4 = strZzd.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i11;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i11;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strZzd.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i10 = i55 + 1;
                    cCharAt3 = strZzd.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i10;
                }
                iCharAt7 = i56 | (cCharAt3 << i57);
                i55 = i10;
            }
            int i58 = i55 + 1;
            int iCharAt8 = strZzd.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i9 = i58 + 1;
                    cCharAt2 = strZzd.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i9;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i9;
            }
            int i61 = i58 + 1;
            int iCharAt9 = strZzd.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & 8191;
                int i63 = i61;
                th = null;
                int i64 = 13;
                while (true) {
                    i8 = i63 + 1;
                    cCharAt = strZzd.charAt(i63);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i63 = i8;
                }
                iCharAt9 = i62 | (cCharAt << i64);
                i61 = i8;
            } else {
                th = null;
            }
            int i65 = iCharAt9 + iCharAt7 + iCharAt8;
            int i66 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[i65];
            i2 = iCharAt3;
            iArr = iArr2;
            i3 = iCharAt7;
            i4 = iCharAt9;
            i37 = i61;
            i5 = iCharAt5;
            i6 = i66;
            i7 = iCharAt6;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzjltVar.zze();
        Class<?> cls2 = zzjltVar.zzb().getClass();
        int i67 = i4 + i3;
        int i68 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i68];
        int i69 = i4;
        int i70 = i67;
        int i71 = 0;
        int i72 = 0;
        while (i37 < length) {
            int i73 = i37 + 1;
            int iCharAt10 = strZzd.charAt(i37);
            if (iCharAt10 >= c) {
                int i74 = iCharAt10 & 8191;
                int i75 = i73;
                int i76 = 13;
                z = true;
                while (true) {
                    i34 = i75 + 1;
                    cCharAt12 = strZzd.charAt(i75);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i74 |= (cCharAt12 & 8191) << i76;
                    i76 += 13;
                    i75 = i34;
                }
                iCharAt10 = i74 | (cCharAt12 << i76);
                i16 = i34;
            } else {
                z = true;
                i16 = i73;
            }
            int i77 = i16 + 1;
            int iCharAt11 = strZzd.charAt(i16);
            if (iCharAt11 >= c) {
                int i78 = iCharAt11 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i33 = i79 + 1;
                    cCharAt11 = strZzd.charAt(i79);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i78 |= (cCharAt11 & 8191) << i80;
                    i80 += 13;
                    i79 = i33;
                }
                iCharAt11 = i78 | (cCharAt11 << i80);
                i17 = i33;
            } else {
                i17 = i77;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int i81 = iCharAt11 & 255;
            zzjlt zzjltVar2 = zzjltVar;
            int i82 = iCharAt11 & 2048;
            if (i81 >= 51) {
                int i83 = i17 + 1;
                int iCharAt12 = strZzd.charAt(i17);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i84 = iCharAt12 & 8191;
                    int i85 = i83;
                    int i86 = 13;
                    while (true) {
                        i32 = i85 + 1;
                        cCharAt10 = strZzd.charAt(i85);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i84 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i85 = i32;
                        c2 = 55296;
                    }
                    iCharAt12 = i84 | (cCharAt10 << i86);
                    i29 = i32;
                } else {
                    i29 = i83;
                }
                i25 = i29;
                int i87 = i81 - 51;
                i18 = i2;
                if (i87 == 9 || i87 == 17) {
                    i30 = i6 + 1;
                    int i88 = i72 / 3;
                    objArr[i88 + i88 + 1] = objArrZze[i6];
                } else {
                    if (i87 != 12) {
                        i31 = i82;
                    } else {
                        int iZzc = zzjltVar2.zzc();
                        boolean z2 = iZzc != zzjlq.zza ? false : z;
                        if (iZzc == 0) {
                            throw th;
                        }
                        if (z2 || i82 != 0) {
                            i30 = i6 + 1;
                            int i89 = i72 / 3;
                            objArr[i89 + i89 + 1] = objArrZze[i6];
                        } else {
                            i31 = 0;
                        }
                    }
                    int i90 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i90];
                    int i91 = i31;
                    if (obj instanceof Field) {
                        fieldZzn2 = zzn(cls2, (String) obj);
                        objArrZze[i90] = fieldZzn2;
                    } else {
                        fieldZzn2 = (Field) obj;
                    }
                    int i92 = length;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzn2);
                    int i93 = i90 + 1;
                    obj2 = objArrZze[i93];
                    i19 = i92;
                    if (obj2 instanceof Field) {
                        fieldZzn3 = zzn(cls2, (String) obj2);
                        objArrZze[i93] = fieldZzn3;
                    } else {
                        fieldZzn3 = (Field) obj2;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i26 = i91;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn3);
                    str = strZzd;
                    i24 = 0;
                }
                i6 = i30;
                i31 = i82;
                int i902 = iCharAt12 + iCharAt12;
                obj = objArrZze[i902];
                int i912 = i31;
                if (obj instanceof Field) {
                }
                int i922 = length;
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldZzn2);
                int i932 = i902 + 1;
                obj2 = objArrZze[i932];
                i19 = i922;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset = iObjectFieldOffset32;
                i26 = i912;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn3);
                str = strZzd;
                i24 = 0;
            } else {
                i18 = i2;
                i19 = length;
                int i94 = i6 + 1;
                Field fieldZzn4 = zzn(cls2, (String) objArrZze[i6]);
                if (i81 == 9 || i81 == 17) {
                    i20 = i94;
                    int i95 = i72 / 3;
                    objArr[i95 + i95 + 1] = fieldZzn4.getType();
                } else {
                    if (i81 == 27) {
                        i28 = i94;
                        i6 += 2;
                    } else if (i81 == 49) {
                        i6 += 2;
                        i28 = i94;
                    } else {
                        if (i81 == 12 || i81 == 30 || i81 == 44) {
                            if (zzjltVar2.zzc() == zzjlq.zza || i82 != 0) {
                                i6 += 2;
                                int i96 = i72 / 3;
                                objArr[i96 + i96 + 1] = objArrZze[i94];
                                i21 = i82;
                                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                                iObjectFieldOffset2 = 1048575;
                                if ((iCharAt11 & 4096) == 0 || i81 > 17) {
                                    i22 = i21;
                                    str = strZzd;
                                    i23 = i17;
                                    i24 = 0;
                                } else {
                                    int i97 = i17 + 1;
                                    int iCharAt13 = strZzd.charAt(i17);
                                    i22 = i21;
                                    if (iCharAt13 >= 55296) {
                                        int i98 = iCharAt13 & 8191;
                                        int i99 = 13;
                                        while (true) {
                                            i27 = i97 + 1;
                                            cCharAt9 = strZzd.charAt(i97);
                                            if (cCharAt9 < 55296) {
                                                break;
                                            }
                                            i98 |= (cCharAt9 & 8191) << i99;
                                            i99 += 13;
                                            i97 = i27;
                                        }
                                        iCharAt13 = i98 | (cCharAt9 << i99);
                                    } else {
                                        i27 = i97;
                                    }
                                    int i100 = i18 + i18 + (iCharAt13 / 32);
                                    Object obj3 = objArrZze[i100];
                                    str = strZzd;
                                    if (obj3 instanceof Field) {
                                        fieldZzn = (Field) obj3;
                                    } else {
                                        fieldZzn = zzn(cls2, (String) obj3);
                                        objArrZze[i100] = fieldZzn;
                                    }
                                    i24 = iCharAt13 % 32;
                                    int i101 = i27;
                                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn);
                                    i23 = i101;
                                }
                                if (i81 >= 18 || i81 > 49) {
                                    i25 = i23;
                                } else {
                                    iArr[i70] = iObjectFieldOffset;
                                    i25 = i23;
                                    i70++;
                                }
                                i26 = i22;
                            } else {
                                i6 = i94;
                            }
                        } else if (i81 == 50) {
                            int i102 = i6 + 2;
                            int i103 = i69 + 1;
                            iArr[i69] = i72;
                            int i104 = i72 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrZze[i94];
                            if (i82 != 0) {
                                objArr[i105 + 1] = objArrZze[i102];
                                i6 += 3;
                                i21 = i82;
                                i69 = i103;
                                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                                iObjectFieldOffset2 = 1048575;
                                if ((iCharAt11 & 4096) == 0) {
                                    i22 = i21;
                                    str = strZzd;
                                    i23 = i17;
                                    i24 = 0;
                                    if (i81 >= 18) {
                                        i25 = i23;
                                        i26 = i22;
                                    }
                                }
                            } else {
                                i6 = i102;
                                i69 = i103;
                            }
                        } else {
                            i20 = i94;
                        }
                        i21 = 0;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) == 0) {
                        }
                    }
                    int i106 = i72 / 3;
                    objArr[i106 + i106 + 1] = objArrZze[i28];
                    i21 = i82;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) == 0) {
                    }
                }
                i21 = i82;
                i6 = i20;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) == 0) {
                }
            }
            int i107 = i72 + 1;
            iArr3[i72] = iCharAt10;
            int i108 = i72 + 2;
            iArr3[i107] = (i26 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i81 << 20) | iObjectFieldOffset;
            i72 += 3;
            iArr3[i108] = (i24 << 20) | iObjectFieldOffset2;
            zzjltVar = zzjltVar2;
            i37 = i25;
            strZzd = str;
            i2 = i18;
            length = i19;
            c = 55296;
        }
        return new zzjlk(iArr3, objArr, i5, i7, zzjltVar.zzb(), false, iArr, i4, i67, zzjlmVar, zzjkrVar, zzjmsVar, zzjiuVar, zzjlbVar);
    }

    private static Field zzn(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        if (zzQ(obj2, i)) {
            int iZzD = zzD(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzD;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzjlz zzjlzVarZzs = zzs(i);
            if (!zzQ(obj, i)) {
                if (zzH(object)) {
                    Object objZza = zzjlzVarZzs.zza();
                    zzjlzVarZzs.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzR(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                Object objZza2 = zzjlzVarZzs.zza();
                zzjlzVarZzs.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzjlzVarZzs.zzd(object2, object);
        }
    }

    private final void zzp(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzS(obj2, i2, i)) {
            int iZzD = zzD(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzD;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzjlz zzjlzVarZzs = zzs(i);
            if (!zzS(obj, i2, i)) {
                if (zzH(object)) {
                    Object objZza = zzjlzVarZzs.zza();
                    zzjlzVarZzs.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzT(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzH(object2)) {
                Object objZza2 = zzjlzVarZzs.zza();
                zzjlzVarZzs.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzjlzVarZzs.zzd(object2, object);
        }
    }

    private final void zzq(zzjni zzjniVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzjniVar.zzM(i, ((zzjkz) zzt(i2)).zze(), (zzjla) obj);
        }
    }

    private final int zzr(byte[] bArr, int i, int i2, zzjnf zzjnfVar, Class cls, zzjhg zzjhgVar) throws IOException {
        switch (zzjlj.zza[zzjnfVar.ordinal()]) {
            case 1:
                int iZzc = zzjhh.zzc(bArr, i, zzjhgVar);
                zzjhgVar.zzc = Boolean.valueOf(zzjhgVar.zzb != 0);
                return iZzc;
            case 2:
                return zzjhh.zzg(bArr, i, zzjhgVar);
            case 3:
                int i3 = i + 8;
                zzjhgVar.zzc = Double.valueOf(Double.longBitsToDouble(zzjhh.zze(bArr, i)));
                return i3;
            case 4:
            case 5:
                int i4 = i + 4;
                zzjhgVar.zzc = Integer.valueOf(zzjhh.zzd(bArr, i));
                return i4;
            case 6:
            case 7:
                int i5 = i + 8;
                zzjhgVar.zzc = Long.valueOf(zzjhh.zze(bArr, i));
                return i5;
            case 8:
                int i6 = i + 4;
                zzjhgVar.zzc = Float.valueOf(Float.intBitsToFloat(zzjhh.zzd(bArr, i)));
                return i6;
            case 9:
            case 10:
            case 11:
                int iZza = zzjhh.zza(bArr, i, zzjhgVar);
                zzjhgVar.zzc = Integer.valueOf(zzjhgVar.zza);
                return iZza;
            case 12:
            case 13:
                int iZzc2 = zzjhh.zzc(bArr, i, zzjhgVar);
                zzjhgVar.zzc = Long.valueOf(zzjhgVar.zzb);
                return iZzc2;
            case 14:
                return zzjhh.zzh(zzjlr.zza().zzb(cls), bArr, i, i2, zzjhgVar);
            case 15:
                int iZza2 = zzjhh.zza(bArr, i, zzjhgVar);
                zzjhgVar.zzc = Integer.valueOf(zzjib.zzM(zzjhgVar.zza));
                return iZza2;
            case 16:
                int iZzc3 = zzjhh.zzc(bArr, i, zzjhgVar);
                zzjhgVar.zzc = Long.valueOf(zzjib.zzN(zzjhgVar.zzb));
                return iZzc3;
            case 17:
                return zzjhh.zzf(bArr, i, zzjhgVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final zzjlz zzs(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzjlz zzjlzVar = (zzjlz) objArr[i3];
        if (zzjlzVar != null) {
            return zzjlzVar;
        }
        zzjlz zzjlzVarZzb = zzjlr.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzjlzVarZzb;
        return zzjlzVarZzb;
    }

    private final Object zzt(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzjka zzu(int i) {
        int i2 = i / 3;
        return (zzjka) this.zzd[i2 + i2 + 1];
    }

    private final Object zzv(Object obj, int i) {
        zzjlz zzjlzVarZzs = zzs(i);
        int iZzD = zzD(i) & 1048575;
        if (!zzQ(obj, i)) {
            return zzjlzVarZzs.zza();
        }
        Object object = zzb.getObject(obj, iZzD);
        if (zzH(object)) {
            return object;
        }
        Object objZza = zzjlzVarZzs.zza();
        if (object != null) {
            zzjlzVarZzs.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzw(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzD(i) & 1048575, obj2);
        zzR(obj, i);
    }

    private final Object zzx(Object obj, int i, int i2) {
        zzjlz zzjlzVarZzs = zzs(i2);
        if (!zzS(obj, i, i2)) {
            return zzjlzVarZzs.zza();
        }
        Object object = zzb.getObject(obj, zzD(i2) & 1048575);
        if (zzH(object)) {
            return object;
        }
        Object objZza = zzjlzVarZzs.zza();
        if (object != null) {
            zzjlzVarZzs.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzy(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzD(i2) & 1048575, obj2);
        zzT(obj, i, i2);
    }

    private final Object zzz(Object obj, int i, Object obj2, zzjms zzjmsVar, Object obj3) {
        zzjka zzjkaVarZzu;
        int i2 = this.zzc[i];
        Object objZzn = zzjmz.zzn(obj, zzD(i) & 1048575);
        if (objZzn == null || (zzjkaVarZzu = zzu(i)) == null) {
            return obj2;
        }
        zzjky zzjkyVarZze = ((zzjkz) zzt(i)).zze();
        Iterator it = ((zzjla) objZzn).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzjkaVarZzu.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzjmsVar.zzh(obj3);
                }
                int iZzc = zzjkz.zzc(zzjkyVarZze, entry.getKey(), entry.getValue());
                zzjhx zzjhxVar = zzjhx.zzb;
                byte[] bArr = new byte[iZzc];
                int i3 = zzjii.zzf;
                zzjif zzjifVar = new zzjif(bArr, 0, iZzc);
                try {
                    zzjkz.zzb(zzjifVar, zzjkyVarZze, entry.getKey(), entry.getValue());
                    zzjmsVar.zzd(obj2, i2, zzjhs.zza(zzjifVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final Object zza() {
        return ((zzjjo) this.zzg).zzao();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzG;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzD = zzD(i);
            long j = iZzD & 1048575;
            switch (zzF(iZzD)) {
                case 0:
                    if (!zzO(obj, obj2, i) || Double.doubleToLongBits(zzjmz.zzl(obj, j)) != Double.doubleToLongBits(zzjmz.zzl(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzO(obj, obj2, i) || Float.floatToIntBits(zzjmz.zzj(obj, j)) != Float.floatToIntBits(zzjmz.zzj(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzO(obj, obj2, i) || zzjmz.zzf(obj, j) != zzjmz.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzO(obj, obj2, i) || zzjmz.zzf(obj, j) != zzjmz.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzO(obj, obj2, i) || zzjmz.zzd(obj, j) != zzjmz.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzO(obj, obj2, i) || zzjmz.zzf(obj, j) != zzjmz.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzO(obj, obj2, i) || zzjmz.zzd(obj, j) != zzjmz.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzO(obj, obj2, i) || zzjmz.zzh(obj, j) != zzjmz.zzh(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzO(obj, obj2, i) || !zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzO(obj, obj2, i) || !zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzO(obj, obj2, i) || !zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzO(obj, obj2, i) || zzjmz.zzd(obj, j) != zzjmz.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzO(obj, obj2, i) || zzjmz.zzd(obj, j) != zzjmz.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzO(obj, obj2, i) || zzjmz.zzd(obj, j) != zzjmz.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzO(obj, obj2, i) || zzjmz.zzf(obj, j) != zzjmz.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzO(obj, obj2, i) || zzjmz.zzd(obj, j) != zzjmz.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzO(obj, obj2, i) || zzjmz.zzf(obj, j) != zzjmz.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzO(obj, obj2, i) || !zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzG = zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j));
                    break;
                case 50:
                    zZzG = zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzE = zzE(i) & 1048575;
                    if (zzjmz.zzd(obj, jZzE) != zzjmz.zzd(obj2, jZzE) || !zzjmb.zzG(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzG) {
                return false;
            }
        }
        if (!((zzjjo) obj).zzc.equals(((zzjjo) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzjjk) obj).zzb.equals(((zzjjk) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final int zzc(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzjjo) obj).zzc.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzjjk) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzD = zzD(i3);
            int i5 = 1048575 & iZzD;
            int iZzF = zzF(iZzD);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzF) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzjmz.zzl(obj, j));
                    byte[] bArr = zzjkh.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzjmz.zzj(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzjmz.zzf(obj, j);
                    byte[] bArr2 = zzjkh.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzjmz.zzf(obj, j);
                    byte[] bArr3 = zzjkh.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzjmz.zzf(obj, j);
                    byte[] bArr4 = zzjkh.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzjkh.zzb(zzjmz.zzh(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzjmz.zzn(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzn = zzjmz.zzn(obj, j);
                    if (objZzn != null) {
                        iHashCode2 = objZzn.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzjmz.zzf(obj, j);
                    byte[] bArr5 = zzjkh.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzjmz.zzf(obj, j);
                    byte[] bArr6 = zzjkh.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzn2 = zzjmz.zzn(obj, j);
                    if (objZzn2 != null) {
                        iHashCode2 = objZzn2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzjmz.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzJ(obj, j));
                        byte[] bArr7 = zzjkh.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 52:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzK(obj, j));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 53:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzM(obj, j);
                        byte[] bArr8 = zzjkh.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 54:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzM(obj, j);
                        byte[] bArr9 = zzjkh.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 55:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzL(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 56:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzM(obj, j);
                        byte[] bArr10 = zzjkh.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 57:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzL(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 58:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzjkh.zzb(zzN(obj, j));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 59:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzjmz.zzn(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 60:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzjmz.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 61:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzjmz.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 62:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzL(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 63:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzL(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 64:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzL(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 65:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzM(obj, j);
                        byte[] bArr11 = zzjkh.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 66:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzL(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 67:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzM(obj, j);
                        byte[] bArr12 = zzjkh.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 68:
                    if (!zzS(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzjmz.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzd(Object obj, Object obj2) {
        zzI(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzjmb.zzI(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzjmb.zzH(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzD = zzD(i);
            int i2 = 1048575 & iZzD;
            int iZzF = zzF(iZzD);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzF) {
                case 0:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzm(obj, j, zzjmz.zzl(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 1:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzk(obj, j, zzjmz.zzj(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 2:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzg(obj, j, zzjmz.zzf(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 3:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzg(obj, j, zzjmz.zzf(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 4:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zze(obj, j, zzjmz.zzd(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 5:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzg(obj, j, zzjmz.zzf(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 6:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zze(obj, j, zzjmz.zzd(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 7:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzi(obj, j, zzjmz.zzh(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 8:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzo(obj, j, zzjmz.zzn(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 9:
                    zzo(obj, obj2, i);
                    break;
                case 10:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzo(obj, j, zzjmz.zzn(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 11:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zze(obj, j, zzjmz.zzd(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 12:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zze(obj, j, zzjmz.zzd(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 13:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zze(obj, j, zzjmz.zzd(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 14:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzg(obj, j, zzjmz.zzf(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 15:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zze(obj, j, zzjmz.zzd(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 16:
                    if (!zzQ(obj2, i)) {
                        break;
                    } else {
                        zzjmz.zzg(obj, j, zzjmz.zzf(obj2, j));
                        zzR(obj, i);
                        break;
                    }
                case 17:
                    zzo(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzjkg zzjkgVarZzh = (zzjkg) zzjmz.zzn(obj, j);
                    zzjkg zzjkgVar = (zzjkg) zzjmz.zzn(obj2, j);
                    int size = zzjkgVarZzh.size();
                    int size2 = zzjkgVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzjkgVarZzh.zza()) {
                            zzjkgVarZzh = zzjkgVarZzh.zzh(size2 + size);
                        }
                        zzjkgVarZzh.addAll(zzjkgVar);
                    }
                    if (size > 0) {
                        zzjkgVar = zzjkgVarZzh;
                    }
                    zzjmz.zzo(obj, j, zzjkgVar);
                    break;
                case 50:
                    zzjlb zzjlbVar = this.zzq;
                    int i4 = zzjmb.zza;
                    zzjmz.zzo(obj, j, zzjlbVar.zzb(zzjmz.zzn(obj, j), zzjmz.zzn(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!zzS(obj2, i3, i)) {
                        break;
                    } else {
                        zzjmz.zzo(obj, j, zzjmz.zzn(obj2, j));
                        zzT(obj, i3, i);
                        break;
                    }
                case 60:
                    zzp(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzS(obj2, i3, i)) {
                        break;
                    } else {
                        zzjmz.zzo(obj, j, zzjmz.zzn(obj2, j));
                        zzT(obj, i3, i);
                        break;
                    }
                case 68:
                    zzp(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04bf A[PHI: r17
  0x04bf: PHI (r17v35 int) = (r17v28 int), (r17v36 int) binds: [B:217:0x0598, B:183:0x04bd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zze(Object obj) {
        int i;
        int i2;
        int iZzA;
        int iZzA2;
        int iZzB;
        int iZzA3;
        int iZzA4;
        int iZzA5;
        int iZzc;
        int iZzA6;
        int iZzD;
        int size;
        int iZzt;
        int iZzA7;
        int iZzs;
        int iZzA8;
        int iZzaj;
        int iZzA9;
        int iZzA10;
        int iZzB2;
        int iZzA11;
        int iZzA12;
        int iZzE;
        int iZzd;
        int iZzA13;
        int iZzA14;
        int iZzA15;
        int iZzB3;
        int iZzA16;
        int iZzA17;
        int iZzc2;
        int iZzA18;
        zzjlk<T> zzjlkVar = this;
        Object obj2 = obj;
        int i3 = 1;
        Unsafe unsafe = zzb;
        int i4 = 0;
        int i5 = 0;
        int iZzA19 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = zzjlkVar.zzc;
            if (i4 >= iArr.length) {
                int iZzi = iZzA19 + ((zzjjo) obj).zzc.zzi();
                if (!zzjlkVar.zzh) {
                    return iZzi;
                }
                zzjmi zzjmiVar = ((zzjjk) obj).zzb.zza;
                int iZzc3 = zzjmiVar.zzc();
                int iZzj = 0;
                for (int i7 = 0; i7 < iZzc3; i7++) {
                    Map.Entry entryZzd = zzjmiVar.zzd(i7);
                    iZzj += zzjiz.zzj((zzjiy) ((zzjmf) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zzjmiVar.zze()) {
                    iZzj += zzjiz.zzj((zzjiy) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzj;
            }
            int iZzD2 = zzjlkVar.zzD(i4);
            int iZzF = zzF(iZzD2);
            int i8 = iArr[i4];
            int i9 = iArr[i4 + 2];
            int i10 = i9 & 1048575;
            if (iZzF <= 17) {
                if (i10 != i6) {
                    i5 = i10 == 1048575 ? 0 : unsafe.getInt(obj2, i10);
                    i6 = i10;
                }
                i = i3 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iZzD2 & 1048575;
            if (iZzF >= zzjjc.zzJ.zza()) {
                zzjjc.zzW.zza();
            }
            long j = i11;
            switch (iZzF) {
                case 0:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA19 += zzjii.zzA(i8 << 3) + 8;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA = zzjii.zzA(i8 << 3);
                        iZzA4 = iZzA + 4;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 2:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzB(j2);
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 3:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzB(j3);
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 4:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzB(j4);
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 5:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA3 = zzjii.zzA(i8 << 3);
                        iZzA4 = iZzA3 + 8;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 6:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA = zzjii.zzA(i8 << 3);
                        iZzA4 = iZzA + 4;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 7:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA4 = zzjii.zzA(i8 << 3) + 1;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 8:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzjhx) {
                            iZzA5 = zzjii.zzA(i12);
                            iZzc = ((zzjhx) object).zzc();
                            iZzA6 = zzjii.zzA(iZzc);
                            iZzA4 = iZzA5 + iZzA6 + iZzc;
                            iZzA19 += iZzA4;
                        } else {
                            iZzA2 = zzjii.zzA(i12);
                            iZzB = zzjii.zzC((String) object);
                            iZzA4 = iZzA2 + iZzB;
                            iZzA19 += iZzA4;
                        }
                    }
                    zzjlkVar = this;
                    break;
                case 9:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzD = zzjmb.zzD(i8, unsafe.getObject(obj2, j), zzjlkVar.zzs(i4));
                        iZzA19 += iZzD;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        zzjhx zzjhxVar = (zzjhx) unsafe.getObject(obj2, j);
                        iZzA5 = zzjii.zzA(i8 << 3);
                        iZzc = zzjhxVar.zzc();
                        iZzA6 = zzjii.zzA(iZzc);
                        iZzA4 = iZzA5 + iZzA6 + iZzc;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 11:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        int i13 = unsafe.getInt(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzA(i13);
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 12:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzB(j5);
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 13:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA = zzjii.zzA(i8 << 3);
                        iZzA4 = iZzA + 4;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 14:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzA3 = zzjii.zzA(i8 << 3);
                        iZzA4 = iZzA3 + 8;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 15:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        int i14 = unsafe.getInt(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzA((i14 >> 31) ^ (i14 + i14));
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 16:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        iZzA2 = zzjii.zzA(i8 << 3);
                        iZzB = zzjii.zzB((j6 >> 63) ^ (j6 + j6));
                        iZzA4 = iZzA2 + iZzB;
                        iZzA19 += iZzA4;
                    }
                    zzjlkVar = this;
                    break;
                case 17:
                    i2 = i3;
                    if (zzjlkVar.zzP(obj2, i4, i6, i5, i)) {
                        iZzD = zzjmb.zzE(i8, (zzjlg) unsafe.getObject(obj2, j), zzjlkVar.zzs(i4));
                        iZzA19 += iZzD;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 = i3;
                    iZzD = zzjmb.zzC(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzA19 += iZzD;
                    break;
                case 19:
                    i2 = i3;
                    iZzD = zzjmb.zzA(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzA19 += iZzD;
                    break;
                case 20:
                    i2 = i3;
                    List list = (List) unsafe.getObject(obj2, j);
                    int i15 = zzjmb.zza;
                    iZzs = list.size() == 0 ? 0 : zzjmb.zzs(list) + (list.size() * zzjii.zzA(i8 << 3));
                    iZzA19 += iZzs;
                    break;
                case 21:
                    i2 = i3;
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i16 = zzjmb.zza;
                    size = list2.size();
                    if (size != 0) {
                        iZzt = zzjmb.zzt(list2);
                        iZzA7 = zzjii.zzA(i8 << 3);
                        iZzD = iZzt + (size * iZzA7);
                        iZzA19 += iZzD;
                        break;
                    }
                    iZzA19 += iZzD;
                case 22:
                    i2 = i3;
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzjmb.zza;
                    size = list3.size();
                    if (size != 0) {
                        iZzt = zzjmb.zzw(list3);
                        iZzA7 = zzjii.zzA(i8 << 3);
                        iZzD = iZzt + (size * iZzA7);
                        iZzA19 += iZzD;
                        break;
                    }
                    iZzA19 += iZzD;
                case 23:
                    i2 = i3;
                    iZzD = zzjmb.zzC(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzA19 += iZzD;
                    break;
                case 24:
                    i2 = i3;
                    iZzD = zzjmb.zzA(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzA19 += iZzD;
                    break;
                case 25:
                    i2 = i3;
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i18 = zzjmb.zza;
                    int size2 = list4.size();
                    iZzD = size2 == 0 ? 0 : size2 * (zzjii.zzA(i8 << 3) + 1);
                    iZzA19 += iZzD;
                    break;
                case 26:
                    i2 = i3;
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i19 = zzjmb.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iZzs = zzjii.zzA(i8 << 3) * size3;
                        if (list5 instanceof zzjkq) {
                            zzjkq zzjkqVar = (zzjkq) list5;
                            for (int i20 = 0; i20 < size3; i20++) {
                                Object objZza = zzjkqVar.zza(i20);
                                if (objZza instanceof zzjhx) {
                                    int iZzc4 = ((zzjhx) objZza).zzc();
                                    iZzs += zzjii.zzA(iZzc4) + iZzc4;
                                } else {
                                    iZzs += zzjii.zzC((String) objZza);
                                }
                            }
                        } else {
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object obj3 = list5.get(i21);
                                if (obj3 instanceof zzjhx) {
                                    int iZzc5 = ((zzjhx) obj3).zzc();
                                    iZzs += zzjii.zzA(iZzc5) + iZzc5;
                                } else {
                                    iZzs += zzjii.zzC((String) obj3);
                                }
                            }
                        }
                    }
                    iZzA19 += iZzs;
                    break;
                case 27:
                    i2 = i3;
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzjlz zzjlzVarZzs = zzjlkVar.zzs(i4);
                    int i22 = zzjmb.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzA8 = 0;
                    } else {
                        iZzA8 = zzjii.zzA(i8 << 3) * size4;
                        for (int i23 = 0; i23 < size4; i23++) {
                            Object obj4 = list6.get(i23);
                            if (obj4 instanceof zzjkp) {
                                iZzaj = ((zzjkp) obj4).zzb();
                                iZzA9 = zzjii.zzA(iZzaj);
                            } else {
                                iZzaj = ((zzjhb) obj4).zzaj(zzjlzVarZzs);
                                iZzA9 = zzjii.zzA(iZzaj);
                            }
                            iZzA8 += iZzA9 + iZzaj;
                        }
                    }
                    iZzA19 += iZzA8;
                    break;
                case 28:
                    i2 = i3;
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i24 = zzjmb.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzA10 = 0;
                    } else {
                        iZzA10 = size5 * zzjii.zzA(i8 << 3);
                        for (int i25 = 0; i25 < list7.size(); i25++) {
                            int iZzc6 = ((zzjhx) list7.get(i25)).zzc();
                            iZzA10 += zzjii.zzA(iZzc6) + iZzc6;
                        }
                    }
                    iZzA19 += iZzA10;
                    break;
                case 29:
                    i2 = i3;
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i26 = zzjmb.zza;
                    size = list8.size();
                    if (size != 0) {
                        iZzt = zzjmb.zzx(list8);
                        iZzA7 = zzjii.zzA(i8 << 3);
                        iZzD = iZzt + (size * iZzA7);
                        iZzA19 += iZzD;
                        break;
                    }
                    iZzA19 += iZzD;
                case 30:
                    i2 = i3;
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzjmb.zza;
                    size = list9.size();
                    if (size != 0) {
                        iZzt = zzjmb.zzv(list9);
                        iZzA7 = zzjii.zzA(i8 << 3);
                        iZzD = iZzt + (size * iZzA7);
                        iZzA19 += iZzD;
                        break;
                    }
                    iZzA19 += iZzD;
                case 31:
                    i2 = i3;
                    iZzD = zzjmb.zzA(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzA19 += iZzD;
                    break;
                case 32:
                    i2 = i3;
                    iZzD = zzjmb.zzC(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzA19 += iZzD;
                    break;
                case 33:
                    i2 = i3;
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzjmb.zza;
                    size = list10.size();
                    if (size != 0) {
                        iZzt = zzjmb.zzy(list10);
                        iZzA7 = zzjii.zzA(i8 << 3);
                        iZzD = iZzt + (size * iZzA7);
                        iZzA19 += iZzD;
                        break;
                    }
                    iZzA19 += iZzD;
                case 34:
                    i2 = i3;
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i29 = zzjmb.zza;
                    size = list11.size();
                    if (size != 0) {
                        iZzt = zzjmb.zzu(list11);
                        iZzA7 = zzjii.zzA(i8 << 3);
                        iZzD = iZzt + (size * iZzA7);
                        iZzA19 += iZzD;
                        break;
                    }
                    iZzA19 += iZzD;
                case 35:
                    i2 = i3;
                    iZzB2 = zzjmb.zzB((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    i2 = i3;
                    iZzB2 = zzjmb.zzz((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    i2 = i3;
                    iZzB2 = zzjmb.zzs((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    i2 = i3;
                    iZzB2 = zzjmb.zzt((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    i2 = i3;
                    iZzB2 = zzjmb.zzw((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    i2 = i3;
                    iZzB2 = zzjmb.zzB((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    i2 = i3;
                    iZzB2 = zzjmb.zzz((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    i2 = i3;
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i30 = zzjmb.zza;
                    iZzB2 = list12.size();
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    i2 = i3;
                    iZzB2 = zzjmb.zzx((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    i2 = i3;
                    iZzB2 = zzjmb.zzv((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i2 = i3;
                    iZzB2 = zzjmb.zzz((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    i2 = i3;
                    iZzB2 = zzjmb.zzB((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    i2 = i3;
                    iZzB2 = zzjmb.zzy((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    i2 = i3;
                    iZzB2 = zzjmb.zzu((List) unsafe.getObject(obj2, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zzjii.zzA(i8 << 3);
                        iZzA12 = zzjii.zzA(iZzB2);
                        iZzA10 = iZzA11 + iZzA12 + iZzB2;
                        iZzA19 += iZzA10;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzjlz zzjlzVarZzs2 = zzjlkVar.zzs(i4);
                    int i31 = zzjmb.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzE = 0;
                    } else {
                        int i32 = 0;
                        iZzE = 0;
                        while (i32 < size6) {
                            iZzE += zzjmb.zzE(i8, (zzjlg) list13.get(i32), zzjlzVarZzs2);
                            i32++;
                            i3 = i3;
                        }
                    }
                    i2 = i3;
                    iZzA19 += iZzE;
                    break;
                case 50:
                    zzjla zzjlaVar = (zzjla) unsafe.getObject(obj2, j);
                    zzjkz zzjkzVar = (zzjkz) zzjlkVar.zzt(i4);
                    if (zzjlaVar.isEmpty()) {
                        iZzd = 0;
                    } else {
                        iZzd = 0;
                        for (Map.Entry entry2 : zzjlaVar.entrySet()) {
                            iZzd += zzjkzVar.zzd(i8, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iZzA19 += iZzd;
                    i2 = i3;
                    break;
                case 51:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA13 = zzjii.zzA(i8 << 3);
                        iZzA16 = iZzA13 + 8;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 52:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA14 = zzjii.zzA(i8 << 3);
                        iZzA16 = iZzA14 + 4;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 53:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        long jZzM = zzM(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzB(jZzM);
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 54:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        long jZzM2 = zzM(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzB(jZzM2);
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 55:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        long jZzL = zzL(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzB(jZzL);
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 56:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA13 = zzjii.zzA(i8 << 3);
                        iZzA16 = iZzA13 + 8;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 57:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA14 = zzjii.zzA(i8 << 3);
                        iZzA16 = iZzA14 + 4;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 58:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA16 = zzjii.zzA(i8 << 3) + i3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 59:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        int i33 = i8 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzjhx) {
                            iZzA17 = zzjii.zzA(i33);
                            iZzc2 = ((zzjhx) object2).zzc();
                            iZzA18 = zzjii.zzA(iZzc2);
                            iZzA16 = iZzA17 + iZzA18 + iZzc2;
                            iZzA19 += iZzA16;
                        } else {
                            iZzA15 = zzjii.zzA(i33);
                            iZzB3 = zzjii.zzC((String) object2);
                            iZzA16 = iZzA15 + iZzB3;
                            iZzA19 += iZzA16;
                        }
                    }
                    i2 = i3;
                    break;
                case 60:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA16 = zzjmb.zzD(i8, unsafe.getObject(obj2, j), zzjlkVar.zzs(i4));
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 61:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        zzjhx zzjhxVar2 = (zzjhx) unsafe.getObject(obj2, j);
                        iZzA17 = zzjii.zzA(i8 << 3);
                        iZzc2 = zzjhxVar2.zzc();
                        iZzA18 = zzjii.zzA(iZzc2);
                        iZzA16 = iZzA17 + iZzA18 + iZzc2;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 62:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        int iZzL = zzL(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzA(iZzL);
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 63:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        long jZzL2 = zzL(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzB(jZzL2);
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 64:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA14 = zzjii.zzA(i8 << 3);
                        iZzA16 = iZzA14 + 4;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 65:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA13 = zzjii.zzA(i8 << 3);
                        iZzA16 = iZzA13 + 8;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 66:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        int iZzL2 = zzL(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzA((iZzL2 >> 31) ^ (iZzL2 + iZzL2));
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 67:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        long jZzM3 = zzM(obj2, j);
                        iZzA15 = zzjii.zzA(i8 << 3);
                        iZzB3 = zzjii.zzB((jZzM3 >> 63) ^ (jZzM3 + jZzM3));
                        iZzA16 = iZzA15 + iZzB3;
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                case 68:
                    if (zzjlkVar.zzS(obj2, i8, i4)) {
                        iZzA16 = zzjmb.zzE(i8, (zzjlg) unsafe.getObject(obj2, j), zzjlkVar.zzs(i4));
                        iZzA19 += iZzA16;
                    }
                    i2 = i3;
                    break;
                default:
                    i2 = i3;
                    break;
            }
            i4 += 3;
            obj2 = obj;
            i3 = i2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x008c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x012b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x013c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x016f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x022e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x023b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x026f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x027c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x030f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x031c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0343 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x035d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x036a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x038c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x039d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x041a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x042b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x043c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x044d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x045e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x046f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0480 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x04a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x005e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(Object obj, zzjni zzjniVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        Map.Entry entry2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        Iterator itEmptyIterator;
        Map.Entry entry3;
        zzjlk<T> zzjlkVar = this;
        int i7 = 1;
        int i8 = 1048575;
        if (zzjnh.zza != zzjnh.zzb) {
            if (zzjlkVar.zzh) {
                zzjiz zzjizVar = ((zzjjk) obj).zzb;
                if (zzjizVar.zza.isEmpty()) {
                    entry = null;
                    it = null;
                } else {
                    Iterator itZzc = zzjizVar.zzc();
                    entry = (Map.Entry) itZzc.next();
                    it = itZzc;
                }
            }
            int[] iArr = zzjlkVar.zzc;
            Unsafe unsafe = zzb;
            int i9 = 0;
            int i10 = 0;
            int i11 = 1048575;
            while (i9 < iArr.length) {
                int iZzD = zzjlkVar.zzD(i9);
                int iZzF = zzF(iZzD);
                int i12 = iArr[i9];
                if (iZzF <= 17) {
                    int i13 = iArr[i9 + 2];
                    i = i7;
                    int i14 = i13 & i8;
                    if (i14 != i11) {
                        i10 = i14 == i8 ? 0 : unsafe.getInt(obj, i14);
                        i11 = i14;
                    }
                    entry2 = entry;
                    i2 = i11;
                    i3 = i10;
                    i4 = i << (i13 >>> 20);
                } else {
                    i = i7;
                    entry2 = entry;
                    i2 = i11;
                    i3 = i10;
                    i4 = 0;
                }
                while (true) {
                    if (entry2 != null) {
                        zzjiu zzjiuVar = zzjlkVar.zzn;
                        i5 = i8;
                        if (zzjiuVar.zzb(entry2) <= i12) {
                            zzjiuVar.zzc(zzjniVar, entry2);
                            if (it.hasNext()) {
                                entry2 = (Map.Entry) it.next();
                                i8 = i5;
                            } else {
                                i8 = i5;
                                entry2 = null;
                            }
                        }
                    } else {
                        i5 = i8;
                    }
                }
                long j = iZzD & i5;
                switch (iZzF) {
                    case 0:
                        i6 = i;
                        z = false;
                        if (!zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            break;
                        } else {
                            zzjniVar.zzf(i12, zzjmz.zzl(obj, j));
                            break;
                        }
                    case 1:
                        int i15 = i;
                        z = false;
                        i6 = i15;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zze(i12, zzjmz.zzj(obj, j));
                            i6 = i15;
                        }
                        zzjlkVar = this;
                        break;
                    case 2:
                        int i16 = i;
                        z = false;
                        i6 = i16;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzc(i12, unsafe.getLong(obj, j));
                            i6 = i16;
                        }
                        zzjlkVar = this;
                        break;
                    case 3:
                        int i17 = i;
                        z = false;
                        i6 = i17;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzh(i12, unsafe.getLong(obj, j));
                            i6 = i17;
                        }
                        zzjlkVar = this;
                        break;
                    case 4:
                        int i18 = i;
                        z = false;
                        i6 = i18;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzi(i12, unsafe.getInt(obj, j));
                            i6 = i18;
                        }
                        zzjlkVar = this;
                        break;
                    case 5:
                        int i19 = i;
                        z = false;
                        i6 = i19;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzj(i12, unsafe.getLong(obj, j));
                            i6 = i19;
                        }
                        zzjlkVar = this;
                        break;
                    case 6:
                        int i20 = i;
                        z = false;
                        i6 = i20;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzk(i12, unsafe.getInt(obj, j));
                            i6 = i20;
                        }
                        zzjlkVar = this;
                        break;
                    case 7:
                        int i21 = i;
                        z = false;
                        i6 = i21;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzl(i12, zzjmz.zzh(obj, j));
                            i6 = i21;
                        }
                        zzjlkVar = this;
                        break;
                    case 8:
                        i6 = i;
                        z = false;
                        if (!zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            break;
                        } else {
                            zzjlkVar.zzB(i12, unsafe.getObject(obj, j), zzjniVar);
                            break;
                        }
                    case 9:
                        i6 = i;
                        z = false;
                        if (!zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            break;
                        } else {
                            zzjniVar.zzr(i12, unsafe.getObject(obj, j), zzjlkVar.zzs(i9));
                            break;
                        }
                    case 10:
                        int i22 = i;
                        z = false;
                        i6 = i22;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzn(i12, (zzjhx) unsafe.getObject(obj, j));
                            i6 = i22;
                        }
                        zzjlkVar = this;
                        break;
                    case 11:
                        int i23 = i;
                        z = false;
                        i6 = i23;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzo(i12, unsafe.getInt(obj, j));
                            i6 = i23;
                        }
                        zzjlkVar = this;
                        break;
                    case 12:
                        int i24 = i;
                        z = false;
                        i6 = i24;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzg(i12, unsafe.getInt(obj, j));
                            i6 = i24;
                        }
                        zzjlkVar = this;
                        break;
                    case 13:
                        int i25 = i;
                        z = false;
                        i6 = i25;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzb(i12, unsafe.getInt(obj, j));
                            i6 = i25;
                        }
                        zzjlkVar = this;
                        break;
                    case 14:
                        int i26 = i;
                        z = false;
                        i6 = i26;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzd(i12, unsafe.getLong(obj, j));
                            i6 = i26;
                        }
                        zzjlkVar = this;
                        break;
                    case 15:
                        int i27 = i;
                        z = false;
                        i6 = i27;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzp(i12, unsafe.getInt(obj, j));
                            i6 = i27;
                        }
                        zzjlkVar = this;
                        break;
                    case 16:
                        int i28 = i;
                        z = false;
                        i6 = i28;
                        if (zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            zzjniVar.zzq(i12, unsafe.getLong(obj, j));
                            i6 = i28;
                        }
                        zzjlkVar = this;
                        break;
                    case 17:
                        i6 = i;
                        z = false;
                        if (!zzjlkVar.zzP(obj, i9, i2, i3, i4)) {
                            break;
                        } else {
                            zzjniVar.zzs(i12, unsafe.getObject(obj, j), zzjlkVar.zzs(i9));
                            break;
                        }
                    case 18:
                        i6 = i;
                        z = false;
                        zzjmb.zza(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 19:
                        i6 = i;
                        z = false;
                        zzjmb.zzb(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 20:
                        i6 = i;
                        z = false;
                        zzjmb.zzc(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 21:
                        i6 = i;
                        z = false;
                        zzjmb.zzd(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 22:
                        i6 = i;
                        z = false;
                        zzjmb.zzh(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 23:
                        i6 = i;
                        z = false;
                        zzjmb.zzf(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 24:
                        i6 = i;
                        z = false;
                        zzjmb.zzk(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 25:
                        i6 = i;
                        z = false;
                        zzjmb.zzn(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 26:
                        i6 = i;
                        zzjmb.zzo(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar);
                        z = false;
                        break;
                    case 27:
                        i6 = i;
                        zzjmb.zzq(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, zzjlkVar.zzs(i9));
                        z = false;
                        break;
                    case 28:
                        i6 = i;
                        zzjmb.zzp(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar);
                        z = false;
                        break;
                    case 29:
                        i6 = i;
                        z = false;
                        zzjmb.zzi(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 30:
                        i6 = i;
                        z = false;
                        zzjmb.zzm(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 31:
                        i6 = i;
                        z = false;
                        zzjmb.zzl(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 32:
                        i6 = i;
                        z = false;
                        zzjmb.zzg(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 33:
                        i6 = i;
                        z = false;
                        zzjmb.zzj(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 34:
                        i6 = i;
                        z = false;
                        zzjmb.zze(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, false);
                        break;
                    case 35:
                        boolean z2 = i;
                        zzjmb.zza(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z2);
                        i6 = z2;
                        z = false;
                        break;
                    case 36:
                        boolean z3 = i;
                        zzjmb.zzb(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z3);
                        i6 = z3;
                        z = false;
                        break;
                    case 37:
                        boolean z4 = i;
                        zzjmb.zzc(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z4);
                        i6 = z4;
                        z = false;
                        break;
                    case 38:
                        boolean z5 = i;
                        zzjmb.zzd(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z5);
                        i6 = z5;
                        z = false;
                        break;
                    case 39:
                        boolean z6 = i;
                        zzjmb.zzh(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z6);
                        i6 = z6;
                        z = false;
                        break;
                    case 40:
                        boolean z7 = i;
                        zzjmb.zzf(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z7);
                        i6 = z7;
                        z = false;
                        break;
                    case 41:
                        boolean z8 = i;
                        zzjmb.zzk(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z8);
                        i6 = z8;
                        z = false;
                        break;
                    case 42:
                        boolean z9 = i;
                        zzjmb.zzn(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z9);
                        i6 = z9;
                        z = false;
                        break;
                    case 43:
                        boolean z10 = i;
                        zzjmb.zzi(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z10);
                        i6 = z10;
                        z = false;
                        break;
                    case 44:
                        boolean z11 = i;
                        zzjmb.zzm(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z11);
                        i6 = z11;
                        z = false;
                        break;
                    case 45:
                        boolean z12 = i;
                        zzjmb.zzl(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z12);
                        i6 = z12;
                        z = false;
                        break;
                    case 46:
                        boolean z13 = i;
                        zzjmb.zzg(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z13);
                        i6 = z13;
                        z = false;
                        break;
                    case 47:
                        boolean z14 = i;
                        zzjmb.zzj(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z14);
                        i6 = z14;
                        z = false;
                        break;
                    case 48:
                        boolean z15 = i;
                        zzjmb.zze(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, z15);
                        i6 = z15;
                        z = false;
                        break;
                    case 49:
                        zzjmb.zzr(iArr[i9], (List) unsafe.getObject(obj, j), zzjniVar, zzjlkVar.zzs(i9));
                        i6 = i;
                        z = false;
                        break;
                    case 50:
                        zzjlkVar.zzq(zzjniVar, i12, unsafe.getObject(obj, j), i9);
                        i6 = i;
                        z = false;
                        break;
                    case 51:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzf(i12, zzJ(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 52:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zze(i12, zzK(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 53:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzc(i12, zzM(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 54:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzh(i12, zzM(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 55:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzi(i12, zzL(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 56:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzj(i12, zzM(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 57:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzk(i12, zzL(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 58:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzl(i12, zzN(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 59:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjlkVar.zzB(i12, unsafe.getObject(obj, j), zzjniVar);
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 60:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzr(i12, unsafe.getObject(obj, j), zzjlkVar.zzs(i9));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 61:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzn(i12, (zzjhx) unsafe.getObject(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 62:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzo(i12, zzL(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 63:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzg(i12, zzL(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 64:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzb(i12, zzL(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 65:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzd(i12, zzM(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 66:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzp(i12, zzL(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 67:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzq(i12, zzM(obj, j));
                        }
                        i6 = i;
                        z = false;
                        break;
                    case 68:
                        if (zzjlkVar.zzS(obj, i12, i9)) {
                            zzjniVar.zzs(i12, unsafe.getObject(obj, j), zzjlkVar.zzs(i9));
                        }
                        i6 = i;
                        z = false;
                        break;
                    default:
                        i6 = i;
                        z = false;
                        break;
                }
                i9 += 3;
                i10 = i3;
                i8 = i5;
                i11 = i2;
                entry = entry2;
                i7 = i6;
            }
            while (entry != null) {
                zzjlkVar.zzn.zzc(zzjniVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            ((zzjjo) obj).zzc.zzg(zzjniVar);
            return;
        }
        ((zzjjo) obj).zzc.zzg(zzjniVar);
        if (zzjlkVar.zzh) {
            zzjiz zzjizVar2 = ((zzjjk) obj).zzb;
            zzjmi zzjmiVar = zzjizVar2.zza;
            if (zzjmiVar.isEmpty()) {
                itEmptyIterator = null;
                entry3 = null;
            } else {
                itEmptyIterator = zzjmiVar.isEmpty() ? Collections.emptyIterator() : zzjizVar2.zzc ? new zzjkn(new zzjme(zzjmiVar, null).iterator()) : new zzjme(zzjmiVar, null).iterator();
                entry3 = (Map.Entry) itEmptyIterator.next();
            }
        }
        int[] iArr2 = zzjlkVar.zzc;
        int length = iArr2.length;
        while (true) {
            length -= 3;
            if (length < 0) {
                while (entry3 != null) {
                    zzjlkVar.zzn.zzc(zzjniVar, entry3);
                    entry3 = itEmptyIterator.hasNext() ? (Map.Entry) itEmptyIterator.next() : null;
                }
                return;
            }
            int iZzD2 = zzjlkVar.zzD(length);
            int i29 = iArr2[length];
            while (entry3 != null) {
                zzjiu zzjiuVar2 = zzjlkVar.zzn;
                if (zzjiuVar2.zzb(entry3) <= i29) {
                    switch (zzF(iZzD2)) {
                        case 0:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzf(i29, zzjmz.zzl(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 1:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zze(i29, zzjmz.zzj(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 2:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzc(i29, zzjmz.zzf(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 3:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzh(i29, zzjmz.zzf(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 4:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzi(i29, zzjmz.zzd(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 5:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzj(i29, zzjmz.zzf(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 6:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzk(i29, zzjmz.zzd(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 7:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzl(i29, zzjmz.zzh(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 8:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjlkVar.zzB(i29, zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar);
                                break;
                            }
                        case 9:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzr(i29, zzjmz.zzn(obj, iZzD2 & 1048575), zzjlkVar.zzs(length));
                                break;
                            }
                        case 10:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzn(i29, (zzjhx) zzjmz.zzn(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 11:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzo(i29, zzjmz.zzd(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 12:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzg(i29, zzjmz.zzd(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 13:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzb(i29, zzjmz.zzd(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 14:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzd(i29, zzjmz.zzf(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 15:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzp(i29, zzjmz.zzd(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 16:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzq(i29, zzjmz.zzf(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 17:
                            if (!zzjlkVar.zzQ(obj, length)) {
                                break;
                            } else {
                                zzjniVar.zzs(i29, zzjmz.zzn(obj, iZzD2 & 1048575), zzjlkVar.zzs(length));
                                break;
                            }
                        case 18:
                            zzjmb.zza(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 19:
                            zzjmb.zzb(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 20:
                            zzjmb.zzc(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 21:
                            zzjmb.zzd(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 22:
                            zzjmb.zzh(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 23:
                            zzjmb.zzf(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 24:
                            zzjmb.zzk(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 25:
                            zzjmb.zzn(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 26:
                            zzjmb.zzo(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar);
                            break;
                        case 27:
                            zzjmb.zzq(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, zzjlkVar.zzs(length));
                            break;
                        case 28:
                            zzjmb.zzp(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar);
                            break;
                        case 29:
                            zzjmb.zzi(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 30:
                            zzjmb.zzm(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 31:
                            zzjmb.zzl(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 32:
                            zzjmb.zzg(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 33:
                            zzjmb.zzj(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 34:
                            zzjmb.zze(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, false);
                            break;
                        case 35:
                            zzjmb.zza(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 36:
                            zzjmb.zzb(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 37:
                            zzjmb.zzc(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 38:
                            zzjmb.zzd(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 39:
                            zzjmb.zzh(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 40:
                            zzjmb.zzf(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 41:
                            zzjmb.zzk(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 42:
                            zzjmb.zzn(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 43:
                            zzjmb.zzi(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 44:
                            zzjmb.zzm(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 45:
                            zzjmb.zzl(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 46:
                            zzjmb.zzg(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 47:
                            zzjmb.zzj(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 48:
                            zzjmb.zze(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, true);
                            break;
                        case 49:
                            zzjmb.zzr(i29, (List) zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar, zzjlkVar.zzs(length));
                            break;
                        case 50:
                            zzjlkVar.zzq(zzjniVar, i29, zzjmz.zzn(obj, iZzD2 & 1048575), length);
                            break;
                        case 51:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzf(i29, zzJ(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 52:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zze(i29, zzK(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 53:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzc(i29, zzM(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 54:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzh(i29, zzM(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 55:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzi(i29, zzL(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 56:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzj(i29, zzM(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 57:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzk(i29, zzL(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 58:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzl(i29, zzN(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 59:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjlkVar.zzB(i29, zzjmz.zzn(obj, iZzD2 & 1048575), zzjniVar);
                                break;
                            }
                        case 60:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzr(i29, zzjmz.zzn(obj, iZzD2 & 1048575), zzjlkVar.zzs(length));
                                break;
                            }
                        case 61:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzn(i29, (zzjhx) zzjmz.zzn(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 62:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzo(i29, zzL(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 63:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzg(i29, zzL(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 64:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzb(i29, zzL(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 65:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzd(i29, zzM(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 66:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzp(i29, zzL(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 67:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzq(i29, zzM(obj, iZzD2 & 1048575));
                                break;
                            }
                        case 68:
                            if (!zzjlkVar.zzS(obj, i29, length)) {
                                break;
                            } else {
                                zzjniVar.zzs(i29, zzjmz.zzn(obj, iZzD2 & 1048575), zzjlkVar.zzs(length));
                                break;
                            }
                    }
                } else {
                    zzjiuVar2.zzc(zzjniVar, entry3);
                    entry3 = itEmptyIterator.hasNext() ? (Map.Entry) itEmptyIterator.next() : null;
                }
            }
            switch (zzF(iZzD2)) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05ae A[LOOP:1: B:193:0x05aa->B:195:0x05ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x056e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x057f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzg(Object obj, zzjlu zzjluVar, zzjit zzjitVar) throws Throwable {
        zzjlk<T> zzjlkVar;
        Object obj2;
        Throwable th;
        int i;
        Object objZzz;
        Object objZzz2;
        Object obj3;
        zzjitVar.getClass();
        zzI(obj);
        zzjms zzjmsVar = this.zzm;
        Object objZzh = null;
        while (true) {
            try {
                int iZzb = zzjluVar.zzb();
                int iZzU = this.zzU(iZzb);
                if (iZzU >= 0) {
                    obj3 = obj;
                    try {
                        int iZzD = this.zzD(iZzU);
                        try {
                            try {
                            } catch (zzjki unused) {
                                obj2 = obj3;
                            }
                            switch (zzF(iZzD)) {
                                case 0:
                                    obj2 = obj3;
                                    zzjmz.zzm(obj2, iZzD & 1048575, zzjluVar.zze());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 1:
                                    obj2 = obj3;
                                    zzjmz.zzk(obj2, iZzD & 1048575, zzjluVar.zzf());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 2:
                                    obj2 = obj3;
                                    zzjmz.zzg(obj2, iZzD & 1048575, zzjluVar.zzh());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 3:
                                    obj2 = obj3;
                                    zzjmz.zzg(obj2, iZzD & 1048575, zzjluVar.zzg());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 4:
                                    obj2 = obj3;
                                    zzjmz.zze(obj2, iZzD & 1048575, zzjluVar.zzi());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 5:
                                    obj2 = obj3;
                                    zzjmz.zzg(obj2, iZzD & 1048575, zzjluVar.zzj());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 6:
                                    obj2 = obj3;
                                    zzjmz.zze(obj2, iZzD & 1048575, zzjluVar.zzk());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 7:
                                    obj2 = obj3;
                                    zzjmz.zzi(obj2, iZzD & 1048575, zzjluVar.zzl());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 8:
                                    obj2 = obj3;
                                    this.zzC(obj2, iZzD, zzjluVar);
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 9:
                                    obj2 = obj3;
                                    zzjlg zzjlgVar = (zzjlg) this.zzv(obj2, iZzU);
                                    zzjluVar.zzo(zzjlgVar, this.zzs(iZzU), zzjitVar);
                                    this.zzw(obj2, iZzU, zzjlgVar);
                                    obj = obj2;
                                    break;
                                case 10:
                                    obj2 = obj3;
                                    zzjmz.zzo(obj2, iZzD & 1048575, zzjluVar.zzq());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 11:
                                    obj2 = obj3;
                                    zzjmz.zze(obj2, iZzD & 1048575, zzjluVar.zzr());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 12:
                                    obj2 = obj3;
                                    int iZzs = zzjluVar.zzs();
                                    zzjka zzjkaVarZzu = this.zzu(iZzU);
                                    if (zzjkaVarZzu == null || zzjkaVarZzu.zza(iZzs)) {
                                        zzjmz.zze(obj2, iZzD & 1048575, iZzs);
                                        this.zzR(obj2, iZzU);
                                    } else {
                                        objZzh = zzjmb.zzK(obj2, iZzb, iZzs, objZzh, zzjmsVar);
                                    }
                                    obj = obj2;
                                    break;
                                case 13:
                                    obj2 = obj3;
                                    zzjmz.zze(obj2, iZzD & 1048575, zzjluVar.zzt());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 14:
                                    obj2 = obj3;
                                    zzjmz.zzg(obj2, iZzD & 1048575, zzjluVar.zzu());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 15:
                                    obj2 = obj3;
                                    zzjmz.zze(obj2, iZzD & 1048575, zzjluVar.zzv());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 16:
                                    obj2 = obj3;
                                    zzjmz.zzg(obj2, iZzD & 1048575, zzjluVar.zzw());
                                    this.zzR(obj2, iZzU);
                                    obj = obj2;
                                    break;
                                case 17:
                                    obj2 = obj3;
                                    zzjlg zzjlgVar2 = (zzjlg) this.zzv(obj2, iZzU);
                                    zzjluVar.zzp(zzjlgVar2, this.zzs(iZzU), zzjitVar);
                                    this.zzw(obj2, iZzU, zzjlgVar2);
                                    obj = obj2;
                                    break;
                                case 18:
                                    obj2 = obj3;
                                    zzjluVar.zzx(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 19:
                                    obj2 = obj3;
                                    zzjluVar.zzy(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 20:
                                    obj2 = obj3;
                                    zzjluVar.zzA(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 21:
                                    obj2 = obj3;
                                    zzjluVar.zzz(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 22:
                                    obj2 = obj3;
                                    zzjluVar.zzB(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 23:
                                    obj2 = obj3;
                                    zzjluVar.zzC(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 24:
                                    obj2 = obj3;
                                    zzjluVar.zzD(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 25:
                                    obj2 = obj3;
                                    zzjluVar.zzE(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 26:
                                    obj2 = obj3;
                                    if (zzG(iZzD)) {
                                        ((zzjid) zzjluVar).zzF(this.zzp.zza(obj2, iZzD & 1048575), true);
                                    } else {
                                        ((zzjid) zzjluVar).zzF(this.zzp.zza(obj2, iZzD & 1048575), false);
                                    }
                                    obj = obj2;
                                    break;
                                case 27:
                                    obj2 = obj3;
                                    zzjluVar.zzG(this.zzp.zza(obj2, iZzD & 1048575), this.zzs(iZzU), zzjitVar);
                                    obj = obj2;
                                    break;
                                case 28:
                                    obj2 = obj3;
                                    zzjluVar.zzI(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 29:
                                    obj2 = obj3;
                                    zzjluVar.zzJ(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 30:
                                    List listZza = this.zzp.zza(obj3, iZzD & 1048575);
                                    zzjluVar.zzK(listZza);
                                    objZzh = zzjmb.zzJ(obj3, iZzb, listZza, this.zzu(iZzU), objZzh, zzjmsVar);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 31:
                                    obj2 = obj3;
                                    zzjluVar.zzL(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 32:
                                    obj2 = obj3;
                                    zzjluVar.zzM(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 33:
                                    obj2 = obj3;
                                    zzjluVar.zzN(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 34:
                                    obj2 = obj3;
                                    zzjluVar.zzO(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 35:
                                    obj2 = obj3;
                                    zzjluVar.zzx(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 36:
                                    obj2 = obj3;
                                    zzjluVar.zzy(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 37:
                                    obj2 = obj3;
                                    zzjluVar.zzA(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 38:
                                    obj2 = obj3;
                                    zzjluVar.zzz(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 39:
                                    obj2 = obj3;
                                    zzjluVar.zzB(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 40:
                                    obj2 = obj3;
                                    zzjluVar.zzC(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 41:
                                    obj2 = obj3;
                                    zzjluVar.zzD(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 42:
                                    obj2 = obj3;
                                    zzjluVar.zzE(this.zzp.zza(obj2, iZzD & 1048575));
                                    obj = obj2;
                                    break;
                                case 43:
                                    obj2 = obj3;
                                    try {
                                        zzjluVar.zzJ(this.zzp.zza(obj2, iZzD & 1048575));
                                    } catch (zzjki unused2) {
                                        if (objZzh == null) {
                                            try {
                                                objZzh = zzjmsVar.zzh(obj2);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = th;
                                                zzjlkVar = this;
                                                i = zzjlkVar.zzk;
                                                objZzz = objZzh;
                                                while (i < zzjlkVar.zzl) {
                                                }
                                                zzjms zzjmsVar2 = zzjmsVar;
                                                if (objZzz != null) {
                                                }
                                            }
                                        }
                                        try {
                                            if (!zzjmsVar.zzk(objZzh, zzjluVar, 0)) {
                                                objZzz2 = objZzh;
                                                for (int i2 = this.zzk; i2 < this.zzl; i2++) {
                                                    zzjms zzjmsVar3 = zzjmsVar;
                                                    objZzz2 = this.zzz(obj2, this.zzj[i2], objZzz2, zzjmsVar3, obj2);
                                                    zzjmsVar = zzjmsVar3;
                                                }
                                                if (objZzz2 == null) {
                                                }
                                            }
                                            obj = obj2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            zzjlkVar = this;
                                            th = th;
                                            i = zzjlkVar.zzk;
                                            objZzz = objZzh;
                                            while (i < zzjlkVar.zzl) {
                                            }
                                            zzjms zzjmsVar22 = zzjmsVar;
                                            if (objZzz != null) {
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th = th;
                                        zzjlkVar = this;
                                        i = zzjlkVar.zzk;
                                        objZzz = objZzh;
                                        while (i < zzjlkVar.zzl) {
                                        }
                                        zzjms zzjmsVar222 = zzjmsVar;
                                        if (objZzz != null) {
                                        }
                                    }
                                    obj = obj2;
                                    break;
                                case 44:
                                    List listZza2 = this.zzp.zza(obj3, iZzD & 1048575);
                                    zzjluVar.zzK(listZza2);
                                    try {
                                        objZzh = zzjmb.zzJ(obj3, iZzb, listZza2, this.zzu(iZzU), objZzh, zzjmsVar);
                                        obj2 = obj3;
                                    } catch (zzjki unused3) {
                                        obj2 = obj3;
                                        if (objZzh == null) {
                                        }
                                        if (!zzjmsVar.zzk(objZzh, zzjluVar, 0)) {
                                        }
                                        obj = obj2;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj2 = obj3;
                                        th = th;
                                        zzjlkVar = this;
                                        i = zzjlkVar.zzk;
                                        objZzz = objZzh;
                                        while (i < zzjlkVar.zzl) {
                                        }
                                        zzjms zzjmsVar2222 = zzjmsVar;
                                        if (objZzz != null) {
                                        }
                                    }
                                    obj = obj2;
                                    break;
                                case 45:
                                    zzjluVar.zzL(this.zzp.zza(obj3, iZzD & 1048575));
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 46:
                                    zzjluVar.zzM(this.zzp.zza(obj3, iZzD & 1048575));
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 47:
                                    zzjluVar.zzN(this.zzp.zza(obj3, iZzD & 1048575));
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 48:
                                    zzjluVar.zzO(this.zzp.zza(obj3, iZzD & 1048575));
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 49:
                                    zzjluVar.zzH(this.zzp.zza(obj3, iZzD & 1048575), this.zzs(iZzU), zzjitVar);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 50:
                                    Object objZzt = this.zzt(iZzU);
                                    long jZzD = this.zzD(iZzU) & 1048575;
                                    Object objZzn = zzjmz.zzn(obj3, jZzD);
                                    if (objZzn == null) {
                                        objZzn = zzjla.zza().zzc();
                                        zzjmz.zzo(obj3, jZzD, objZzn);
                                    } else {
                                        zzjlb zzjlbVar = this.zzq;
                                        if (zzjlbVar.zza(objZzn)) {
                                            zzjla zzjlaVarZzc = zzjla.zza().zzc();
                                            zzjlbVar.zzb(zzjlaVarZzc, objZzn);
                                            zzjmz.zzo(obj3, jZzD, zzjlaVarZzc);
                                            objZzn = zzjlaVarZzc;
                                        }
                                    }
                                    zzjluVar.zzP((zzjla) objZzn, ((zzjkz) objZzt).zze(), zzjitVar);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 51:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Double.valueOf(zzjluVar.zze()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 52:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Float.valueOf(zzjluVar.zzf()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 53:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Long.valueOf(zzjluVar.zzh()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 54:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Long.valueOf(zzjluVar.zzg()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 55:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Integer.valueOf(zzjluVar.zzi()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 56:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Long.valueOf(zzjluVar.zzj()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 57:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Integer.valueOf(zzjluVar.zzk()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 58:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Boolean.valueOf(zzjluVar.zzl()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 59:
                                    this.zzC(obj3, iZzD, zzjluVar);
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 60:
                                    zzjlg zzjlgVar3 = (zzjlg) this.zzx(obj3, iZzb, iZzU);
                                    zzjluVar.zzo(zzjlgVar3, this.zzs(iZzU), zzjitVar);
                                    this.zzy(obj3, iZzb, iZzU, zzjlgVar3);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 61:
                                    zzjmz.zzo(obj3, iZzD & 1048575, zzjluVar.zzq());
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 62:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Integer.valueOf(zzjluVar.zzr()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 63:
                                    int iZzs2 = zzjluVar.zzs();
                                    zzjka zzjkaVarZzu2 = this.zzu(iZzU);
                                    if (zzjkaVarZzu2 != null && !zzjkaVarZzu2.zza(iZzs2)) {
                                        objZzh = zzjmb.zzK(obj3, iZzb, iZzs2, objZzh, zzjmsVar);
                                        obj = obj3;
                                        break;
                                    }
                                    zzjmz.zzo(obj3, iZzD & 1048575, Integer.valueOf(iZzs2));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 64:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Integer.valueOf(zzjluVar.zzt()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 65:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Long.valueOf(zzjluVar.zzu()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 66:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Integer.valueOf(zzjluVar.zzv()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 67:
                                    zzjmz.zzo(obj3, iZzD & 1048575, Long.valueOf(zzjluVar.zzw()));
                                    this.zzT(obj3, iZzb, iZzU);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                case 68:
                                    zzjlg zzjlgVar4 = (zzjlg) this.zzx(obj3, iZzb, iZzU);
                                    zzjluVar.zzp(zzjlgVar4, this.zzs(iZzU), zzjitVar);
                                    this.zzy(obj3, iZzb, iZzU, zzjlgVar4);
                                    obj2 = obj3;
                                    obj = obj2;
                                    break;
                                default:
                                    if (objZzh == null) {
                                        try {
                                            objZzh = zzjmsVar.zzh(obj3);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th = th;
                                            zzjlkVar = this;
                                            obj2 = obj3;
                                            i = zzjlkVar.zzk;
                                            objZzz = objZzh;
                                            while (i < zzjlkVar.zzl) {
                                                zzjms zzjmsVar4 = zzjmsVar;
                                                objZzz = zzjlkVar.zzz(obj2, zzjlkVar.zzj[i], objZzz, zzjmsVar4, obj2);
                                                i++;
                                                zzjmsVar = zzjmsVar4;
                                            }
                                            zzjms zzjmsVar22222 = zzjmsVar;
                                            if (objZzz != null) {
                                                throw th;
                                            }
                                            zzjmsVar22222.zzi(obj2, objZzz);
                                            throw th;
                                        }
                                    }
                                    if (!zzjmsVar.zzk(objZzh, zzjluVar, 0)) {
                                        objZzz2 = objZzh;
                                        for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                                            zzjms zzjmsVar5 = zzjmsVar;
                                            Object obj4 = obj3;
                                            objZzz2 = this.zzz(obj4, this.zzj[i3], objZzz2, zzjmsVar5, obj3);
                                            obj3 = obj4;
                                            zzjmsVar = zzjmsVar5;
                                        }
                                        obj2 = obj3;
                                        break;
                                    }
                                    obj = obj3;
                                    break;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            obj2 = obj3;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        zzjlkVar = this;
                        obj2 = obj3;
                    }
                } else if (iZzb == Integer.MAX_VALUE) {
                    int i4 = this.zzk;
                    objZzz2 = objZzh;
                    while (i4 < this.zzl) {
                        zzjms zzjmsVar6 = zzjmsVar;
                        zzjlk<T> zzjlkVar2 = this;
                        Object obj5 = obj;
                        objZzz2 = zzjlkVar2.zzz(obj5, this.zzj[i4], objZzz2, zzjmsVar6, obj);
                        zzjmsVar = zzjmsVar6;
                        i4++;
                        obj = obj5;
                        this = zzjlkVar2;
                    }
                    obj2 = obj;
                } else {
                    zzjlkVar = this;
                    Object obj6 = obj;
                    try {
                        if ((!zzjlkVar.zzh ? null : zzjitVar.zzb(zzjlkVar.zzg, iZzb)) != null) {
                            obj3 = obj6;
                            this = zzjlkVar;
                            throw null;
                        }
                        if (objZzh == null) {
                            try {
                                objZzh = zzjmsVar.zzh(obj6);
                            } catch (Throwable th9) {
                                th = th9;
                                obj2 = obj6;
                                i = zzjlkVar.zzk;
                                objZzz = objZzh;
                                while (i < zzjlkVar.zzl) {
                                }
                                zzjms zzjmsVar222222 = zzjmsVar;
                                if (objZzz != null) {
                                }
                            }
                        }
                        try {
                            if (zzjmsVar.zzk(objZzh, zzjluVar, 0)) {
                                obj3 = obj6;
                                this = zzjlkVar;
                                obj = obj3;
                            } else {
                                int i5 = zzjlkVar.zzk;
                                objZzz2 = objZzh;
                                while (i5 < zzjlkVar.zzl) {
                                    zzjms zzjmsVar7 = zzjmsVar;
                                    Object obj7 = obj6;
                                    objZzz2 = zzjlkVar.zzz(obj7, zzjlkVar.zzj[i5], objZzz2, zzjmsVar7, obj6);
                                    zzjmsVar = zzjmsVar7;
                                    i5++;
                                    obj6 = obj7;
                                }
                                obj2 = obj6;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            obj3 = obj6;
                            this = zzjlkVar;
                            th = th;
                            zzjlkVar = this;
                            obj2 = obj3;
                            i = zzjlkVar.zzk;
                            objZzz = objZzh;
                            while (i < zzjlkVar.zzl) {
                            }
                            zzjms zzjmsVar2222222 = zzjmsVar;
                            if (objZzz != null) {
                            }
                        }
                    } catch (Throwable th11) {
                        obj3 = obj6;
                        th = th11;
                        obj2 = obj3;
                        i = zzjlkVar.zzk;
                        objZzz = objZzh;
                        while (i < zzjlkVar.zzl) {
                        }
                        zzjms zzjmsVar22222222 = zzjmsVar;
                        if (objZzz != null) {
                        }
                    }
                }
            } catch (Throwable th12) {
                th = th12;
                zzjlkVar = this;
                obj2 = obj;
            }
        }
        if (objZzz2 == null) {
            zzjmsVar.zzi(obj2, objZzz2);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzi(java.lang.Object r37, byte[] r38, int r39, int r40, int r41, com.google.android.gms.internal.wear_companion.zzjhg r42) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wear_companion.zzjlk.zzi(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.wear_companion.zzjhg):int");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzj(Object obj, byte[] bArr, int i, int i2, zzjhg zzjhgVar) throws IOException {
        zzi(obj, bArr, i, i2, 0, zzjhgVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzk(Object obj) {
        if (zzH(obj)) {
            if (obj instanceof zzjjo) {
                zzjjo zzjjoVar = (zzjjo) obj;
                zzjjoVar.zzat(Integer.MAX_VALUE);
                zzjjoVar.zza = 0;
                zzjjoVar.zzam();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzD = zzD(i);
                int i2 = 1048575 & iZzD;
                int iZzF = zzF(iZzD);
                long j = i2;
                if (iZzF != 9) {
                    if (iZzF != 60 && iZzF != 68) {
                        switch (iZzF) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzjkg) zzjmz.zzn(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzjla) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzS(obj, iArr[i], i)) {
                        zzs(i).zzk(zzb.getObject(obj, j));
                    }
                } else if (zzQ(obj, i)) {
                    zzs(i).zzk(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzj(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzD = zzD(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & iZzD) != 0 && !zzP(obj, i2, i, i3, i11)) {
                return false;
            }
            int iZzF = zzF(iZzD);
            if (iZzF == 9 || iZzF == 17) {
                if (zzP(obj, i2, i, i3, i11) && !zzA(obj, iZzD, zzs(i2))) {
                    return false;
                }
            } else if (iZzF == 27) {
                List list = (List) zzjmz.zzn(obj, iZzD & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzjlz zzjlzVarZzs = zzs(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzjlzVarZzs.zzl(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (iZzF == 60 || iZzF == 68) {
                if (zzS(obj, i8, i2) && !zzA(obj, iZzD, zzs(i2))) {
                    return false;
                }
            } else if (iZzF != 49) {
                if (iZzF != 50) {
                    continue;
                } else {
                    zzjla zzjlaVar = (zzjla) zzjmz.zzn(obj, iZzD & 1048575);
                    if (!zzjlaVar.isEmpty() && ((zzjkz) zzt(i2)).zze().zzc.zza() == zzjng.MESSAGE) {
                        zzjlz zzjlzVarZzb = null;
                        for (Object obj2 : zzjlaVar.values()) {
                            if (zzjlzVarZzb == null) {
                                zzjlzVarZzb = zzjlr.zza().zzb(obj2.getClass());
                            }
                            if (!zzjlzVarZzb.zzl(obj2)) {
                                return false;
                            }
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i3;
        }
        return !this.zzh || ((zzjjk) obj).zzb.zze();
    }
}
