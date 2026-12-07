package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.air;
import com.oplus.aiunit.vision.c9r;
import com.oplus.aiunit.vision.chr;
import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.eqr;
import com.oplus.aiunit.vision.frr;
import com.oplus.aiunit.vision.g9r;
import com.oplus.aiunit.vision.gbr;
import com.oplus.aiunit.vision.h3r;
import com.oplus.aiunit.vision.hbr;
import com.oplus.aiunit.vision.hcr;
import com.oplus.aiunit.vision.i8r;
import com.oplus.aiunit.vision.isr;
import com.oplus.aiunit.vision.jir;
import com.oplus.aiunit.vision.lkr;
import com.oplus.aiunit.vision.m8r;
import com.oplus.aiunit.vision.n9r;
import com.oplus.aiunit.vision.o3r;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.osr;
import com.oplus.aiunit.vision.pdr;
import com.oplus.aiunit.vision.pfr;
import com.oplus.aiunit.vision.qjr;
import com.oplus.aiunit.vision.qtr;
import com.oplus.aiunit.vision.s7r;
import com.oplus.aiunit.vision.ufr;
import com.oplus.aiunit.vision.xbr;
import com.oplus.aiunit.vision.xir;
import com.oplus.aiunit.vision.y6r;
import com.oplus.aiunit.vision.y7r;
import com.oplus.aiunit.vision.ynr;
import com.oplus.aiunit.vision.ypr;
import com.oplus.aiunit.vision.zjr;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class s<T> implements dnr<T> {
    public static final int[] l = new int[0];
    public static final Unsafe m = frr.l();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final xir e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ypr j;
    public final m8r k;

    public s(int[] iArr, Object[] objArr, int i, int i2, xir xirVar, boolean z, int[] iArr2, int i3, int i4, qjr qjrVar, ufr ufrVar, ypr yprVar, m8r m8rVar, air airVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z2 = false;
        if (m8rVar != null && (xirVar instanceof n)) {
            z2 = true;
        }
        this.f = z2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = yprVar;
        this.k = m8rVar;
        this.e = xirVar;
    }

    public static int C(int i) {
        return (i >>> 20) & 255;
    }

    public static long E(Object obj, long j) {
        return ((Long) frr.k(obj, j)).longValue();
    }

    public static Field K(Class cls, String str) {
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

    public static void f(Object obj) {
        if (!q(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static boolean p(Object obj, int i, dnr dnrVar) {
        return dnrVar.zzk(frr.k(obj, i & 1048575));
    }

    public static boolean q(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof o) {
            return ((o) obj).y();
        }
        return true;
    }

    public static boolean s(Object obj, long j) {
        return ((Boolean) frr.k(obj, j)).booleanValue();
    }

    public static final void t(int i, Object obj, qtr qtrVar) throws IOException {
        if (obj instanceof String) {
            qtrVar.f(i, (String) obj);
        } else {
            qtrVar.h(i, (zzdf) obj);
        }
    }

    public static eqr v(Object obj) {
        o oVar = (o) obj;
        eqr eqrVar = oVar.zzc;
        if (eqrVar != eqr.c()) {
            return eqrVar;
        }
        eqr eqrVarF = eqr.f();
        oVar.zzc = eqrVarF;
        return eqrVarF;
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
    public static s w(Class cls, jir jirVar, qjr qjrVar, ufr ufrVar, ypr yprVar, m8r m8rVar, air airVar) {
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
        Field fieldK;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldK2;
        Object obj2;
        Field fieldK3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(jirVar instanceof lkr)) {
            throw null;
        }
        lkr lkrVar = (lkr) jirVar;
        String strA = lkrVar.a();
        int length = strA.length();
        char c2 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strA.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = strA.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strA.charAt(i34);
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
            iArr = l;
            i7 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = strA.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = strA.charAt(i37);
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
            int iCharAt4 = strA.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = strA.charAt(i40);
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
            int iCharAt5 = strA.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = strA.charAt(i43);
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
            int iCharAt6 = strA.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = strA.charAt(i46);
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
            iCharAt = strA.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = strA.charAt(i49);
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
            int iCharAt7 = strA.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = strA.charAt(i52);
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
            int iCharAt8 = strA.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = strA.charAt(i55);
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
            int iCharAt9 = strA.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = strA.charAt(i58);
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
        Unsafe unsafe = m;
        Object[] objArrB = lkrVar.b();
        Class<?> cls2 = lkrVar.zza().getClass();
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
            int iCharAt10 = strA.charAt(i34);
            if (iCharAt10 >= c2) {
                int i70 = iCharAt10 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i31 = i71 + 1;
                    cCharAt12 = strA.charAt(i71);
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
            int iCharAt11 = strA.charAt(i16);
            if (iCharAt11 >= c2) {
                int i74 = iCharAt11 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i30 = i75 + 1;
                    cCharAt11 = strA.charAt(i75);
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
            lkr lkrVar2 = lkrVar;
            int i78 = iCharAt11 & 2048;
            if (i77 >= 51) {
                int i79 = i17 + 1;
                int iCharAt12 = strA.charAt(i17);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i29 = i81 + 1;
                        cCharAt10 = strA.charAt(i81);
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
                    objArr[i85 + i85 + 1] = objArrB[i6];
                } else {
                    if (i84 != 12) {
                        i28 = i78;
                    } else if (lkrVar2.zzc() == 1 || i78 != 0) {
                        i27 = i6 + 1;
                        int i86 = i68 / 3;
                        objArr[i86 + i86 + 1] = objArrB[i6];
                    } else {
                        i28 = 0;
                    }
                    int i87 = iCharAt12 + iCharAt12;
                    obj = objArrB[i87];
                    int i88 = i28;
                    if (obj instanceof Field) {
                        fieldK2 = K(cls2, (String) obj);
                        objArrB[i87] = fieldK2;
                    } else {
                        fieldK2 = (Field) obj;
                    }
                    int i89 = i7;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK2);
                    int i90 = i87 + 1;
                    obj2 = objArrB[i90];
                    i19 = i89;
                    if (obj2 instanceof Field) {
                        fieldK3 = K(cls2, (String) obj2);
                        objArrB[i90] = fieldK3;
                    } else {
                        fieldK3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK3);
                    str = strA;
                    i22 = i88;
                    i17 = i83;
                    i21 = 0;
                    c = 55296;
                }
                i6 = i27;
                i28 = i78;
                int i872 = iCharAt12 + iCharAt12;
                obj = objArrB[i872];
                int i882 = i28;
                if (obj instanceof Field) {
                }
                int i892 = i7;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK2);
                int i902 = i872 + 1;
                obj2 = objArrB[i902];
                i19 = i892;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK3);
                str = strA;
                i22 = i882;
                i17 = i83;
                i21 = 0;
                c = 55296;
            } else {
                i18 = length;
                i19 = i7;
                int i91 = i6 + 1;
                Field fieldK4 = K(cls2, (String) objArrB[i6]);
                if (i77 == 9 || i77 == 17) {
                    i20 = i91;
                    int i92 = i68 / 3;
                    objArr[i92 + i92 + 1] = fieldK4.getType();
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
                        if (lkrVar2.zzc() == 1 || i78 != 0) {
                            i6 += 2;
                            int i93 = i68 / 3;
                            objArr[i93 + i93 + 1] = objArrB[i91];
                            str = strA;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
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
                                Object obj3 = objArrB[i97];
                                if (obj3 instanceof Field) {
                                    fieldK = (Field) obj3;
                                } else {
                                    fieldK = K(cls2, (String) obj3);
                                    objArrB[i97] = fieldK;
                                }
                                int i98 = iCharAt13;
                                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldK);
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
                            str = strA;
                            i6 = i91;
                            i78 = 0;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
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
                        objArr[i102] = objArrB[i91];
                        if (i78 != 0) {
                            objArr[i102 + 1] = objArrB[i99];
                            i6 += 3;
                            str = strA;
                            i65 = i100;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        } else {
                            i6 = i99;
                            i65 = i100;
                            i78 = 0;
                            str = strA;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        }
                    } else {
                        i20 = i91;
                    }
                    int i103 = i68 / 3;
                    objArr[i103 + i103 + i25] = objArrB[i24];
                    str = strA;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                    if ((iCharAt11 & 4096) != 0) {
                    }
                }
                str = strA;
                i6 = i20;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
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
            strA = str;
            c2 = c;
            lkrVar = lkrVar2;
            length = i18;
            i7 = i19;
        }
        return new s(iArr3, objArr, i2, i4, lkrVar.zza(), false, iArr, i5, i63, qjrVar, ufrVar, yprVar, m8rVar, airVar);
    }

    public static double x(Object obj, long j) {
        return ((Double) frr.k(obj, j)).doubleValue();
    }

    public static float y(Object obj, long j) {
        return ((Float) frr.k(obj, j)).floatValue();
    }

    public static int z(Object obj, long j) {
        return ((Integer) frr.k(obj, j)).intValue();
    }

    public final int A(int i) {
        return this.a[i + 2];
    }

    public final int B(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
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

    public final int D(int i) {
        return this.a[i + 1];
    }

    public final hcr F(int i) {
        int i2 = i / 3;
        return (hcr) this.b[i2 + i2 + 1];
    }

    public final dnr G(int i) {
        Object[] objArr = this.b;
        int i2 = i / 3;
        int i3 = i2 + i2;
        dnr dnrVar = (dnr) objArr[i3];
        if (dnrVar != null) {
            return dnrVar;
        }
        dnr dnrVarB = zjr.a().b((Class) objArr[i3 + 1]);
        this.b[i3] = dnrVarB;
        return dnrVarB;
    }

    public final Object H(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final Object I(Object obj, int i) {
        dnr dnrVarG = G(i);
        int iD = D(i) & 1048575;
        if (!n(obj, i)) {
            return dnrVarG.zze();
        }
        Object object = m.getObject(obj, iD);
        if (q(object)) {
            return object;
        }
        Object objZze = dnrVarG.zze();
        if (object != null) {
            dnrVarG.c(objZze, object);
        }
        return objZze;
    }

    public final Object J(Object obj, int i, int i2) {
        dnr dnrVarG = G(i2);
        if (!r(obj, i, i2)) {
            return dnrVarG.zze();
        }
        Object object = m.getObject(obj, D(i2) & 1048575);
        if (q(object)) {
            return object;
        }
        Object objZze = dnrVarG.zze();
        if (object != null) {
            dnrVarG.c(objZze, object);
        }
        return objZze;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // com.oplus.aiunit.vision.dnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        if (q(obj)) {
            if (obj instanceof o) {
                o oVar = (o) obj;
                oVar.w(Integer.MAX_VALUE);
                oVar.zza = 0;
                oVar.u();
            }
            int[] iArr = this.a;
            for (int i = 0; i < iArr.length; i += 3) {
                int iD = D(i);
                int i2 = 1048575 & iD;
                int iC = C(iD);
                long j = i2;
                if (iC != 9) {
                    if (iC != 60 && iC != 68) {
                        switch (iC) {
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
                                ((odr) frr.k(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = m;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfg) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (r(obj, this.a[i], i)) {
                        G(i).a(m.getObject(obj, j));
                    }
                } else if (n(obj, i)) {
                    G(i).a(m.getObject(obj, j));
                }
            }
            this.j.a(obj);
            if (this.f) {
                this.k.a(obj);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final void b(Object obj, byte[] bArr, int i, int i2, h3r h3rVar) throws IOException {
        u(obj, bArr, i, i2, 0, h3rVar);
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final void c(Object obj, Object obj2) {
        f(obj);
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iD = D(i);
            int i2 = 1048575 & iD;
            int[] iArr = this.a;
            int iC = C(iD);
            int i3 = iArr[i];
            long j = i2;
            switch (iC) {
                case 0:
                    if (n(obj2, i)) {
                        frr.t(obj, j, frr.f(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (n(obj2, i)) {
                        frr.u(obj, j, frr.g(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (n(obj2, i)) {
                        frr.w(obj, j, frr.i(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (n(obj2, i)) {
                        frr.w(obj, j, frr.i(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (n(obj2, i)) {
                        frr.v(obj, j, frr.h(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (n(obj2, i)) {
                        frr.w(obj, j, frr.i(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (n(obj2, i)) {
                        frr.v(obj, j, frr.h(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (n(obj2, i)) {
                        frr.r(obj, j, frr.B(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (n(obj2, i)) {
                        frr.x(obj, j, frr.k(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    g(obj, obj2, i);
                    break;
                case 10:
                    if (n(obj2, i)) {
                        frr.x(obj, j, frr.k(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (n(obj2, i)) {
                        frr.v(obj, j, frr.h(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (n(obj2, i)) {
                        frr.v(obj, j, frr.h(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (n(obj2, i)) {
                        frr.v(obj, j, frr.h(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (n(obj2, i)) {
                        frr.w(obj, j, frr.i(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (n(obj2, i)) {
                        frr.v(obj, j, frr.h(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (n(obj2, i)) {
                        frr.w(obj, j, frr.i(obj2, j));
                        i(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    g(obj, obj2, i);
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
                    odr odrVarZzd = (odr) frr.k(obj, j);
                    odr odrVar = (odr) frr.k(obj2, j);
                    int size = odrVarZzd.size();
                    int size2 = odrVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!odrVarZzd.zzc()) {
                            odrVarZzd = odrVarZzd.zzd(size2 + size);
                        }
                        odrVarZzd.addAll(odrVar);
                    }
                    if (size > 0) {
                        odrVar = odrVarZzd;
                    }
                    frr.x(obj, j, odrVar);
                    break;
                case 50:
                    ypr yprVar = x.a;
                    frr.x(obj, j, air.a(frr.k(obj, j), frr.k(obj2, j)));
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
                    if (r(obj2, i3, i)) {
                        frr.x(obj, j, frr.k(obj2, j));
                        j(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    h(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(obj2, i3, i)) {
                        frr.x(obj, j, frr.k(obj2, j));
                        j(obj, i3, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    h(obj, obj2, i);
                    break;
            }
        }
        x.u(this.j, obj, obj2);
        if (this.f) {
            x.t(this.k, obj, obj2);
        }
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final boolean d(Object obj, Object obj2) {
        boolean zE;
        for (int i = 0; i < this.a.length; i += 3) {
            int iD = D(i);
            long j = iD & 1048575;
            switch (C(iD)) {
                case 0:
                    if (!m(obj, obj2, i) || Double.doubleToLongBits(frr.f(obj, j)) != Double.doubleToLongBits(frr.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!m(obj, obj2, i) || Float.floatToIntBits(frr.g(obj, j)) != Float.floatToIntBits(frr.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!m(obj, obj2, i) || frr.i(obj, j) != frr.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!m(obj, obj2, i) || frr.i(obj, j) != frr.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!m(obj, obj2, i) || frr.h(obj, j) != frr.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!m(obj, obj2, i) || frr.i(obj, j) != frr.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!m(obj, obj2, i) || frr.h(obj, j) != frr.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!m(obj, obj2, i) || frr.B(obj, j) != frr.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!m(obj, obj2, i) || !x.e(frr.k(obj, j), frr.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!m(obj, obj2, i) || !x.e(frr.k(obj, j), frr.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!m(obj, obj2, i) || !x.e(frr.k(obj, j), frr.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!m(obj, obj2, i) || frr.h(obj, j) != frr.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!m(obj, obj2, i) || frr.h(obj, j) != frr.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!m(obj, obj2, i) || frr.h(obj, j) != frr.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!m(obj, obj2, i) || frr.i(obj, j) != frr.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!m(obj, obj2, i) || frr.h(obj, j) != frr.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!m(obj, obj2, i) || frr.i(obj, j) != frr.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!m(obj, obj2, i) || !x.e(frr.k(obj, j), frr.k(obj2, j))) {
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
                    zE = x.e(frr.k(obj, j), frr.k(obj2, j));
                    break;
                case 50:
                    zE = x.e(frr.k(obj, j), frr.k(obj2, j));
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
                    long jA = A(i) & 1048575;
                    if (frr.h(obj, jA) != frr.h(obj2, jA) || !x.e(frr.k(obj, j), frr.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zE) {
                return false;
            }
        }
        if (!((o) obj).zzc.equals(((o) obj2).zzc)) {
            return false;
        }
        if (this.f) {
            return ((n) obj).zzb.equals(((n) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.oplus.aiunit.vision.dnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Object obj, qtr qtrVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        Map.Entry entry2;
        int i;
        int i2;
        int i3;
        s<T> sVar = this;
        if (sVar.f) {
            g9r g9rVar = ((n) obj).zzb;
            if (g9rVar.a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itF = g9rVar.f();
                entry = (Map.Entry) itF.next();
                it = itF;
            }
        }
        int[] iArr = sVar.a;
        Unsafe unsafe = m;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < iArr.length) {
            int iD = sVar.D(i6);
            int[] iArr2 = sVar.a;
            int iC = C(iD);
            int i8 = iArr2[i6];
            if (iC <= 17) {
                int i9 = iArr2[i6 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                entry2 = entry;
                i = i5;
                i2 = i7;
                i3 = i11;
            } else {
                entry2 = entry;
                i = i5;
                i2 = i7;
                i3 = 0;
            }
            while (entry2 != null && ((gbr) entry2.getKey()).i <= i8) {
                sVar.k.b(qtrVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iD & i4;
            switch (iC) {
                case 0:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.zzf(i8, frr.f(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 1:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.m(i8, frr.g(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 2:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.s(i8, unsafe.getLong(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 3:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.q(i8, unsafe.getLong(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 4:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.u(i8, unsafe.getInt(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 5:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.o(i8, unsafe.getLong(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 6:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.zzk(i8, unsafe.getInt(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 7:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.g(i8, frr.B(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 8:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        t(i8, unsafe.getObject(obj, j), qtrVar);
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 9:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.x(i8, unsafe.getObject(obj, j), sVar.G(i6));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 10:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.h(i8, (zzdf) unsafe.getObject(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 11:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.l(i8, unsafe.getInt(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 12:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.zzi(i8, unsafe.getInt(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 13:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.v(i8, unsafe.getInt(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 14:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.y(i8, unsafe.getLong(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 15:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.j(i8, unsafe.getInt(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 16:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.i(i8, unsafe.getLong(obj, j));
                    }
                    sVar = this;
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 17:
                    if (sVar.o(obj, i6, i, i2, i3)) {
                        qtrVar.A(i8, unsafe.getObject(obj, j), sVar.G(i6));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 18:
                    x.w(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 19:
                    x.A(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 20:
                    x.C(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 21:
                    x.d(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 22:
                    x.B(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 23:
                    x.z(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 24:
                    x.y(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 25:
                    x.v(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 26:
                    int i12 = sVar.a[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    ypr yprVar = x.a;
                    if (list != null && !list.isEmpty()) {
                        qtrVar.p(i12, list);
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                    break;
                case 27:
                    int i13 = sVar.a[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    dnr dnrVarG = sVar.G(i6);
                    ypr yprVar2 = x.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((s7r) qtrVar).x(i13, list2.get(i14), dnrVarG);
                        }
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                    break;
                case 28:
                    int i15 = sVar.a[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    ypr yprVar3 = x.a;
                    if (list3 != null && !list3.isEmpty()) {
                        qtrVar.r(i15, list3);
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                    break;
                case 29:
                    x.c(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 30:
                    x.x(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 31:
                    x.D(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 32:
                    x.E(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 33:
                    x.a(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 34:
                    x.b(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, false);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 35:
                    x.w(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 36:
                    x.A(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 37:
                    x.C(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 38:
                    x.d(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 39:
                    x.B(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 40:
                    x.z(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 41:
                    x.y(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 42:
                    x.v(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 43:
                    x.c(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 44:
                    x.x(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 45:
                    x.D(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 46:
                    x.E(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 47:
                    x.a(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 48:
                    x.b(sVar.a[i6], (List) unsafe.getObject(obj, j), qtrVar, true);
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 49:
                    int i16 = sVar.a[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    dnr dnrVarG2 = sVar.G(i6);
                    ypr yprVar4 = x.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i17 = 0; i17 < list4.size(); i17++) {
                            ((s7r) qtrVar).A(i16, list4.get(i17), dnrVarG2);
                        }
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 51:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.zzf(i8, x(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 52:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.m(i8, y(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 53:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.s(i8, E(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 54:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.q(i8, E(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 55:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.u(i8, z(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 56:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.o(i8, E(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 57:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.zzk(i8, z(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 58:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.g(i8, s(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 59:
                    if (sVar.r(obj, i8, i6)) {
                        t(i8, unsafe.getObject(obj, j), qtrVar);
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 60:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.x(i8, unsafe.getObject(obj, j), sVar.G(i6));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 61:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.h(i8, (zzdf) unsafe.getObject(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 62:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.l(i8, z(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 63:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.zzi(i8, z(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 64:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.v(i8, z(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 65:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.y(i8, E(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 66:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.j(i8, z(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 67:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.i(i8, E(obj, j));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                case 68:
                    if (sVar.r(obj, i8, i6)) {
                        qtrVar.A(i8, unsafe.getObject(obj, j), sVar.G(i6));
                    }
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
                default:
                    i6 += 3;
                    i7 = i2;
                    i4 = 1048575;
                    i5 = i;
                    entry = entry2;
            }
        }
        while (entry != null) {
            sVar.k.b(qtrVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((o) obj).zzc.l(qtrVar);
    }

    public final void g(Object obj, Object obj2, int i) {
        if (n(obj2, i)) {
            int iD = D(i) & 1048575;
            Unsafe unsafe = m;
            long j = iD;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            dnr dnrVarG = G(i);
            if (!n(obj, i)) {
                if (q(object)) {
                    Object objZze = dnrVarG.zze();
                    dnrVarG.c(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                i(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!q(object2)) {
                Object objZze2 = dnrVarG.zze();
                dnrVarG.c(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            dnrVarG.c(object2, object);
        }
    }

    public final void h(Object obj, Object obj2, int i) {
        int i2 = this.a[i];
        if (r(obj2, i2, i)) {
            int iD = D(i) & 1048575;
            Unsafe unsafe = m;
            long j = iD;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            dnr dnrVarG = G(i);
            if (!r(obj, i2, i)) {
                if (q(object)) {
                    Object objZze = dnrVarG.zze();
                    dnrVarG.c(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                j(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!q(object2)) {
                Object objZze2 = dnrVarG.zze();
                dnrVarG.c(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            dnrVarG.c(object2, object);
        }
    }

    public final void i(Object obj, int i) {
        int iA = A(i);
        long j = 1048575 & iA;
        if (j == 1048575) {
            return;
        }
        frr.v(obj, j, (1 << (iA >>> 20)) | frr.h(obj, j));
    }

    public final void j(Object obj, int i, int i2) {
        frr.v(obj, A(i2) & 1048575, i);
    }

    public final void k(Object obj, int i, Object obj2) {
        m.putObject(obj, D(i) & 1048575, obj2);
        i(obj, i);
    }

    public final void l(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, D(i2) & 1048575, obj2);
        j(obj, i, i2);
    }

    public final boolean m(Object obj, Object obj2, int i) {
        return n(obj, i) == n(obj2, i);
    }

    public final boolean n(Object obj, int i) {
        int iA = A(i);
        long j = iA & 1048575;
        if (j != 1048575) {
            return ((1 << (iA >>> 20)) & frr.h(obj, j)) != 0;
        }
        int iD = D(i);
        long j2 = iD & 1048575;
        switch (C(iD)) {
            case 0:
                return Double.doubleToRawLongBits(frr.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(frr.g(obj, j2)) != 0;
            case 2:
                return frr.i(obj, j2) != 0;
            case 3:
                return frr.i(obj, j2) != 0;
            case 4:
                return frr.h(obj, j2) != 0;
            case 5:
                return frr.i(obj, j2) != 0;
            case 6:
                return frr.h(obj, j2) != 0;
            case 7:
                return frr.B(obj, j2);
            case 8:
                Object objK = frr.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof zzdf) {
                    return !zzdf.zzb.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return frr.k(obj, j2) != null;
            case 10:
                return !zzdf.zzb.equals(frr.k(obj, j2));
            case 11:
                return frr.h(obj, j2) != 0;
            case 12:
                return frr.h(obj, j2) != 0;
            case 13:
                return frr.h(obj, j2) != 0;
            case 14:
                return frr.i(obj, j2) != 0;
            case 15:
                return frr.h(obj, j2) != 0;
            case 16:
                return frr.i(obj, j2) != 0;
            case 17:
                return frr.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(obj, i) : (i3 & i4) != 0;
    }

    public final boolean r(Object obj, int i, int i2) {
        return frr.h(obj, (long) (A(i2) & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0463, code lost:
    
        r3 = r14;
        r14 = r7;
        r7 = r9;
        r9 = r3;
        r4 = r41;
        r3 = r8;
        r6 = r10;
        r8 = r11;
        r15 = r21;
        r13 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0c27 A[PHI: r0 r2 r7 r8 r11 r13 r14 r18 r25 r30
  0x0c27: PHI (r0v56 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>) = 
  (r0v2 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>)
  (r0v2 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>)
  (r0v2 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>)
  (r0v2 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>)
  (r0v53 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>)
  (r0v2 com.google.android.gms.internal.mlkit_vision_barcode_bundled.s<T>)
 binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r2v102 byte[]) = (r2v74 byte[]), (r2v75 byte[]), (r2v77 byte[]), (r2v84 byte[]), (r2v97 byte[]), (r2v108 byte[]) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r7v126 int) = (r7v72 int), (r7v73 int), (r7v75 int), (r7v102 int), (r7v120 int), (r7v131 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r8v96 int) = (r8v61 int), (r8v62 int), (r8v64 int), (r8v73 int), (r8v91 int), (r8v101 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r11v67 com.oplus.aiunit.vision.h3r) = 
  (r11v35 com.oplus.aiunit.vision.h3r)
  (r11v36 com.oplus.aiunit.vision.h3r)
  (r11v38 com.oplus.aiunit.vision.h3r)
  (r11v58 com.oplus.aiunit.vision.h3r)
  (r11v66 com.oplus.aiunit.vision.h3r)
  (r11v70 com.oplus.aiunit.vision.h3r)
 binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r13v71 int) = (r13v39 int), (r13v40 int), (r13v42 int), (r13v51 int), (r13v67 int), (r13v76 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r14v62 int) = (r14v48 int), (r14v48 int), (r14v48 int), (r14v48 int), (r14v61 int), (r14v48 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r18v60 int) = (r18v26 int), (r18v27 int), (r18v29 int), (r18v36 int), (r18v57 int), (r18v65 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r25v61 int) = (r25v33 int), (r25v34 int), (r25v36 int), (r25v43 int), (r25v54 int), (r25v65 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]
  0x0c27: PHI (r30v35 int) = (r30v7 int), (r30v8 int), (r30v10 int), (r30v17 int), (r30v28 int), (r30v39 int) binds: [B:459:0x0bfb, B:443:0x0b94, B:426:0x0b33, B:350:0x0995, B:216:0x06e7, B:196:0x0660] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0f0f A[PHI: r2 r5 r7 r13 r14 r18
  0x0f0f: PHI (r2v143 com.oplus.aiunit.vision.h3r) = 
  (r2v113 com.oplus.aiunit.vision.h3r)
  (r2v114 com.oplus.aiunit.vision.h3r)
  (r2v115 com.oplus.aiunit.vision.h3r)
  (r2v116 com.oplus.aiunit.vision.h3r)
  (r2v117 com.oplus.aiunit.vision.h3r)
  (r2v118 com.oplus.aiunit.vision.h3r)
  (r2v131 com.oplus.aiunit.vision.h3r)
  (r2v144 com.oplus.aiunit.vision.h3r)
 binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r5v152 byte[]) = 
  (r5v129 byte[])
  (r5v130 byte[])
  (r5v131 byte[])
  (r5v132 byte[])
  (r5v133 byte[])
  (r5v134 byte[])
  (r5v142 byte[])
  (r5v153 byte[])
 binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r7v156 int) = (r7v134 int), (r7v135 int), (r7v136 int), (r7v137 int), (r7v138 int), (r7v139 int), (r7v145 int), (r7v157 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r13v97 int) = (r13v78 int), (r13v79 int), (r13v80 int), (r13v81 int), (r13v82 int), (r13v83 int), (r13v91 int), (r13v98 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r14v81 int) = (r14v66 int), (r14v67 int), (r14v68 int), (r14v69 int), (r14v70 int), (r14v71 int), (r14v76 int), (r14v82 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]
  0x0f0f: PHI (r18v93 int) = (r18v68 int), (r18v69 int), (r18v70 int), (r18v71 int), (r18v72 int), (r18v73 int), (r18v83 int), (r18v94 int) binds: [B:555:0x0ef8, B:552:0x0ed5, B:549:0x0eb6, B:546:0x0e97, B:543:0x0e78, B:540:0x0e58, B:500:0x0d42, B:486:0x0cbb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0f39 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0f48  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0f87  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0c2a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0f12 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0c46 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0f2d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int u(Object obj, byte[] bArr, int i, int i2, int i3, h3r h3rVar) throws IOException {
        int i4;
        Unsafe unsafe;
        Object obj2;
        int i5;
        int i6;
        int iB;
        Unsafe unsafe2;
        h3r h3rVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Unsafe unsafe3;
        int i12;
        int i13;
        int i14;
        Unsafe unsafe4;
        Object obj3;
        h3r h3rVar3;
        int i15;
        int i16;
        int i17;
        int i18;
        byte[] bArr2;
        int iM;
        int i19;
        int iJ;
        Unsafe unsafe5;
        Object obj4;
        h3r h3rVar4;
        byte[] bArr3;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        h3r h3rVar5;
        byte[] bArr4;
        h3r h3rVar6;
        int iJ2;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        int i28;
        int i29;
        h3r h3rVar7;
        byte[] bArr6;
        int i30;
        int i31;
        int i32;
        h3r h3rVar8;
        int iG;
        int iJ3;
        int i33;
        int i34;
        int i35;
        h3r h3rVar9;
        int i36;
        int iJ4;
        h3r h3rVar10;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int iL;
        int i42;
        int i43;
        int iJ5;
        byte[] bArr7;
        int i44;
        int i45;
        int i46;
        int iM2;
        h3r h3rVar11;
        char c;
        int i47;
        int i48;
        int iJ6;
        s<T> sVar = this;
        Object obj5 = obj;
        byte[] bArr8 = bArr;
        int i49 = i2;
        h3r h3rVar12 = h3rVar;
        f(obj5);
        Unsafe unsafe6 = m;
        int i50 = 0;
        int i51 = -1;
        int iO = i;
        int i52 = 0;
        int i53 = 0;
        int i54 = 0;
        int i55 = -1;
        int i56 = 1048575;
        while (true) {
            int i57 = 1;
            int i58 = 2;
            while (true) {
                if (iO < i49) {
                    int iK = iO + 1;
                    int i59 = bArr8[iO];
                    if (i59 < 0) {
                        iK = i.k(i59, bArr8, iK, h3rVar12);
                        i59 = h3rVar12.a;
                    }
                    i54 = i59;
                    int i60 = i54 >>> 3;
                    if (i60 > i55) {
                        iB = (i60 < sVar.c || i60 > sVar.d) ? i51 : sVar.B(i60, i52 / 3);
                        if (iB != i51) {
                            unsafe2 = unsafe6;
                            obj2 = obj5;
                            h3rVar2 = h3rVar12;
                            i7 = iK;
                            i52 = i50;
                            i8 = i52;
                            i9 = i51;
                            i5 = i54;
                            i10 = 1048575;
                        } else {
                            int i61 = i54 & 7;
                            i9 = i51;
                            int[] iArr = sVar.a;
                            int i62 = iArr[iB + 1];
                            int iC = C(i62);
                            long j = i62 & 1048575;
                            if (iC <= 17) {
                                int i63 = iArr[iB + 2];
                                int i64 = i57 << (i63 >>> 20);
                                int i65 = i63 & 1048575;
                                int i66 = iK;
                                if (i65 != i56) {
                                    if (i56 != 1048575) {
                                        unsafe6.putInt(obj5, i56, i53);
                                    }
                                    i53 = i65 == 1048575 ? 0 : unsafe6.getInt(obj5, i65);
                                    i56 = i65;
                                }
                                switch (iC) {
                                    case 0:
                                        Object obj6 = obj5;
                                        unsafe4 = unsafe6;
                                        obj3 = obj6;
                                        i10 = 1048575;
                                        i14 = i60;
                                        h3rVar3 = h3rVar;
                                        i13 = iB;
                                        i17 = i66;
                                        i15 = i53;
                                        i16 = i56;
                                        if (i61 == i57) {
                                            i53 = i15 | i64;
                                            frr.t(obj3, j, Double.longBitsToDouble(i.q(bArr, i17)));
                                            obj5 = obj3;
                                            unsafe6 = unsafe4;
                                            bArr8 = bArr;
                                            i49 = i2;
                                            iO = i17 + 8;
                                            h3rVar12 = h3rVar3;
                                            i55 = i14;
                                            i52 = i13;
                                            i51 = i9;
                                            i56 = i16;
                                            i50 = 0;
                                            break;
                                        }
                                        unsafe2 = unsafe4;
                                        i7 = i17;
                                        h3rVar2 = h3rVar3;
                                        i60 = i14;
                                        i52 = i13;
                                        i56 = i16;
                                        i53 = i15;
                                        i8 = 0;
                                        i4 = i3;
                                        obj2 = obj3;
                                        i5 = i54;
                                        if (i5 != i4 && i4 != 0) {
                                            i49 = i2;
                                            iO = i7;
                                            unsafe = unsafe2;
                                            i6 = i10;
                                            break;
                                        } else if (sVar.f) {
                                            i8r i8rVar = h3rVar2.d;
                                            i8r i8rVar2 = i8r.b;
                                            zjr zjrVar = zjr.c;
                                            if (i8rVar != i8r.b) {
                                                xir xirVar = sVar.e;
                                                ypr yprVar = sVar.j;
                                                int i67 = i.a;
                                                hbr hbrVarB = i8rVar.b(xirVar, i60);
                                                if (hbrVarB == null) {
                                                    i49 = i2;
                                                    i12 = i.i(i5, bArr, i7, i49, v(obj2), h3rVar2);
                                                    i11 = i60;
                                                    unsafe3 = unsafe2;
                                                } else {
                                                    n nVar = (n) obj2;
                                                    nVar.C();
                                                    i49 = i2;
                                                    i11 = i60;
                                                    unsafe3 = unsafe2;
                                                    i12 = i.b(i5, bArr, i7, i49, nVar, hbrVarB, yprVar, h3rVar);
                                                }
                                            } else {
                                                i11 = i60;
                                                unsafe3 = unsafe2;
                                                i49 = i2;
                                                i12 = i.i(i5, bArr, i7, i49, v(obj2), h3rVar);
                                            }
                                            iO = i12;
                                            bArr8 = bArr;
                                            h3rVar12 = h3rVar;
                                            obj5 = obj2;
                                            i55 = i11;
                                            i51 = i9;
                                            i57 = 1;
                                            i58 = 2;
                                            i54 = i5;
                                            unsafe6 = unsafe3;
                                            i50 = i8;
                                        }
                                    case 1:
                                        Object obj7 = obj5;
                                        unsafe4 = unsafe6;
                                        obj3 = obj7;
                                        i10 = 1048575;
                                        i14 = i60;
                                        h3rVar3 = h3rVar;
                                        i13 = iB;
                                        i17 = i66;
                                        i15 = i53;
                                        i16 = i56;
                                        if (i61 == 5) {
                                            i53 = i15 | i64;
                                            frr.u(obj3, j, Float.intBitsToFloat(i.c(bArr, i17)));
                                            obj5 = obj3;
                                            unsafe6 = unsafe4;
                                            i49 = i2;
                                            bArr8 = bArr;
                                            i55 = i14;
                                            i52 = i13;
                                            i51 = i9;
                                            i56 = i16;
                                            i57 = 1;
                                            i58 = 2;
                                            i50 = 0;
                                            iO = i17 + 4;
                                            h3rVar12 = h3rVar3;
                                        } else {
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 2:
                                    case 3:
                                        i10 = 1048575;
                                        i14 = i60;
                                        h3rVar3 = h3rVar;
                                        i13 = iB;
                                        i17 = i66;
                                        i18 = 0;
                                        bArr2 = bArr;
                                        i15 = i53;
                                        i16 = i56;
                                        if (i61 == 0) {
                                            i53 = i15 | i64;
                                            iM = i.m(bArr2, i17, h3rVar3);
                                            unsafe6.putLong(obj5, j, h3rVar3.b);
                                            obj5 = obj5;
                                            unsafe6 = unsafe6;
                                            break;
                                        }
                                        Object obj8 = obj5;
                                        unsafe4 = unsafe6;
                                        obj3 = obj8;
                                        unsafe2 = unsafe4;
                                        i7 = i17;
                                        h3rVar2 = h3rVar3;
                                        i60 = i14;
                                        i52 = i13;
                                        i56 = i16;
                                        i53 = i15;
                                        i8 = 0;
                                        i4 = i3;
                                        obj2 = obj3;
                                        i5 = i54;
                                        if (i5 != i4) {
                                        }
                                        if (sVar.f) {
                                        }
                                        break;
                                    case 4:
                                    case 11:
                                        i10 = 1048575;
                                        i14 = i60;
                                        h3rVar3 = h3rVar;
                                        i13 = iB;
                                        i17 = i66;
                                        i19 = 0;
                                        i15 = i53;
                                        i16 = i56;
                                        if (i61 == 0) {
                                            i53 = i15 | i64;
                                            iJ = i.j(bArr, i17, h3rVar3);
                                            unsafe6.putInt(obj5, j, h3rVar3.a);
                                            i49 = i2;
                                            bArr8 = bArr;
                                            h3rVar12 = h3rVar3;
                                            i55 = i14;
                                            i52 = i13;
                                            i51 = i9;
                                            i56 = i16;
                                            i57 = 1;
                                            i58 = 2;
                                            i50 = i19;
                                            iO = iJ;
                                        } else {
                                            Object obj82 = obj5;
                                            unsafe4 = unsafe6;
                                            obj3 = obj82;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 5:
                                    case 14:
                                        i10 = 1048575;
                                        i14 = i60;
                                        i13 = iB;
                                        i17 = i66;
                                        i18 = 0;
                                        Object obj9 = obj5;
                                        i15 = i53;
                                        i16 = i56;
                                        unsafe5 = unsafe6;
                                        if (i61 == i57) {
                                            iM = i17 + 8;
                                            i53 = i15 | i64;
                                            h3rVar3 = h3rVar;
                                            obj5 = obj9;
                                            bArr2 = bArr;
                                            unsafe6 = unsafe5;
                                            unsafe6.putLong(obj5, j, i.q(bArr, i17));
                                            break;
                                        } else {
                                            h3rVar3 = h3rVar;
                                            obj3 = obj9;
                                            unsafe4 = unsafe5;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 6:
                                    case 13:
                                        i10 = 1048575;
                                        i14 = i60;
                                        i13 = iB;
                                        i17 = i66;
                                        obj4 = obj5;
                                        i15 = i53;
                                        i16 = i56;
                                        h3rVar4 = h3rVar;
                                        unsafe5 = unsafe6;
                                        if (i61 == 5) {
                                            i53 = i15 | i64;
                                            unsafe5.putInt(obj4, j, i.c(bArr, i17));
                                            i49 = i2;
                                            bArr8 = bArr;
                                            unsafe6 = unsafe5;
                                            i52 = i13;
                                            i51 = i9;
                                            i56 = i16;
                                            i58 = 2;
                                            i50 = 0;
                                            iO = i17 + 4;
                                            h3rVar12 = h3rVar4;
                                            obj5 = obj4;
                                            i55 = i14;
                                        } else {
                                            h3rVar3 = h3rVar4;
                                            obj3 = obj4;
                                            unsafe4 = unsafe5;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 7:
                                        i10 = 1048575;
                                        i14 = i60;
                                        i13 = iB;
                                        i17 = i66;
                                        i19 = 0;
                                        obj4 = obj5;
                                        i15 = i53;
                                        i16 = i56;
                                        h3rVar4 = h3rVar;
                                        unsafe5 = unsafe6;
                                        bArr3 = bArr;
                                        if (i61 == 0) {
                                            i53 = i15 | i64;
                                            iJ = i.m(bArr3, i17, h3rVar4);
                                            frr.r(obj4, j, h3rVar4.b != 0 ? i57 : 0);
                                            i49 = i2;
                                            bArr8 = bArr3;
                                            h3rVar12 = h3rVar4;
                                            obj5 = obj4;
                                            i55 = i14;
                                            unsafe6 = unsafe5;
                                            i52 = i13;
                                            i51 = i9;
                                            i56 = i16;
                                            i58 = 2;
                                            i50 = i19;
                                            iO = iJ;
                                        } else {
                                            h3rVar3 = h3rVar4;
                                            obj3 = obj4;
                                            unsafe4 = unsafe5;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 8:
                                        i10 = 1048575;
                                        i14 = i60;
                                        i13 = iB;
                                        i17 = i66;
                                        obj4 = obj5;
                                        h3rVar4 = h3rVar;
                                        i15 = i53;
                                        i16 = i56;
                                        unsafe5 = unsafe6;
                                        bArr3 = bArr;
                                        if (i61 == i58) {
                                            if ((i62 & 536870912) != 0) {
                                                iJ = i.j(bArr3, i17, h3rVar4);
                                                int i68 = h3rVar4.a;
                                                if (i68 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                int i69 = i15 | i64;
                                                if (i68 == 0) {
                                                    h3rVar4.c = "";
                                                    i21 = i69;
                                                    i19 = 0;
                                                } else {
                                                    int length = bArr3.length;
                                                    osr osrVar = z.a;
                                                    if ((iJ | i68 | ((length - iJ) - i68)) < 0) {
                                                        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iJ), Integer.valueOf(i68)));
                                                    }
                                                    int i70 = iJ + i68;
                                                    char[] cArr = new char[i68];
                                                    int i71 = 0;
                                                    while (true) {
                                                        i20 = iJ;
                                                        if (iJ < i70) {
                                                            byte b = bArr3[i20];
                                                            if (isr.d(b)) {
                                                                cArr[i71] = (char) b;
                                                                iJ = i20 + 1;
                                                                i71++;
                                                            }
                                                        }
                                                    }
                                                    while (true) {
                                                        int i72 = i20;
                                                        while (i72 < i70) {
                                                            int i73 = i72;
                                                            i72 = i73 + 1;
                                                            int i74 = i69;
                                                            byte b2 = bArr3[i73];
                                                            if (isr.d(b2)) {
                                                                int i75 = i71 + 1;
                                                                cArr[i71] = (char) b2;
                                                                while (true) {
                                                                    i71 = i75;
                                                                    if (i72 < i70) {
                                                                        byte b3 = bArr3[i72];
                                                                        if (isr.d(b3)) {
                                                                            i72++;
                                                                            i75 = i71 + 1;
                                                                            cArr[i71] = (char) b3;
                                                                        }
                                                                    }
                                                                }
                                                                i69 = i74;
                                                            } else if (b2 >= -32) {
                                                                if (b2 >= -16) {
                                                                    i22 = i70;
                                                                    if (i72 >= i22 - 2) {
                                                                        throw new zzer("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    char[] cArr2 = cArr;
                                                                    int i76 = i71;
                                                                    isr.a(b2, bArr3[i72], bArr3[i73 + 2], bArr3[i73 + 3], cArr2, i76);
                                                                    i71 = i76 + 2;
                                                                    i69 = i74;
                                                                    cArr = cArr2;
                                                                    i72 = i73 + 4;
                                                                } else {
                                                                    if (i72 >= i70 - 1) {
                                                                        throw new zzer("Protocol message had invalid UTF-8.");
                                                                    }
                                                                    i22 = i70;
                                                                    isr.b(b2, bArr3[i72], bArr3[i73 + 2], cArr, i71);
                                                                    i69 = i74;
                                                                    i71++;
                                                                    i72 = i73 + 3;
                                                                }
                                                                i70 = i22;
                                                            } else {
                                                                if (i72 >= i70) {
                                                                    throw new zzer("Protocol message had invalid UTF-8.");
                                                                }
                                                                i20 = i73 + 2;
                                                                isr.c(b2, bArr3[i72], cArr, i71);
                                                                i69 = i74;
                                                                i71++;
                                                            }
                                                        }
                                                        i21 = i69;
                                                        i19 = 0;
                                                        h3rVar4.c = new String(cArr, 0, i71);
                                                        iJ = i70;
                                                    }
                                                }
                                                i53 = i21;
                                            } else {
                                                i19 = 0;
                                                iJ = i.h(bArr3, i17, h3rVar4);
                                                i53 = i15 | i64;
                                            }
                                            unsafe5.putObject(obj4, j, h3rVar4.c);
                                            i49 = i2;
                                            bArr8 = bArr3;
                                            h3rVar12 = h3rVar4;
                                            obj5 = obj4;
                                            i55 = i14;
                                            unsafe6 = unsafe5;
                                            i52 = i13;
                                            i51 = i9;
                                            i56 = i16;
                                            i58 = 2;
                                            i50 = i19;
                                            iO = iJ;
                                        } else {
                                            h3rVar3 = h3rVar4;
                                            obj3 = obj4;
                                            unsafe4 = unsafe5;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 9:
                                        Object obj10 = obj5;
                                        Unsafe unsafe7 = unsafe6;
                                        i13 = iB;
                                        i15 = i53;
                                        i16 = i56;
                                        int i77 = i58;
                                        i14 = i60;
                                        if (i61 == i77) {
                                            int i78 = i15 | i64;
                                            Object objI = sVar.I(obj10, i13);
                                            i54 = i54;
                                            h3rVar12 = h3rVar;
                                            iO = i.o(objI, sVar.G(i13), bArr, i66, i2, h3rVar12);
                                            sVar.k(obj10, i13, objI);
                                            i49 = i2;
                                            bArr8 = bArr;
                                            obj5 = obj10;
                                            i55 = i14;
                                            i58 = i77;
                                            unsafe6 = unsafe7;
                                            i51 = i9;
                                            i56 = i16;
                                            i53 = i78;
                                            i52 = i13;
                                            i50 = 0;
                                        } else {
                                            i54 = i54;
                                            i17 = i66;
                                            h3rVar3 = h3rVar;
                                            obj3 = obj10;
                                            unsafe4 = unsafe7;
                                            i10 = 1048575;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 10:
                                        Object obj11 = obj5;
                                        unsafe4 = unsafe6;
                                        obj3 = obj11;
                                        i13 = iB;
                                        i23 = i54;
                                        i14 = i60;
                                        i24 = i66;
                                        h3rVar5 = h3rVar;
                                        i15 = i53;
                                        i16 = i56;
                                        int i79 = i58;
                                        if (i61 == i79) {
                                            int i80 = i15 | i64;
                                            int iA = i.a(bArr, i24, h3rVar5);
                                            unsafe4.putObject(obj3, j, h3rVar5.c);
                                            obj5 = obj3;
                                            unsafe6 = unsafe4;
                                            i49 = i2;
                                            i54 = i23;
                                            bArr8 = bArr;
                                            i58 = i79;
                                            i51 = i9;
                                            i56 = i16;
                                            iO = iA;
                                            h3rVar12 = h3rVar5;
                                            i53 = i80;
                                            i55 = i14;
                                            i52 = i13;
                                            i50 = 0;
                                        } else {
                                            i54 = i23;
                                            i17 = i24;
                                            h3rVar3 = h3rVar5;
                                            i10 = 1048575;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 12:
                                        Object obj12 = obj5;
                                        unsafe4 = unsafe6;
                                        obj3 = obj12;
                                        i13 = iB;
                                        i23 = i54;
                                        i14 = i60;
                                        i24 = i66;
                                        h3rVar5 = h3rVar;
                                        if (i61 == 0) {
                                            int iJ7 = i.j(bArr, i24, h3rVar5);
                                            int i81 = h3rVar5.a;
                                            hcr hcrVarF = sVar.F(i13);
                                            if ((i62 & Integer.MIN_VALUE) == 0 || hcrVarF == null || hcrVarF.zza(i81)) {
                                                int i82 = i56;
                                                i53 |= i64;
                                                unsafe4.putInt(obj3, j, i81);
                                                obj5 = obj3;
                                                unsafe6 = unsafe4;
                                                i49 = i2;
                                                bArr8 = bArr;
                                                h3rVar12 = h3rVar5;
                                                i55 = i14;
                                                i52 = i13;
                                                iO = iJ7;
                                                i51 = i9;
                                                i56 = i82;
                                            } else {
                                                v(obj3).j(i23, Long.valueOf(i81));
                                                obj5 = obj3;
                                                unsafe6 = unsafe4;
                                                i49 = i2;
                                                bArr8 = bArr;
                                                h3rVar12 = h3rVar5;
                                                i55 = i14;
                                                i52 = i13;
                                                iO = iJ7;
                                                i51 = i9;
                                                i56 = i56;
                                                i53 = i53;
                                            }
                                            i50 = 0;
                                            i54 = i23;
                                        } else {
                                            i15 = i53;
                                            i16 = i56;
                                            i54 = i23;
                                            i17 = i24;
                                            h3rVar3 = h3rVar5;
                                            i10 = 1048575;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 15:
                                        Object obj13 = obj5;
                                        unsafe4 = unsafe6;
                                        obj3 = obj13;
                                        bArr4 = bArr;
                                        i13 = iB;
                                        i14 = i60;
                                        h3rVar6 = h3rVar;
                                        if (i61 == 0) {
                                            i53 |= i64;
                                            iJ2 = i.j(bArr4, i66, h3rVar6);
                                            unsafe4.putInt(obj3, j, y6r.a(h3rVar6.a));
                                            obj5 = obj3;
                                            unsafe6 = unsafe4;
                                            i49 = i2;
                                            i54 = i54;
                                            bArr8 = bArr4;
                                            h3rVar12 = h3rVar6;
                                            iO = iJ2;
                                            i55 = i14;
                                            i52 = i13;
                                            i51 = i9;
                                            i50 = 0;
                                        } else {
                                            i10 = 1048575;
                                            i54 = i54;
                                            h3rVar3 = h3rVar6;
                                            i15 = i53;
                                            i16 = i56;
                                            i17 = i66;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    case 16:
                                        bArr4 = bArr;
                                        i13 = iB;
                                        i14 = i60;
                                        h3rVar6 = h3rVar;
                                        if (i61 == 0) {
                                            i53 |= i64;
                                            iJ2 = i.m(bArr4, i66, h3rVar6);
                                            unsafe6.putLong(obj5, j, y6r.b(h3rVar6.b));
                                            obj5 = obj5;
                                            unsafe6 = unsafe6;
                                            i49 = i2;
                                            bArr8 = bArr4;
                                            h3rVar12 = h3rVar6;
                                            iO = iJ2;
                                            i55 = i14;
                                            i52 = i13;
                                            i51 = i9;
                                            i50 = 0;
                                        } else {
                                            Object obj14 = obj5;
                                            unsafe4 = unsafe6;
                                            obj3 = obj14;
                                            i17 = i66;
                                            h3rVar3 = h3rVar6;
                                            i15 = i53;
                                            i16 = i56;
                                            i10 = 1048575;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                    default:
                                        if (i61 == 3) {
                                            i53 |= i64;
                                            Object objI2 = sVar.I(obj5, iB);
                                            int i83 = iB;
                                            int iN = i.n(objI2, sVar.G(iB), bArr, i66, i2, (i60 << 3) | 4, h3rVar);
                                            sVar.k(obj5, i83, objI2);
                                            bArr8 = bArr;
                                            h3rVar12 = h3rVar;
                                            i55 = i60;
                                            i52 = i83;
                                            i51 = i9;
                                            i50 = 0;
                                            iO = iN;
                                            i49 = i2;
                                        } else {
                                            i13 = iB;
                                            i14 = i60;
                                            Object obj15 = obj5;
                                            unsafe4 = unsafe6;
                                            obj3 = obj15;
                                            h3rVar3 = h3rVar;
                                            i15 = i53;
                                            i16 = i56;
                                            i10 = 1048575;
                                            i17 = i66;
                                            unsafe2 = unsafe4;
                                            i7 = i17;
                                            h3rVar2 = h3rVar3;
                                            i60 = i14;
                                            i52 = i13;
                                            i56 = i16;
                                            i53 = i15;
                                            i8 = 0;
                                            i4 = i3;
                                            obj2 = obj3;
                                            i5 = i54;
                                            if (i5 != i4) {
                                            }
                                            if (sVar.f) {
                                            }
                                        }
                                        break;
                                }
                            } else {
                                Object obj16 = obj5;
                                Unsafe unsafe8 = unsafe6;
                                int i84 = iK;
                                i8 = 0;
                                i10 = 1048575;
                                int i85 = iB;
                                if (iC != 27) {
                                    if (iC <= 49) {
                                        long j2 = i62;
                                        Unsafe unsafe9 = m;
                                        odr odrVarZzd = (odr) unsafe9.getObject(obj16, j);
                                        if (odrVarZzd.zzc()) {
                                            unsafe2 = unsafe8;
                                        } else {
                                            int size = odrVarZzd.size();
                                            int i86 = size != 0 ? size + size : 10;
                                            unsafe2 = unsafe8;
                                            odrVarZzd = odrVarZzd.zzd(i86);
                                            unsafe9.putObject(obj16, j, odrVarZzd);
                                        }
                                        odr odrVar = odrVarZzd;
                                        switch (iC) {
                                            case 18:
                                            case 35:
                                                bArr6 = bArr;
                                                i30 = i2;
                                                i25 = i56;
                                                i31 = i54;
                                                i32 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar8 = h3rVar;
                                                if (i61 == 2) {
                                                    int i87 = i.a;
                                                    y7r y7rVar = (y7r) odrVar;
                                                    iJ3 = i.j(bArr6, i32, h3rVar8);
                                                    int i88 = h3rVar8.a + iJ3;
                                                    while (iJ3 < i88) {
                                                        y7rVar.b(Double.longBitsToDouble(i.q(bArr6, iJ3)));
                                                        iJ3 += 8;
                                                    }
                                                    if (iJ3 != i88) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    iG = iJ3;
                                                    if (iG == i32) {
                                                        int i89 = i28;
                                                        i54 = i31;
                                                        i55 = i89;
                                                        bArr8 = bArr6;
                                                        i49 = i30;
                                                        h3rVar12 = h3rVar8;
                                                        i52 = i85;
                                                        i51 = i9;
                                                        i50 = 0;
                                                        i56 = i25;
                                                        i53 = i29;
                                                        i57 = 1;
                                                        i58 = 2;
                                                        obj5 = obj;
                                                        iO = iG;
                                                        unsafe6 = unsafe2;
                                                        break;
                                                    } else {
                                                        obj2 = obj;
                                                        i7 = iG;
                                                        i5 = i31;
                                                        h3rVar2 = h3rVar8;
                                                        i52 = i85;
                                                        i60 = i28;
                                                        i56 = i25;
                                                        i53 = i29;
                                                        break;
                                                    }
                                                } else {
                                                    if (i61 == 1) {
                                                        iG = i32 + 8;
                                                        int i90 = i.a;
                                                        y7r y7rVar2 = (y7r) odrVar;
                                                        y7rVar2.b(Double.longBitsToDouble(i.q(bArr6, i32)));
                                                        while (iG < i30) {
                                                            int iJ8 = i.j(bArr6, iG, h3rVar8);
                                                            if (i31 == h3rVar8.a) {
                                                                y7rVar2.b(Double.longBitsToDouble(i.q(bArr6, iJ8)));
                                                                iG = iJ8 + 8;
                                                            }
                                                        }
                                                    } else {
                                                        iG = i32;
                                                    }
                                                    if (iG == i32) {
                                                    }
                                                }
                                            case 19:
                                            case 36:
                                                bArr6 = bArr;
                                                i30 = i2;
                                                i25 = i56;
                                                i31 = i54;
                                                i32 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar8 = h3rVar;
                                                if (i61 == 2) {
                                                    int i91 = i.a;
                                                    n9r n9rVar = (n9r) odrVar;
                                                    iJ3 = i.j(bArr6, i32, h3rVar8);
                                                    int i92 = h3rVar8.a + iJ3;
                                                    while (iJ3 < i92) {
                                                        n9rVar.zzh(Float.intBitsToFloat(i.c(bArr6, iJ3)));
                                                        iJ3 += 4;
                                                    }
                                                    if (iJ3 != i92) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    iG = iJ3;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 5) {
                                                        iG = i32 + 4;
                                                        int i93 = i.a;
                                                        n9r n9rVar2 = (n9r) odrVar;
                                                        n9rVar2.zzh(Float.intBitsToFloat(i.c(bArr6, i32)));
                                                        while (iG < i30) {
                                                            int iJ9 = i.j(bArr6, iG, h3rVar8);
                                                            if (i31 == h3rVar8.a) {
                                                                n9rVar2.zzh(Float.intBitsToFloat(i.c(bArr6, iJ9)));
                                                                iG = iJ9 + 4;
                                                            }
                                                        }
                                                    }
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 20:
                                            case 21:
                                            case 37:
                                            case 38:
                                                bArr6 = bArr;
                                                i30 = i2;
                                                i25 = i56;
                                                i31 = i54;
                                                i32 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar8 = h3rVar;
                                                if (i61 == 2) {
                                                    int i94 = i.a;
                                                    chr chrVar = (chr) odrVar;
                                                    iJ3 = i.j(bArr6, i32, h3rVar8);
                                                    int i95 = h3rVar8.a + iJ3;
                                                    while (iJ3 < i95) {
                                                        iJ3 = i.m(bArr6, iJ3, h3rVar8);
                                                        chrVar.b(h3rVar8.b);
                                                    }
                                                    if (iJ3 != i95) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    iG = iJ3;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 0) {
                                                        int i96 = i.a;
                                                        chr chrVar2 = (chr) odrVar;
                                                        int iM3 = i.m(bArr6, i32, h3rVar8);
                                                        chrVar2.b(h3rVar8.b);
                                                        while (iM3 < i30) {
                                                            int iJ10 = i.j(bArr6, iM3, h3rVar8);
                                                            if (i31 == h3rVar8.a) {
                                                                iM3 = i.m(bArr6, iJ10, h3rVar8);
                                                                chrVar2.b(h3rVar8.b);
                                                            } else {
                                                                iG = iM3;
                                                            }
                                                        }
                                                        iG = iM3;
                                                    }
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 22:
                                            case 29:
                                            case 39:
                                            case 43:
                                                bArr6 = bArr;
                                                i33 = i2;
                                                i25 = i56;
                                                i34 = i54;
                                                i35 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar9 = h3rVar;
                                                if (i61 == 2) {
                                                    iG = i.g(bArr6, i35, odrVar, h3rVar9);
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 0) {
                                                        int iL2 = i.l(i34, bArr6, i35, i33, odrVar, h3rVar9);
                                                        i31 = i34;
                                                        i32 = i35;
                                                        i30 = i33;
                                                        h3rVar8 = h3rVar9;
                                                        iG = iL2;
                                                        if (iG == i32) {
                                                        }
                                                    }
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 23:
                                            case 32:
                                            case 40:
                                            case 46:
                                                bArr6 = bArr;
                                                i33 = i2;
                                                i25 = i56;
                                                i34 = i54;
                                                i35 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar9 = h3rVar;
                                                if (i61 == 2) {
                                                    int i97 = i.a;
                                                    chr chrVar3 = (chr) odrVar;
                                                    iJ4 = i.j(bArr6, i35, h3rVar9);
                                                    int i98 = h3rVar9.a + iJ4;
                                                    while (iJ4 < i98) {
                                                        chrVar3.b(i.q(bArr6, iJ4));
                                                        iJ4 += 8;
                                                    }
                                                    if (iJ4 != i98) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    i32 = i35;
                                                    iG = iJ4;
                                                    h3rVar8 = h3rVar9;
                                                    i30 = i33;
                                                    i31 = i34;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 1) {
                                                        i36 = i35 + 8;
                                                        int i99 = i.a;
                                                        chr chrVar4 = (chr) odrVar;
                                                        chrVar4.b(i.q(bArr6, i35));
                                                        while (i36 < i33) {
                                                            int iJ11 = i.j(bArr6, i36, h3rVar9);
                                                            if (i34 == h3rVar9.a) {
                                                                chrVar4.b(i.q(bArr6, iJ11));
                                                                i36 = iJ11 + 8;
                                                            } else {
                                                                i32 = i35;
                                                                i30 = i33;
                                                                iG = i36;
                                                                h3rVar8 = h3rVar9;
                                                                i31 = i34;
                                                                if (iG == i32) {
                                                                }
                                                            }
                                                        }
                                                        i32 = i35;
                                                        i30 = i33;
                                                        iG = i36;
                                                        h3rVar8 = h3rVar9;
                                                        i31 = i34;
                                                        if (iG == i32) {
                                                        }
                                                    }
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 24:
                                            case 31:
                                            case 41:
                                            case 45:
                                                bArr6 = bArr;
                                                i33 = i2;
                                                i25 = i56;
                                                i34 = i54;
                                                i35 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar9 = h3rVar;
                                                if (i61 == 2) {
                                                    int i100 = i.a;
                                                    xbr xbrVar = (xbr) odrVar;
                                                    iJ4 = i.j(bArr6, i35, h3rVar9);
                                                    int i101 = h3rVar9.a + iJ4;
                                                    while (iJ4 < i101) {
                                                        xbrVar.zzg(i.c(bArr6, iJ4));
                                                        iJ4 += 4;
                                                    }
                                                    if (iJ4 != i101) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    i32 = i35;
                                                    iG = iJ4;
                                                    h3rVar8 = h3rVar9;
                                                    i30 = i33;
                                                    i31 = i34;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 5) {
                                                        i36 = i35 + 4;
                                                        int i102 = i.a;
                                                        xbr xbrVar2 = (xbr) odrVar;
                                                        xbrVar2.zzg(i.c(bArr6, i35));
                                                        while (i36 < i33) {
                                                            int iJ12 = i.j(bArr6, i36, h3rVar9);
                                                            if (i34 == h3rVar9.a) {
                                                                xbrVar2.zzg(i.c(bArr6, iJ12));
                                                                i36 = iJ12 + 4;
                                                            } else {
                                                                i32 = i35;
                                                                i30 = i33;
                                                                iG = i36;
                                                                h3rVar8 = h3rVar9;
                                                                i31 = i34;
                                                                if (iG == i32) {
                                                                }
                                                            }
                                                        }
                                                        i32 = i35;
                                                        i30 = i33;
                                                        iG = i36;
                                                        h3rVar8 = h3rVar9;
                                                        i31 = i34;
                                                        if (iG == i32) {
                                                        }
                                                    }
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 25:
                                            case 42:
                                                bArr6 = bArr;
                                                i33 = i2;
                                                i25 = i56;
                                                i34 = i54;
                                                i35 = i84;
                                                i28 = i60;
                                                i29 = i53;
                                                h3rVar9 = h3rVar;
                                                if (i61 == 2) {
                                                    int i103 = i.a;
                                                    o3r o3rVar = (o3r) odrVar;
                                                    iJ4 = i.j(bArr6, i35, h3rVar9);
                                                    int i104 = h3rVar9.a + iJ4;
                                                    while (iJ4 < i104) {
                                                        iJ4 = i.m(bArr6, iJ4, h3rVar9);
                                                        o3rVar.a(h3rVar9.b != 0);
                                                    }
                                                    if (iJ4 != i104) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    i32 = i35;
                                                    iG = iJ4;
                                                    h3rVar8 = h3rVar9;
                                                    i30 = i33;
                                                    i31 = i34;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 0) {
                                                        int i105 = i.a;
                                                        o3r o3rVar2 = (o3r) odrVar;
                                                        int iM4 = i.m(bArr6, i35, h3rVar9);
                                                        o3rVar2.a(h3rVar9.b != 0);
                                                        while (iM4 < i33) {
                                                            int iJ13 = i.j(bArr6, iM4, h3rVar9);
                                                            if (i34 == h3rVar9.a) {
                                                                iM4 = i.m(bArr6, iJ13, h3rVar9);
                                                                o3rVar2.a(h3rVar9.b != 0);
                                                            } else {
                                                                i32 = i35;
                                                                i30 = i33;
                                                                iG = iM4;
                                                                h3rVar8 = h3rVar9;
                                                                i31 = i34;
                                                                if (iG == i32) {
                                                                }
                                                            }
                                                        }
                                                        i32 = i35;
                                                        i30 = i33;
                                                        iG = iM4;
                                                        h3rVar8 = h3rVar9;
                                                        i31 = i34;
                                                        if (iG == i32) {
                                                        }
                                                    }
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 26:
                                                bArr6 = bArr;
                                                i33 = i2;
                                                i25 = i56;
                                                i34 = i54;
                                                i35 = i84;
                                                i29 = i53;
                                                h3rVar9 = h3rVar;
                                                if (i61 != 2) {
                                                    i28 = i60;
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                } else if ((j2 & 536870912) == 0) {
                                                    iG = i.j(bArr6, i35, h3rVar9);
                                                    int i106 = h3rVar9.a;
                                                    if (i106 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i106 == 0) {
                                                        odrVar.add("");
                                                    } else {
                                                        odrVar.add(new String(bArr6, iG, i106, pdr.a));
                                                        iG += i106;
                                                    }
                                                    while (iG < i33) {
                                                        int iJ14 = i.j(bArr6, iG, h3rVar9);
                                                        if (i34 == h3rVar9.a) {
                                                            iG = i.j(bArr6, iJ14, h3rVar9);
                                                            int i107 = h3rVar9.a;
                                                            if (i107 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i107 == 0) {
                                                                odrVar.add("");
                                                            } else {
                                                                odrVar.add(new String(bArr6, iG, i107, pdr.a));
                                                                iG += i107;
                                                            }
                                                        } else {
                                                            i32 = i35;
                                                            i30 = i33;
                                                            i28 = i60;
                                                            h3rVar8 = h3rVar9;
                                                            i31 = i34;
                                                            if (iG == i32) {
                                                            }
                                                        }
                                                    }
                                                    i32 = i35;
                                                    i30 = i33;
                                                    i28 = i60;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    iG = i.j(bArr6, i35, h3rVar9);
                                                    int i108 = h3rVar9.a;
                                                    if (i108 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i108 == 0) {
                                                        odrVar.add("");
                                                        i28 = i60;
                                                    } else {
                                                        int i109 = iG + i108;
                                                        if (!z.g(bArr6, iG, i109)) {
                                                            throw new zzer("Protocol message had invalid UTF-8.");
                                                        }
                                                        i28 = i60;
                                                        odrVar.add(new String(bArr6, iG, i108, pdr.a));
                                                        iG = i109;
                                                    }
                                                    while (iG < i33) {
                                                        int iJ15 = i.j(bArr6, iG, h3rVar9);
                                                        if (i34 == h3rVar9.a) {
                                                            iG = i.j(bArr6, iJ15, h3rVar9);
                                                            int i110 = h3rVar9.a;
                                                            if (i110 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i110 == 0) {
                                                                odrVar.add("");
                                                            } else {
                                                                int i111 = iG + i110;
                                                                if (!z.g(bArr6, iG, i111)) {
                                                                    throw new zzer("Protocol message had invalid UTF-8.");
                                                                }
                                                                odrVar.add(new String(bArr6, iG, i110, pdr.a));
                                                                iG = i111;
                                                            }
                                                        } else {
                                                            i32 = i35;
                                                            i30 = i33;
                                                            h3rVar8 = h3rVar9;
                                                            i31 = i34;
                                                            if (iG == i32) {
                                                            }
                                                        }
                                                    }
                                                    i32 = i35;
                                                    i30 = i33;
                                                    h3rVar8 = h3rVar9;
                                                    i31 = i34;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 27:
                                                bArr6 = bArr;
                                                h3rVar10 = h3rVar;
                                                i25 = i56;
                                                i29 = i53;
                                                if (i61 == 2) {
                                                    sVar = this;
                                                    i85 = i85;
                                                    iG = i.f(sVar.G(i85), i54, bArr6, i84, i2, odrVar, h3rVar10);
                                                    bArr6 = bArr6;
                                                    i32 = i84;
                                                    i31 = i54;
                                                    i28 = i60;
                                                    h3rVar8 = h3rVar10;
                                                    i30 = i2;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    sVar = this;
                                                    i85 = i85;
                                                    i32 = i84;
                                                    i30 = i2;
                                                    i31 = i54;
                                                    i28 = i60;
                                                    h3rVar8 = h3rVar10;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 28:
                                                bArr6 = bArr;
                                                h3rVar10 = h3rVar;
                                                i25 = i56;
                                                i29 = i53;
                                                if (i61 == 2) {
                                                    int iJ16 = i.j(bArr6, i84, h3rVar10);
                                                    int i112 = h3rVar10.a;
                                                    if (i112 < 0) {
                                                        throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i112 > bArr6.length - iJ16) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i112 == 0) {
                                                        odrVar.add(zzdf.zzb);
                                                    } else {
                                                        odrVar.add(zzdf.zzr(bArr6, iJ16, i112));
                                                        iJ16 += i112;
                                                    }
                                                    while (iJ16 < i2) {
                                                        int iJ17 = i.j(bArr6, iJ16, h3rVar10);
                                                        if (i54 == h3rVar10.a) {
                                                            iJ16 = i.j(bArr6, iJ17, h3rVar10);
                                                            int i113 = h3rVar10.a;
                                                            if (i113 < 0) {
                                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i113 > bArr6.length - iJ16) {
                                                                throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            }
                                                            if (i113 == 0) {
                                                                odrVar.add(zzdf.zzb);
                                                            } else {
                                                                odrVar.add(zzdf.zzr(bArr6, iJ16, i113));
                                                                iJ16 += i113;
                                                            }
                                                        } else {
                                                            iG = iJ16;
                                                            i32 = i84;
                                                            i30 = i2;
                                                            i31 = i54;
                                                            i85 = i85;
                                                            sVar = this;
                                                            i28 = i60;
                                                            h3rVar8 = h3rVar10;
                                                            if (iG == i32) {
                                                            }
                                                        }
                                                    }
                                                    iG = iJ16;
                                                    i32 = i84;
                                                    i30 = i2;
                                                    i31 = i54;
                                                    i85 = i85;
                                                    sVar = this;
                                                    i28 = i60;
                                                    h3rVar8 = h3rVar10;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    sVar = this;
                                                    i32 = i84;
                                                    i30 = i2;
                                                    i31 = i54;
                                                    i85 = i85;
                                                    i28 = i60;
                                                    h3rVar8 = h3rVar10;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 30:
                                            case 44:
                                                bArr6 = bArr;
                                                i37 = i2;
                                                h3rVar10 = h3rVar;
                                                i25 = i56;
                                                i38 = i54;
                                                i39 = i84;
                                                i29 = i53;
                                                if (i61 == 2) {
                                                    iL = i.g(bArr6, i39, odrVar, h3rVar10);
                                                    i41 = i38;
                                                    i40 = i39;
                                                } else if (i61 == 0) {
                                                    i40 = i39;
                                                    i41 = i38;
                                                    iL = i.l(i38, bArr6, i40, i37, odrVar, h3rVar10);
                                                } else {
                                                    sVar = this;
                                                    i31 = i38;
                                                    i28 = i60;
                                                    i32 = i39;
                                                    i30 = i37;
                                                    h3rVar8 = h3rVar10;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                hcr hcrVarF2 = sVar.F(i85);
                                                ypr yprVar2 = sVar.j;
                                                ypr yprVar3 = x.a;
                                                if (hcrVarF2 == null) {
                                                    i42 = iL;
                                                    i43 = i85;
                                                } else if (odrVar != null) {
                                                    int size2 = odrVar.size();
                                                    i42 = iL;
                                                    Object objS = null;
                                                    int i114 = 0;
                                                    int i115 = 0;
                                                    while (i114 < size2) {
                                                        Integer num = (Integer) odrVar.get(i114);
                                                        int i116 = i85;
                                                        int iIntValue = num.intValue();
                                                        if (hcrVarF2.zza(iIntValue)) {
                                                            if (i114 != i115) {
                                                                odrVar.set(i115, num);
                                                            }
                                                            i115++;
                                                        } else {
                                                            objS = x.s(obj16, i60, iIntValue, objS, yprVar2);
                                                        }
                                                        i114++;
                                                        i85 = i116;
                                                    }
                                                    i43 = i85;
                                                    if (i115 != size2) {
                                                        odrVar.subList(i115, size2).clear();
                                                    }
                                                } else {
                                                    i42 = iL;
                                                    i43 = i85;
                                                    Iterator it = odrVar.iterator();
                                                    Object objS2 = null;
                                                    while (it.hasNext()) {
                                                        int iIntValue2 = ((Integer) it.next()).intValue();
                                                        if (!hcrVarF2.zza(iIntValue2)) {
                                                            objS2 = x.s(obj16, i60, iIntValue2, objS2, yprVar2);
                                                            it.remove();
                                                        }
                                                    }
                                                }
                                                sVar = this;
                                                iG = i42;
                                                i32 = i40;
                                                i30 = i37;
                                                i31 = i41;
                                                i85 = i43;
                                                i28 = i60;
                                                h3rVar8 = h3rVar10;
                                                if (iG == i32) {
                                                }
                                                break;
                                            case 33:
                                            case 47:
                                                bArr6 = bArr;
                                                i37 = i2;
                                                h3rVar10 = h3rVar;
                                                i25 = i56;
                                                i38 = i54;
                                                i39 = i84;
                                                i29 = i53;
                                                if (i61 == 2) {
                                                    int i117 = i.a;
                                                    xbr xbrVar3 = (xbr) odrVar;
                                                    iJ5 = i.j(bArr6, i39, h3rVar10);
                                                    int i118 = h3rVar10.a + iJ5;
                                                    while (iJ5 < i118) {
                                                        iJ5 = i.j(bArr6, iJ5, h3rVar10);
                                                        xbrVar3.zzg(y6r.a(h3rVar10.a));
                                                    }
                                                    if (iJ5 != i118) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    iG = iJ5;
                                                    i31 = i38;
                                                    i28 = i60;
                                                    i32 = i39;
                                                    i30 = i37;
                                                    h3rVar8 = h3rVar10;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    if (i61 == 0) {
                                                        int i119 = i.a;
                                                        xbr xbrVar4 = (xbr) odrVar;
                                                        iG = i.j(bArr6, i39, h3rVar10);
                                                        xbrVar4.zzg(y6r.a(h3rVar10.a));
                                                        while (iG < i37) {
                                                            int iJ18 = i.j(bArr6, iG, h3rVar10);
                                                            if (i38 == h3rVar10.a) {
                                                                iG = i.j(bArr6, iJ18, h3rVar10);
                                                                xbrVar4.zzg(y6r.a(h3rVar10.a));
                                                            } else {
                                                                i31 = i38;
                                                                i28 = i60;
                                                                i32 = i39;
                                                                i30 = i37;
                                                                h3rVar8 = h3rVar10;
                                                                if (iG == i32) {
                                                                }
                                                            }
                                                        }
                                                        i31 = i38;
                                                        i28 = i60;
                                                        i32 = i39;
                                                        i30 = i37;
                                                        h3rVar8 = h3rVar10;
                                                        if (iG == i32) {
                                                        }
                                                    }
                                                    i31 = i38;
                                                    i28 = i60;
                                                    i32 = i39;
                                                    i30 = i37;
                                                    h3rVar8 = h3rVar10;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            case 34:
                                            case 48:
                                                bArr6 = bArr;
                                                i37 = i2;
                                                h3rVar10 = h3rVar;
                                                i38 = i54;
                                                i39 = i84;
                                                if (i61 == 2) {
                                                    int i120 = i.a;
                                                    chr chrVar5 = (chr) odrVar;
                                                    iJ5 = i.j(bArr6, i39, h3rVar10);
                                                    int i121 = h3rVar10.a + iJ5;
                                                    while (iJ5 < i121) {
                                                        iJ5 = i.m(bArr6, iJ5, h3rVar10);
                                                        chrVar5.b(y6r.b(h3rVar10.b));
                                                        i56 = i56;
                                                        i53 = i53;
                                                    }
                                                    i29 = i53;
                                                    i25 = i56;
                                                    if (iJ5 != i121) {
                                                        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    iG = iJ5;
                                                    i31 = i38;
                                                    i28 = i60;
                                                    i32 = i39;
                                                    i30 = i37;
                                                    h3rVar8 = h3rVar10;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    i29 = i53;
                                                    i25 = i56;
                                                    if (i61 == 0) {
                                                        int i122 = i.a;
                                                        chr chrVar6 = (chr) odrVar;
                                                        iG = i.m(bArr6, i39, h3rVar10);
                                                        chrVar6.b(y6r.b(h3rVar10.b));
                                                        while (iG < i37) {
                                                            int iJ19 = i.j(bArr6, iG, h3rVar10);
                                                            if (i38 == h3rVar10.a) {
                                                                iG = i.m(bArr6, iJ19, h3rVar10);
                                                                chrVar6.b(y6r.b(h3rVar10.b));
                                                            } else {
                                                                i31 = i38;
                                                                i28 = i60;
                                                                i32 = i39;
                                                                i30 = i37;
                                                                h3rVar8 = h3rVar10;
                                                                if (iG == i32) {
                                                                }
                                                            }
                                                        }
                                                        i31 = i38;
                                                        i28 = i60;
                                                        i32 = i39;
                                                        i30 = i37;
                                                        h3rVar8 = h3rVar10;
                                                        if (iG == i32) {
                                                        }
                                                    }
                                                    i31 = i38;
                                                    i28 = i60;
                                                    i32 = i39;
                                                    i30 = i37;
                                                    h3rVar8 = h3rVar10;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                            default:
                                                if (i61 == 3) {
                                                    int i123 = (i54 & (-8)) | 4;
                                                    dnr dnrVarG = sVar.G(i85);
                                                    bArr6 = bArr;
                                                    i37 = i2;
                                                    h3rVar10 = h3rVar;
                                                    int iD = i.d(dnrVarG, bArr6, i84, i37, i123, h3rVar10);
                                                    i39 = i84;
                                                    odrVar.add(h3rVar10.c);
                                                    while (iD < i37) {
                                                        int iJ20 = i.j(bArr6, iD, h3rVar10);
                                                        dnr dnrVar = dnrVarG;
                                                        if (i54 == h3rVar10.a) {
                                                            dnrVarG = dnrVar;
                                                            iD = i.d(dnrVarG, bArr6, iJ20, i37, i123, h3rVar10);
                                                            odrVar.add(h3rVar10.c);
                                                        } else {
                                                            i31 = i54;
                                                            iG = iD;
                                                            i28 = i60;
                                                            i29 = i53;
                                                            i25 = i56;
                                                            i32 = i39;
                                                            i30 = i37;
                                                            h3rVar8 = h3rVar10;
                                                            if (iG == i32) {
                                                            }
                                                        }
                                                    }
                                                    i31 = i54;
                                                    iG = iD;
                                                    i28 = i60;
                                                    i29 = i53;
                                                    i25 = i56;
                                                    i32 = i39;
                                                    i30 = i37;
                                                    h3rVar8 = h3rVar10;
                                                    if (iG == i32) {
                                                    }
                                                } else {
                                                    bArr6 = bArr;
                                                    i30 = i2;
                                                    i25 = i56;
                                                    i31 = i54;
                                                    i32 = i84;
                                                    i28 = i60;
                                                    i29 = i53;
                                                    h3rVar8 = h3rVar;
                                                    iG = i32;
                                                    if (iG == i32) {
                                                    }
                                                }
                                                break;
                                        }
                                    } else {
                                        bArr5 = bArr;
                                        i25 = i56;
                                        i27 = i84;
                                        unsafe2 = unsafe8;
                                        i29 = i53;
                                        i26 = i54;
                                        i28 = i60;
                                        h3rVar7 = h3rVar;
                                        if (iC != 50) {
                                            obj2 = obj;
                                            Unsafe unsafe10 = m;
                                            long j3 = iArr[i85 + 2] & 1048575;
                                            switch (iC) {
                                                case 51:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    if (i61 == 1) {
                                                        iM2 = i45 + 8;
                                                        unsafe10.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(i.q(bArr7, i45))));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                    } else {
                                                        iM2 = i45;
                                                    }
                                                    if (iM2 != i45) {
                                                        i49 = i2;
                                                        bArr8 = bArr7;
                                                        i55 = i60;
                                                        i52 = i44;
                                                        i51 = i9;
                                                        unsafe6 = unsafe2;
                                                        i50 = 0;
                                                        i53 = i29;
                                                        i57 = 1;
                                                        i58 = 2;
                                                        iO = iM2;
                                                        i54 = i46;
                                                        i56 = i25;
                                                        h3rVar12 = h3rVar2;
                                                        obj5 = obj2;
                                                        break;
                                                    } else {
                                                        i4 = i3;
                                                        i7 = iM2;
                                                        i5 = i46;
                                                        i52 = i44;
                                                        i56 = i25;
                                                        i53 = i29;
                                                        if (i5 != i4) {
                                                        }
                                                        if (sVar.f) {
                                                        }
                                                    }
                                                    break;
                                                case 52:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    if (i61 == 5) {
                                                        iM2 = i45 + 4;
                                                        unsafe10.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(i.c(bArr7, i45))));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                    }
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 53:
                                                case 54:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    if (i61 == 0) {
                                                        iM2 = i.m(bArr7, i45, h3rVar2);
                                                        unsafe10.putObject(obj2, j, Long.valueOf(h3rVar2.b));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                    }
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 55:
                                                case 62:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    if (i61 == 0) {
                                                        iM2 = i.j(bArr7, i45, h3rVar2);
                                                        unsafe10.putObject(obj2, j, Integer.valueOf(h3rVar2.a));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                    }
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 56:
                                                case 65:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    if (i61 == 1) {
                                                        iM2 = i45 + 8;
                                                        unsafe10.putObject(obj2, j, Long.valueOf(i.q(bArr7, i45)));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                    }
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 57:
                                                case 64:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    if (i61 == 5) {
                                                        iM2 = i45 + 4;
                                                        unsafe10.putObject(obj2, j, Integer.valueOf(i.c(bArr7, i45)));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                    }
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 58:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    if (i61 == 0) {
                                                        iM2 = i.m(bArr7, i45, h3rVar2);
                                                        i46 = i26;
                                                        unsafe10.putObject(obj2, j, Boolean.valueOf(h3rVar2.b != 0));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    i46 = i26;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 59:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    if (i61 == 2) {
                                                        int iJ21 = i.j(bArr7, i45, h3rVar2);
                                                        int i124 = h3rVar2.a;
                                                        if (i124 == 0) {
                                                            unsafe10.putObject(obj2, j, "");
                                                        } else {
                                                            int i125 = iJ21 + i124;
                                                            if ((i62 & 536870912) != 0 && !z.g(bArr7, iJ21, i125)) {
                                                                throw new zzer("Protocol message had invalid UTF-8.");
                                                            }
                                                            unsafe10.putObject(obj2, j, new String(bArr7, iJ21, i124, pdr.a));
                                                            iJ21 = i125;
                                                        }
                                                        unsafe10.putInt(obj2, j3, i60);
                                                        i46 = i26;
                                                        iM2 = iJ21;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    i46 = i26;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 60:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    if (i61 == 2) {
                                                        Object objJ = sVar.J(obj2, i60, i85);
                                                        int iO2 = i.o(objJ, sVar.G(i85), bArr7, i27, i2, h3rVar);
                                                        bArr7 = bArr7;
                                                        sVar.l(obj2, i60, i85, objJ);
                                                        iM2 = iO2;
                                                        i46 = i26;
                                                        i44 = i85;
                                                        h3rVar2 = h3rVar;
                                                        i45 = i27;
                                                        if (iM2 != i45) {
                                                        }
                                                    } else {
                                                        h3rVar2 = h3rVar;
                                                        i44 = i85;
                                                        i45 = i27;
                                                        i46 = i26;
                                                        iM2 = i45;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    break;
                                                case 61:
                                                    h3rVar11 = h3rVar;
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    c = 3;
                                                    if (i61 == 2) {
                                                        int iA2 = i.a(bArr7, i27, h3rVar11);
                                                        unsafe10.putObject(obj2, j, h3rVar11.c);
                                                        unsafe10.putInt(obj2, j3, i60);
                                                        h3rVar2 = h3rVar11;
                                                        iM2 = iA2;
                                                        i44 = i85;
                                                        i45 = i27;
                                                        i46 = i26;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    h3rVar2 = h3rVar11;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 63:
                                                    h3rVar11 = h3rVar;
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    c = 3;
                                                    i47 = i26;
                                                    if (i61 == 0) {
                                                        int iJ22 = i.j(bArr7, i27, h3rVar11);
                                                        int i126 = h3rVar11.a;
                                                        hcr hcrVarF3 = sVar.F(i85);
                                                        if (hcrVarF3 == null || hcrVarF3.zza(i126)) {
                                                            i48 = i47;
                                                            unsafe10.putObject(obj2, j, Integer.valueOf(i126));
                                                            unsafe10.putInt(obj2, j3, i60);
                                                        } else {
                                                            i48 = i47;
                                                            v(obj2).j(i48, Long.valueOf(i126));
                                                        }
                                                        iM2 = iJ22;
                                                        h3rVar2 = h3rVar11;
                                                        i44 = i85;
                                                        i45 = i27;
                                                        i46 = i48;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    i45 = i27;
                                                    i46 = i47;
                                                    i44 = i85;
                                                    h3rVar2 = h3rVar11;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 66:
                                                    h3rVar11 = h3rVar;
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    c = 3;
                                                    i47 = i26;
                                                    if (i61 == 0) {
                                                        iJ6 = i.j(bArr7, i27, h3rVar11);
                                                        unsafe10.putObject(obj2, j, Integer.valueOf(y6r.a(h3rVar11.a)));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                        h3r h3rVar13 = h3rVar11;
                                                        iM2 = iJ6;
                                                        h3rVar2 = h3rVar13;
                                                        i45 = i27;
                                                        i46 = i47;
                                                        i44 = i85;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    i45 = i27;
                                                    i46 = i47;
                                                    i44 = i85;
                                                    h3rVar2 = h3rVar11;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 67:
                                                    h3rVar11 = h3rVar;
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    c = 3;
                                                    if (i61 == 0) {
                                                        iJ6 = i.m(bArr7, i27, h3rVar11);
                                                        i47 = i26;
                                                        unsafe10.putObject(obj2, j, Long.valueOf(y6r.b(h3rVar11.b)));
                                                        unsafe10.putInt(obj2, j3, i60);
                                                        h3r h3rVar132 = h3rVar11;
                                                        iM2 = iJ6;
                                                        h3rVar2 = h3rVar132;
                                                        i45 = i27;
                                                        i46 = i47;
                                                        i44 = i85;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    h3rVar2 = h3rVar11;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                                case 68:
                                                    if (i61 == 3) {
                                                        Object objJ2 = sVar.J(obj2, i28, i85);
                                                        int iN2 = i.n(objJ2, sVar.G(i85), bArr, i27, i2, (i26 & (-8)) | 4, h3rVar);
                                                        bArr7 = bArr;
                                                        sVar.l(obj2, i28, i85, objJ2);
                                                        iM2 = iN2;
                                                        h3rVar2 = h3rVar;
                                                        i60 = i28;
                                                        i44 = i85;
                                                        i45 = i27;
                                                        i46 = i26;
                                                        if (iM2 != i45) {
                                                        }
                                                    } else {
                                                        bArr7 = bArr5;
                                                        i60 = i28;
                                                        h3rVar2 = h3rVar;
                                                        i44 = i85;
                                                        i45 = i27;
                                                        i46 = i26;
                                                        iM2 = i45;
                                                        if (iM2 != i45) {
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    bArr7 = bArr5;
                                                    i60 = i28;
                                                    h3rVar2 = h3rVar;
                                                    i44 = i85;
                                                    i45 = i27;
                                                    i46 = i26;
                                                    iM2 = i45;
                                                    if (iM2 != i45) {
                                                    }
                                                    break;
                                            }
                                        } else {
                                            if (i61 == 2) {
                                                Unsafe unsafe11 = m;
                                                Object objH = sVar.H(i85);
                                                Object object = unsafe11.getObject(obj, j);
                                                if (!((zzfg) object).zze()) {
                                                    zzfg zzfgVarZzb = zzfg.zza().zzb();
                                                    air.a(zzfgVarZzb, object);
                                                    unsafe11.putObject(obj, j, zzfgVarZzb);
                                                }
                                                throw null;
                                            }
                                            obj2 = obj;
                                        }
                                    }
                                } else if (i61 == 2) {
                                    odr odrVarZzd2 = (odr) unsafe8.getObject(obj16, j);
                                    if (!odrVarZzd2.zzc()) {
                                        int size3 = odrVarZzd2.size();
                                        odrVarZzd2 = odrVarZzd2.zzd(size3 != 0 ? size3 + size3 : 10);
                                        unsafe8.putObject(obj16, j, odrVarZzd2);
                                    }
                                    bArr8 = bArr;
                                    i49 = i2;
                                    h3rVar12 = h3rVar;
                                    iO = i.f(sVar.G(i85), i54, bArr8, i84, i2, odrVarZzd2, h3rVar);
                                    unsafe6 = unsafe8;
                                    obj5 = obj;
                                    i55 = i60;
                                    i52 = i85;
                                    i51 = i9;
                                    i50 = 0;
                                } else {
                                    obj2 = obj16;
                                    unsafe2 = unsafe8;
                                    i25 = i56;
                                    i26 = i54;
                                    i27 = i84;
                                    bArr5 = bArr;
                                    i28 = i60;
                                    i29 = i53;
                                    h3rVar7 = h3rVar;
                                }
                                i5 = i26;
                                h3rVar2 = h3rVar7;
                                i7 = i27;
                                i52 = i85;
                                i60 = i28;
                                i56 = i25;
                                i53 = i29;
                            }
                        }
                        i4 = i3;
                        if (i5 != i4) {
                        }
                        if (sVar.f) {
                        }
                    } else {
                        if (i60 >= sVar.c && i60 <= sVar.d) {
                            iB = sVar.B(i60, i50);
                        }
                        if (iB != i51) {
                        }
                        i4 = i3;
                        if (i5 != i4) {
                        }
                        if (sVar.f) {
                        }
                    }
                } else {
                    i4 = i3;
                    unsafe = unsafe6;
                    obj2 = obj5;
                    i5 = i54;
                    i6 = 1048575;
                }
            }
        }
        if (i56 != i6) {
            unsafe.putInt(obj2, i56, i53);
        }
        for (int i127 = sVar.h; i127 < sVar.i; i127++) {
            int[] iArr2 = sVar.g;
            int[] iArr3 = sVar.a;
            int i128 = iArr2[i127];
            int i129 = iArr3[i128];
            Object objK = frr.k(obj2, sVar.D(i128) & 1048575);
            if (objK != null && sVar.F(i128) != null) {
                throw null;
            }
        }
        if (i4 == 0) {
            if (iO != i49) {
                throw new zzer("Failed to parse the message.");
            }
        } else if (iO > i49 || i5 != i4) {
            throw new zzer("Failed to parse the message.");
        }
        return iO;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04bb A[PHI: r17
  0x04bb: PHI (r17v34 int) = (r17v27 int), (r17v35 int) binds: [B:214:0x0595, B:180:0x04b9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.oplus.aiunit.vision.dnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(Object obj) {
        int i;
        int i2;
        int iA;
        int iA2;
        int iB;
        int iA3;
        int iA4;
        int iA5;
        int iZzd;
        int iA6;
        int iM;
        int size;
        int iQ;
        int iA7;
        int iL;
        int iA8;
        int iA9;
        int iJ;
        int iA10;
        int iA11;
        int iZ;
        int iA12;
        int iA13;
        int iA14;
        int iB2;
        int iA15;
        int iA16;
        int iZzd2;
        int iA17;
        s<T> sVar = this;
        Object obj2 = obj;
        int i3 = 1;
        Unsafe unsafe = m;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int iA18 = 0;
        int i7 = 1048575;
        while (i5 < sVar.a.length) {
            int iD = sVar.D(i5);
            int iC = C(iD);
            int[] iArr = sVar.a;
            int i8 = iArr[i5];
            int i9 = iArr[i5 + 2];
            int i10 = i9 & i4;
            if (iC <= 17) {
                if (i10 != i7) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj2, i10);
                    i7 = i10;
                }
                i = i3 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iD & i4;
            if (iC >= zzdy.zzJ.zza()) {
                zzdy.zzW.zza();
            }
            int i12 = iA18;
            long j = i11;
            switch (iC) {
                case 0:
                    i2 = i3;
                    iA18 = sVar.o(obj2, i5, i7, i6, i) ? i12 + k.a(i8 << 3) + 8 : i12;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 1:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iA = k.a(i8 << 3);
                        iA4 = iA + 4;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 2:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.b(j2);
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 3:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.b(j3);
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 4:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.b(j4);
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 5:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iA3 = k.a(i8 << 3);
                        iA4 = iA3 + 8;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 6:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iA = k.a(i8 << 3);
                        iA4 = iA + 4;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 7:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iA4 = k.a(i8 << 3) + 1;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 8:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        int i13 = i8 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzdf) {
                            iA5 = k.a(i13);
                            iZzd = ((zzdf) object).zzd();
                            iA6 = k.a(iZzd);
                            iA4 = iA5 + iA6 + iZzd;
                            iA18 = i12 + iA4;
                            sVar = this;
                            i5 += 3;
                            obj2 = obj;
                            i3 = i2;
                            i4 = 1048575;
                        } else {
                            iA2 = k.a(i13);
                            iB = k.C((String) object);
                            iA4 = iA2 + iB;
                            iA18 = i12 + iA4;
                            sVar = this;
                            i5 += 3;
                            obj2 = obj;
                            i3 = i2;
                            i4 = 1048575;
                        }
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 9:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iM = x.m(i8, unsafe.getObject(obj2, j), sVar.G(i5));
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 10:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        zzdf zzdfVar = (zzdf) unsafe.getObject(obj2, j);
                        iA5 = k.a(i8 << 3);
                        iZzd = zzdfVar.zzd();
                        iA6 = k.a(iZzd);
                        iA4 = iA5 + iA6 + iZzd;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 11:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        int i14 = unsafe.getInt(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.a(i14);
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 12:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.b(j5);
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 13:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iA = k.a(i8 << 3);
                        iA4 = iA + 4;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 14:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iA3 = k.a(i8 << 3);
                        iA4 = iA3 + 8;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 15:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        int i15 = unsafe.getInt(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.a((i15 >> 31) ^ (i15 + i15));
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 16:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        iA2 = k.a(i8 << 3);
                        iB = k.b((j6 >> 63) ^ (j6 + j6));
                        iA4 = iA2 + iB;
                        iA18 = i12 + iA4;
                        sVar = this;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    sVar = this;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 17:
                    i2 = i3;
                    if (sVar.o(obj2, i5, i7, i6, i)) {
                        iM = k.z(i8, (xir) unsafe.getObject(obj2, j), sVar.G(i5));
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 18:
                    i2 = i3;
                    iM = x.i(i8, (List) unsafe.getObject(obj2, j), false);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 19:
                    i2 = i3;
                    iM = x.g(i8, (List) unsafe.getObject(obj2, j), false);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 20:
                    i2 = i3;
                    List list = (List) unsafe.getObject(obj2, j);
                    ypr yprVar = x.a;
                    iL = list.size() == 0 ? 0 : x.l(list) + (list.size() * k.a(i8 << 3));
                    iA18 = i12 + iL;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 21:
                    i2 = i3;
                    List list2 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar2 = x.a;
                    size = list2.size();
                    if (size != 0) {
                        iQ = x.q(list2);
                        iA7 = k.a(i8 << 3);
                        iM = iQ + (size * iA7);
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 22:
                    i2 = i3;
                    List list3 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar3 = x.a;
                    size = list3.size();
                    if (size != 0) {
                        iQ = x.k(list3);
                        iA7 = k.a(i8 << 3);
                        iM = iQ + (size * iA7);
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 23:
                    i2 = i3;
                    iM = x.i(i8, (List) unsafe.getObject(obj2, j), false);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 24:
                    i2 = i3;
                    iM = x.g(i8, (List) unsafe.getObject(obj2, j), false);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 25:
                    i2 = i3;
                    List list4 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar4 = x.a;
                    int size2 = list4.size();
                    iM = size2 == 0 ? 0 : size2 * (k.a(i8 << 3) + 1);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 26:
                    i2 = i3;
                    List list5 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar5 = x.a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iL = k.a(i8 << 3) * size3;
                        if (list5 instanceof pfr) {
                            pfr pfrVar = (pfr) list5;
                            for (int i16 = 0; i16 < size3; i16++) {
                                Object objZza = pfrVar.zza();
                                if (objZza instanceof zzdf) {
                                    int iZzd3 = ((zzdf) objZza).zzd();
                                    iL += k.a(iZzd3) + iZzd3;
                                } else {
                                    iL += k.C((String) objZza);
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size3; i17++) {
                                Object obj3 = list5.get(i17);
                                if (obj3 instanceof zzdf) {
                                    int iZzd4 = ((zzdf) obj3).zzd();
                                    iL += k.a(iZzd4) + iZzd4;
                                } else {
                                    iL += k.C((String) obj3);
                                }
                            }
                        }
                    }
                    iA18 = i12 + iL;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                    break;
                case 27:
                    i2 = i3;
                    List list6 = (List) unsafe.getObject(obj2, j);
                    dnr dnrVarG = sVar.G(i5);
                    ypr yprVar6 = x.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = k.a(i8 << 3) * size4;
                        for (int i18 = 0; i18 < size4; i18++) {
                            Object obj4 = list6.get(i18);
                            if (obj4 instanceof p) {
                                int iA19 = ((p) obj4).a();
                                iA8 += k.a(iA19) + iA19;
                            } else {
                                iA8 += k.B((xir) obj4, dnrVarG);
                            }
                        }
                    }
                    iA18 = iA8 + i12;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 28:
                    i2 = i3;
                    List list7 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar7 = x.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = size5 * k.a(i8 << 3);
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int iZzd5 = ((zzdf) list7.get(i19)).zzd();
                            iA9 += k.a(iZzd5) + iZzd5;
                        }
                    }
                    iA18 = i12 + iA9;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 29:
                    i2 = i3;
                    List list8 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar8 = x.a;
                    size = list8.size();
                    if (size != 0) {
                        iQ = x.p(list8);
                        iA7 = k.a(i8 << 3);
                        iM = iQ + (size * iA7);
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 30:
                    i2 = i3;
                    List list9 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar9 = x.a;
                    size = list9.size();
                    if (size != 0) {
                        iQ = x.f(list9);
                        iA7 = k.a(i8 << 3);
                        iM = iQ + (size * iA7);
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 31:
                    i2 = i3;
                    iM = x.g(i8, (List) unsafe.getObject(obj2, j), false);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 32:
                    i2 = i3;
                    iM = x.i(i8, (List) unsafe.getObject(obj2, j), false);
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 33:
                    i2 = i3;
                    List list10 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar10 = x.a;
                    size = list10.size();
                    if (size != 0) {
                        iQ = x.n(list10);
                        iA7 = k.a(i8 << 3);
                        iM = iQ + (size * iA7);
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 34:
                    i2 = i3;
                    List list11 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar11 = x.a;
                    size = list11.size();
                    if (size != 0) {
                        iQ = x.o(list11);
                        iA7 = k.a(i8 << 3);
                        iM = iQ + (size * iA7);
                        iA18 = i12 + iM;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    iA18 = i12 + iM;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 35:
                    i2 = i3;
                    iJ = x.j((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 36:
                    i2 = i3;
                    iJ = x.h((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 37:
                    i2 = i3;
                    iJ = x.l((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 38:
                    i2 = i3;
                    iJ = x.q((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 39:
                    i2 = i3;
                    iJ = x.k((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 40:
                    i2 = i3;
                    iJ = x.j((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 41:
                    i2 = i3;
                    iJ = x.h((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 42:
                    i2 = i3;
                    List list12 = (List) unsafe.getObject(obj2, j);
                    ypr yprVar12 = x.a;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 43:
                    i2 = i3;
                    iJ = x.p((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 44:
                    i2 = i3;
                    iJ = x.f((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 45:
                    i2 = i3;
                    iJ = x.h((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 46:
                    i2 = i3;
                    iJ = x.j((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 47:
                    i2 = i3;
                    iJ = x.n((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 48:
                    i2 = i3;
                    iJ = x.o((List) unsafe.getObject(obj2, j));
                    if (iJ > 0) {
                        iA10 = k.a(i8 << 3);
                        iA11 = k.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA18 = i12 + iA9;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    dnr dnrVarG2 = sVar.G(i5);
                    ypr yprVar13 = x.a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZ = 0;
                    } else {
                        int i20 = 0;
                        iZ = 0;
                        while (i20 < size6) {
                            iZ += k.z(i8, (xir) list13.get(i20), dnrVarG2);
                            i20++;
                            i3 = i3;
                        }
                    }
                    i2 = i3;
                    iA18 = i12 + iZ;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 50:
                    zzfg zzfgVar = (zzfg) unsafe.getObject(obj2, j);
                    if (!zzfgVar.isEmpty()) {
                        Iterator it = zzfgVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 51:
                    if (sVar.r(obj2, i8, i5)) {
                        iA12 = k.a(i8 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 52:
                    if (sVar.r(obj2, i8, i5)) {
                        iA13 = k.a(i8 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 53:
                    if (sVar.r(obj2, i8, i5)) {
                        long jE = E(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.b(jE);
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 54:
                    if (sVar.r(obj2, i8, i5)) {
                        long jE2 = E(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.b(jE2);
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 55:
                    if (sVar.r(obj2, i8, i5)) {
                        long jZ = z(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.b(jZ);
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 56:
                    if (sVar.r(obj2, i8, i5)) {
                        iA12 = k.a(i8 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 57:
                    if (sVar.r(obj2, i8, i5)) {
                        iA13 = k.a(i8 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 58:
                    if (sVar.r(obj2, i8, i5)) {
                        iA15 = k.a(i8 << 3) + i3;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 59:
                    if (sVar.r(obj2, i8, i5)) {
                        int i21 = i8 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzdf) {
                            iA16 = k.a(i21);
                            iZzd2 = ((zzdf) object2).zzd();
                            iA17 = k.a(iZzd2);
                            iA15 = iA16 + iA17 + iZzd2;
                            iA18 = i12 + iA15;
                            i2 = i3;
                            i5 += 3;
                            obj2 = obj;
                            i3 = i2;
                            i4 = 1048575;
                        } else {
                            iA14 = k.a(i21);
                            iB2 = k.C((String) object2);
                            iA15 = iA14 + iB2;
                            iA18 = i12 + iA15;
                            i2 = i3;
                            i5 += 3;
                            obj2 = obj;
                            i3 = i2;
                            i4 = 1048575;
                        }
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 60:
                    if (sVar.r(obj2, i8, i5)) {
                        iA15 = x.m(i8, unsafe.getObject(obj2, j), sVar.G(i5));
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 61:
                    if (sVar.r(obj2, i8, i5)) {
                        zzdf zzdfVar2 = (zzdf) unsafe.getObject(obj2, j);
                        iA16 = k.a(i8 << 3);
                        iZzd2 = zzdfVar2.zzd();
                        iA17 = k.a(iZzd2);
                        iA15 = iA16 + iA17 + iZzd2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 62:
                    if (sVar.r(obj2, i8, i5)) {
                        int iZ2 = z(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.a(iZ2);
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 63:
                    if (sVar.r(obj2, i8, i5)) {
                        long jZ2 = z(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.b(jZ2);
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 64:
                    if (sVar.r(obj2, i8, i5)) {
                        iA13 = k.a(i8 << 3);
                        iA15 = iA13 + 4;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 65:
                    if (sVar.r(obj2, i8, i5)) {
                        iA12 = k.a(i8 << 3);
                        iA15 = iA12 + 8;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 66:
                    if (sVar.r(obj2, i8, i5)) {
                        int iZ3 = z(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.a((iZ3 >> 31) ^ (iZ3 + iZ3));
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 67:
                    if (sVar.r(obj2, i8, i5)) {
                        long jE3 = E(obj2, j);
                        iA14 = k.a(i8 << 3);
                        iB2 = k.b((jE3 >> 63) ^ (jE3 + jE3));
                        iA15 = iA14 + iB2;
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                case 68:
                    if (sVar.r(obj2, i8, i5)) {
                        iA15 = k.z(i8, (xir) unsafe.getObject(obj2, j), sVar.G(i5));
                        iA18 = i12 + iA15;
                        i2 = i3;
                        i5 += 3;
                        obj2 = obj;
                        i3 = i2;
                        i4 = 1048575;
                    }
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
                default:
                    i2 = i3;
                    i5 += 3;
                    obj2 = obj;
                    i3 = i2;
                    i4 = 1048575;
            }
        }
        int iA20 = iA18 + ((o) obj).zzc.a();
        if (!sVar.f) {
            return iA20;
        }
        g9r g9rVar = ((n) obj).zzb;
        int iC2 = g9rVar.a.c();
        int iA21 = 0;
        for (int i22 = 0; i22 < iC2; i22++) {
            Map.Entry entryG = g9rVar.a.g(i22);
            iA21 += g9r.a((c9r) ((ynr) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry2 : g9rVar.a.d()) {
            iA21 += g9r.a((c9r) entry2.getKey(), entry2.getValue());
        }
        return iA20 + iA21;
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4 += 3) {
            int iD = D(i4);
            int[] iArr = this.a;
            int i5 = 1048575 & iD;
            int iC = C(iD);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iC) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(frr.f(obj, j));
                    Charset charset = pdr.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(frr.g(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = frr.i(obj, j);
                    Charset charset2 = pdr.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = frr.i(obj, j);
                    Charset charset3 = pdr.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = frr.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = frr.i(obj, j);
                    Charset charset4 = pdr.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = frr.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = pdr.a(frr.B(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) frr.k(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objK = frr.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = frr.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = frr.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = frr.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = frr.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = frr.i(obj, j);
                    Charset charset5 = pdr.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = frr.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = frr.i(obj, j);
                    Charset charset6 = pdr.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objK2 = frr.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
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
                    iFloatToIntBits = frr.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = frr.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(x(obj, j));
                        Charset charset7 = pdr.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(y(obj, j));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = E(obj, j);
                        Charset charset8 = pdr.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = E(obj, j);
                        Charset charset9 = pdr.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = z(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = E(obj, j);
                        Charset charset10 = pdr.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = z(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = pdr.a(s(obj, j));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) frr.k(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = frr.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = frr.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = z(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = z(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = z(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = E(obj, j);
                        Charset charset11 = pdr.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = z(obj, j);
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = E(obj, j);
                        Charset charset12 = pdr.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (r(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = frr.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i3 * 53) + ((o) obj).zzc.hashCode();
        return this.f ? (iHashCode2 * 53) + ((n) obj).zzb.a.hashCode() : iHashCode2;
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final Object zze() {
        return ((o) this.e).k();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    @Override // com.oplus.aiunit.vision.dnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.h) {
            int[] iArr = this.g;
            int[] iArr2 = this.a;
            int i6 = iArr[i3];
            int i7 = iArr2[i6];
            int iD = this.D(i6);
            int i8 = this.a[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i4 = m.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i5;
                i2 = i4;
            }
            s<T> sVar = this;
            Object obj2 = obj;
            if ((268435456 & iD) != 0 && !sVar.o(obj2, i6, i, i2, i10)) {
                return false;
            }
            int iC = C(iD);
            if (iC == 9 || iC == 17) {
                if (sVar.o(obj2, i6, i, i2, i10) && !p(obj2, iD, sVar.G(i6))) {
                    return false;
                }
            } else if (iC == 27) {
                List list = (List) frr.k(obj2, iD & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    dnr dnrVarG = sVar.G(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!dnrVarG.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iC == 60 || iC == 68) {
                if (sVar.r(obj2, i7, i6) && !p(obj2, iD, sVar.G(i6))) {
                    return false;
                }
            } else if (iC != 49) {
                if (iC == 50 && !((zzfg) frr.k(obj2, iD & 1048575)).isEmpty()) {
                    throw null;
                }
            }
            i3++;
            this = sVar;
            obj = obj2;
            i5 = i;
            i4 = i2;
        }
        return !this.f || ((n) obj).zzb.k();
    }
}
