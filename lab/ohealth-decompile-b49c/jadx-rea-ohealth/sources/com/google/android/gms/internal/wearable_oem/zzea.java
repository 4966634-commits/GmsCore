package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzea<T> implements zzei<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzfa.zzq();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzdx zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzet zzl;
    private final zzcf zzm;

    private zzea(int[] iArr, Object[] objArr, int i, int i2, zzdx zzdxVar, boolean z, int[] iArr2, int i3, int i4, zzec zzecVar, zzdk zzdkVar, zzet zzetVar, zzcf zzcfVar, zzds zzdsVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzcfVar != null && (zzdxVar instanceof zzco)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzetVar;
        this.zzm = zzcfVar;
        this.zzg = zzdxVar;
    }

    private static boolean zzA(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzcr) {
            return ((zzcr) obj).zzL();
        }
        return true;
    }

    private static void zzB(Object obj) {
        if (!zzA(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double zzC(Object obj, long j) {
        return ((Double) zzfa.zzn(obj, j)).doubleValue();
    }

    private static float zzD(Object obj, long j) {
        return ((Float) zzfa.zzn(obj, j)).floatValue();
    }

    private static int zzE(Object obj, long j) {
        return ((Integer) zzfa.zzn(obj, j)).intValue();
    }

    private static long zzF(Object obj, long j) {
        return ((Long) zzfa.zzn(obj, j)).longValue();
    }

    private static boolean zzG(Object obj, long j) {
        return ((Boolean) zzfa.zzn(obj, j)).booleanValue();
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzJ(obj, i) == zzJ(obj2, i);
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzJ(obj, i) : (i3 & i4) != 0;
    }

    private final boolean zzJ(Object obj, int i) {
        int iZzy = zzy(i);
        long j = iZzy & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzy >>> 20)) & zzfa.zzd(obj, j)) != 0;
        }
        int iZzx = zzx(i);
        long j2 = iZzx & 1048575;
        switch (zzz(iZzx)) {
            case 0:
                return Double.doubleToRawLongBits(zzfa.zzl(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzfa.zzj(obj, j2)) != 0;
            case 2:
                return zzfa.zzf(obj, j2) != 0;
            case 3:
                return zzfa.zzf(obj, j2) != 0;
            case 4:
                return zzfa.zzd(obj, j2) != 0;
            case 5:
                return zzfa.zzf(obj, j2) != 0;
            case 6:
                return zzfa.zzd(obj, j2) != 0;
            case 7:
                return zzfa.zzh(obj, j2);
            case 8:
                Object objZzn = zzfa.zzn(obj, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzbu) {
                    return !zzbu.zzb.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzfa.zzn(obj, j2) != null;
            case 10:
                return !zzbu.zzb.equals(zzfa.zzn(obj, j2));
            case 11:
                return zzfa.zzd(obj, j2) != 0;
            case 12:
                return zzfa.zzd(obj, j2) != 0;
            case 13:
                return zzfa.zzd(obj, j2) != 0;
            case 14:
                return zzfa.zzf(obj, j2) != 0;
            case 15:
                return zzfa.zzd(obj, j2) != 0;
            case 16:
                return zzfa.zzf(obj, j2) != 0;
            case 17:
                return zzfa.zzn(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzK(Object obj, int i) {
        int iZzy = zzy(i);
        long j = 1048575 & iZzy;
        if (j == 1048575) {
            return;
        }
        zzfa.zze(obj, j, (1 << (iZzy >>> 20)) | zzfa.zzd(obj, j));
    }

    private final boolean zzL(Object obj, int i, int i2) {
        return zzfa.zzd(obj, (long) (zzy(i2) & 1048575)) == i;
    }

    private final void zzM(Object obj, int i, int i2) {
        zzfa.zze(obj, zzy(i2) & 1048575, i);
    }

    private final int zzN(int i, int i2) {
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

    private static final void zzO(int i, Object obj, zzfg zzfgVar) throws IOException {
        if (obj instanceof String) {
            zzfgVar.zzm(i, (String) obj);
        } else {
            zzfgVar.zzn(i, (zzbu) obj);
        }
    }

    public static zzeu zzg(Object obj) {
        zzcr zzcrVar = (zzcr) obj;
        zzeu zzeuVar = zzcrVar.zzc;
        if (zzeuVar != zzeu.zza()) {
            return zzeuVar;
        }
        zzeu zzeuVarZzb = zzeu.zzb();
        zzcrVar.zzc = zzeuVarZzb;
        return zzeuVarZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzea zzl(Class cls, zzdu zzduVar, zzec zzecVar, zzdk zzdkVar, zzet zzetVar, zzcf zzcfVar, zzds zzdsVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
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
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        String str;
        int iObjectFieldOffset;
        char c;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        Field fieldZzm;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldZzm2;
        Object obj2;
        Field fieldZzm3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zzduVar instanceof zzeh)) {
            throw null;
        }
        zzeh zzehVar = (zzeh) zzduVar;
        String strZzd = zzehVar.zzd();
        int length = strZzd.length();
        char c2 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i4 = 0;
            i5 = 0;
            iArr = zza;
            i7 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = strZzd.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = strZzd.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = strZzd.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = strZzd.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = strZzd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = strZzd.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZzd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int i61 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt6;
            i5 = iCharAt9;
            i6 = i61;
            iArr = iArr2;
            i7 = iCharAt3;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzehVar.zze();
        Class<?> cls2 = zzehVar.zzb().getClass();
        int i63 = i5 + i3;
        int i64 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i64];
        int i65 = i5;
        int i66 = i63;
        int i67 = 0;
        int i68 = 0;
        while (i34 < length) {
            int i69 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= c2) {
                int i70 = iCharAt10 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i31 = i71 + 1;
                    cCharAt12 = strZzd.charAt(i71);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i31;
                }
                iCharAt10 = i70 | (cCharAt12 << i72);
                i16 = i31;
            } else {
                i16 = i69;
            }
            int i73 = i16 + 1;
            int iCharAt11 = strZzd.charAt(i16);
            if (iCharAt11 >= c2) {
                int i74 = iCharAt11 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i30 = i75 + 1;
                    cCharAt11 = strZzd.charAt(i75);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i30;
                }
                iCharAt11 = i74 | (cCharAt11 << i76);
                i17 = i30;
            } else {
                i17 = i73;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i77 = iCharAt11 & 255;
            zzeh zzehVar2 = zzehVar;
            int i78 = iCharAt11 & 2048;
            if (i77 >= 51) {
                int i79 = i17 + 1;
                int iCharAt12 = strZzd.charAt(i17);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i29 = i81 + 1;
                        cCharAt10 = strZzd.charAt(i81);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i80 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i81 = i29;
                        c3 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt10 << i82);
                    i26 = i29;
                } else {
                    i26 = i79;
                }
                int i83 = i26;
                int i84 = i77 - 51;
                i18 = length;
                if (i84 == 9 || i84 == 17) {
                    i27 = i6 + 1;
                    int i85 = i68 / 3;
                    objArr[i85 + i85 + 1] = objArrZze[i6];
                } else {
                    if (i84 != 12) {
                        i28 = i78;
                    } else if (zzehVar2.zzc() == 1 || i78 != 0) {
                        i27 = i6 + 1;
                        int i86 = i68 / 3;
                        objArr[i86 + i86 + 1] = objArrZze[i6];
                    } else {
                        i28 = 0;
                    }
                    int i87 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i87];
                    int i88 = i28;
                    if (obj instanceof Field) {
                        fieldZzm2 = zzm(cls2, (String) obj);
                        objArrZze[i87] = fieldZzm2;
                    } else {
                        fieldZzm2 = (Field) obj;
                    }
                    int i89 = i7;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm2);
                    int i90 = i87 + 1;
                    obj2 = objArrZze[i90];
                    i19 = i89;
                    if (obj2 instanceof Field) {
                        fieldZzm3 = zzm(cls2, (String) obj2);
                        objArrZze[i90] = fieldZzm3;
                    } else {
                        fieldZzm3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                    str = strZzd;
                    i22 = i88;
                    i17 = i83;
                    i21 = 0;
                    c = 55296;
                }
                i6 = i27;
                i28 = i78;
                int i872 = iCharAt12 + iCharAt12;
                obj = objArrZze[i872];
                int i882 = i28;
                if (obj instanceof Field) {
                }
                int i892 = i7;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm2);
                int i902 = i872 + 1;
                obj2 = objArrZze[i902];
                i19 = i892;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                str = strZzd;
                i22 = i882;
                i17 = i83;
                i21 = 0;
                c = 55296;
            } else {
                i18 = length;
                i19 = i7;
                int i91 = i6 + 1;
                Field fieldZzm4 = zzm(cls2, (String) objArrZze[i6]);
                if (i77 == 9 || i77 == 17) {
                    i20 = i91;
                    int i92 = i68 / 3;
                    objArr[i92 + i92 + 1] = fieldZzm4.getType();
                } else {
                    if (i77 == 27) {
                        i24 = i91;
                        i25 = 1;
                        i6 += 2;
                    } else if (i77 == 49) {
                        i6 += 2;
                        i24 = i91;
                        i25 = 1;
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (zzehVar2.zzc() == 1 || i78 != 0) {
                            i6 += 2;
                            int i93 = i68 / 3;
                            objArr[i93 + i93 + 1] = objArrZze[i91];
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                            if ((iCharAt11 & 4096) != 0 || i77 > 17) {
                                c = 55296;
                                iObjectFieldOffset2 = 1048575;
                                i21 = 0;
                            } else {
                                int i94 = i17 + 1;
                                int iCharAt13 = str.charAt(i17);
                                if (iCharAt13 >= 55296) {
                                    int i95 = iCharAt13 & 8191;
                                    int i96 = 13;
                                    while (true) {
                                        i23 = i94 + 1;
                                        cCharAt9 = str.charAt(i94);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i95 |= (cCharAt9 & 8191) << i96;
                                        i96 += 13;
                                        i94 = i23;
                                    }
                                    iCharAt13 = i95 | (cCharAt9 << i96);
                                } else {
                                    i23 = i94;
                                }
                                int i97 = i19 + i19 + (iCharAt13 / 32);
                                Object obj3 = objArrZze[i97];
                                if (obj3 instanceof Field) {
                                    fieldZzm = (Field) obj3;
                                } else {
                                    fieldZzm = zzm(cls2, (String) obj3);
                                    objArrZze[i97] = fieldZzm;
                                }
                                int i98 = iCharAt13;
                                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzm);
                                i21 = i98 % 32;
                                i17 = i23;
                                c = 55296;
                                iObjectFieldOffset2 = iObjectFieldOffset3;
                            }
                            if (i77 >= 18 && i77 <= 49) {
                                iArr[i66] = iObjectFieldOffset;
                                i66++;
                            }
                            i22 = i78;
                        } else {
                            str = strZzd;
                            i6 = i91;
                            i78 = 0;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                            if ((iCharAt11 & 4096) != 0) {
                                c = 55296;
                                iObjectFieldOffset2 = 1048575;
                                i21 = 0;
                                if (i77 >= 18) {
                                    iArr[i66] = iObjectFieldOffset;
                                    i66++;
                                }
                                i22 = i78;
                            }
                        }
                    } else if (i77 == 50) {
                        int i99 = i6 + 2;
                        int i100 = i65 + 1;
                        iArr[i65] = i68;
                        int i101 = i68 / 3;
                        int i102 = i101 + i101;
                        objArr[i102] = objArrZze[i91];
                        if (i78 != 0) {
                            objArr[i102 + 1] = objArrZze[i99];
                            i6 += 3;
                            str = strZzd;
                            i65 = i100;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        } else {
                            i6 = i99;
                            i65 = i100;
                            i78 = 0;
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        }
                    } else {
                        i20 = i91;
                    }
                    int i103 = i68 / 3;
                    objArr[i103 + i103 + i25] = objArrZze[i24];
                    str = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                    if ((iCharAt11 & 4096) != 0) {
                    }
                }
                str = strZzd;
                i6 = i20;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                if ((iCharAt11 & 4096) != 0) {
                }
            }
            int i104 = i68 + 1;
            iArr3[i68] = iCharAt10;
            int i105 = i68 + 2;
            iArr3[i104] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i22 != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | iObjectFieldOffset;
            i68 += 3;
            iArr3[i105] = (i21 << 20) | iObjectFieldOffset2;
            i34 = i17;
            strZzd = str;
            c2 = c;
            zzehVar = zzehVar2;
            length = i18;
            i7 = i19;
        }
        return new zzea(iArr3, objArr, i2, i4, zzehVar.zzb(), false, iArr, i5, i63, zzecVar, zzdkVar, zzetVar, zzcfVar, zzdsVar);
    }

    private static Field zzm(Class cls, String str) {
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

    private final void zzn(Object obj, Object obj2, int i) {
        if (zzJ(obj2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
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
            zzei zzeiVarZzp = zzp(i);
            if (!zzJ(obj, i)) {
                if (zzA(object)) {
                    Object objZza = zzeiVarZzp.zza();
                    zzeiVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzK(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzA(object2)) {
                Object objZza2 = zzeiVarZzp.zza();
                zzeiVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzeiVarZzp.zzd(object2, object);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzL(obj2, i2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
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
            zzei zzeiVarZzp = zzp(i);
            if (!zzL(obj, i2, i)) {
                if (zzA(object)) {
                    Object objZza = zzeiVarZzp.zza();
                    zzeiVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzM(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzA(object2)) {
                Object objZza2 = zzeiVarZzp.zza();
                zzeiVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzeiVarZzp.zzd(object2, object);
        }
    }

    private final zzei zzp(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzei zzeiVar = (zzei) objArr[i3];
        if (zzeiVar != null) {
            return zzeiVar;
        }
        zzei zzeiVarZzb = zzef.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzeiVarZzb;
        return zzeiVarZzb;
    }

    private final Object zzq(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzcw zzr(int i) {
        int i2 = i / 3;
        return (zzcw) this.zzd[i2 + i2 + 1];
    }

    private final Object zzs(Object obj, int i) {
        zzei zzeiVarZzp = zzp(i);
        int iZzx = zzx(i) & 1048575;
        if (!zzJ(obj, i)) {
            return zzeiVarZzp.zza();
        }
        Object object = zzb.getObject(obj, iZzx);
        if (zzA(object)) {
            return object;
        }
        Object objZza = zzeiVarZzp.zza();
        if (object != null) {
            zzeiVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzt(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzx(i) & 1048575, obj2);
        zzK(obj, i);
    }

    private final Object zzu(Object obj, int i, int i2) {
        zzei zzeiVarZzp = zzp(i2);
        if (!zzL(obj, i, i2)) {
            return zzeiVarZzp.zza();
        }
        Object object = zzb.getObject(obj, zzx(i2) & 1048575);
        if (zzA(object)) {
            return object;
        }
        Object objZza = zzeiVarZzp.zza();
        if (object != null) {
            zzeiVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzv(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzx(i2) & 1048575, obj2);
        zzM(obj, i, i2);
    }

    private static boolean zzw(Object obj, int i, zzei zzeiVar) {
        return zzeiVar.zzk(zzfa.zzn(obj, i & 1048575));
    }

    private final int zzx(int i) {
        return this.zzc[i + 1];
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private static int zzz(int i) {
        return (i >>> 20) & 255;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final Object zza() {
        return ((zzcr) this.zzg).zzN();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzC;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzx = zzx(i);
            long j = iZzx & 1048575;
            switch (zzz(iZzx)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzfa.zzl(obj, j)) != Double.doubleToLongBits(zzfa.zzl(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzfa.zzj(obj, j)) != Float.floatToIntBits(zzfa.zzj(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzfa.zzf(obj, j) != zzfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzfa.zzf(obj, j) != zzfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzfa.zzd(obj, j) != zzfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzfa.zzf(obj, j) != zzfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzfa.zzd(obj, j) != zzfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzfa.zzh(obj, j) != zzfa.zzh(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzfa.zzd(obj, j) != zzfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzfa.zzd(obj, j) != zzfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzfa.zzd(obj, j) != zzfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzfa.zzf(obj, j) != zzfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzfa.zzd(obj, j) != zzfa.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzfa.zzf(obj, j) != zzfa.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j))) {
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
                    zZzC = zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j));
                    break;
                case 50:
                    zZzC = zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j));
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
                    long jZzy = zzy(i) & 1048575;
                    if (zzfa.zzd(obj, jZzy) != zzfa.zzd(obj2, jZzy) || !zzek.zzC(zzfa.zzn(obj, j), zzfa.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzC) {
                return false;
            }
        }
        if (!((zzcr) obj).zzc.equals(((zzcr) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzco) obj).zzb.equals(((zzco) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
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
                int iHashCode = (i4 * 53) + ((zzcr) obj).zzc.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzco) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzx = zzx(i3);
            int i5 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzz) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzfa.zzl(obj, j));
                    byte[] bArr = zzdb.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzfa.zzj(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzfa.zzf(obj, j);
                    byte[] bArr2 = zzdb.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzfa.zzf(obj, j);
                    byte[] bArr3 = zzdb.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzfa.zzf(obj, j);
                    byte[] bArr4 = zzdb.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzdb.zzb(zzfa.zzh(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzfa.zzn(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzn = zzfa.zzn(obj, j);
                    if (objZzn != null) {
                        iHashCode2 = objZzn.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzfa.zzf(obj, j);
                    byte[] bArr5 = zzdb.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzfa.zzf(obj, j);
                    byte[] bArr6 = zzdb.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzn2 = zzfa.zzn(obj, j);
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
                    iFloatToIntBits = zzfa.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzfa.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzC(obj, j));
                        byte[] bArr7 = zzdb.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 52:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzD(obj, j));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 53:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr8 = zzdb.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 54:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr9 = zzdb.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 55:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 56:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr10 = zzdb.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 57:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 58:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzdb.zzb(zzG(obj, j));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 59:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzfa.zzn(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 60:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzfa.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 61:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzfa.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 62:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 63:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 64:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 65:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr11 = zzdb.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 66:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzE(obj, j);
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 67:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        jDoubleToLongBits = zzF(obj, j);
                        byte[] bArr12 = zzdb.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                        break;
                    }
                case 68:
                    if (!zzL(obj, i6, i3)) {
                        break;
                    } else {
                        i = i4 * 53;
                        iFloatToIntBits = zzfa.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                        break;
                    }
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final void zzd(Object obj, Object obj2) {
        zzB(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzek.zzE(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzek.zzD(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzx = zzx(i);
            int i2 = 1048575 & iZzx;
            int iZzz = zzz(iZzx);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzz) {
                case 0:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzm(obj, j, zzfa.zzl(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 1:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzk(obj, j, zzfa.zzj(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 2:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzg(obj, j, zzfa.zzf(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 3:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzg(obj, j, zzfa.zzf(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 4:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zze(obj, j, zzfa.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 5:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzg(obj, j, zzfa.zzf(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 6:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zze(obj, j, zzfa.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 7:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzi(obj, j, zzfa.zzh(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 8:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzo(obj, j, zzfa.zzn(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 9:
                    zzn(obj, obj2, i);
                    break;
                case 10:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzo(obj, j, zzfa.zzn(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 11:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zze(obj, j, zzfa.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 12:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zze(obj, j, zzfa.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 13:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zze(obj, j, zzfa.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 14:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzg(obj, j, zzfa.zzf(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 15:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zze(obj, j, zzfa.zzd(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 16:
                    if (!zzJ(obj2, i)) {
                        break;
                    } else {
                        zzfa.zzg(obj, j, zzfa.zzf(obj2, j));
                        zzK(obj, i);
                        break;
                    }
                case 17:
                    zzn(obj, obj2, i);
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
                    zzda zzdaVarZzg = (zzda) zzfa.zzn(obj, j);
                    zzda zzdaVar = (zzda) zzfa.zzn(obj2, j);
                    int size = zzdaVarZzg.size();
                    int size2 = zzdaVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzdaVarZzg.zza()) {
                            zzdaVarZzg = zzdaVarZzg.zzg(size2 + size);
                        }
                        zzdaVarZzg.addAll(zzdaVar);
                    }
                    if (size > 0) {
                        zzdaVar = zzdaVarZzg;
                    }
                    zzfa.zzo(obj, j, zzdaVar);
                    break;
                case 50:
                    int i4 = zzek.zza;
                    zzfa.zzo(obj, j, zzds.zza(zzfa.zzn(obj, j), zzfa.zzn(obj2, j)));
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
                    if (!zzL(obj2, i3, i)) {
                        break;
                    } else {
                        zzfa.zzo(obj, j, zzfa.zzn(obj2, j));
                        zzM(obj, i3, i);
                        break;
                    }
                case 60:
                    zzo(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzL(obj2, i3, i)) {
                        break;
                    } else {
                        zzfa.zzo(obj, j, zzfa.zzn(obj2, j));
                        zzM(obj, i3, i);
                        break;
                    }
                case 68:
                    zzo(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04b5 A[PHI: r17
  0x04b5: PHI (r17v35 int) = (r17v28 int), (r17v36 int) binds: [B:216:0x058e, B:182:0x04b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.wearable_oem.zzei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zze(Object obj) {
        int i;
        int i2;
        int iZzv;
        int iZzv2;
        int iZzw;
        int iZzv3;
        int iZzv4;
        int iZzv5;
        int iZzc;
        int iZzv6;
        int iZzz;
        int size;
        int iZzp;
        int iZzv7;
        int iZzo;
        int iZzv8;
        int iZzJ;
        int iZzv9;
        int iZzv10;
        int iZzx;
        int iZzv11;
        int iZzv12;
        int iZzA;
        int iZzv13;
        int iZzv14;
        int iZzv15;
        int iZzw2;
        int iZzv16;
        int iZzv17;
        int iZzc2;
        int iZzv18;
        zzea<T> zzeaVar = this;
        Object obj2 = obj;
        int i3 = 1;
        Unsafe unsafe = zzb;
        int i4 = 0;
        int i5 = 0;
        int iZzv19 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = zzeaVar.zzc;
            if (i4 >= iArr.length) {
                int iZzi = iZzv19 + ((zzcr) obj).zzc.zzi();
                if (!zzeaVar.zzh) {
                    return iZzi;
                }
                zzep zzepVar = ((zzco) obj).zzb.zza;
                int iZzc3 = zzepVar.zzc();
                int iZzg = 0;
                for (int i7 = 0; i7 < iZzc3; i7++) {
                    Map.Entry entryZzd = zzepVar.zzd(i7);
                    iZzg += zzcj.zzg((zzci) ((zzem) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zzepVar.zze()) {
                    iZzg += zzcj.zzg((zzci) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzg;
            }
            int iZzx2 = zzeaVar.zzx(i4);
            int iZzz2 = zzz(iZzx2);
            int i8 = iArr[i4];
            int i9 = iArr[i4 + 2];
            int i10 = i9 & 1048575;
            if (iZzz2 <= 17) {
                if (i10 != i6) {
                    i5 = i10 == 1048575 ? 0 : unsafe.getInt(obj2, i10);
                    i6 = i10;
                }
                i = i3 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iZzx2 & 1048575;
            if (iZzz2 >= zzck.zzJ.zza()) {
                zzck.zzW.zza();
            }
            long j = i11;
            switch (iZzz2) {
                case 0:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv19 += zzbz.zzv(i8 << 3) + 8;
                    }
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 1:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv = zzbz.zzv(i8 << 3);
                        iZzv4 = iZzv + 4;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 2:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzw(j2);
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 3:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzw(j3);
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 4:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzw(j4);
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 5:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv3 = zzbz.zzv(i8 << 3);
                        iZzv4 = iZzv3 + 8;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 6:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv = zzbz.zzv(i8 << 3);
                        iZzv4 = iZzv + 4;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 7:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv4 = zzbz.zzv(i8 << 3) + 1;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 8:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzbu) {
                            iZzv5 = zzbz.zzv(i12);
                            iZzc = ((zzbu) object).zzc();
                            iZzv6 = zzbz.zzv(iZzc);
                            iZzv4 = iZzv5 + iZzv6 + iZzc;
                            iZzv19 += iZzv4;
                        } else {
                            iZzv2 = zzbz.zzv(i12);
                            iZzw = zzbz.zzx((String) object);
                            iZzv4 = iZzv2 + iZzw;
                            iZzv19 += iZzv4;
                        }
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 9:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzz = zzek.zzz(i8, unsafe.getObject(obj2, j), zzeaVar.zzp(i4));
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 10:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        zzbu zzbuVar = (zzbu) unsafe.getObject(obj2, j);
                        iZzv5 = zzbz.zzv(i8 << 3);
                        iZzc = zzbuVar.zzc();
                        iZzv6 = zzbz.zzv(iZzc);
                        iZzv4 = iZzv5 + iZzv6 + iZzc;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 11:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        int i13 = unsafe.getInt(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzv(i13);
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 12:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzw(j5);
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 13:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv = zzbz.zzv(i8 << 3);
                        iZzv4 = iZzv + 4;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 14:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzv3 = zzbz.zzv(i8 << 3);
                        iZzv4 = iZzv3 + 8;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 15:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        int i14 = unsafe.getInt(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzv((i14 >> 31) ^ (i14 + i14));
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 16:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        iZzv2 = zzbz.zzv(i8 << 3);
                        iZzw = zzbz.zzw((j6 >> 63) ^ (j6 + j6));
                        iZzv4 = iZzv2 + iZzw;
                        iZzv19 += iZzv4;
                    }
                    zzeaVar = this;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 17:
                    i2 = i3;
                    if (zzeaVar.zzI(obj2, i4, i6, i5, i)) {
                        iZzz = zzek.zzA(i8, (zzdx) unsafe.getObject(obj2, j), zzeaVar.zzp(i4));
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 18:
                    i2 = i3;
                    iZzz = zzek.zzy(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 19:
                    i2 = i3;
                    iZzz = zzek.zzw(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 20:
                    i2 = i3;
                    List list = (List) unsafe.getObject(obj2, j);
                    int i15 = zzek.zza;
                    iZzo = list.size() == 0 ? 0 : zzek.zzo(list) + (list.size() * zzbz.zzv(i8 << 3));
                    iZzv19 += iZzo;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 21:
                    i2 = i3;
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i16 = zzek.zza;
                    size = list2.size();
                    if (size != 0) {
                        iZzp = zzek.zzp(list2);
                        iZzv7 = zzbz.zzv(i8 << 3);
                        iZzz = iZzp + (size * iZzv7);
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 22:
                    i2 = i3;
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzek.zza;
                    size = list3.size();
                    if (size != 0) {
                        iZzp = zzek.zzs(list3);
                        iZzv7 = zzbz.zzv(i8 << 3);
                        iZzz = iZzp + (size * iZzv7);
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 23:
                    i2 = i3;
                    iZzz = zzek.zzy(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 24:
                    i2 = i3;
                    iZzz = zzek.zzw(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 25:
                    i2 = i3;
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i18 = zzek.zza;
                    int size2 = list4.size();
                    iZzz = size2 == 0 ? 0 : size2 * (zzbz.zzv(i8 << 3) + 1);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 26:
                    i2 = i3;
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i19 = zzek.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iZzo = zzbz.zzv(i8 << 3) * size3;
                        if (list5 instanceof zzdj) {
                            zzdj zzdjVar = (zzdj) list5;
                            for (int i20 = 0; i20 < size3; i20++) {
                                Object objZzc = zzdjVar.zzc();
                                if (objZzc instanceof zzbu) {
                                    int iZzc4 = ((zzbu) objZzc).zzc();
                                    iZzo += zzbz.zzv(iZzc4) + iZzc4;
                                } else {
                                    iZzo += zzbz.zzx((String) objZzc);
                                }
                            }
                        } else {
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object obj3 = list5.get(i21);
                                if (obj3 instanceof zzbu) {
                                    int iZzc5 = ((zzbu) obj3).zzc();
                                    iZzo += zzbz.zzv(iZzc5) + iZzc5;
                                } else {
                                    iZzo += zzbz.zzx((String) obj3);
                                }
                            }
                        }
                    }
                    iZzv19 += iZzo;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                    break;
                case 27:
                    i2 = i3;
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzei zzeiVarZzp = zzeaVar.zzp(i4);
                    int i22 = zzek.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzv8 = 0;
                    } else {
                        iZzv8 = zzbz.zzv(i8 << 3) * size4;
                        for (int i23 = 0; i23 < size4; i23++) {
                            Object obj4 = list6.get(i23);
                            if (obj4 instanceof zzdi) {
                                iZzJ = ((zzdi) obj4).zzb();
                                iZzv9 = zzbz.zzv(iZzJ);
                            } else {
                                iZzJ = ((zzbh) obj4).zzJ(zzeiVarZzp);
                                iZzv9 = zzbz.zzv(iZzJ);
                            }
                            iZzv8 += iZzv9 + iZzJ;
                        }
                    }
                    iZzv19 += iZzv8;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 28:
                    i2 = i3;
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i24 = zzek.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzv10 = 0;
                    } else {
                        iZzv10 = size5 * zzbz.zzv(i8 << 3);
                        for (int i25 = 0; i25 < list7.size(); i25++) {
                            int iZzc6 = ((zzbu) list7.get(i25)).zzc();
                            iZzv10 += zzbz.zzv(iZzc6) + iZzc6;
                        }
                    }
                    iZzv19 += iZzv10;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 29:
                    i2 = i3;
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i26 = zzek.zza;
                    size = list8.size();
                    if (size != 0) {
                        iZzp = zzek.zzt(list8);
                        iZzv7 = zzbz.zzv(i8 << 3);
                        iZzz = iZzp + (size * iZzv7);
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 30:
                    i2 = i3;
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzek.zza;
                    size = list9.size();
                    if (size != 0) {
                        iZzp = zzek.zzr(list9);
                        iZzv7 = zzbz.zzv(i8 << 3);
                        iZzz = iZzp + (size * iZzv7);
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 31:
                    i2 = i3;
                    iZzz = zzek.zzw(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 32:
                    i2 = i3;
                    iZzz = zzek.zzy(i8, (List) unsafe.getObject(obj2, j), false);
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 33:
                    i2 = i3;
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzek.zza;
                    size = list10.size();
                    if (size != 0) {
                        iZzp = zzek.zzu(list10);
                        iZzv7 = zzbz.zzv(i8 << 3);
                        iZzz = iZzp + (size * iZzv7);
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 34:
                    i2 = i3;
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i29 = zzek.zza;
                    size = list11.size();
                    if (size != 0) {
                        iZzp = zzek.zzq(list11);
                        iZzv7 = zzbz.zzv(i8 << 3);
                        iZzz = iZzp + (size * iZzv7);
                        iZzv19 += iZzz;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                    iZzv19 += iZzz;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 35:
                    i2 = i3;
                    iZzx = zzek.zzx((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 36:
                    i2 = i3;
                    iZzx = zzek.zzv((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 37:
                    i2 = i3;
                    iZzx = zzek.zzo((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 38:
                    i2 = i3;
                    iZzx = zzek.zzp((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 39:
                    i2 = i3;
                    iZzx = zzek.zzs((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 40:
                    i2 = i3;
                    iZzx = zzek.zzx((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 41:
                    i2 = i3;
                    iZzx = zzek.zzv((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 42:
                    i2 = i3;
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i30 = zzek.zza;
                    iZzx = list12.size();
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 43:
                    i2 = i3;
                    iZzx = zzek.zzt((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 44:
                    i2 = i3;
                    iZzx = zzek.zzr((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 45:
                    i2 = i3;
                    iZzx = zzek.zzv((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 46:
                    i2 = i3;
                    iZzx = zzek.zzx((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 47:
                    i2 = i3;
                    iZzx = zzek.zzu((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 48:
                    i2 = i3;
                    iZzx = zzek.zzq((List) unsafe.getObject(obj2, j));
                    if (iZzx > 0) {
                        iZzv11 = zzbz.zzv(i8 << 3);
                        iZzv12 = zzbz.zzv(iZzx);
                        iZzv10 = iZzv11 + iZzv12 + iZzx;
                        iZzv19 += iZzv10;
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    } else {
                        i4 += 3;
                        obj2 = obj;
                        i3 = i2;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzei zzeiVarZzp2 = zzeaVar.zzp(i4);
                    int i31 = zzek.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZzA = 0;
                    } else {
                        int i32 = 0;
                        iZzA = 0;
                        while (i32 < size6) {
                            iZzA += zzek.zzA(i8, (zzdx) list13.get(i32), zzeiVarZzp2);
                            i32++;
                            i3 = i3;
                        }
                    }
                    i2 = i3;
                    iZzv19 += iZzA;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 50:
                    zzdr zzdrVar = (zzdr) unsafe.getObject(obj2, j);
                    if (!zzdrVar.isEmpty()) {
                        Iterator it = zzdrVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 51:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv13 = zzbz.zzv(i8 << 3);
                        iZzv16 = iZzv13 + 8;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 52:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv14 = zzbz.zzv(i8 << 3);
                        iZzv16 = iZzv14 + 4;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 53:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        long jZzF = zzF(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzw(jZzF);
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 54:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        long jZzF2 = zzF(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzw(jZzF2);
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 55:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        long jZzE = zzE(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzw(jZzE);
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 56:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv13 = zzbz.zzv(i8 << 3);
                        iZzv16 = iZzv13 + 8;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 57:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv14 = zzbz.zzv(i8 << 3);
                        iZzv16 = iZzv14 + 4;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 58:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv16 = zzbz.zzv(i8 << 3) + i3;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 59:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        int i33 = i8 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzbu) {
                            iZzv17 = zzbz.zzv(i33);
                            iZzc2 = ((zzbu) object2).zzc();
                            iZzv18 = zzbz.zzv(iZzc2);
                            iZzv16 = iZzv17 + iZzv18 + iZzc2;
                            iZzv19 += iZzv16;
                        } else {
                            iZzv15 = zzbz.zzv(i33);
                            iZzw2 = zzbz.zzx((String) object2);
                            iZzv16 = iZzv15 + iZzw2;
                            iZzv19 += iZzv16;
                        }
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 60:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv16 = zzek.zzz(i8, unsafe.getObject(obj2, j), zzeaVar.zzp(i4));
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 61:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        zzbu zzbuVar2 = (zzbu) unsafe.getObject(obj2, j);
                        iZzv17 = zzbz.zzv(i8 << 3);
                        iZzc2 = zzbuVar2.zzc();
                        iZzv18 = zzbz.zzv(iZzc2);
                        iZzv16 = iZzv17 + iZzv18 + iZzc2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 62:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        int iZzE = zzE(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzv(iZzE);
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 63:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        long jZzE2 = zzE(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzw(jZzE2);
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 64:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv14 = zzbz.zzv(i8 << 3);
                        iZzv16 = iZzv14 + 4;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 65:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv13 = zzbz.zzv(i8 << 3);
                        iZzv16 = iZzv13 + 8;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 66:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        int iZzE2 = zzE(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzv((iZzE2 >> 31) ^ (iZzE2 + iZzE2));
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 67:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        long jZzF3 = zzF(obj2, j);
                        iZzv15 = zzbz.zzv(i8 << 3);
                        iZzw2 = zzbz.zzw((jZzF3 >> 63) ^ (jZzF3 + jZzF3));
                        iZzv16 = iZzv15 + iZzw2;
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                case 68:
                    if (zzeaVar.zzL(obj2, i8, i4)) {
                        iZzv16 = zzek.zzA(i8, (zzdx) unsafe.getObject(obj2, j), zzeaVar.zzp(i4));
                        iZzv19 += iZzv16;
                    }
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
                default:
                    i2 = i3;
                    i4 += 3;
                    obj2 = obj;
                    i3 = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    @Override // com.google.android.gms.internal.wearable_oem.zzei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(Object obj, zzfg zzfgVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        zzea<T> zzeaVar = this;
        if (zzeaVar.zzh) {
            zzcj zzcjVar = ((zzco) obj).zzb;
            entry = !zzcjVar.zza.isEmpty() ? (Map.Entry) zzcjVar.zzc().next() : null;
        }
        int[] iArr = zzeaVar.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < iArr.length) {
            int iZzx = zzeaVar.zzx(i5);
            int iZzz = zzz(iZzx);
            int i7 = iArr[i5];
            if (iZzz <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                int i10 = 1 << (i8 >>> 20);
                i = iZzx;
                i2 = i10;
            } else {
                i = iZzx;
                i2 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = i & i3;
            switch (iZzz) {
                case 0:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzf(i7, zzfa.zzl(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 1:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zze(i7, zzfa.zzj(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 2:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzc(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 3:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzh(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 4:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzi(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 5:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzj(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 6:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzk(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 7:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzl(i7, zzfa.zzh(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 8:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzO(i7, unsafe.getObject(obj, j), zzfgVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 9:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzr(i7, unsafe.getObject(obj, j), zzeaVar.zzp(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 10:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzn(i7, (zzbu) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 11:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzo(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 12:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzg(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 13:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzb(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 14:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzd(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 15:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzp(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 16:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzq(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 17:
                    if (zzeaVar.zzI(obj, i5, i4, i6, i2)) {
                        zzfgVar.zzs(i7, unsafe.getObject(obj, j), zzeaVar.zzp(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 18:
                    zzek.zza(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 19:
                    zzek.zzb(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 20:
                    zzek.zzc(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 21:
                    zzek.zzd(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 22:
                    zzek.zzh(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 23:
                    zzek.zzf(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 24:
                    zzek.zzk(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 25:
                    zzek.zzn(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 26:
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzek.zza;
                    if (list != null && !list.isEmpty()) {
                        zzfgVar.zzF(i11, list);
                        break;
                    }
                    break;
                case 27:
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzei zzeiVarZzp = zzeaVar.zzp(i5);
                    int i14 = zzek.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzca) zzfgVar).zzr(i13, list2.get(i15), zzeiVarZzp);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i16 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zzek.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzfgVar.zzG(i16, list3);
                        break;
                    }
                    break;
                case 29:
                    zzek.zzi(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 30:
                    zzek.zzm(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 31:
                    zzek.zzl(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 32:
                    zzek.zzg(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 33:
                    zzek.zzj(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 34:
                    zzek.zze(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzeaVar = this;
                case 35:
                    zzek.zza(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 36:
                    zzek.zzb(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 37:
                    zzek.zzc(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 38:
                    zzek.zzd(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 39:
                    zzek.zzh(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 40:
                    zzek.zzf(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 41:
                    zzek.zzk(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 42:
                    zzek.zzn(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 43:
                    zzek.zzi(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 44:
                    zzek.zzm(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 45:
                    zzek.zzl(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 46:
                    zzek.zzg(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 47:
                    zzek.zzj(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 48:
                    zzek.zze(iArr[i5], (List) unsafe.getObject(obj, j), zzfgVar, true);
                    break;
                case 49:
                    int i18 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzei zzeiVarZzp2 = zzeaVar.zzp(i5);
                    int i19 = zzek.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzca) zzfgVar).zzs(i18, list4.get(i20), zzeiVarZzp2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzf(i7, zzC(obj, j));
                        break;
                    }
                    break;
                case 52:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zze(i7, zzD(obj, j));
                        break;
                    }
                    break;
                case 53:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzc(i7, zzF(obj, j));
                        break;
                    }
                    break;
                case 54:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzh(i7, zzF(obj, j));
                        break;
                    }
                    break;
                case 55:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzi(i7, zzE(obj, j));
                        break;
                    }
                    break;
                case 56:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzj(i7, zzF(obj, j));
                        break;
                    }
                    break;
                case 57:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzk(i7, zzE(obj, j));
                        break;
                    }
                    break;
                case 58:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzl(i7, zzG(obj, j));
                        break;
                    }
                    break;
                case 59:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzO(i7, unsafe.getObject(obj, j), zzfgVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzr(i7, unsafe.getObject(obj, j), zzeaVar.zzp(i5));
                        break;
                    }
                    break;
                case 61:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzn(i7, (zzbu) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 62:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzo(i7, zzE(obj, j));
                        break;
                    }
                    break;
                case 63:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzg(i7, zzE(obj, j));
                        break;
                    }
                    break;
                case 64:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzb(i7, zzE(obj, j));
                        break;
                    }
                    break;
                case 65:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzd(i7, zzF(obj, j));
                        break;
                    }
                    break;
                case 66:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzp(i7, zzE(obj, j));
                        break;
                    }
                    break;
                case 67:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzq(i7, zzF(obj, j));
                        break;
                    }
                    break;
                case 68:
                    if (zzeaVar.zzL(obj, i7, i5)) {
                        zzfgVar.zzs(i7, unsafe.getObject(obj, j), zzeaVar.zzp(i5));
                        break;
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            zzeaVar = this;
        }
        if (entry != null) {
            throw null;
        }
        ((zzcr) obj).zzc.zzg(zzfgVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:580:0x0fd9, code lost:
    
        r1 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x103a, code lost:
    
        if (r1 == r11) goto L596;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x103c, code lost:
    
        r10.putInt(r13, r1, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x1040, code lost:
    
        r1 = r0.zzj;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x1044, code lost:
    
        if (r1 >= r0.zzk) goto L711;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x1046, code lost:
    
        r3 = r0.zzi;
        r5 = r0.zzc;
        r3 = r3[r1];
        r5 = r5[r3];
        r5 = com.google.android.gms.internal.wearable_oem.zzfa.zzn(r13, r0.zzx(r3) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x105c, code lost:
    
        if (r5 != null) goto L602;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x1065, code lost:
    
        if (r0.zzr(r3) != null) goto L712;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x1068, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x106b, code lost:
    
        r5 = (com.google.android.gms.internal.wearable_oem.zzdr) r5;
        r0 = (com.google.android.gms.internal.wearable_oem.zzdq) r0.zzq(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x1073, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x1076, code lost:
    
        if (r8 != 0) goto L614;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x1078, code lost:
    
        if (r7 != r4) goto L612;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x1080, code lost:
    
        throw new com.google.android.gms.internal.wearable_oem.zzdd("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x1081, code lost:
    
        if (r7 > r4) goto L617;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x1083, code lost:
    
        if (r2 != r8) goto L617;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x1085, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x108b, code lost:
    
        throw new com.google.android.gms.internal.wearable_oem.zzdd("Failed to parse the message.");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0cad A[PHI: r7 r8 r10 r11 r12 r18 r22 r30 r31
  0x0cad: PHI (r7v111 byte[]) = (r7v68 byte[]), (r7v69 byte[]), (r7v70 byte[]), (r7v84 byte[]), (r7v88 byte[]), (r7v104 byte[]), (r7v114 byte[]) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r8v96 int) = (r8v69 int), (r8v70 int), (r8v71 int), (r8v83 int), (r8v88 int), (r8v92 int), (r8v99 int) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r10v82 int) = (r10v40 int), (r10v41 int), (r10v42 int), (r10v49 int), (r10v56 int), (r10v72 int), (r10v85 int) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r11v66 com.google.android.gms.internal.wearable_oem.zzbk) = 
  (r11v39 com.google.android.gms.internal.wearable_oem.zzbk)
  (r11v40 com.google.android.gms.internal.wearable_oem.zzbk)
  (r11v41 com.google.android.gms.internal.wearable_oem.zzbk)
  (r11v48 com.google.android.gms.internal.wearable_oem.zzbk)
  (r11v53 com.google.android.gms.internal.wearable_oem.zzbk)
  (r11v60 com.google.android.gms.internal.wearable_oem.zzbk)
  (r11v69 com.google.android.gms.internal.wearable_oem.zzbk)
 binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r12v97 int) = (r12v68 int), (r12v69 int), (r12v70 int), (r12v77 int), (r12v84 int), (r12v90 int), (r12v101 int) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r18v59 int) = (r18v25 int), (r18v26 int), (r18v27 int), (r18v34 int), (r18v44 int), (r18v50 int), (r18v62 int) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r22v45 int) = (r22v18 int), (r22v19 int), (r22v20 int), (r22v27 int), (r22v32 int), (r22v38 int), (r22v47 int) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r30v32 sun.misc.Unsafe) = 
  (r30v3 sun.misc.Unsafe)
  (r30v4 sun.misc.Unsafe)
  (r30v5 sun.misc.Unsafe)
  (r30v12 sun.misc.Unsafe)
  (r30v17 sun.misc.Unsafe)
  (r30v23 sun.misc.Unsafe)
  (r30v34 sun.misc.Unsafe)
 binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]
  0x0cad: PHI (r31v38 int) = (r31v10 int), (r31v11 int), (r31v12 int), (r31v19 int), (r31v24 int), (r31v34 int), (r31v40 int) binds: [B:473:0x0c81, B:453:0x0c05, B:433:0x0b90, B:350:0x09bb, B:293:0x089a, B:218:0x0702, B:196:0x066d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0cb0  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0fab A[PHI: r5 r10 r11 r14 r17 r18
  0x0fab: PHI (r5v173 com.google.android.gms.internal.wearable_oem.zzbk) = 
  (r5v143 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v144 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v145 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v146 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v147 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v148 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v150 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v153 com.google.android.gms.internal.wearable_oem.zzbk)
  (r5v174 com.google.android.gms.internal.wearable_oem.zzbk)
 binds: [B:571:0x0f94, B:568:0x0f70, B:565:0x0f50, B:562:0x0f30, B:559:0x0f10, B:556:0x0eef, B:547:0x0eb6, B:532:0x0e66, B:499:0x0d56] A[DONT_GENERATE, DONT_INLINE]
  0x0fab: PHI (r10v111 sun.misc.Unsafe) = 
  (r10v88 sun.misc.Unsafe)
  (r10v89 sun.misc.Unsafe)
  (r10v90 sun.misc.Unsafe)
  (r10v91 sun.misc.Unsafe)
  (r10v92 sun.misc.Unsafe)
  (r10v93 sun.misc.Unsafe)
  (r10v95 sun.misc.Unsafe)
  (r10v97 sun.misc.Unsafe)
  (r10v112 sun.misc.Unsafe)
 binds: [B:571:0x0f94, B:568:0x0f70, B:565:0x0f50, B:562:0x0f30, B:559:0x0f10, B:556:0x0eef, B:547:0x0eb6, B:532:0x0e66, B:499:0x0d56] A[DONT_GENERATE, DONT_INLINE]
  0x0fab: PHI (r11v95 int) = 
  (r11v72 int)
  (r11v73 int)
  (r11v74 int)
  (r11v75 int)
  (r11v76 int)
  (r11v77 int)
  (r11v79 int)
  (r11v81 int)
  (r11v96 int)
 binds: [B:571:0x0f94, B:568:0x0f70, B:565:0x0f50, B:562:0x0f30, B:559:0x0f10, B:556:0x0eef, B:547:0x0eb6, B:532:0x0e66, B:499:0x0d56] A[DONT_GENERATE, DONT_INLINE]
  0x0fab: PHI (r14v59 int) = 
  (r14v45 int)
  (r14v46 int)
  (r14v47 int)
  (r14v48 int)
  (r14v49 int)
  (r14v50 int)
  (r14v52 int)
  (r14v54 int)
  (r14v60 int)
 binds: [B:571:0x0f94, B:568:0x0f70, B:565:0x0f50, B:562:0x0f30, B:559:0x0f10, B:556:0x0eef, B:547:0x0eb6, B:532:0x0e66, B:499:0x0d56] A[DONT_GENERATE, DONT_INLINE]
  0x0fab: PHI (r17v36 int) = 
  (r17v15 int)
  (r17v16 int)
  (r17v17 int)
  (r17v18 int)
  (r17v19 int)
  (r17v20 int)
  (r17v22 int)
  (r17v24 int)
  (r17v37 int)
 binds: [B:571:0x0f94, B:568:0x0f70, B:565:0x0f50, B:562:0x0f30, B:559:0x0f10, B:556:0x0eef, B:547:0x0eb6, B:532:0x0e66, B:499:0x0d56] A[DONT_GENERATE, DONT_INLINE]
  0x0fab: PHI (r18v90 int) = 
  (r18v65 int)
  (r18v66 int)
  (r18v67 int)
  (r18v68 int)
  (r18v69 int)
  (r18v70 int)
  (r18v72 int)
  (r18v75 int)
  (r18v91 int)
 binds: [B:571:0x0f94, B:568:0x0f70, B:565:0x0f50, B:562:0x0f30, B:559:0x0f10, B:556:0x0eef, B:547:0x0eb6, B:532:0x0e66, B:499:0x0d56] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0fae  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0fe1  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x100a  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:675:0x0cce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0fc6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzh(Object obj, byte[] bArr, int i, int i2, int i3, zzbk zzbkVar) throws IOException {
        int i4;
        Unsafe unsafe;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int iZzN;
        byte[] bArr2;
        int i8;
        int i9;
        zzbk zzbkVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzn;
        int i14;
        Unsafe unsafe2;
        Object obj3;
        byte[] bArr3;
        zzbk zzbkVar3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Object obj4;
        int i20;
        zzbk zzbkVar4;
        Unsafe unsafe3;
        byte[] bArr4;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        byte[] bArr5;
        int i27;
        int i28;
        zzbk zzbkVar5;
        zzbk zzbkVar6;
        int iZza;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        zzbk zzbkVar7;
        int i34;
        int i35;
        int i36;
        Unsafe unsafe4;
        int i37;
        int i38;
        zzbk zzbkVar8;
        int iZza2;
        int i39;
        byte[] bArr6;
        int i40;
        zzbk zzbkVar9;
        int iZzl;
        int iZza3;
        int i41;
        byte[] bArr7;
        int i42;
        zzbk zzbkVar10;
        int i43;
        zzda zzdaVar;
        int iZzk;
        int i44;
        int i45;
        int i46;
        zzbk zzbkVar11;
        int i47;
        int iZza4;
        int iZza5;
        int i48;
        int i49;
        int iZzc;
        zzbk zzbkVar12;
        char c;
        int i50;
        int iZza6;
        zzea<T> zzeaVar = this;
        Object obj5 = obj;
        byte[] bArr8 = bArr;
        int i51 = i2;
        zzbk zzbkVar13 = zzbkVar;
        zzB(obj5);
        Unsafe unsafe5 = zzb;
        int i52 = 0;
        int i53 = -1;
        int iZza7 = i;
        int i54 = 0;
        int i55 = 0;
        int i56 = 0;
        int i57 = -1;
        int i58 = 1048575;
        while (true) {
            int i59 = 1;
            int i60 = 2;
            while (iZza7 < i51) {
                int iZzb = iZza7 + 1;
                int i61 = bArr8[iZza7];
                if (i61 < 0) {
                    iZzb = zzbl.zzb(i61, bArr8, iZzb, zzbkVar13);
                    i61 = zzbkVar13.zza;
                }
                i56 = i61;
                int i62 = i56 >>> 3;
                if (i62 > i57) {
                    iZzN = (i62 < zzeaVar.zze || i62 > zzeaVar.zzf) ? i53 : zzeaVar.zzN(i62, i54 / 3);
                    if (iZzN != i53) {
                        bArr2 = bArr8;
                        i8 = iZzb;
                        i9 = i62;
                        i4 = i3;
                        unsafe = unsafe5;
                        zzbkVar2 = zzbkVar13;
                        i5 = i58;
                        i54 = i52;
                        i10 = i54;
                        i11 = i53;
                        i12 = i56;
                        i13 = 1048575;
                        obj2 = obj5;
                    } else {
                        int i63 = i56 & 7;
                        i11 = i53;
                        int[] iArr = zzeaVar.zzc;
                        int i64 = iArr[iZzN + 1];
                        int iZzz = zzz(i64);
                        long j = i64 & 1048575;
                        if (iZzz <= 17) {
                            int i65 = iArr[iZzN + 2];
                            int i66 = i59 << (i65 >>> 20);
                            int i67 = i65 & 1048575;
                            int i68 = iZzb;
                            if (i67 != i58) {
                                if (i58 != 1048575) {
                                    unsafe5.putInt(obj5, i58, i55);
                                }
                                i55 = i67 == 1048575 ? 0 : unsafe5.getInt(obj5, i67);
                                i58 = i67;
                            }
                            switch (iZzz) {
                                case 0:
                                    Object obj6 = obj5;
                                    unsafe2 = unsafe5;
                                    obj3 = obj6;
                                    i13 = 1048575;
                                    i9 = i62;
                                    zzbkVar3 = zzbkVar;
                                    i14 = iZzN;
                                    i17 = i68;
                                    bArr3 = bArr;
                                    i15 = i55;
                                    i16 = i58;
                                    if (i63 != i59) {
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        iZza7 = i17 + 8;
                                        zzfa.zzm(obj3, j, Double.longBitsToDouble(zzbl.zze(bArr3, i17)));
                                        obj5 = obj3;
                                        unsafe5 = unsafe2;
                                        i51 = i2;
                                        i55 = i15 | i66;
                                        bArr8 = bArr3;
                                        zzbkVar13 = zzbkVar3;
                                        i57 = i9;
                                        i54 = i14;
                                        i53 = i11;
                                        i58 = i16;
                                        i52 = 0;
                                    }
                                case 1:
                                    Object obj7 = obj5;
                                    unsafe2 = unsafe5;
                                    obj3 = obj7;
                                    i13 = 1048575;
                                    i9 = i62;
                                    zzbkVar3 = zzbkVar;
                                    i14 = iZzN;
                                    i17 = i68;
                                    bArr3 = bArr;
                                    i15 = i55;
                                    i16 = i58;
                                    i18 = 0;
                                    if (i63 != 5) {
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        iZza7 = i17 + 4;
                                        i19 = i15 | i66;
                                        zzfa.zzk(obj3, j, Float.intBitsToFloat(zzbl.zzd(bArr3, i17)));
                                        obj5 = obj3;
                                        unsafe5 = unsafe2;
                                        i51 = i2;
                                        bArr8 = bArr3;
                                        i57 = i9;
                                        i54 = i14;
                                        i53 = i11;
                                        i58 = i16;
                                        i59 = 1;
                                        i60 = 2;
                                        i52 = i18;
                                        i55 = i19;
                                        zzbkVar13 = zzbkVar3;
                                    }
                                case 2:
                                case 3:
                                    i13 = 1048575;
                                    i9 = i62;
                                    zzbkVar3 = zzbkVar;
                                    i14 = iZzN;
                                    i17 = i68;
                                    bArr3 = bArr;
                                    i15 = i55;
                                    i16 = i58;
                                    if (i63 != 0) {
                                        Object obj8 = obj5;
                                        unsafe2 = unsafe5;
                                        obj3 = obj8;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        int iZzc2 = zzbl.zzc(bArr3, i17, zzbkVar3);
                                        unsafe5.putLong(obj5, j, zzbkVar3.zzb);
                                        obj5 = obj5;
                                        unsafe5 = unsafe5;
                                        i29 = 0;
                                        i55 = i15 | i66;
                                        iZza7 = iZzc2;
                                        i54 = i14;
                                        i52 = i29;
                                        i51 = i2;
                                        bArr8 = bArr3;
                                        zzbkVar13 = zzbkVar3;
                                        i57 = i9;
                                        i53 = i11;
                                        i58 = i16;
                                    }
                                case 4:
                                case 11:
                                    i13 = 1048575;
                                    i9 = i62;
                                    zzbkVar3 = zzbkVar;
                                    i14 = iZzN;
                                    i17 = i68;
                                    bArr3 = bArr;
                                    i15 = i55;
                                    i16 = i58;
                                    i18 = 0;
                                    if (i63 != 0) {
                                        Object obj82 = obj5;
                                        unsafe2 = unsafe5;
                                        obj3 = obj82;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        i19 = i15 | i66;
                                        iZza7 = zzbl.zza(bArr3, i17, zzbkVar3);
                                        unsafe5.putInt(obj5, j, zzbkVar3.zza);
                                        i51 = i2;
                                        bArr8 = bArr3;
                                        i57 = i9;
                                        i54 = i14;
                                        i53 = i11;
                                        i58 = i16;
                                        i59 = 1;
                                        i60 = 2;
                                        i52 = i18;
                                        i55 = i19;
                                        zzbkVar13 = zzbkVar3;
                                    }
                                case 5:
                                case 14:
                                    i13 = 1048575;
                                    i9 = i62;
                                    i14 = iZzN;
                                    i17 = i68;
                                    Object obj9 = obj5;
                                    i15 = i55;
                                    i16 = i58;
                                    unsafe3 = unsafe5;
                                    if (i63 != i59) {
                                        zzbkVar3 = zzbkVar;
                                        bArr3 = bArr;
                                        obj3 = obj9;
                                        unsafe2 = unsafe3;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        iZza7 = i17 + 8;
                                        zzbkVar3 = zzbkVar;
                                        obj5 = obj9;
                                        bArr3 = bArr;
                                        unsafe5 = unsafe3;
                                        unsafe5.putLong(obj5, j, zzbl.zze(bArr, i17));
                                        i29 = 0;
                                        i55 = i15 | i66;
                                        i54 = i14;
                                        i52 = i29;
                                        i51 = i2;
                                        bArr8 = bArr3;
                                        zzbkVar13 = zzbkVar3;
                                        i57 = i9;
                                        i53 = i11;
                                        i58 = i16;
                                    }
                                case 6:
                                case 13:
                                    i13 = 1048575;
                                    i9 = i62;
                                    i14 = iZzN;
                                    i17 = i68;
                                    obj4 = obj5;
                                    i15 = i55;
                                    i16 = i58;
                                    i20 = 0;
                                    zzbkVar4 = zzbkVar;
                                    unsafe3 = unsafe5;
                                    bArr4 = bArr;
                                    if (i63 != 5) {
                                        Object obj10 = obj4;
                                        bArr3 = bArr4;
                                        obj3 = obj10;
                                        zzbkVar3 = zzbkVar4;
                                        unsafe2 = unsafe3;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        iZza7 = i17 + 4;
                                        i21 = i15 | i66;
                                        unsafe3.putInt(obj4, j, zzbl.zzd(bArr4, i17));
                                        i51 = i2;
                                        bArr8 = bArr4;
                                        unsafe5 = unsafe3;
                                        i54 = i14;
                                        i53 = i11;
                                        i58 = i16;
                                        i60 = 2;
                                        i52 = i20;
                                        i55 = i21;
                                        zzbkVar13 = zzbkVar4;
                                        obj5 = obj4;
                                        i57 = i9;
                                    }
                                case 7:
                                    i13 = 1048575;
                                    i9 = i62;
                                    i14 = iZzN;
                                    i17 = i68;
                                    obj4 = obj5;
                                    i15 = i55;
                                    i16 = i58;
                                    i20 = 0;
                                    zzbkVar4 = zzbkVar;
                                    unsafe3 = unsafe5;
                                    bArr4 = bArr;
                                    if (i63 != 0) {
                                        Object obj102 = obj4;
                                        bArr3 = bArr4;
                                        obj3 = obj102;
                                        zzbkVar3 = zzbkVar4;
                                        unsafe2 = unsafe3;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        i21 = i15 | i66;
                                        iZza7 = zzbl.zzc(bArr4, i17, zzbkVar4);
                                        zzfa.zzi(obj4, j, zzbkVar4.zzb != 0 ? i59 : 0);
                                        i51 = i2;
                                        bArr8 = bArr4;
                                        unsafe5 = unsafe3;
                                        i54 = i14;
                                        i53 = i11;
                                        i58 = i16;
                                        i60 = 2;
                                        i52 = i20;
                                        i55 = i21;
                                        zzbkVar13 = zzbkVar4;
                                        obj5 = obj4;
                                        i57 = i9;
                                    }
                                case 8:
                                    i13 = 1048575;
                                    i9 = i62;
                                    i14 = iZzN;
                                    i17 = i68;
                                    obj4 = obj5;
                                    zzbkVar4 = zzbkVar;
                                    i15 = i55;
                                    i16 = i58;
                                    unsafe3 = unsafe5;
                                    bArr4 = bArr;
                                    if (i63 != i60) {
                                        Object obj1022 = obj4;
                                        bArr3 = bArr4;
                                        obj3 = obj1022;
                                        zzbkVar3 = zzbkVar4;
                                        unsafe2 = unsafe3;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        if ((i64 & 536870912) != 0) {
                                            int iZza8 = zzbl.zza(bArr4, i17, zzbkVar4);
                                            int i69 = zzbkVar4.zza;
                                            if (i69 < 0) {
                                                throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i70 = i15 | i66;
                                            if (i69 == 0) {
                                                zzbkVar4.zzc = "";
                                                i25 = i70;
                                                i22 = 0;
                                            } else {
                                                int i71 = zzfd.zza;
                                                int length = bArr4.length;
                                                if ((iZza8 | i69 | ((length - iZza8) - i69)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZza8), Integer.valueOf(i69)));
                                                }
                                                int i72 = iZza8 + i69;
                                                char[] cArr = new char[i69];
                                                int i73 = 0;
                                                while (true) {
                                                    i24 = iZza8;
                                                    if (iZza8 < i72) {
                                                        byte b = bArr4[i24];
                                                        if (zzfb.zza(b)) {
                                                            cArr[i73] = (char) b;
                                                            iZza8 = i24 + 1;
                                                            i73++;
                                                        }
                                                    }
                                                }
                                                while (true) {
                                                    int i74 = i24;
                                                    while (i74 < i72) {
                                                        int i75 = i74;
                                                        i74 = i75 + 1;
                                                        int i76 = i70;
                                                        byte b2 = bArr4[i75];
                                                        if (zzfb.zza(b2)) {
                                                            int i77 = i73 + 1;
                                                            cArr[i73] = (char) b2;
                                                            while (true) {
                                                                i73 = i77;
                                                                if (i74 < i72) {
                                                                    byte b3 = bArr4[i74];
                                                                    if (zzfb.zza(b3)) {
                                                                        i74++;
                                                                        i77 = i73 + 1;
                                                                        cArr[i73] = (char) b3;
                                                                    }
                                                                }
                                                            }
                                                            i70 = i76;
                                                        } else if (b2 >= -32) {
                                                            if (b2 >= -16) {
                                                                i26 = i72;
                                                                if (i74 >= i26 - 2) {
                                                                    throw new zzdd("Protocol message had invalid UTF-8.");
                                                                }
                                                                char[] cArr2 = cArr;
                                                                int i78 = i73;
                                                                zzfb.zzd(b2, bArr4[i74], bArr4[i75 + 2], bArr4[i75 + 3], cArr2, i78);
                                                                i73 = i78 + 2;
                                                                i70 = i76;
                                                                cArr = cArr2;
                                                                i74 = i75 + 4;
                                                            } else {
                                                                if (i74 >= i72 - 1) {
                                                                    throw new zzdd("Protocol message had invalid UTF-8.");
                                                                }
                                                                i26 = i72;
                                                                zzfb.zzc(b2, bArr4[i74], bArr4[i75 + 2], cArr, i73);
                                                                i70 = i76;
                                                                i73++;
                                                                i74 = i75 + 3;
                                                            }
                                                            i72 = i26;
                                                        } else {
                                                            if (i74 >= i72) {
                                                                throw new zzdd("Protocol message had invalid UTF-8.");
                                                            }
                                                            i24 = i75 + 2;
                                                            zzfb.zzb(b2, bArr4[i74], cArr, i73);
                                                            i70 = i76;
                                                            i73++;
                                                        }
                                                    }
                                                    i25 = i70;
                                                    int i79 = i73;
                                                    i22 = 0;
                                                    zzbkVar4.zzc = new String(cArr, 0, i79);
                                                    iZza8 = i72;
                                                }
                                            }
                                            iZza7 = iZza8;
                                            i23 = i25;
                                        } else {
                                            i22 = 0;
                                            int iZza9 = zzbl.zza(bArr4, i17, zzbkVar4);
                                            int i80 = zzbkVar4.zza;
                                            if (i80 < 0) {
                                                throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i81 = i15 | i66;
                                            if (i80 == 0) {
                                                zzbkVar4.zzc = "";
                                            } else {
                                                zzbkVar4.zzc = new String(bArr4, iZza9, i80, zzdb.zza);
                                                iZza9 += i80;
                                            }
                                            iZza7 = iZza9;
                                            i23 = i81;
                                        }
                                        unsafe3.putObject(obj4, j, zzbkVar4.zzc);
                                        i51 = i2;
                                        bArr8 = bArr4;
                                        zzbkVar13 = zzbkVar4;
                                        obj5 = obj4;
                                        i57 = i9;
                                        unsafe5 = unsafe3;
                                        i54 = i14;
                                        i53 = i11;
                                        i58 = i16;
                                        i60 = 2;
                                        i52 = i22;
                                        i55 = i23;
                                    }
                                case 9:
                                    Object obj11 = obj5;
                                    Unsafe unsafe6 = unsafe5;
                                    obj3 = obj11;
                                    bArr5 = bArr;
                                    i14 = iZzN;
                                    i15 = i55;
                                    i16 = i58;
                                    int i82 = i60;
                                    i9 = i62;
                                    if (i63 != i82) {
                                        i56 = i56;
                                        i17 = i68;
                                        zzbkVar3 = zzbkVar;
                                        unsafe2 = unsafe6;
                                        i13 = 1048575;
                                        bArr3 = bArr5;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        int i83 = i15 | i66;
                                        Object objZzs = zzeaVar.zzs(obj3, i14);
                                        i56 = i56;
                                        zzbkVar13 = zzbkVar;
                                        iZza7 = zzbl.zzi(objZzs, zzeaVar.zzp(i14), bArr5, i68, i2, zzbkVar13);
                                        zzeaVar.zzt(obj3, i14, objZzs);
                                        i51 = i2;
                                        bArr8 = bArr5;
                                        obj5 = obj3;
                                        i57 = i9;
                                        i60 = i82;
                                        unsafe5 = unsafe6;
                                        i53 = i11;
                                        i58 = i16;
                                        i55 = i83;
                                        i54 = i14;
                                        i52 = 0;
                                    }
                                case 10:
                                    Object obj12 = obj5;
                                    unsafe2 = unsafe5;
                                    obj3 = obj12;
                                    bArr5 = bArr;
                                    i14 = iZzN;
                                    i27 = i56;
                                    i9 = i62;
                                    i28 = i68;
                                    zzbkVar5 = zzbkVar;
                                    i15 = i55;
                                    i16 = i58;
                                    int i84 = i60;
                                    if (i63 != i84) {
                                        i56 = i27;
                                        i17 = i28;
                                        zzbkVar3 = zzbkVar5;
                                        i13 = 1048575;
                                        bArr3 = bArr5;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        int i85 = i15 | i66;
                                        int iZzf = zzbl.zzf(bArr5, i28, zzbkVar5);
                                        unsafe2.putObject(obj3, j, zzbkVar5.zzc);
                                        obj5 = obj3;
                                        unsafe5 = unsafe2;
                                        i51 = i2;
                                        i56 = i27;
                                        bArr8 = bArr5;
                                        i60 = i84;
                                        i53 = i11;
                                        i58 = i16;
                                        iZza7 = iZzf;
                                        zzbkVar13 = zzbkVar5;
                                        i55 = i85;
                                        i57 = i9;
                                        i54 = i14;
                                        i52 = 0;
                                    }
                                case 12:
                                    Object obj13 = obj5;
                                    unsafe2 = unsafe5;
                                    obj3 = obj13;
                                    bArr5 = bArr;
                                    i14 = iZzN;
                                    i27 = i56;
                                    i9 = i62;
                                    i28 = i68;
                                    zzbkVar5 = zzbkVar;
                                    if (i63 != 0) {
                                        i15 = i55;
                                        i16 = i58;
                                        i56 = i27;
                                        i17 = i28;
                                        zzbkVar3 = zzbkVar5;
                                        i13 = 1048575;
                                        bArr3 = bArr5;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        int iZza10 = zzbl.zza(bArr5, i28, zzbkVar5);
                                        int i86 = zzbkVar5.zza;
                                        zzcw zzcwVarZzr = zzeaVar.zzr(i14);
                                        if ((i64 & Integer.MIN_VALUE) == 0 || zzcwVarZzr == null || zzcwVarZzr.zza(i86)) {
                                            int i87 = i58;
                                            i55 |= i66;
                                            unsafe2.putInt(obj3, j, i86);
                                            obj5 = obj3;
                                            unsafe5 = unsafe2;
                                            i51 = i2;
                                            bArr8 = bArr5;
                                            zzbkVar13 = zzbkVar5;
                                            i57 = i9;
                                            i54 = i14;
                                            iZza7 = iZza10;
                                            i53 = i11;
                                            i58 = i87;
                                        } else {
                                            zzg(obj3).zzk(i27, Long.valueOf(i86));
                                            obj5 = obj3;
                                            unsafe5 = unsafe2;
                                            i51 = i2;
                                            bArr8 = bArr5;
                                            zzbkVar13 = zzbkVar5;
                                            i57 = i9;
                                            i54 = i14;
                                            iZza7 = iZza10;
                                            i53 = i11;
                                            i58 = i58;
                                            i55 = i55;
                                        }
                                        i52 = 0;
                                        i56 = i27;
                                    }
                                case 15:
                                    Object obj14 = obj5;
                                    unsafe2 = unsafe5;
                                    obj3 = obj14;
                                    bArr5 = bArr;
                                    i14 = iZzN;
                                    i9 = i62;
                                    zzbkVar6 = zzbkVar;
                                    if (i63 != 0) {
                                        i13 = 1048575;
                                        i56 = i56;
                                        zzbkVar3 = zzbkVar6;
                                        i15 = i55;
                                        i16 = i58;
                                        i17 = i68;
                                        bArr3 = bArr5;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        i55 |= i66;
                                        iZza = zzbl.zza(bArr5, i68, zzbkVar6);
                                        unsafe2.putInt(obj3, j, zzbw.zzb(zzbkVar6.zza));
                                        obj5 = obj3;
                                        unsafe5 = unsafe2;
                                        i51 = i2;
                                        i56 = i56;
                                        bArr8 = bArr5;
                                        zzbkVar13 = zzbkVar6;
                                        iZza7 = iZza;
                                        i57 = i9;
                                        i54 = i14;
                                        i53 = i11;
                                        i52 = 0;
                                    }
                                case 16:
                                    bArr5 = bArr;
                                    i14 = iZzN;
                                    i9 = i62;
                                    zzbkVar6 = zzbkVar;
                                    if (i63 != 0) {
                                        Object obj15 = obj5;
                                        unsafe2 = unsafe5;
                                        obj3 = obj15;
                                        i17 = i68;
                                        zzbkVar3 = zzbkVar6;
                                        i15 = i55;
                                        i16 = i58;
                                        i13 = 1048575;
                                        bArr3 = bArr5;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        i55 |= i66;
                                        iZza = zzbl.zzc(bArr5, i68, zzbkVar6);
                                        unsafe5.putLong(obj5, j, zzbw.zzc(zzbkVar6.zzb));
                                        obj5 = obj5;
                                        unsafe5 = unsafe5;
                                        i51 = i2;
                                        bArr8 = bArr5;
                                        zzbkVar13 = zzbkVar6;
                                        iZza7 = iZza;
                                        i57 = i9;
                                        i54 = i14;
                                        i53 = i11;
                                        i52 = 0;
                                    }
                                default:
                                    if (i63 != 3) {
                                        i14 = iZzN;
                                        i9 = i62;
                                        Object obj16 = obj5;
                                        unsafe2 = unsafe5;
                                        obj3 = obj16;
                                        bArr3 = bArr;
                                        zzbkVar3 = zzbkVar;
                                        i15 = i55;
                                        i16 = i58;
                                        i13 = 1048575;
                                        i17 = i68;
                                        obj2 = obj3;
                                        i8 = i17;
                                        bArr2 = bArr3;
                                        zzbkVar2 = zzbkVar3;
                                        i54 = i14;
                                        i12 = i56;
                                        i5 = i16;
                                        i55 = i15;
                                        i10 = 0;
                                        i4 = i3;
                                        unsafe = unsafe2;
                                        break;
                                    } else {
                                        i55 |= i66;
                                        Object objZzs2 = zzeaVar.zzs(obj5, iZzN);
                                        int i88 = iZzN;
                                        int iZzj = zzbl.zzj(objZzs2, zzeaVar.zzp(iZzN), bArr, i68, i2, (i62 << 3) | 4, zzbkVar);
                                        zzeaVar.zzt(obj5, i88, objZzs2);
                                        bArr8 = bArr;
                                        zzbkVar13 = zzbkVar;
                                        i57 = i62;
                                        i54 = i88;
                                        i53 = i11;
                                        i52 = 0;
                                        iZza7 = iZzj;
                                        i51 = i2;
                                    }
                            }
                        } else {
                            Object obj17 = obj5;
                            Unsafe unsafe7 = unsafe5;
                            int i89 = iZzb;
                            int i90 = i62;
                            i10 = 0;
                            i13 = 1048575;
                            int i91 = iZzN;
                            if (iZzz != 27) {
                                Unsafe unsafe8 = unsafe7;
                                if (iZzz > 49) {
                                    bArr2 = bArr;
                                    i5 = i58;
                                    i31 = i56;
                                    i33 = i90;
                                    i30 = i55;
                                    i32 = i89;
                                    zzbkVar7 = zzbkVar;
                                    if (iZzz != 50) {
                                        zzeaVar = this;
                                        obj2 = obj;
                                        long j2 = iArr[i91 + 2] & 1048575;
                                        switch (iZzz) {
                                            case 51:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                if (i63 == 1) {
                                                    iZzc = i49 + 8;
                                                    unsafe.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(zzbl.zze(bArr2, i49))));
                                                    unsafe.putInt(obj2, j2, i9);
                                                } else {
                                                    iZzc = i49;
                                                }
                                                if (iZzc == i49) {
                                                    i4 = i3;
                                                    i8 = iZzc;
                                                    i54 = i48;
                                                    i12 = i56;
                                                    i55 = i30;
                                                    break;
                                                } else {
                                                    i51 = i2;
                                                    bArr8 = bArr2;
                                                    unsafe5 = unsafe;
                                                    i57 = i9;
                                                    obj5 = obj2;
                                                    i54 = i48;
                                                    i53 = i11;
                                                    i55 = i30;
                                                    i52 = 0;
                                                    i58 = i5;
                                                    i59 = 1;
                                                    i60 = 2;
                                                    iZza7 = iZzc;
                                                    zzbkVar13 = zzbkVar2;
                                                    break;
                                                }
                                            case 52:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                if (i63 == 5) {
                                                    iZzc = i49 + 4;
                                                    unsafe.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(zzbl.zzd(bArr2, i49))));
                                                    unsafe.putInt(obj2, j2, i9);
                                                }
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                if (i63 == 0) {
                                                    iZzc = zzbl.zzc(bArr2, i49, zzbkVar2);
                                                    unsafe.putObject(obj2, j, Long.valueOf(zzbkVar2.zzb));
                                                    unsafe.putInt(obj2, j2, i9);
                                                }
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                if (i63 == 0) {
                                                    iZzc = zzbl.zza(bArr2, i49, zzbkVar2);
                                                    unsafe.putObject(obj2, j, Integer.valueOf(zzbkVar2.zza));
                                                    unsafe.putInt(obj2, j2, i9);
                                                }
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                if (i63 == 1) {
                                                    iZzc = i49 + 8;
                                                    unsafe.putObject(obj2, j, Long.valueOf(zzbl.zze(bArr2, i49)));
                                                    unsafe.putInt(obj2, j2, i9);
                                                }
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                if (i63 == 5) {
                                                    iZzc = i49 + 4;
                                                    unsafe.putObject(obj2, j, Integer.valueOf(zzbl.zzd(bArr2, i49)));
                                                    unsafe.putInt(obj2, j2, i9);
                                                }
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 58:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i49 = i32;
                                                if (i63 == 0) {
                                                    iZzc = zzbl.zzc(bArr2, i49, zzbkVar2);
                                                    i56 = i31;
                                                    unsafe.putObject(obj2, j, Boolean.valueOf(zzbkVar2.zzb != 0));
                                                    unsafe.putInt(obj2, j2, i9);
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                i56 = i31;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 59:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i49 = i32;
                                                if (i63 == 2) {
                                                    int iZza11 = zzbl.zza(bArr2, i49, zzbkVar2);
                                                    int i92 = zzbkVar2.zza;
                                                    if (i92 == 0) {
                                                        unsafe.putObject(obj2, j, "");
                                                    } else {
                                                        int i93 = iZza11 + i92;
                                                        if ((i64 & 536870912) != 0 && !zzfd.zza(bArr2, iZza11, i93)) {
                                                            throw new zzdd("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe.putObject(obj2, j, new String(bArr2, iZza11, i92, zzdb.zza));
                                                        iZza11 = i93;
                                                    }
                                                    unsafe.putInt(obj2, j2, i9);
                                                    i56 = i31;
                                                    iZzc = iZza11;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                i56 = i31;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 60:
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                if (i63 == 2) {
                                                    Object objZzu = zzeaVar.zzu(obj2, i9, i91);
                                                    int iZzi = zzbl.zzi(objZzu, zzeaVar.zzp(i91), bArr2, i32, i2, zzbkVar7);
                                                    zzbkVar2 = zzbkVar7;
                                                    zzeaVar.zzv(obj2, i9, i91, objZzu);
                                                    iZzc = iZzi;
                                                    i56 = i31;
                                                    i48 = i91;
                                                    i49 = i32;
                                                    if (iZzc == i49) {
                                                    }
                                                } else {
                                                    zzbkVar2 = zzbkVar7;
                                                    i56 = i31;
                                                    i48 = i91;
                                                    i49 = i32;
                                                    iZzc = i49;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                zzbkVar12 = zzbkVar7;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                c = 3;
                                                if (i63 == 2) {
                                                    int iZzf2 = zzbl.zzf(bArr2, i32, zzbkVar12);
                                                    unsafe.putObject(obj2, j, zzbkVar12.zzc);
                                                    unsafe.putInt(obj2, j2, i9);
                                                    zzbkVar2 = zzbkVar12;
                                                    i56 = i31;
                                                    iZzc = iZzf2;
                                                    i48 = i91;
                                                    i49 = i32;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                zzbkVar2 = zzbkVar12;
                                                i56 = i31;
                                                i48 = i91;
                                                i49 = i32;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 63:
                                                zzbkVar12 = zzbkVar7;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                c = 3;
                                                i56 = i31;
                                                if (i63 == 0) {
                                                    int iZza12 = zzbl.zza(bArr2, i32, zzbkVar12);
                                                    int i94 = zzbkVar12.zza;
                                                    zzcw zzcwVarZzr2 = zzeaVar.zzr(i91);
                                                    if (zzcwVarZzr2 == null || zzcwVarZzr2.zza(i94)) {
                                                        i50 = i56;
                                                        unsafe.putObject(obj2, j, Integer.valueOf(i94));
                                                        unsafe.putInt(obj2, j2, i9);
                                                    } else {
                                                        i50 = i56;
                                                        zzg(obj2).zzk(i50, Long.valueOf(i94));
                                                    }
                                                    iZzc = iZza12;
                                                    zzbkVar2 = zzbkVar12;
                                                    i56 = i50;
                                                    i48 = i91;
                                                    i49 = i32;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                zzbkVar2 = zzbkVar12;
                                                i48 = i91;
                                                i49 = i32;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 66:
                                                zzbkVar12 = zzbkVar7;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                c = 3;
                                                i56 = i31;
                                                if (i63 == 0) {
                                                    iZza6 = zzbl.zza(bArr2, i32, zzbkVar12);
                                                    unsafe.putObject(obj2, j, Integer.valueOf(zzbw.zzb(zzbkVar12.zza)));
                                                    unsafe.putInt(obj2, j2, i9);
                                                    zzbk zzbkVar14 = zzbkVar12;
                                                    iZzc = iZza6;
                                                    zzbkVar2 = zzbkVar14;
                                                    i48 = i91;
                                                    i49 = i32;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                zzbkVar2 = zzbkVar12;
                                                i48 = i91;
                                                i49 = i32;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 67:
                                                zzbkVar12 = zzbkVar7;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                c = 3;
                                                if (i63 == 0) {
                                                    iZza6 = zzbl.zzc(bArr2, i32, zzbkVar12);
                                                    i56 = i31;
                                                    unsafe.putObject(obj2, j, Long.valueOf(zzbw.zzc(zzbkVar12.zzb)));
                                                    unsafe.putInt(obj2, j2, i9);
                                                    zzbk zzbkVar142 = zzbkVar12;
                                                    iZzc = iZza6;
                                                    zzbkVar2 = zzbkVar142;
                                                    i48 = i91;
                                                    i49 = i32;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                zzbkVar2 = zzbkVar12;
                                                i56 = i31;
                                                i48 = i91;
                                                i49 = i32;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                            case 68:
                                                if (i63 == 3) {
                                                    Object objZzu2 = zzeaVar.zzu(obj2, i33, i91);
                                                    unsafe = unsafe8;
                                                    int iZzj2 = zzbl.zzj(objZzu2, zzeaVar.zzp(i91), bArr2, i32, i2, (i31 & (-8)) | 4, zzbkVar7);
                                                    bArr2 = bArr2;
                                                    zzeaVar.zzv(obj2, i33, i91, objZzu2);
                                                    zzbkVar2 = zzbkVar7;
                                                    i56 = i31;
                                                    i9 = i33;
                                                    i48 = i91;
                                                    iZzc = iZzj2;
                                                    i49 = i32;
                                                    if (iZzc == i49) {
                                                    }
                                                } else {
                                                    unsafe = unsafe8;
                                                    zzbkVar2 = zzbkVar7;
                                                    i48 = i91;
                                                    i9 = i33;
                                                    i56 = i31;
                                                    i49 = i32;
                                                    iZzc = i49;
                                                    if (iZzc == i49) {
                                                    }
                                                }
                                                break;
                                            default:
                                                zzbkVar2 = zzbkVar7;
                                                i48 = i91;
                                                i9 = i33;
                                                unsafe = unsafe8;
                                                i56 = i31;
                                                i49 = i32;
                                                iZzc = i49;
                                                if (iZzc == i49) {
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i63 == 2) {
                                            Object objZzq = zzq(i91);
                                            Object object = unsafe8.getObject(obj, j);
                                            if (!((zzdr) object).zze()) {
                                                zzdr zzdrVarZzc = zzdr.zza().zzc();
                                                zzds.zza(zzdrVarZzc, object);
                                                unsafe8.putObject(obj, j, zzdrVarZzc);
                                            }
                                            throw null;
                                        }
                                        zzeaVar = this;
                                        obj2 = obj;
                                        unsafe7 = unsafe8;
                                    }
                                } else {
                                    long j3 = i64;
                                    zzda zzdaVarZzg = (zzda) unsafe8.getObject(obj17, j);
                                    if (!zzdaVarZzg.zza()) {
                                        int size = zzdaVarZzg.size();
                                        zzdaVarZzg = zzdaVarZzg.zzg(size + size);
                                        unsafe8.putObject(obj17, j, zzdaVarZzg);
                                    }
                                    switch (iZzz) {
                                        case 18:
                                        case 35:
                                            bArr2 = bArr;
                                            zzda zzdaVar2 = zzdaVarZzg;
                                            i34 = i55;
                                            i5 = i58;
                                            i35 = i56;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i37 = i90;
                                            i38 = i2;
                                            zzbkVar8 = zzbkVar;
                                            if (i63 == 2) {
                                                int i95 = zzbl.zza;
                                                zzcb zzcbVar = (zzcb) zzdaVar2;
                                                iZza2 = zzbl.zza(bArr2, i36, zzbkVar8);
                                                int i96 = zzbkVar8.zza;
                                                int i97 = iZza2 + i96;
                                                if (i97 > bArr2.length) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzcbVar.zzh(zzcbVar.size() + (i96 / 8));
                                                while (iZza2 < i97) {
                                                    zzcbVar.zzf(Double.longBitsToDouble(zzbl.zze(bArr2, iZza2)));
                                                    iZza2 += 8;
                                                }
                                                if (iZza2 != i97) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i63 == 1) {
                                                iZza2 = i36 + 8;
                                                int i98 = zzbl.zza;
                                                zzcb zzcbVar2 = (zzcb) zzdaVar2;
                                                zzcbVar2.zzf(Double.longBitsToDouble(zzbl.zze(bArr2, i36)));
                                                while (iZza2 < i38) {
                                                    int iZza13 = zzbl.zza(bArr2, iZza2, zzbkVar8);
                                                    if (i35 == zzbkVar8.zza) {
                                                        zzcbVar2.zzf(Double.longBitsToDouble(zzbl.zze(bArr2, iZza13)));
                                                        iZza2 = iZza13 + 8;
                                                    }
                                                }
                                            } else {
                                                iZza2 = i36;
                                            }
                                            if (iZza2 == i36) {
                                                obj2 = obj;
                                                i8 = iZza2;
                                                i12 = i35;
                                                zzbkVar2 = zzbkVar8;
                                                i54 = i91;
                                                i9 = i37;
                                                i55 = i34;
                                                unsafe = unsafe4;
                                                zzeaVar = this;
                                                i4 = i3;
                                                break;
                                            } else {
                                                int i99 = i37;
                                                i56 = i35;
                                                i57 = i99;
                                                obj5 = obj;
                                                bArr8 = bArr2;
                                                i51 = i38;
                                                zzbkVar13 = zzbkVar8;
                                                i54 = i91;
                                                i53 = i11;
                                                i55 = i34;
                                                i52 = 0;
                                                unsafe5 = unsafe4;
                                                i58 = i5;
                                                i59 = 1;
                                                i60 = 2;
                                                iZza7 = iZza2;
                                                zzeaVar = this;
                                                break;
                                            }
                                        case 19:
                                        case 36:
                                            bArr2 = bArr;
                                            zzda zzdaVar3 = zzdaVarZzg;
                                            i34 = i55;
                                            i5 = i58;
                                            i35 = i56;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i37 = i90;
                                            i38 = i2;
                                            zzbkVar8 = zzbkVar;
                                            if (i63 == 2) {
                                                int i100 = zzbl.zza;
                                                zzcl zzclVar = (zzcl) zzdaVar3;
                                                iZza2 = zzbl.zza(bArr2, i36, zzbkVar8);
                                                int i101 = zzbkVar8.zza;
                                                int i102 = iZza2 + i101;
                                                if (i102 > bArr2.length) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzclVar.zzi(zzclVar.size() + (i101 / 4));
                                                while (iZza2 < i102) {
                                                    zzclVar.zzh(Float.intBitsToFloat(zzbl.zzd(bArr2, iZza2)));
                                                    iZza2 += 4;
                                                }
                                                if (iZza2 != i102) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i63 == 5) {
                                                iZza2 = i36 + 4;
                                                int i103 = zzbl.zza;
                                                zzcl zzclVar2 = (zzcl) zzdaVar3;
                                                zzclVar2.zzh(Float.intBitsToFloat(zzbl.zzd(bArr2, i36)));
                                                while (iZza2 < i38) {
                                                    int iZza14 = zzbl.zza(bArr2, iZza2, zzbkVar8);
                                                    if (i35 == zzbkVar8.zza) {
                                                        zzclVar2.zzh(Float.intBitsToFloat(zzbl.zzd(bArr2, iZza14)));
                                                        iZza2 = iZza14 + 4;
                                                    }
                                                }
                                            }
                                            if (iZza2 == i36) {
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            bArr2 = bArr;
                                            zzda zzdaVar4 = zzdaVarZzg;
                                            i34 = i55;
                                            i5 = i58;
                                            i35 = i56;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i37 = i90;
                                            i38 = i2;
                                            zzbkVar8 = zzbkVar;
                                            if (i63 == 2) {
                                                int i104 = zzbl.zza;
                                                zzdm zzdmVar = (zzdm) zzdaVar4;
                                                iZza2 = zzbl.zza(bArr2, i36, zzbkVar8);
                                                int i105 = zzbkVar8.zza + iZza2;
                                                while (iZza2 < i105) {
                                                    iZza2 = zzbl.zzc(bArr2, iZza2, zzbkVar8);
                                                    zzdmVar.zzf(zzbkVar8.zzb);
                                                }
                                                if (iZza2 != i105) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i63 == 0) {
                                                int i106 = zzbl.zza;
                                                zzdm zzdmVar2 = (zzdm) zzdaVar4;
                                                iZza2 = zzbl.zzc(bArr2, i36, zzbkVar8);
                                                zzdmVar2.zzf(zzbkVar8.zzb);
                                                while (iZza2 < i38) {
                                                    int iZza15 = zzbl.zza(bArr2, iZza2, zzbkVar8);
                                                    if (i35 == zzbkVar8.zza) {
                                                        iZza2 = zzbl.zzc(bArr2, iZza15, zzbkVar8);
                                                        zzdmVar2.zzf(zzbkVar8.zzb);
                                                    }
                                                }
                                            }
                                            if (iZza2 == i36) {
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            zzda zzdaVar5 = zzdaVarZzg;
                                            i39 = i56;
                                            i37 = i90;
                                            bArr6 = bArr;
                                            i40 = i2;
                                            zzbkVar9 = zzbkVar;
                                            i34 = i55;
                                            i5 = i58;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            if (i63 == 2) {
                                                iZzl = zzbl.zzl(bArr6, i36, zzdaVar5, zzbkVar9);
                                                i35 = i39;
                                                iZza2 = iZzl;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                if (i63 == 0) {
                                                    int iZzk2 = zzbl.zzk(i39, bArr6, i36, i40, zzdaVar5, zzbkVar9);
                                                    i35 = i39;
                                                    bArr2 = bArr6;
                                                    i38 = i40;
                                                    zzbkVar8 = zzbkVar9;
                                                    iZza2 = iZzk2;
                                                    if (iZza2 == i36) {
                                                    }
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            zzda zzdaVar6 = zzdaVarZzg;
                                            i39 = i56;
                                            i37 = i90;
                                            bArr6 = bArr;
                                            i40 = i2;
                                            zzbkVar9 = zzbkVar;
                                            i34 = i55;
                                            i5 = i58;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            if (i63 == 2) {
                                                int i107 = zzbl.zza;
                                                zzdm zzdmVar3 = (zzdm) zzdaVar6;
                                                iZza3 = zzbl.zza(bArr6, i36, zzbkVar9);
                                                int i108 = zzbkVar9.zza;
                                                int i109 = iZza3 + i108;
                                                if (i109 > bArr6.length) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzdmVar3.zzh(zzdmVar3.size() + (i108 / 8));
                                                while (iZza3 < i109) {
                                                    zzdmVar3.zzf(zzbl.zze(bArr6, iZza3));
                                                    iZza3 += 8;
                                                }
                                                if (iZza3 != i109) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = iZza3;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                if (i63 == 1) {
                                                    iZza2 = i36 + 8;
                                                    int i110 = zzbl.zza;
                                                    zzdm zzdmVar4 = (zzdm) zzdaVar6;
                                                    zzdmVar4.zzf(zzbl.zze(bArr6, i36));
                                                    while (iZza2 < i40) {
                                                        int iZza16 = zzbl.zza(bArr6, iZza2, zzbkVar9);
                                                        if (i39 == zzbkVar9.zza) {
                                                            zzdmVar4.zzf(zzbl.zze(bArr6, iZza16));
                                                            iZza2 = iZza16 + 8;
                                                        } else {
                                                            i35 = i39;
                                                            bArr2 = bArr6;
                                                            i38 = i40;
                                                            zzbkVar8 = zzbkVar9;
                                                            if (iZza2 == i36) {
                                                            }
                                                        }
                                                    }
                                                    i35 = i39;
                                                    bArr2 = bArr6;
                                                    i38 = i40;
                                                    zzbkVar8 = zzbkVar9;
                                                    if (iZza2 == i36) {
                                                    }
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            zzda zzdaVar7 = zzdaVarZzg;
                                            i39 = i56;
                                            i37 = i90;
                                            bArr6 = bArr;
                                            i40 = i2;
                                            zzbkVar9 = zzbkVar;
                                            i34 = i55;
                                            i5 = i58;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            if (i63 == 2) {
                                                int i111 = zzbl.zza;
                                                zzcs zzcsVar = (zzcs) zzdaVar7;
                                                iZza3 = zzbl.zza(bArr6, i36, zzbkVar9);
                                                int i112 = zzbkVar9.zza;
                                                int i113 = iZza3 + i112;
                                                if (i113 > bArr6.length) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzcsVar.zzh(zzcsVar.size() + (i112 / 4));
                                                while (iZza3 < i113) {
                                                    zzcsVar.zzf(zzbl.zzd(bArr6, iZza3));
                                                    iZza3 += 4;
                                                }
                                                if (iZza3 != i113) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = iZza3;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                if (i63 == 5) {
                                                    iZza2 = i36 + 4;
                                                    int i114 = zzbl.zza;
                                                    zzcs zzcsVar2 = (zzcs) zzdaVar7;
                                                    zzcsVar2.zzf(zzbl.zzd(bArr6, i36));
                                                    while (iZza2 < i40) {
                                                        int iZza17 = zzbl.zza(bArr6, iZza2, zzbkVar9);
                                                        if (i39 == zzbkVar9.zza) {
                                                            zzcsVar2.zzf(zzbl.zzd(bArr6, iZza17));
                                                            iZza2 = iZza17 + 4;
                                                        } else {
                                                            i35 = i39;
                                                            bArr2 = bArr6;
                                                            i38 = i40;
                                                            zzbkVar8 = zzbkVar9;
                                                            if (iZza2 == i36) {
                                                            }
                                                        }
                                                    }
                                                    i35 = i39;
                                                    bArr2 = bArr6;
                                                    i38 = i40;
                                                    zzbkVar8 = zzbkVar9;
                                                    if (iZza2 == i36) {
                                                    }
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            zzda zzdaVar8 = zzdaVarZzg;
                                            i39 = i56;
                                            i37 = i90;
                                            bArr6 = bArr;
                                            i40 = i2;
                                            zzbkVar9 = zzbkVar;
                                            i34 = i55;
                                            i5 = i58;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            if (i63 == 2) {
                                                int i115 = zzbl.zza;
                                                zzbm zzbmVar = (zzbm) zzdaVar8;
                                                iZza3 = zzbl.zza(bArr6, i36, zzbkVar9);
                                                int i116 = zzbkVar9.zza + iZza3;
                                                while (iZza3 < i116) {
                                                    iZza3 = zzbl.zzc(bArr6, iZza3, zzbkVar9);
                                                    zzbmVar.zzf(zzbkVar9.zzb != 0);
                                                }
                                                if (iZza3 != i116) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = iZza3;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                if (i63 == 0) {
                                                    int i117 = zzbl.zza;
                                                    zzbm zzbmVar2 = (zzbm) zzdaVar8;
                                                    iZzl = zzbl.zzc(bArr6, i36, zzbkVar9);
                                                    zzbmVar2.zzf(zzbkVar9.zzb != 0);
                                                    while (iZzl < i40) {
                                                        int iZza18 = zzbl.zza(bArr6, iZzl, zzbkVar9);
                                                        if (i39 == zzbkVar9.zza) {
                                                            iZzl = zzbl.zzc(bArr6, iZza18, zzbkVar9);
                                                            zzbmVar2.zzf(zzbkVar9.zzb != 0);
                                                        } else {
                                                            i35 = i39;
                                                            iZza2 = iZzl;
                                                            bArr2 = bArr6;
                                                            i38 = i40;
                                                            zzbkVar8 = zzbkVar9;
                                                            if (iZza2 == i36) {
                                                            }
                                                        }
                                                    }
                                                    i35 = i39;
                                                    iZza2 = iZzl;
                                                    bArr2 = bArr6;
                                                    i38 = i40;
                                                    zzbkVar8 = zzbkVar9;
                                                    if (iZza2 == i36) {
                                                    }
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 26:
                                            bArr6 = bArr;
                                            i40 = i2;
                                            zzbkVar9 = zzbkVar;
                                            i34 = i55;
                                            i5 = i58;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i41 = i90;
                                            zzda zzdaVar9 = zzdaVarZzg;
                                            i39 = i56;
                                            if (i63 != 2) {
                                                i37 = i41;
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            } else if ((j3 & 536870912) == 0) {
                                                iZza2 = zzbl.zza(bArr6, i36, zzbkVar9);
                                                int i118 = zzbkVar9.zza;
                                                if (i118 < 0) {
                                                    throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i118 == 0) {
                                                    zzdaVar9.add("");
                                                } else {
                                                    zzdaVar9.add(new String(bArr6, iZza2, i118, zzdb.zza));
                                                    iZza2 += i118;
                                                }
                                                while (iZza2 < i40) {
                                                    int iZza19 = zzbl.zza(bArr6, iZza2, zzbkVar9);
                                                    if (i39 == zzbkVar9.zza) {
                                                        iZza2 = zzbl.zza(bArr6, iZza19, zzbkVar9);
                                                        int i119 = zzbkVar9.zza;
                                                        if (i119 < 0) {
                                                            throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i119 == 0) {
                                                            zzdaVar9.add("");
                                                        } else {
                                                            zzdaVar9.add(new String(bArr6, iZza2, i119, zzdb.zza));
                                                            iZza2 += i119;
                                                        }
                                                    } else {
                                                        i35 = i39;
                                                        bArr2 = bArr6;
                                                        i38 = i40;
                                                        zzbkVar8 = zzbkVar9;
                                                        i37 = i41;
                                                        if (iZza2 == i36) {
                                                        }
                                                    }
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                i37 = i41;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                iZza2 = zzbl.zza(bArr6, i36, zzbkVar9);
                                                int i120 = zzbkVar9.zza;
                                                if (i120 < 0) {
                                                    throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i120 == 0) {
                                                    zzdaVar9.add("");
                                                    i37 = i41;
                                                } else {
                                                    int i121 = iZza2 + i120;
                                                    if (!zzfd.zza(bArr6, iZza2, i121)) {
                                                        throw new zzdd("Protocol message had invalid UTF-8.");
                                                    }
                                                    i37 = i41;
                                                    zzdaVar9.add(new String(bArr6, iZza2, i120, zzdb.zza));
                                                    iZza2 = i121;
                                                }
                                                while (iZza2 < i40) {
                                                    int iZza20 = zzbl.zza(bArr6, iZza2, zzbkVar9);
                                                    if (i39 == zzbkVar9.zza) {
                                                        iZza2 = zzbl.zza(bArr6, iZza20, zzbkVar9);
                                                        int i122 = zzbkVar9.zza;
                                                        if (i122 < 0) {
                                                            throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i122 == 0) {
                                                            zzdaVar9.add("");
                                                        } else {
                                                            int i123 = iZza2 + i122;
                                                            if (!zzfd.zza(bArr6, iZza2, i123)) {
                                                                throw new zzdd("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzdaVar9.add(new String(bArr6, iZza2, i122, zzdb.zza));
                                                            iZza2 = i123;
                                                        }
                                                    } else {
                                                        i35 = i39;
                                                        bArr2 = bArr6;
                                                        i38 = i40;
                                                        zzbkVar8 = zzbkVar9;
                                                        if (iZza2 == i36) {
                                                        }
                                                    }
                                                }
                                                i35 = i39;
                                                bArr2 = bArr6;
                                                i38 = i40;
                                                zzbkVar8 = zzbkVar9;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 27:
                                            bArr7 = bArr;
                                            i42 = i2;
                                            zzbkVar10 = zzbkVar;
                                            zzda zzdaVar10 = zzdaVarZzg;
                                            i34 = i55;
                                            i5 = i58;
                                            i43 = i56;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i41 = i90;
                                            if (i63 == 2) {
                                                int iZzm = zzbl.zzm(zzp(i91), i43, bArr7, i36, i42, zzdaVar10, zzbkVar10);
                                                i36 = i36;
                                                i35 = i43;
                                                iZza2 = iZzm;
                                                i38 = i42;
                                                zzbkVar8 = zzbkVar10;
                                                i37 = i41;
                                                bArr2 = bArr7;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                i35 = i43;
                                                bArr2 = bArr7;
                                                i38 = i42;
                                                zzbkVar8 = zzbkVar10;
                                                i37 = i41;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 28:
                                            bArr7 = bArr;
                                            i42 = i2;
                                            zzbkVar10 = zzbkVar;
                                            zzda zzdaVar11 = zzdaVarZzg;
                                            i34 = i55;
                                            i5 = i58;
                                            i43 = i56;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i41 = i90;
                                            if (i63 == 2) {
                                                iZza2 = zzbl.zza(bArr7, i36, zzbkVar10);
                                                int i124 = zzbkVar10.zza;
                                                if (i124 < 0) {
                                                    throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i124 > bArr7.length - iZza2) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i124 == 0) {
                                                    zzdaVar11.add(zzbu.zzb);
                                                } else {
                                                    zzdaVar11.add(zzbu.zzi(bArr7, iZza2, i124));
                                                    iZza2 += i124;
                                                }
                                                while (iZza2 < i42) {
                                                    int iZza21 = zzbl.zza(bArr7, iZza2, zzbkVar10);
                                                    if (i43 == zzbkVar10.zza) {
                                                        iZza2 = zzbl.zza(bArr7, iZza21, zzbkVar10);
                                                        int i125 = zzbkVar10.zza;
                                                        if (i125 < 0) {
                                                            throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i125 > bArr7.length - iZza2) {
                                                            throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i125 == 0) {
                                                            zzdaVar11.add(zzbu.zzb);
                                                        } else {
                                                            zzdaVar11.add(zzbu.zzi(bArr7, iZza2, i125));
                                                            iZza2 += i125;
                                                        }
                                                    } else {
                                                        i35 = i43;
                                                        bArr2 = bArr7;
                                                        i38 = i42;
                                                        zzbkVar8 = zzbkVar10;
                                                        i37 = i41;
                                                        if (iZza2 == i36) {
                                                        }
                                                    }
                                                }
                                                i35 = i43;
                                                bArr2 = bArr7;
                                                i38 = i42;
                                                zzbkVar8 = zzbkVar10;
                                                i37 = i41;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            i35 = i43;
                                            bArr2 = bArr7;
                                            i38 = i42;
                                            zzbkVar8 = zzbkVar10;
                                            i37 = i41;
                                            iZza2 = i36;
                                            if (iZza2 == i36) {
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr7 = bArr;
                                            i42 = i2;
                                            zzbkVar10 = zzbkVar;
                                            zzda zzdaVar12 = zzdaVarZzg;
                                            i34 = i55;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i37 = i90;
                                            if (i63 == 2) {
                                                iZzk = zzbl.zzl(bArr7, i36, zzdaVar12, zzbkVar10);
                                                i43 = i56;
                                                zzdaVar = zzdaVar12;
                                            } else if (i63 == 0) {
                                                i43 = i56;
                                                zzdaVar = zzdaVar12;
                                                iZzk = zzbl.zzk(i43, bArr7, i36, i42, zzdaVar, zzbkVar10);
                                                bArr7 = bArr7;
                                            } else {
                                                i5 = i58;
                                                i38 = i42;
                                                zzbkVar8 = zzbkVar10;
                                                i35 = i56;
                                                bArr2 = bArr7;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            zzcw zzcwVarZzr3 = zzeaVar.zzr(i91);
                                            zzet zzetVar = zzeaVar.zzl;
                                            int i126 = zzek.zza;
                                            if (zzcwVarZzr3 == null) {
                                                i44 = iZzk;
                                                i5 = i58;
                                                i41 = i37;
                                            } else if (zzdaVar != null) {
                                                int size2 = zzdaVar.size();
                                                i44 = iZzk;
                                                Object objZzF = null;
                                                int i127 = 0;
                                                int i128 = 0;
                                                while (i127 < size2) {
                                                    int i129 = i58;
                                                    Integer num = (Integer) zzdaVar.get(i127);
                                                    int iIntValue = num.intValue();
                                                    if (zzcwVarZzr3.zza(iIntValue)) {
                                                        if (i127 != i128) {
                                                            zzdaVar.set(i128, num);
                                                        }
                                                        i128++;
                                                        i45 = i37;
                                                    } else {
                                                        i45 = i37;
                                                        objZzF = zzek.zzF(obj17, i45, iIntValue, objZzF, zzetVar);
                                                    }
                                                    i127++;
                                                    i37 = i45;
                                                    i58 = i129;
                                                }
                                                i5 = i58;
                                                i41 = i37;
                                                if (i128 != size2) {
                                                    zzdaVar.subList(i128, size2).clear();
                                                }
                                            } else {
                                                i44 = iZzk;
                                                i5 = i58;
                                                i41 = i37;
                                                Iterator it = zzdaVar.iterator();
                                                Object objZzF2 = null;
                                                while (it.hasNext()) {
                                                    int iIntValue2 = ((Integer) it.next()).intValue();
                                                    if (!zzcwVarZzr3.zza(iIntValue2)) {
                                                        objZzF2 = zzek.zzF(obj17, i41, iIntValue2, objZzF2, zzetVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iZza2 = i44;
                                            i35 = i43;
                                            bArr2 = bArr7;
                                            i38 = i42;
                                            zzbkVar8 = zzbkVar10;
                                            i37 = i41;
                                            if (iZza2 == i36) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr7 = bArr;
                                            i46 = i2;
                                            zzbkVar11 = zzbkVar;
                                            zzda zzdaVar13 = zzdaVarZzg;
                                            i34 = i55;
                                            i47 = i56;
                                            i36 = i89;
                                            unsafe4 = unsafe8;
                                            i37 = i90;
                                            if (i63 == 2) {
                                                int i130 = zzbl.zza;
                                                zzcs zzcsVar3 = (zzcs) zzdaVar13;
                                                iZza5 = zzbl.zza(bArr7, i36, zzbkVar11);
                                                int i131 = zzbkVar11.zza + iZza5;
                                                while (iZza5 < i131) {
                                                    iZza5 = zzbl.zza(bArr7, iZza5, zzbkVar11);
                                                    zzcsVar3.zzf(zzbw.zzb(zzbkVar11.zza));
                                                }
                                                if (iZza5 != i131) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i38 = i46;
                                                iZza2 = iZza5;
                                                zzbkVar8 = zzbkVar11;
                                                i35 = i47;
                                                i5 = i58;
                                                bArr2 = bArr7;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                if (i63 == 0) {
                                                    int i132 = zzbl.zza;
                                                    zzcs zzcsVar4 = (zzcs) zzdaVar13;
                                                    iZza4 = zzbl.zza(bArr7, i36, zzbkVar11);
                                                    zzcsVar4.zzf(zzbw.zzb(zzbkVar11.zza));
                                                    while (iZza4 < i46) {
                                                        int iZza22 = zzbl.zza(bArr7, iZza4, zzbkVar11);
                                                        if (i47 == zzbkVar11.zza) {
                                                            iZza4 = zzbl.zza(bArr7, iZza22, zzbkVar11);
                                                            zzcsVar4.zzf(zzbw.zzb(zzbkVar11.zza));
                                                        } else {
                                                            iZza2 = iZza4;
                                                            i38 = i46;
                                                            zzbkVar8 = zzbkVar11;
                                                            i35 = i47;
                                                            i5 = i58;
                                                            bArr2 = bArr7;
                                                            if (iZza2 == i36) {
                                                            }
                                                        }
                                                    }
                                                    iZza2 = iZza4;
                                                    i38 = i46;
                                                    zzbkVar8 = zzbkVar11;
                                                    i35 = i47;
                                                    i5 = i58;
                                                    bArr2 = bArr7;
                                                    if (iZza2 == i36) {
                                                    }
                                                }
                                                i38 = i46;
                                                zzbkVar8 = zzbkVar11;
                                                i35 = i47;
                                                i5 = i58;
                                                bArr2 = bArr7;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr7 = bArr;
                                            i46 = i2;
                                            zzbkVar11 = zzbkVar;
                                            zzda zzdaVar14 = zzdaVarZzg;
                                            i34 = i55;
                                            i47 = i56;
                                            i36 = i89;
                                            if (i63 == 2) {
                                                int i133 = zzbl.zza;
                                                zzdm zzdmVar5 = (zzdm) zzdaVar14;
                                                iZza5 = zzbl.zza(bArr7, i36, zzbkVar11);
                                                int i134 = zzbkVar11.zza + iZza5;
                                                while (iZza5 < i134) {
                                                    iZza5 = zzbl.zzc(bArr7, iZza5, zzbkVar11);
                                                    zzdmVar5.zzf(zzbw.zzc(zzbkVar11.zzb));
                                                    i90 = i90;
                                                    unsafe8 = unsafe8;
                                                }
                                                unsafe4 = unsafe8;
                                                i37 = i90;
                                                if (iZza5 != i134) {
                                                    throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i38 = i46;
                                                iZza2 = iZza5;
                                                zzbkVar8 = zzbkVar11;
                                                i35 = i47;
                                                i5 = i58;
                                                bArr2 = bArr7;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                unsafe4 = unsafe8;
                                                i37 = i90;
                                                if (i63 == 0) {
                                                    int i135 = zzbl.zza;
                                                    zzdm zzdmVar6 = (zzdm) zzdaVar14;
                                                    iZza4 = zzbl.zzc(bArr7, i36, zzbkVar11);
                                                    zzdmVar6.zzf(zzbw.zzc(zzbkVar11.zzb));
                                                    while (iZza4 < i46) {
                                                        int iZza23 = zzbl.zza(bArr7, iZza4, zzbkVar11);
                                                        if (i47 == zzbkVar11.zza) {
                                                            iZza4 = zzbl.zzc(bArr7, iZza23, zzbkVar11);
                                                            zzdmVar6.zzf(zzbw.zzc(zzbkVar11.zzb));
                                                        } else {
                                                            iZza2 = iZza4;
                                                            i38 = i46;
                                                            zzbkVar8 = zzbkVar11;
                                                            i35 = i47;
                                                            i5 = i58;
                                                            bArr2 = bArr7;
                                                            if (iZza2 == i36) {
                                                            }
                                                        }
                                                    }
                                                    iZza2 = iZza4;
                                                    i38 = i46;
                                                    zzbkVar8 = zzbkVar11;
                                                    i35 = i47;
                                                    i5 = i58;
                                                    bArr2 = bArr7;
                                                    if (iZza2 == i36) {
                                                    }
                                                }
                                                i38 = i46;
                                                zzbkVar8 = zzbkVar11;
                                                i35 = i47;
                                                i5 = i58;
                                                bArr2 = bArr7;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                        default:
                                            if (i63 == 3) {
                                                int i136 = (i56 & (-8)) | 4;
                                                zzda zzdaVar15 = zzdaVarZzg;
                                                zzei zzeiVarZzp = zzeaVar.zzp(i91);
                                                byte[] bArr9 = bArr;
                                                int iZzh = zzbl.zzh(zzeiVarZzp, bArr9, i89, i2, i136, zzbkVar);
                                                zzdaVar15.add(zzbkVar.zzc);
                                                while (iZzh < i2) {
                                                    int iZza24 = zzbl.zza(bArr9, iZzh, zzbkVar);
                                                    zzei zzeiVar = zzeiVarZzp;
                                                    if (i56 == zzbkVar.zza) {
                                                        zzeiVarZzp = zzeiVar;
                                                        iZzh = zzbl.zzh(zzeiVarZzp, bArr9, iZza24, i2, i136, zzbkVar);
                                                        zzdaVar15.add(zzbkVar.zzc);
                                                        bArr9 = bArr9;
                                                        i55 = i55;
                                                    } else {
                                                        i34 = i55;
                                                        i36 = i89;
                                                        i35 = i56;
                                                        iZza2 = iZzh;
                                                        unsafe4 = unsafe8;
                                                        i37 = i90;
                                                        i5 = i58;
                                                        bArr2 = bArr9;
                                                        i38 = i2;
                                                        zzbkVar8 = zzbkVar;
                                                        if (iZza2 == i36) {
                                                        }
                                                    }
                                                }
                                                i34 = i55;
                                                i36 = i89;
                                                i35 = i56;
                                                iZza2 = iZzh;
                                                unsafe4 = unsafe8;
                                                i37 = i90;
                                                i5 = i58;
                                                bArr2 = bArr9;
                                                i38 = i2;
                                                zzbkVar8 = zzbkVar;
                                                if (iZza2 == i36) {
                                                }
                                            } else {
                                                i34 = i55;
                                                bArr2 = bArr;
                                                i5 = i58;
                                                i35 = i56;
                                                i36 = i89;
                                                unsafe4 = unsafe8;
                                                i37 = i90;
                                                i38 = i2;
                                                zzbkVar8 = zzbkVar;
                                                iZza2 = i36;
                                                if (iZza2 == i36) {
                                                }
                                            }
                                            break;
                                    }
                                }
                            } else if (i63 == 2) {
                                zzda zzdaVarZzg2 = (zzda) unsafe7.getObject(obj17, j);
                                if (!zzdaVarZzg2.zza()) {
                                    int size3 = zzdaVarZzg2.size();
                                    zzdaVarZzg2 = zzdaVarZzg2.zzg(size3 == 0 ? 10 : size3 + size3);
                                    unsafe7.putObject(obj17, j, zzdaVarZzg2);
                                }
                                bArr8 = bArr;
                                i51 = i2;
                                zzbkVar13 = zzbkVar;
                                iZza7 = zzbl.zzm(zzeaVar.zzp(i91), i56, bArr8, i89, i2, zzdaVarZzg2, zzbkVar);
                                obj5 = obj;
                                unsafe5 = unsafe7;
                                i57 = i90;
                                i54 = i91;
                                i53 = i11;
                                i52 = 0;
                            } else {
                                bArr2 = bArr;
                                i30 = i55;
                                i5 = i58;
                                i31 = i56;
                                i32 = i89;
                                obj2 = obj17;
                                i33 = i90;
                                zzbkVar7 = zzbkVar;
                            }
                            unsafe = unsafe7;
                            i12 = i31;
                            zzbkVar2 = zzbkVar7;
                            i8 = i32;
                            i54 = i91;
                            i9 = i33;
                            i55 = i30;
                            i4 = i3;
                        }
                    }
                    if (i12 != i4 && i4 != 0) {
                        i51 = i2;
                        i6 = i12;
                        iZza7 = i8;
                        i7 = i13;
                    } else if (!zzeaVar.zzh) {
                        zzce zzceVar = zzbkVar2.zzd;
                        int i137 = zzce.zzb;
                        int i138 = zzbj.zza;
                        if (zzceVar != zzce.zza) {
                            zzdx zzdxVar = zzeaVar.zzg;
                            int i139 = zzbl.zza;
                            if (zzceVar.zzb(zzdxVar, i9) != null) {
                                throw null;
                            }
                            i51 = i2;
                            iZzn = zzbl.zzn(i12, bArr2, i8, i51, zzg(obj2), zzbkVar);
                            i56 = i12;
                        } else {
                            i56 = i12;
                            i51 = i2;
                            iZzn = zzbl.zzn(i56, bArr, i8, i51, zzg(obj2), zzbkVar);
                        }
                        iZza7 = iZzn;
                        bArr8 = bArr;
                        zzbkVar13 = zzbkVar;
                        unsafe5 = unsafe;
                        i57 = i9;
                        obj5 = obj2;
                        i53 = i11;
                        i52 = i10;
                        i58 = i5;
                    }
                } else {
                    if (i62 >= zzeaVar.zze && i62 <= zzeaVar.zzf) {
                        iZzN = zzeaVar.zzN(i62, i52);
                    }
                    if (iZzN != i53) {
                    }
                    if (i12 != i4) {
                    }
                    if (!zzeaVar.zzh) {
                    }
                }
            }
            i4 = i3;
            unsafe = unsafe5;
            i5 = i58;
            obj2 = obj5;
            i6 = i56;
            i7 = 1048575;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        zzh(obj, bArr, i, i2, 0, zzbkVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.wearable_oem.zzei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzj(Object obj) {
        if (zzA(obj)) {
            if (obj instanceof zzcr) {
                zzcr zzcrVar = (zzcr) obj;
                zzcrVar.zzR(Integer.MAX_VALUE);
                zzcrVar.zza = 0;
                zzcrVar.zzM();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzx = zzx(i);
                int i2 = 1048575 & iZzx;
                int iZzz = zzz(iZzx);
                long j = i2;
                if (iZzz != 9) {
                    if (iZzz != 60 && iZzz != 68) {
                        switch (iZzz) {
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
                                ((zzda) zzfa.zzn(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzdr) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzL(obj, iArr[i], i)) {
                        zzp(i).zzj(zzb.getObject(obj, j));
                    }
                } else if (zzJ(obj, i)) {
                    zzp(i).zzj(zzb.getObject(obj, j));
                }
            }
            this.zzl.zza(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.google.android.gms.internal.wearable_oem.zzei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzx = zzx(i7);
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
            if ((268435456 & iZzx) != 0 && !zzI(obj, i2, i, i3, i11)) {
                return false;
            }
            int iZzz = zzz(iZzx);
            if (iZzz == 9 || iZzz == 17) {
                if (zzI(obj, i2, i, i3, i11) && !zzw(obj, iZzx, zzp(i2))) {
                    return false;
                }
            } else if (iZzz == 27) {
                List list = (List) zzfa.zzn(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzei zzeiVarZzp = zzp(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzeiVarZzp.zzk(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (iZzz == 60 || iZzz == 68) {
                if (zzL(obj, i8, i2) && !zzw(obj, iZzx, zzp(i2))) {
                    return false;
                }
            } else if (iZzz != 49) {
                if (iZzz == 50 && !((zzdr) zzfa.zzn(obj, iZzx & 1048575)).isEmpty()) {
                    throw null;
                }
            }
            i5++;
            i6 = i;
            i4 = i3;
        }
        return !this.zzh || ((zzco) obj).zzb.zze();
    }
}
