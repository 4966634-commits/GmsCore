package com.google.android.gms.internal.smartdevice;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzdu<T> implements zzec<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzev.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzdr zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzeo zzl;

    private zzdu(int[] iArr, Object[] objArr, int i, int i2, zzdr zzdrVar, boolean z, int[] iArr2, int i3, int i4, zzdw zzdwVar, zzde zzdeVar, zzeo zzeoVar, zzcd zzcdVar, zzdm zzdmVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzh = zzdrVar instanceof zzcp;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzeoVar;
        this.zzg = zzdrVar;
    }

    private final void zzA(Object obj, Object obj2, int i) {
        if (zzJ(obj2, i)) {
            int iZzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzec zzecVarZzt = zzt(i);
            if (!zzJ(obj, i)) {
                if (zzM(object)) {
                    Object objZzd = zzecVarZzt.zzd();
                    zzecVarZzt.zzf(objZzd, object);
                    unsafe.putObject(obj, j, objZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzM(object2)) {
                Object objZzd2 = zzecVarZzt.zzd();
                zzecVarZzt.zzf(objZzd2, object2);
                unsafe.putObject(obj, j, objZzd2);
                object2 = objZzd2;
            }
            zzecVarZzt.zzf(object2, object);
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzN(obj2, i2, i)) {
            int iZzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzec zzecVarZzt = zzt(i);
            if (!zzN(obj, i2, i)) {
                if (zzM(object)) {
                    Object objZzd = zzecVarZzt.zzd();
                    zzecVarZzt.zzf(objZzd, object);
                    unsafe.putObject(obj, j, objZzd);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzM(object2)) {
                Object objZzd2 = zzecVarZzt.zzd();
                zzecVarZzt.zzf(objZzd2, object2);
                unsafe.putObject(obj, j, objZzd2);
                object2 = objZzd2;
            }
            zzecVarZzt.zzf(object2, object);
        }
    }

    private final void zzC(Object obj, int i, zzeb zzebVar) throws IOException {
        long j = i & 1048575;
        if (zzI(i)) {
            zzev.zzs(obj, j, zzebVar.zzs());
        } else if (this.zzh) {
            zzev.zzs(obj, j, zzebVar.zzr());
        } else {
            zzev.zzs(obj, j, zzebVar.zzp());
        }
    }

    private final void zzD(Object obj, int i) {
        int iZzn = zzn(i);
        long j = 1048575 & iZzn;
        if (j == 1048575) {
            return;
        }
        zzev.zzq(obj, j, (1 << (iZzn >>> 20)) | zzev.zzd(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzev.zzq(obj, zzn(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzq(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzq(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzJ(obj, i) == zzJ(obj2, i);
    }

    private static boolean zzI(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzJ(Object obj, int i) {
        int iZzn = zzn(i);
        long j = iZzn & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzn >>> 20)) & zzev.zzd(obj, j)) != 0;
        }
        int iZzq = zzq(i);
        long j2 = iZzq & 1048575;
        switch (zzp(iZzq)) {
            case 0:
                return Double.doubleToRawLongBits(zzev.zzb(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzev.zzc(obj, j2)) != 0;
            case 2:
                return zzev.zzf(obj, j2) != 0;
            case 3:
                return zzev.zzf(obj, j2) != 0;
            case 4:
                return zzev.zzd(obj, j2) != 0;
            case 5:
                return zzev.zzf(obj, j2) != 0;
            case 6:
                return zzev.zzd(obj, j2) != 0;
            case 7:
                return zzev.zzw(obj, j2);
            case 8:
                Object objZzh = zzev.zzh(obj, j2);
                if (objZzh instanceof String) {
                    return !((String) objZzh).isEmpty();
                }
                if (objZzh instanceof zzbu) {
                    return !zzbu.zzb.equals(objZzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzev.zzh(obj, j2) != null;
            case 10:
                return !zzbu.zzb.equals(zzev.zzh(obj, j2));
            case 11:
                return zzev.zzd(obj, j2) != 0;
            case 12:
                return zzev.zzd(obj, j2) != 0;
            case 13:
                return zzev.zzd(obj, j2) != 0;
            case 14:
                return zzev.zzf(obj, j2) != 0;
            case 15:
                return zzev.zzd(obj, j2) != 0;
            case 16:
                return zzev.zzf(obj, j2) != 0;
            case 17:
                return zzev.zzh(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzK(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzJ(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzL(Object obj, int i, zzec zzecVar) {
        return zzecVar.zzj(zzev.zzh(obj, i & 1048575));
    }

    private static boolean zzM(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzcp) {
            return ((zzcp) obj).zzC();
        }
        return true;
    }

    private final boolean zzN(Object obj, int i, int i2) {
        return zzev.zzd(obj, (long) (zzn(i2) & 1048575)) == i;
    }

    public static zzep zzc(Object obj) {
        zzcp zzcpVar = (zzcp) obj;
        zzep zzepVar = zzcpVar.zzc;
        if (zzepVar != zzep.zza()) {
            return zzepVar;
        }
        zzep zzepVarZzd = zzep.zzd();
        zzcpVar.zzc = zzepVarZzd;
        return zzepVarZzd;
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
    public static zzdu zzk(Class cls, zzdo zzdoVar, zzdw zzdwVar, zzde zzdeVar, zzeo zzeoVar, zzcd zzcdVar, zzdm zzdmVar) {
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
        Field fieldZzy;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldZzy2;
        Object obj2;
        Field fieldZzy3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zzdoVar instanceof zzea)) {
            throw null;
        }
        zzea zzeaVar = (zzea) zzdoVar;
        String strZzd = zzeaVar.zzd();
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
        Object[] objArrZze = zzeaVar.zze();
        Class<?> cls2 = zzeaVar.zza().getClass();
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
            zzea zzeaVar2 = zzeaVar;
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
                    } else if (zzeaVar2.zzc() == 1 || i78 != 0) {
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
                        fieldZzy2 = zzy(cls2, (String) obj);
                        objArrZze[i87] = fieldZzy2;
                    } else {
                        fieldZzy2 = (Field) obj;
                    }
                    int i89 = i7;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy2);
                    int i90 = i87 + 1;
                    obj2 = objArrZze[i90];
                    i19 = i89;
                    if (obj2 instanceof Field) {
                        fieldZzy3 = zzy(cls2, (String) obj2);
                        objArrZze[i90] = fieldZzy3;
                    } else {
                        fieldZzy3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy3);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy2);
                int i902 = i872 + 1;
                obj2 = objArrZze[i902];
                i19 = i892;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy3);
                str = strZzd;
                i22 = i882;
                i17 = i83;
                i21 = 0;
                c = 55296;
            } else {
                i18 = length;
                i19 = i7;
                int i91 = i6 + 1;
                Field fieldZzy4 = zzy(cls2, (String) objArrZze[i6]);
                if (i77 == 9 || i77 == 17) {
                    i20 = i91;
                    int i92 = i68 / 3;
                    objArr[i92 + i92 + 1] = fieldZzy4.getType();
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
                        if (zzeaVar2.zzc() == 1 || i78 != 0) {
                            i6 += 2;
                            int i93 = i68 / 3;
                            objArr[i93 + i93 + 1] = objArrZze[i91];
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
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
                                    fieldZzy = (Field) obj3;
                                } else {
                                    fieldZzy = zzy(cls2, (String) obj3);
                                    objArrZze[i97] = fieldZzy;
                                }
                                int i98 = iCharAt13;
                                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzy);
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
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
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
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        } else {
                            i6 = i99;
                            i65 = i100;
                            i78 = 0;
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        }
                    } else {
                        i20 = i91;
                    }
                    int i103 = i68 / 3;
                    objArr[i103 + i103 + i25] = objArrZze[i24];
                    str = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                    if ((iCharAt11 & 4096) != 0) {
                    }
                }
                str = strZzd;
                i6 = i20;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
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
            zzeaVar = zzeaVar2;
            length = i18;
            i7 = i19;
        }
        return new zzdu(iArr3, objArr, i2, i4, zzeaVar.zza(), false, iArr, i5, i63, zzdwVar, zzdeVar, zzeoVar, zzcdVar, zzdmVar);
    }

    private static int zzl(Object obj, long j) {
        return ((Integer) zzev.zzh(obj, j)).intValue();
    }

    private final int zzm(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzo(i, 0);
    }

    private final int zzn(int i) {
        return this.zzc[i + 2];
    }

    private final int zzo(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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

    private static int zzp(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzq(int i) {
        return this.zzc[i + 1];
    }

    private static long zzr(Object obj, long j) {
        return ((Long) zzev.zzh(obj, j)).longValue();
    }

    private final zzct zzs(int i) {
        int i2 = i / 3;
        return (zzct) this.zzd[i2 + i2 + 1];
    }

    private final zzec zzt(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzec zzecVar = (zzec) objArr[i3];
        if (zzecVar != null) {
            return zzecVar;
        }
        zzec zzecVarZzb = zzdz.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzecVarZzb;
        return zzecVarZzb;
    }

    private final Object zzu(Object obj, int i, Object obj2, zzeo zzeoVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzh = zzev.zzh(obj, zzq(i) & 1048575);
        if (objZzh == null || zzs(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzv(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzw(Object obj, int i) {
        zzec zzecVarZzt = zzt(i);
        int iZzq = zzq(i) & 1048575;
        if (!zzJ(obj, i)) {
            return zzecVarZzt.zzd();
        }
        Object object = zzb.getObject(obj, iZzq);
        if (zzM(object)) {
            return object;
        }
        Object objZzd = zzecVarZzt.zzd();
        if (object != null) {
            zzecVarZzt.zzf(objZzd, object);
        }
        return objZzd;
    }

    private final Object zzx(Object obj, int i, int i2) {
        zzec zzecVarZzt = zzt(i2);
        if (!zzN(obj, i, i2)) {
            return zzecVarZzt.zzd();
        }
        Object object = zzb.getObject(obj, zzq(i2) & 1048575);
        if (zzM(object)) {
            return object;
        }
        Object objZzd = zzecVarZzt.zzd();
        if (object != null) {
            zzecVarZzt.zzf(objZzd, object);
        }
        return objZzd;
    }

    private static Field zzy(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzz(Object obj) {
        if (!zzM(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final int zza(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzq = zzq(i4);
            int[] iArr = this.zzc;
            int i5 = 1048575 & iZzq;
            int iZzp = zzp(iZzq);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iZzp) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzev.zzb(obj, j));
                    byte[] bArr = zzcv.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzev.zzc(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zzev.zzf(obj, j);
                    byte[] bArr2 = zzcv.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zzev.zzf(obj, j);
                    byte[] bArr3 = zzcv.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzd(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zzev.zzf(obj, j);
                    byte[] bArr4 = zzcv.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzd(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = zzcv.zza(zzev.zzw(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) zzev.zzh(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objZzh = zzev.zzh(obj, j);
                    if (objZzh != null) {
                        iHashCode = objZzh.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzh(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzd(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzd(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzd(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zzev.zzf(obj, j);
                    byte[] bArr5 = zzcv.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzd(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zzev.zzf(obj, j);
                    byte[] bArr6 = zzcv.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objZzh2 = zzev.zzh(obj, j);
                    if (objZzh2 != null) {
                        iHashCode = objZzh2.hashCode();
                    }
                    i3 = i2 + iHashCode;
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
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzh(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = zzev.zzh(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) zzev.zzh(obj, j)).doubleValue());
                        byte[] bArr7 = zzcv.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) zzev.zzh(obj, j)).floatValue());
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzr(obj, j);
                        byte[] bArr8 = zzcv.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzr(obj, j);
                        byte[] bArr9 = zzcv.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzr(obj, j);
                        byte[] bArr10 = zzcv.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzcv.zza(((Boolean) zzev.zzh(obj, j)).booleanValue());
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) zzev.zzh(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzev.zzh(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzev.zzh(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzr(obj, j);
                        byte[] bArr11 = zzcv.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzr(obj, j);
                        byte[] bArr12 = zzcv.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzN(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzev.zzh(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return (i3 * 53) + ((zzcp) obj).zzc.hashCode();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int zzb(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.smartdevice.zzbk r39) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.smartdevice.zzdu.zzb(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.smartdevice.zzbk):int");
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final Object zzd() {
        return ((zzcp) this.zzg).zzk();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    @Override // com.google.android.gms.internal.smartdevice.zzec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zze(Object obj) {
        if (zzM(obj)) {
            if (obj instanceof zzcp) {
                zzcp zzcpVar = (zzcp) obj;
                zzcpVar.zzA(Integer.MAX_VALUE);
                zzcpVar.zza = 0;
                zzcpVar.zzy();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzq = zzq(i);
                int i2 = 1048575 & iZzq;
                int iZzp = zzp(iZzq);
                long j = i2;
                if (iZzp != 9) {
                    if (iZzp != 60 && iZzp != 68) {
                        switch (iZzp) {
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
                                ((zzcu) zzev.zzh(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzdl) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzN(obj, this.zzc[i], i)) {
                        zzt(i).zze(zzb.getObject(obj, j));
                    }
                } else if (zzJ(obj, i)) {
                    zzt(i).zze(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzi(obj);
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final void zzf(Object obj, Object obj2) {
        zzz(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzq = zzq(i);
            int i2 = 1048575 & iZzq;
            int[] iArr = this.zzc;
            int iZzp = zzp(iZzq);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzp) {
                case 0:
                    if (zzJ(obj2, i)) {
                        zzev.zzo(obj, j, zzev.zzb(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzJ(obj2, i)) {
                        zzev.zzp(obj, j, zzev.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzJ(obj2, i)) {
                        zzev.zzr(obj, j, zzev.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzJ(obj2, i)) {
                        zzev.zzr(obj, j, zzev.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzJ(obj2, i)) {
                        zzev.zzq(obj, j, zzev.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzJ(obj2, i)) {
                        zzev.zzr(obj, j, zzev.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzJ(obj2, i)) {
                        zzev.zzq(obj, j, zzev.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzJ(obj2, i)) {
                        zzev.zzn(obj, j, zzev.zzw(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzJ(obj2, i)) {
                        zzev.zzs(obj, j, zzev.zzh(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzA(obj, obj2, i);
                    break;
                case 10:
                    if (zzJ(obj2, i)) {
                        zzev.zzs(obj, j, zzev.zzh(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzJ(obj2, i)) {
                        zzev.zzq(obj, j, zzev.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzJ(obj2, i)) {
                        zzev.zzq(obj, j, zzev.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzJ(obj2, i)) {
                        zzev.zzq(obj, j, zzev.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzJ(obj2, i)) {
                        zzev.zzr(obj, j, zzev.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzJ(obj2, i)) {
                        zzev.zzq(obj, j, zzev.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzJ(obj2, i)) {
                        zzev.zzr(obj, j, zzev.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzA(obj, obj2, i);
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
                    zzcu zzcuVarZzd = (zzcu) zzev.zzh(obj, j);
                    zzcu zzcuVar = (zzcu) zzev.zzh(obj2, j);
                    int size = zzcuVarZzd.size();
                    int size2 = zzcuVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzcuVarZzd.zzc()) {
                            zzcuVarZzd = zzcuVarZzd.zzd(size2 + size);
                        }
                        zzcuVarZzd.addAll(zzcuVar);
                    }
                    if (size > 0) {
                        zzcuVar = zzcuVarZzd;
                    }
                    zzev.zzs(obj, j, zzcuVar);
                    break;
                case 50:
                    int i4 = zzee.zza;
                    zzev.zzs(obj, j, zzdm.zzb(zzev.zzh(obj, j), zzev.zzh(obj2, j)));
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
                    if (zzN(obj2, i3, i)) {
                        zzev.zzs(obj, j, zzev.zzh(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzB(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzN(obj2, i3, i)) {
                        zzev.zzs(obj, j, zzev.zzh(obj2, j));
                        zzE(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzB(obj, obj2, i);
                    break;
            }
        }
        zzee.zzd(this.zzl, obj, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05b1 A[LOOP:2: B:202:0x05ad->B:204:0x05b1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0575 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.smartdevice.zzec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzg(Object obj, zzeb zzebVar, zzcc zzccVar) throws Throwable {
        zzdu<T> zzduVar;
        Object obj2;
        Throwable th;
        int i;
        zzeo zzeoVar;
        Object obj3;
        zzdu<T> zzduVar2;
        Object obj4;
        zzccVar.getClass();
        zzz(obj);
        zzeo zzeoVar2 = this.zzl;
        Object objZza = null;
        while (true) {
            try {
                int iZzc = zzebVar.zzc();
                int iZzm = this.zzm(iZzc);
                if (iZzm >= 0) {
                    obj4 = obj;
                    zzeoVar = zzeoVar2;
                    zzduVar2 = this;
                    obj3 = objZza;
                    try {
                        int iZzq = zzduVar2.zzq(iZzm);
                        try {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = obj4;
                            }
                        } catch (zzcw unused) {
                            obj2 = obj4;
                        }
                        switch (zzp(iZzq)) {
                            case 0:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzo(obj2, iZzq & 1048575, zzebVar.zza());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 1:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzp(obj2, iZzq & 1048575, zzebVar.zzb());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 2:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzr(obj2, iZzq & 1048575, zzebVar.zzl());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 3:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzr(obj2, iZzq & 1048575, zzebVar.zzo());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 4:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzq(obj2, iZzq & 1048575, zzebVar.zzg());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 5:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzr(obj2, iZzq & 1048575, zzebVar.zzk());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 6:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzq(obj2, iZzq & 1048575, zzebVar.zzf());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 7:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzn(obj2, iZzq & 1048575, zzebVar.zzN());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 8:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzduVar2.zzC(obj2, iZzq, zzebVar);
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 9:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzdr zzdrVar = (zzdr) zzduVar2.zzw(obj2, iZzm);
                                zzebVar.zzu(zzdrVar, zzduVar2.zzt(iZzm), zzccVar);
                                zzduVar2.zzF(obj2, iZzm, zzdrVar);
                                this = zzduVar2;
                                obj = obj2;
                            case 10:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzs(obj2, iZzq & 1048575, zzebVar.zzp());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 11:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzq(obj2, iZzq & 1048575, zzebVar.zzj());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 12:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                int iZze = zzebVar.zze();
                                zzct zzctVarZzs = zzduVar2.zzs(iZzm);
                                if (zzctVarZzs == null || zzctVarZzs.zza(iZze)) {
                                    zzev.zzq(obj2, iZzq & 1048575, iZze);
                                    zzduVar2.zzD(obj2, iZzm);
                                } else {
                                    objZza = zzee.zzc(obj2, iZzc, iZze, objZza, zzeoVar2);
                                }
                                this = zzduVar2;
                                obj = obj2;
                                break;
                            case 13:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzq(obj2, iZzq & 1048575, zzebVar.zzh());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 14:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzr(obj2, iZzq & 1048575, zzebVar.zzm());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 15:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzq(obj2, iZzq & 1048575, zzebVar.zzi());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 16:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzev.zzr(obj2, iZzq & 1048575, zzebVar.zzn());
                                zzduVar2.zzD(obj2, iZzm);
                                this = zzduVar2;
                                obj = obj2;
                            case 17:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzdr zzdrVar2 = (zzdr) zzduVar2.zzw(obj2, iZzm);
                                zzebVar.zzt(zzdrVar2, zzduVar2.zzt(iZzm), zzccVar);
                                zzduVar2.zzF(obj2, iZzm, zzdrVar2);
                                this = zzduVar2;
                                obj = obj2;
                            case 18:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzx(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 19:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzB(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 20:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzE(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 21:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzM(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 22:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzD(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 23:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzA(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 24:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzz(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 25:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzv(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 26:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                if (zzI(iZzq)) {
                                    ((zzca) zzebVar).zzK(zzde.zza(obj2, iZzq & 1048575), true);
                                } else {
                                    ((zzca) zzebVar).zzK(zzde.zza(obj2, iZzq & 1048575), false);
                                }
                                this = zzduVar2;
                                obj = obj2;
                            case 27:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzF(zzde.zza(obj2, iZzq & 1048575), zzduVar2.zzt(iZzm), zzccVar);
                                this = zzduVar2;
                                obj = obj2;
                            case 28:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzw(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 29:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzL(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 30:
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                try {
                                    List listZza = zzde.zza(obj4, iZzq & 1048575);
                                    zzebVar.zzy(listZza);
                                    objZza = zzee.zzb(obj4, iZzc, listZza, zzduVar2.zzs(iZzm), objZza, zzeoVar2);
                                    obj2 = obj4;
                                    zzeoVar2 = zzeoVar2;
                                } catch (zzcw unused2) {
                                    obj2 = obj4;
                                    if (objZza == null) {
                                    }
                                    try {
                                        if (!zzeoVar2.zzk(objZza, zzebVar, 0)) {
                                        }
                                        this = zzduVar2;
                                        obj = obj2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        zzduVar = zzduVar2;
                                        th = th;
                                        while (i < zzduVar.zzk) {
                                        }
                                        if (objZza != null) {
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj4;
                                    th = th;
                                    zzduVar = zzduVar2;
                                    while (i < zzduVar.zzk) {
                                    }
                                    if (objZza != null) {
                                    }
                                }
                                this = zzduVar2;
                                obj = obj2;
                                break;
                            case 31:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzG(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 32:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzH(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 33:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzI(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 34:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzJ(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 35:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzx(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 36:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzB(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 37:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzE(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 38:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzM(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 39:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzD(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 40:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzA(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 41:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzz(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 42:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                zzebVar.zzv(zzde.zza(obj2, iZzq & 1048575));
                                this = zzduVar2;
                                obj = obj2;
                            case 43:
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                try {
                                    zzebVar.zzL(zzde.zza(obj2, iZzq & 1048575));
                                } catch (zzcw unused3) {
                                    if (objZza == null) {
                                        try {
                                            objZza = zzeoVar2.zza(obj2);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th = th;
                                            zzduVar = zzduVar2;
                                            while (i < zzduVar.zzk) {
                                            }
                                            if (objZza != null) {
                                            }
                                        }
                                    }
                                    if (!zzeoVar2.zzk(objZza, zzebVar, 0)) {
                                        for (int i2 = zzduVar2.zzj; i2 < zzduVar2.zzk; i2++) {
                                            zzduVar2.zzu(obj2, zzduVar2.zzi[i2], objZza, zzeoVar2, obj2);
                                        }
                                        if (objZza == null) {
                                        }
                                    }
                                    this = zzduVar2;
                                    obj = obj2;
                                } catch (Throwable th6) {
                                    th = th6;
                                    th = th;
                                    zzduVar = zzduVar2;
                                    while (i < zzduVar.zzk) {
                                    }
                                    if (objZza != null) {
                                    }
                                }
                                this = zzduVar2;
                                obj = obj2;
                                break;
                            case 44:
                                List listZza2 = zzde.zza(obj4, iZzq & 1048575);
                                zzebVar.zzy(listZza2);
                                try {
                                    objZza = zzee.zzb(obj4, iZzc, listZza2, zzduVar2.zzs(iZzm), obj3, zzeoVar);
                                    obj2 = obj4;
                                    zzeoVar2 = zzeoVar;
                                } catch (zzcw unused4) {
                                    obj2 = obj4;
                                    objZza = obj3;
                                    zzeoVar2 = zzeoVar;
                                    if (objZza == null) {
                                    }
                                    if (!zzeoVar2.zzk(objZza, zzebVar, 0)) {
                                    }
                                    this = zzduVar2;
                                    obj = obj2;
                                } catch (Throwable th7) {
                                    th = th7;
                                    obj2 = obj4;
                                    objZza = obj3;
                                    zzeoVar2 = zzeoVar;
                                    th = th;
                                    zzduVar = zzduVar2;
                                    while (i < zzduVar.zzk) {
                                    }
                                    if (objZza != null) {
                                    }
                                }
                                this = zzduVar2;
                                obj = obj2;
                                break;
                            case 45:
                                zzebVar.zzG(zzde.zza(obj4, iZzq & 1048575));
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 46:
                                zzebVar.zzH(zzde.zza(obj4, iZzq & 1048575));
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 47:
                                zzebVar.zzI(zzde.zza(obj4, iZzq & 1048575));
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 48:
                                zzebVar.zzJ(zzde.zza(obj4, iZzq & 1048575));
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 49:
                                zzebVar.zzC(zzde.zza(obj4, iZzq & 1048575), zzduVar2.zzt(iZzm), zzccVar);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 50:
                                Object objZzv = zzduVar2.zzv(iZzm);
                                long jZzq = zzduVar2.zzq(iZzm) & 1048575;
                                Object objZzh = zzev.zzh(obj4, jZzq);
                                if (objZzh == null) {
                                    objZzh = zzdl.zza().zzb();
                                    zzev.zzs(obj4, jZzq, objZzh);
                                } else if (zzdm.zza(objZzh)) {
                                    Object objZzb = zzdl.zza().zzb();
                                    zzdm.zzb(objZzb, objZzh);
                                    zzev.zzs(obj4, jZzq, objZzb);
                                    objZzh = objZzb;
                                }
                                throw null;
                                break;
                            case 51:
                                zzev.zzs(obj4, iZzq & 1048575, Double.valueOf(zzebVar.zza()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 52:
                                zzev.zzs(obj4, iZzq & 1048575, Float.valueOf(zzebVar.zzb()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 53:
                                zzev.zzs(obj4, iZzq & 1048575, Long.valueOf(zzebVar.zzl()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 54:
                                zzev.zzs(obj4, iZzq & 1048575, Long.valueOf(zzebVar.zzo()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 55:
                                zzev.zzs(obj4, iZzq & 1048575, Integer.valueOf(zzebVar.zzg()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 56:
                                zzev.zzs(obj4, iZzq & 1048575, Long.valueOf(zzebVar.zzk()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 57:
                                zzev.zzs(obj4, iZzq & 1048575, Integer.valueOf(zzebVar.zzf()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 58:
                                zzev.zzs(obj4, iZzq & 1048575, Boolean.valueOf(zzebVar.zzN()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 59:
                                zzduVar2.zzC(obj4, iZzq, zzebVar);
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 60:
                                zzdr zzdrVar3 = (zzdr) zzduVar2.zzx(obj4, iZzc, iZzm);
                                zzebVar.zzu(zzdrVar3, zzduVar2.zzt(iZzm), zzccVar);
                                zzduVar2.zzG(obj4, iZzc, iZzm, zzdrVar3);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 61:
                                zzev.zzs(obj4, iZzq & 1048575, zzebVar.zzp());
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 62:
                                zzev.zzs(obj4, iZzq & 1048575, Integer.valueOf(zzebVar.zzj()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 63:
                                int iZze2 = zzebVar.zze();
                                zzct zzctVarZzs2 = zzduVar2.zzs(iZzm);
                                if (zzctVarZzs2 != null && !zzctVarZzs2.zza(iZze2)) {
                                    objZza = zzee.zzc(obj4, iZzc, iZze2, obj3, zzeoVar);
                                    this = zzduVar2;
                                    obj = obj4;
                                    zzeoVar2 = zzeoVar;
                                }
                                zzev.zzs(obj4, iZzq & 1048575, Integer.valueOf(iZze2));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                                break;
                            case 64:
                                zzev.zzs(obj4, iZzq & 1048575, Integer.valueOf(zzebVar.zzh()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 65:
                                zzev.zzs(obj4, iZzq & 1048575, Long.valueOf(zzebVar.zzm()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 66:
                                zzev.zzs(obj4, iZzq & 1048575, Integer.valueOf(zzebVar.zzi()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 67:
                                zzev.zzs(obj4, iZzq & 1048575, Long.valueOf(zzebVar.zzn()));
                                zzduVar2.zzE(obj4, iZzc, iZzm);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            case 68:
                                zzdr zzdrVar4 = (zzdr) zzduVar2.zzx(obj4, iZzc, iZzm);
                                zzebVar.zzt(zzdrVar4, zzduVar2.zzt(iZzm), zzccVar);
                                zzduVar2.zzG(obj4, iZzc, iZzm, zzdrVar4);
                                obj2 = obj4;
                                objZza = obj3;
                                zzeoVar2 = zzeoVar;
                                this = zzduVar2;
                                obj = obj2;
                            default:
                                if (obj3 == null) {
                                    try {
                                        objZza = zzeoVar.zza(obj4);
                                    } catch (Throwable th8) {
                                        th = th8;
                                        zzduVar = zzduVar2;
                                        obj2 = obj4;
                                        objZza = obj3;
                                        zzeoVar2 = zzeoVar;
                                        while (i < zzduVar.zzk) {
                                        }
                                        if (objZza != null) {
                                        }
                                    }
                                } else {
                                    objZza = obj3;
                                }
                                try {
                                    if (!zzeoVar.zzk(objZza, zzebVar, 0)) {
                                        for (int i3 = zzduVar2.zzj; i3 < zzduVar2.zzk; i3++) {
                                            zzeo zzeoVar3 = zzeoVar;
                                            Object obj5 = obj4;
                                            zzduVar2.zzu(obj5, zzduVar2.zzi[i3], objZza, zzeoVar3, obj4);
                                            obj4 = obj5;
                                            zzeoVar = zzeoVar3;
                                        }
                                        obj2 = obj4;
                                        break;
                                    }
                                    this = zzduVar2;
                                    obj = obj4;
                                    zzeoVar2 = zzeoVar;
                                } catch (zzcw unused5) {
                                    obj2 = obj4;
                                    zzeoVar2 = zzeoVar;
                                    if (objZza == null) {
                                    }
                                    if (!zzeoVar2.zzk(objZza, zzebVar, 0)) {
                                    }
                                    this = zzduVar2;
                                    obj = obj2;
                                } catch (Throwable th9) {
                                    th = th9;
                                    th = th;
                                    zzduVar = zzduVar2;
                                    obj2 = obj4;
                                    zzeoVar2 = zzeoVar;
                                    while (i < zzduVar.zzk) {
                                    }
                                    if (objZza != null) {
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        zzduVar = zzduVar2;
                        obj2 = obj4;
                        objZza = obj3;
                        zzeoVar2 = zzeoVar;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    int i4 = this.zzj;
                    while (i4 < this.zzk) {
                        this.zzu(obj, this.zzi[i4], objZza, zzeoVar2, obj);
                        i4++;
                        zzeoVar2 = zzeoVar2;
                    }
                    zzeoVar = zzeoVar2;
                    obj2 = obj;
                } else {
                    zzduVar = this;
                    obj2 = obj;
                    zzeoVar = zzeoVar2;
                    obj3 = objZza;
                    if (obj3 == null) {
                        try {
                            objZza = zzeoVar.zza(obj2);
                        } catch (Throwable th11) {
                            th = th11;
                            objZza = obj3;
                            zzeoVar2 = zzeoVar;
                            while (i < zzduVar.zzk) {
                            }
                            if (objZza != null) {
                            }
                        }
                    } else {
                        objZza = obj3;
                    }
                    try {
                        if (zzeoVar.zzk(objZza, zzebVar, 0)) {
                            this = zzduVar;
                            obj = obj2;
                            zzeoVar2 = zzeoVar;
                        } else {
                            for (int i5 = zzduVar.zzj; i5 < zzduVar.zzk; i5++) {
                                zzeo zzeoVar4 = zzeoVar;
                                zzduVar.zzu(obj2, zzduVar.zzi[i5], objZza, zzeoVar4, obj2);
                                zzeoVar = zzeoVar4;
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        zzduVar2 = zzduVar;
                        obj4 = obj2;
                        th = th;
                        zzduVar = zzduVar2;
                        obj2 = obj4;
                        zzeoVar2 = zzeoVar;
                        while (i < zzduVar.zzk) {
                        }
                        if (objZza != null) {
                        }
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                zzduVar = this;
                obj2 = obj;
            }
            for (i = zzduVar.zzj; i < zzduVar.zzk; i++) {
                zzduVar.zzu(obj2, zzduVar.zzi[i], objZza, zzeoVar2, obj2);
            }
            if (objZza != null) {
                throw th;
            }
            zzeoVar2.zzj(obj2, objZza);
            throw th;
        }
        if (objZza == null) {
            zzeoVar2.zzj(obj2, objZza);
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        zzb(obj, bArr, i, i2, 0, zzbkVar);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzec
    public final boolean zzi(Object obj, Object obj2) {
        boolean zZze;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzq = zzq(i);
            long j = iZzq & 1048575;
            switch (zzp(iZzq)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzev.zzb(obj, j)) != Double.doubleToLongBits(zzev.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzev.zzc(obj, j)) != Float.floatToIntBits(zzev.zzc(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzev.zzf(obj, j) != zzev.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzev.zzf(obj, j) != zzev.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzev.zzd(obj, j) != zzev.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzev.zzf(obj, j) != zzev.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzev.zzd(obj, j) != zzev.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzev.zzw(obj, j) != zzev.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzev.zzd(obj, j) != zzev.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzev.zzd(obj, j) != zzev.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzev.zzd(obj, j) != zzev.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzev.zzf(obj, j) != zzev.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzev.zzd(obj, j) != zzev.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzev.zzf(obj, j) != zzev.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j))) {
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
                    zZze = zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j));
                    break;
                case 50:
                    zZze = zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j));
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
                    long jZzn = zzn(i) & 1048575;
                    if (zzev.zzd(obj, jZzn) != zzev.zzd(obj2, jZzn) || !zzee.zze(zzev.zzh(obj, j), zzev.zzh(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZze) {
                return false;
            }
        }
        return ((zzcp) obj).zzc.equals(((zzcp) obj2).zzc);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.google.android.gms.internal.smartdevice.zzec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzj(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i6 = iArr[i3];
            int i7 = iArr2[i6];
            int iZzq = this.zzq(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i5;
                i2 = i4;
            }
            zzdu<T> zzduVar = this;
            Object obj2 = obj;
            if ((268435456 & iZzq) != 0 && !zzduVar.zzK(obj2, i6, i, i2, i10)) {
                return false;
            }
            int iZzp = zzp(iZzq);
            if (iZzp == 9 || iZzp == 17) {
                if (zzduVar.zzK(obj2, i6, i, i2, i10) && !zzL(obj2, iZzq, zzduVar.zzt(i6))) {
                    return false;
                }
            } else if (iZzp == 27) {
                List list = (List) zzev.zzh(obj2, iZzq & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzec zzecVarZzt = zzduVar.zzt(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzecVarZzt.zzj(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iZzp == 60 || iZzp == 68) {
                if (zzduVar.zzN(obj2, i7, i6) && !zzL(obj2, iZzq, zzduVar.zzt(i6))) {
                    return false;
                }
            } else if (iZzp != 49) {
                if (iZzp == 50 && !((zzdl) zzev.zzh(obj2, iZzq & 1048575)).isEmpty()) {
                    throw null;
                }
            }
            i3++;
            this = zzduVar;
            obj = obj2;
            i5 = i;
            i4 = i2;
        }
        return true;
    }
}
