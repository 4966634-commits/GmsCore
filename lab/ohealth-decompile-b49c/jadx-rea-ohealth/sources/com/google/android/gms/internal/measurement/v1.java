package com.google.android.gms.internal.measurement;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.bis;
import com.oplus.aiunit.vision.cwr;
import com.oplus.aiunit.vision.d5s;
import com.oplus.aiunit.vision.d9s;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.fes;
import com.oplus.aiunit.vision.gis;
import com.oplus.aiunit.vision.gwr;
import com.oplus.aiunit.vision.i1s;
import com.oplus.aiunit.vision.j4s;
import com.oplus.aiunit.vision.jas;
import com.oplus.aiunit.vision.jds;
import com.oplus.aiunit.vision.kks;
import com.oplus.aiunit.vision.o2s;
import com.oplus.aiunit.vision.o3s;
import com.oplus.aiunit.vision.obs;
import com.oplus.aiunit.vision.p4s;
import com.oplus.aiunit.vision.pzr;
import com.oplus.aiunit.vision.q7s;
import com.oplus.aiunit.vision.qds;
import com.oplus.aiunit.vision.r8s;
import com.oplus.aiunit.vision.rhs;
import com.oplus.aiunit.vision.t1s;
import com.oplus.aiunit.vision.w9s;
import com.oplus.aiunit.vision.x2s;
import com.oplus.aiunit.vision.x9s;
import com.oplus.aiunit.vision.yds;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
public final class v1<T> implements yds<T> {
    public static final int[] q = new int[0];
    public static final Unsafe r = gis.p();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final jas e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final int j;
    public final int k;
    public final obs l;
    public final q7s m;
    public final rhs<?, ?> n;
    public final t1s<?> o;
    public final w9s p;

    public v1(int[] iArr, Object[] objArr, int i, int i2, jas jasVar, zzlf zzlfVar, boolean z, int[] iArr2, int i3, int i4, obs obsVar, q7s q7sVar, rhs<?, ?> rhsVar, t1s<?> t1sVar, w9s w9sVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = jasVar instanceof u1;
        this.f = t1sVar != null && t1sVar.e(jasVar);
        this.h = false;
        this.i = iArr2;
        this.j = i3;
        this.k = i4;
        this.l = obsVar;
        this.m = q7sVar;
        this.n = rhsVar;
        this.o = t1sVar;
        this.e = jasVar;
        this.p = w9sVar;
    }

    public static <T> int C(T t, long j) {
        return ((Integer) gis.B(t, j)).intValue();
    }

    public static <T> long G(T t, long j) {
        return ((Long) gis.B(t, j)).longValue();
    }

    public static bis J(Object obj) {
        u1 u1Var = (u1) obj;
        bis bisVar = u1Var.zzb;
        if (bisVar != bis.k()) {
            return bisVar;
        }
        bis bisVarL = bis.l();
        u1Var.zzb = bisVarL;
        return bisVarL;
    }

    public static <T> boolean K(T t, long j) {
        return ((Boolean) gis.B(t, j)).booleanValue();
    }

    public static void M(Object obj) {
        if (O(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    public static boolean N(int i) {
        return (i & 536870912) != 0;
    }

    public static boolean O(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof u1) {
            return ((u1) obj).D();
        }
        return true;
    }

    public static <T> double e(T t, long j) {
        return ((Double) gis.B(t, j)).doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> v1<T> i(Class<T> cls, x9s x9sVar, obs obsVar, q7s q7sVar, rhs<?, ?> rhsVar, t1s<?> t1sVar, w9s w9sVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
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
        int[] iArr2;
        int i18;
        int i19;
        int iObjectFieldOffset;
        String str;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        Field fieldN;
        char cCharAt9;
        int i22;
        int i23;
        Object obj;
        Field fieldN2;
        Object obj2;
        Field fieldN3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        char cCharAt12;
        int i27;
        char cCharAt13;
        if (!(x9sVar instanceof qds)) {
            throw new NoSuchMethodError();
        }
        qds qdsVar = (qds) x9sVar;
        String strA = qdsVar.a();
        int length = strA.length();
        char c = 55296;
        boolean z2 = true;
        if (strA.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i = i28 + 1;
                if (strA.charAt(i28) < 55296) {
                    break;
                }
                i28 = i;
            }
        } else {
            i = 1;
        }
        int i29 = i + 1;
        int iCharAt2 = strA.charAt(i);
        if (iCharAt2 >= 55296) {
            int i30 = iCharAt2 & 8191;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt13 = strA.charAt(i29);
                if (cCharAt13 < 55296) {
                    break;
                }
                i30 |= (cCharAt13 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt2 = i30 | (cCharAt13 << i31);
            i29 = i27;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            iCharAt = 0;
            i3 = 0;
            i7 = 0;
            i2 = 0;
            i6 = 0;
            iArr = q;
            i5 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt3 = strA.charAt(i29);
            if (iCharAt3 >= 55296) {
                int i33 = iCharAt3 & 8191;
                int i34 = 13;
                while (true) {
                    i15 = i32 + 1;
                    cCharAt8 = strA.charAt(i32);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt8 & 8191) << i34;
                    i34 += 13;
                    i32 = i15;
                }
                iCharAt3 = i33 | (cCharAt8 << i34);
                i32 = i15;
            }
            int i35 = i32 + 1;
            int iCharAt4 = strA.charAt(i32);
            if (iCharAt4 >= 55296) {
                int i36 = iCharAt4 & 8191;
                int i37 = 13;
                while (true) {
                    i14 = i35 + 1;
                    cCharAt7 = strA.charAt(i35);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt7 & 8191) << i37;
                    i37 += 13;
                    i35 = i14;
                }
                iCharAt4 = i36 | (cCharAt7 << i37);
                i35 = i14;
            }
            int i38 = i35 + 1;
            int iCharAt5 = strA.charAt(i35);
            if (iCharAt5 >= 55296) {
                int i39 = iCharAt5 & 8191;
                int i40 = 13;
                while (true) {
                    i13 = i38 + 1;
                    cCharAt6 = strA.charAt(i38);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt6 & 8191) << i40;
                    i40 += 13;
                    i38 = i13;
                }
                iCharAt5 = i39 | (cCharAt6 << i40);
                i38 = i13;
            }
            int i41 = i38 + 1;
            int iCharAt6 = strA.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i12 = i41 + 1;
                    cCharAt5 = strA.charAt(i41);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt5 & 8191) << i43;
                    i43 += 13;
                    i41 = i12;
                }
                iCharAt6 = i42 | (cCharAt5 << i43);
                i41 = i12;
            }
            int i44 = i41 + 1;
            iCharAt = strA.charAt(i41);
            if (iCharAt >= 55296) {
                int i45 = iCharAt & 8191;
                int i46 = 13;
                while (true) {
                    i11 = i44 + 1;
                    cCharAt4 = strA.charAt(i44);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt4 & 8191) << i46;
                    i46 += 13;
                    i44 = i11;
                }
                iCharAt = i45 | (cCharAt4 << i46);
                i44 = i11;
            }
            int i47 = i44 + 1;
            int iCharAt7 = strA.charAt(i44);
            if (iCharAt7 >= 55296) {
                int i48 = iCharAt7 & 8191;
                int i49 = 13;
                while (true) {
                    i10 = i47 + 1;
                    cCharAt3 = strA.charAt(i47);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt3 & 8191) << i49;
                    i49 += 13;
                    i47 = i10;
                }
                iCharAt7 = i48 | (cCharAt3 << i49);
                i47 = i10;
            }
            int i50 = i47 + 1;
            int iCharAt8 = strA.charAt(i47);
            if (iCharAt8 >= 55296) {
                int i51 = iCharAt8 & 8191;
                int i52 = 13;
                while (true) {
                    i9 = i50 + 1;
                    cCharAt2 = strA.charAt(i50);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt2 & 8191) << i52;
                    i52 += 13;
                    i50 = i9;
                }
                iCharAt8 = i51 | (cCharAt2 << i52);
                i50 = i9;
            }
            int i53 = i50 + 1;
            int iCharAt9 = strA.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i8 = i53 + 1;
                    cCharAt = strA.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i8;
                }
                iCharAt9 = i54 | (cCharAt << i55);
                i53 = i8;
            }
            int[] iArr3 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i2 = (iCharAt3 << 1) + iCharAt4;
            int i56 = iCharAt7;
            i3 = iCharAt5;
            i4 = i56;
            i5 = iCharAt3;
            iArr = iArr3;
            i6 = iCharAt9;
            i29 = i53;
            i7 = iCharAt6;
        }
        Unsafe unsafe = r;
        Object[] objArrB = qdsVar.b();
        Class<?> cls2 = qdsVar.zza().getClass();
        int[] iArr4 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt << 1];
        int i57 = i6 + i4;
        int i58 = i6;
        int i59 = i57;
        int i60 = 0;
        int i61 = 0;
        while (i29 < length) {
            int i62 = i29 + 1;
            int iCharAt10 = strA.charAt(i29);
            if (iCharAt10 >= c) {
                int i63 = iCharAt10 & 8191;
                z = z2;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i26 = i64 + 1;
                    cCharAt12 = strA.charAt(i64);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i63 |= (cCharAt12 & 8191) << i65;
                    i65 += 13;
                    i64 = i26;
                }
                iCharAt10 = i63 | (cCharAt12 << i65);
                i16 = i26;
            } else {
                z = z2;
                i16 = i62;
            }
            int i66 = i16 + 1;
            int iCharAt11 = strA.charAt(i16);
            if (iCharAt11 >= c) {
                int i67 = iCharAt11 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i25 = i68 + 1;
                    cCharAt11 = strA.charAt(i68);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i67 |= (cCharAt11 & 8191) << i69;
                    i69 += 13;
                    i68 = i25;
                }
                iCharAt11 = i67 | (cCharAt11 << i69);
                i17 = i25;
            } else {
                i17 = i66;
            }
            int i70 = iCharAt11 & 255;
            qds qdsVar2 = qdsVar;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i61] = i60;
                i61++;
            }
            int i71 = length;
            if (i70 >= 51) {
                int i72 = i17 + 1;
                int iCharAt12 = strA.charAt(i17);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i73 = iCharAt12 & 8191;
                    int i74 = 13;
                    while (true) {
                        i24 = i72 + 1;
                        cCharAt10 = strA.charAt(i72);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i73 |= (cCharAt10 & 8191) << i74;
                        i74 += 13;
                        i72 = i24;
                        c2 = 55296;
                    }
                    iCharAt12 = i73 | (cCharAt10 << i74);
                    i72 = i24;
                }
                int i75 = i70 - 51;
                int i76 = i72;
                if (i75 == 9 || i75 == 17) {
                    i23 = i2 + 1;
                    objArr[((i60 / 3) << 1) + 1] = objArrB[i2];
                } else {
                    if (i75 == 12 && (qdsVar2.zzb().equals(zzlf.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i23 = i2 + 1;
                        objArr[((i60 / 3) << 1) + 1] = objArrB[i2];
                    }
                    int i77 = iCharAt12 << 1;
                    obj = objArrB[i77];
                    if (obj instanceof Field) {
                        fieldN2 = n(cls2, (String) obj);
                        objArrB[i77] = fieldN2;
                    } else {
                        fieldN2 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldN2);
                    int i78 = i77 + 1;
                    obj2 = objArrB[i78];
                    if (obj2 instanceof Field) {
                        fieldN3 = n(cls2, (String) obj2);
                        objArrB[i78] = fieldN3;
                    } else {
                        fieldN3 = (Field) obj2;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN3);
                    str = strA;
                    i20 = i76;
                    i21 = 0;
                }
                i2 = i23;
                int i772 = iCharAt12 << 1;
                obj = objArrB[i772];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldN2);
                int i782 = i772 + 1;
                obj2 = objArrB[i782];
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset = iObjectFieldOffset32;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN3);
                str = strA;
                i20 = i76;
                i21 = 0;
            } else {
                iArr2 = iArr4;
                int i79 = i2 + 1;
                Field fieldN4 = n(cls2, (String) objArrB[i2]);
                if (i70 == 9 || i70 == 17) {
                    i18 = i79;
                    objArr[((i60 / 3) << 1) + 1] = fieldN4.getType();
                } else {
                    if (i70 == 27 || i70 == 49) {
                        i22 = i2 + 2;
                        objArr[((i60 / 3) << 1) + 1] = objArrB[i79];
                    } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                        i18 = i79;
                        if (qdsVar2.zzb() == zzlf.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i22 = i2 + 2;
                            objArr[((i60 / 3) << 1) + 1] = objArrB[i18];
                        }
                    } else if (i70 == 50) {
                        int i80 = i58 + 1;
                        iArr[i58] = i60;
                        int i81 = (i60 / 3) << 1;
                        i18 = i2 + 2;
                        objArr[i81] = objArrB[i79];
                        if ((iCharAt11 & 2048) != 0) {
                            i19 = i2 + 3;
                            objArr[i81 + 1] = objArrB[i18];
                            i58 = i80;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                            if ((iCharAt11 & 4096) == 0 || i70 > 17) {
                                i2 = i19;
                                str = strA;
                                iObjectFieldOffset2 = 1048575;
                                i20 = i17;
                                i21 = 0;
                            } else {
                                int i82 = i17 + 1;
                                int iCharAt13 = strA.charAt(i17);
                                i2 = i19;
                                if (iCharAt13 >= 55296) {
                                    int i83 = iCharAt13 & 8191;
                                    int i84 = 13;
                                    while (true) {
                                        i20 = i82 + 1;
                                        cCharAt9 = strA.charAt(i82);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i83 |= (cCharAt9 & 8191) << i84;
                                        i84 += 13;
                                        i82 = i20;
                                    }
                                    iCharAt13 = i83 | (cCharAt9 << i84);
                                } else {
                                    i20 = i82;
                                }
                                int i85 = (i5 << 1) + (iCharAt13 / 32);
                                Object obj3 = objArrB[i85];
                                str = strA;
                                if (obj3 instanceof Field) {
                                    fieldN = (Field) obj3;
                                } else {
                                    fieldN = n(cls2, (String) obj3);
                                    objArrB[i85] = fieldN;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN);
                                i21 = iCharAt13 % 32;
                            }
                            if (i70 >= 18 && i70 <= 49) {
                                iArr[i59] = iObjectFieldOffset;
                                i59++;
                            }
                        } else {
                            i58 = i80;
                        }
                    } else {
                        i18 = i79;
                    }
                    i19 = i22;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                    if ((iCharAt11 & 4096) == 0) {
                        i2 = i19;
                        str = strA;
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                        if (i70 >= 18) {
                            iArr[i59] = iObjectFieldOffset;
                            i59++;
                        }
                    }
                }
                i19 = i18;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                if ((iCharAt11 & 4096) == 0) {
                }
            }
            int i86 = i60 + 1;
            iArr2[i60] = iCharAt10;
            int i87 = i60 + 2;
            int i88 = iObjectFieldOffset2;
            iArr2[i86] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i70 << 20) | iObjectFieldOffset;
            i60 += 3;
            iArr2[i87] = (i21 << 20) | i88;
            z2 = z;
            qdsVar = qdsVar2;
            i29 = i20;
            strA = str;
            length = i71;
            iArr4 = iArr2;
            c = 55296;
        }
        qds qdsVar3 = qdsVar;
        return new v1<>(iArr4, objArr, i3, i7, qdsVar3.zza(), qdsVar3.zzb(), false, iArr, i6, i57, obsVar, q7sVar, rhsVar, t1sVar, w9sVar);
    }

    public static Field n(Class<?> cls, String str) {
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

    public static void o(int i, Object obj, kks kksVar) throws IOException {
        if (obj instanceof String) {
            kksVar.u(i, (String) obj);
        } else {
            kksVar.H(i, (zzhx) obj);
        }
    }

    public static <UT, UB> void p(rhs<UT, UB> rhsVar, T t, kks kksVar) throws IOException {
        rhsVar.g(rhsVar.k(t), kksVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean v(Object obj, int i, yds ydsVar) {
        return ydsVar.b(gis.B(obj, i & 1048575));
    }

    public static <T> float w(T t, long j) {
        return ((Float) gis.B(t, j)).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(T t, T t2, int i) {
        int i2 = this.a[i];
        if (E(t2, i2, i)) {
            long jB = B(i) & 1048575;
            Unsafe unsafe = r;
            Object object = unsafe.getObject(t2, jB);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + String.valueOf(t2));
            }
            yds ydsVarI = I(i);
            if (!E(t, i2, i)) {
                if (O(object)) {
                    Object objZza = ydsVarI.zza();
                    ydsVarI.c(objZza, object);
                    unsafe.putObject(t, jB, objZza);
                } else {
                    unsafe.putObject(t, jB, object);
                }
                z(t, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jB);
            if (!O(object2)) {
                Object objZza2 = ydsVarI.zza();
                ydsVarI.c(objZza2, object2);
                unsafe.putObject(t, jB, objZza2);
                object2 = objZza2;
            }
            ydsVarI.c(object2, object);
        }
    }

    public final int B(int i) {
        return this.a[i + 1];
    }

    public final boolean D(T t, int i) {
        int iX = x(i);
        long j = iX & 1048575;
        if (j != 1048575) {
            return ((1 << (iX >>> 20)) & gis.t(t, j)) != 0;
        }
        int iB = B(i);
        long j2 = iB & 1048575;
        switch ((iB & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(gis.a(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(gis.n(t, j2)) != 0;
            case 2:
                return gis.x(t, j2) != 0;
            case 3:
                return gis.x(t, j2) != 0;
            case 4:
                return gis.t(t, j2) != 0;
            case 5:
                return gis.x(t, j2) != 0;
            case 6:
                return gis.t(t, j2) != 0;
            case 7:
                return gis.F(t, j2);
            case 8:
                Object objB = gis.B(t, j2);
                if (objB instanceof String) {
                    return !((String) objB).isEmpty();
                }
                if (objB instanceof zzhx) {
                    return !zzhx.zza.equals(objB);
                }
                throw new IllegalArgumentException();
            case 9:
                return gis.B(t, j2) != null;
            case 10:
                return !zzhx.zza.equals(gis.B(t, j2));
            case 11:
                return gis.t(t, j2) != 0;
            case 12:
                return gis.t(t, j2) != 0;
            case 13:
                return gis.t(t, j2) != 0;
            case 14:
                return gis.x(t, j2) != 0;
            case 15:
                return gis.t(t, j2) != 0;
            case 16:
                return gis.x(t, j2) != 0;
            case 17:
                return gis.B(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean E(T t, int i, int i2) {
        return gis.t(t, (long) (x(i2) & 1048575)) == i;
    }

    public final boolean F(T t, T t2, int i) {
        return D(t, i) == D(t2, i);
    }

    public final d5s H(int i) {
        return (d5s) this.b[((i / 3) << 1) + 1];
    }

    public final yds I(int i) {
        int i2 = (i / 3) << 1;
        yds ydsVar = (yds) this.b[i2];
        if (ydsVar != null) {
            return ydsVar;
        }
        yds<T> ydsVarB = jds.a().b((Class) this.b[i2 + 1]);
        this.b[i2] = ydsVarB;
        return ydsVarB;
    }

    public final Object L(int i) {
        return this.b[(i / 3) << 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // com.oplus.aiunit.vision.yds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(T t, kks kksVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        Map.Entry<?, ?> entry2;
        int i;
        int i2;
        int i3;
        int i4;
        Iterator itM;
        Map.Entry<?, ?> entry3;
        v1<T> v1Var = this;
        int i5 = 267386880;
        int i6 = 1;
        int i7 = 1048575;
        if (kksVar.zza() == 2) {
            p(v1Var.n, t, kksVar);
            if (v1Var.f) {
                o2s<T> o2sVarB = v1Var.o.b(t);
                if (o2sVarB.a.isEmpty()) {
                    itM = null;
                    entry3 = null;
                } else {
                    itM = o2sVarB.m();
                    entry3 = (Map.Entry) itM.next();
                }
            }
            for (int length = v1Var.a.length - 3; length >= 0; length -= 3) {
                int iB = v1Var.B(length);
                int i8 = v1Var.a[length];
                while (entry3 != null && v1Var.o.a(entry3) > i8) {
                    v1Var.o.d(kksVar, entry3);
                    entry3 = itM.hasNext() ? (Map.Entry) itM.next() : null;
                }
                switch ((iB & 267386880) >>> 20) {
                    case 0:
                        if (v1Var.D(t, length)) {
                            kksVar.m(i8, gis.a(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (v1Var.D(t, length)) {
                            kksVar.n(i8, gis.n(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (v1Var.D(t, length)) {
                            kksVar.g(i8, gis.x(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (v1Var.D(t, length)) {
                            kksVar.r(i8, gis.x(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (v1Var.D(t, length)) {
                            kksVar.zzc(i8, gis.t(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (v1Var.D(t, length)) {
                            kksVar.l(i8, gis.x(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (v1Var.D(t, length)) {
                            kksVar.zzb(i8, gis.t(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (v1Var.D(t, length)) {
                            kksVar.f(i8, gis.F(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (v1Var.D(t, length)) {
                            o(i8, gis.B(t, iB & 1048575), kksVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (v1Var.D(t, length)) {
                            kksVar.z(i8, gis.B(t, iB & 1048575), v1Var.I(length));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (v1Var.D(t, length)) {
                            kksVar.H(i8, (zzhx) gis.B(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (v1Var.D(t, length)) {
                            kksVar.o(i8, gis.t(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (v1Var.D(t, length)) {
                            kksVar.k(i8, gis.t(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (v1Var.D(t, length)) {
                            kksVar.p(i8, gis.t(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (v1Var.D(t, length)) {
                            kksVar.zzc(i8, gis.x(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (v1Var.D(t, length)) {
                            kksVar.q(i8, gis.t(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (v1Var.D(t, length)) {
                            kksVar.zzd(i8, gis.x(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (v1Var.D(t, length)) {
                            kksVar.A(i8, gis.B(t, iB & 1048575), v1Var.I(length));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        fes.w(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 19:
                        fes.I(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 20:
                        fes.O(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 21:
                        fes.Y(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 22:
                        fes.L(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 23:
                        fes.F(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 24:
                        fes.C(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 25:
                        fes.k(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 26:
                        fes.u(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar);
                        break;
                    case 27:
                        fes.v(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, v1Var.I(length));
                        break;
                    case 28:
                        fes.i(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar);
                        break;
                    case 29:
                        fes.X(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 30:
                        fes.z(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 31:
                        fes.R(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 32:
                        fes.U(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 33:
                        fes.V(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 34:
                        fes.W(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, false);
                        break;
                    case 35:
                        fes.w(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 36:
                        fes.I(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 37:
                        fes.O(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 38:
                        fes.Y(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 39:
                        fes.L(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 40:
                        fes.F(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 41:
                        fes.C(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 42:
                        fes.k(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 43:
                        fes.X(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 44:
                        fes.z(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 45:
                        fes.R(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 46:
                        fes.U(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 47:
                        fes.V(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 48:
                        fes.W(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, true);
                        break;
                    case 49:
                        fes.j(v1Var.a[length], (List) gis.B(t, iB & 1048575), kksVar, v1Var.I(length));
                        break;
                    case 50:
                        v1Var.q(kksVar, i8, gis.B(t, iB & 1048575), length);
                        break;
                    case 51:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.m(i8, e(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.n(i8, w(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.g(i8, G(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.r(i8, G(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.zzc(i8, C(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.l(i8, G(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.zzb(i8, C(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.f(i8, K(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (v1Var.E(t, i8, length)) {
                            o(i8, gis.B(t, iB & 1048575), kksVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.z(i8, gis.B(t, iB & 1048575), v1Var.I(length));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.H(i8, (zzhx) gis.B(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.o(i8, C(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.k(i8, C(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.p(i8, C(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.zzc(i8, G(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.q(i8, C(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.zzd(i8, G(t, iB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (v1Var.E(t, i8, length)) {
                            kksVar.A(i8, gis.B(t, iB & 1048575), v1Var.I(length));
                            break;
                        } else {
                            break;
                        }
                }
            }
            while (entry3 != null) {
                v1Var.o.d(kksVar, entry3);
                entry3 = itM.hasNext() ? (Map.Entry) itM.next() : null;
            }
            return;
        }
        if (v1Var.f) {
            o2s<T> o2sVarB2 = v1Var.o.b(t);
            if (o2sVarB2.a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itP = o2sVarB2.p();
                entry = (Map.Entry) itP.next();
                it = itP;
            }
        }
        int length2 = v1Var.a.length;
        Unsafe unsafe = r;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < length2) {
            int iB2 = v1Var.B(i9);
            int i12 = i5;
            int[] iArr = v1Var.a;
            int i13 = iArr[i9];
            int i14 = (iB2 & i12) >>> 20;
            int i15 = i6;
            if (i14 <= 17) {
                int i16 = iArr[i9 + 2];
                int i17 = i16 & i7;
                if (i17 != i11) {
                    i10 = i17 == i7 ? 0 : unsafe.getInt(t, i17);
                    i11 = i17;
                }
                int i18 = i15 << (i16 >>> 20);
                entry2 = entry;
                i = i11;
                i2 = i10;
                i3 = i18;
            } else {
                entry2 = entry;
                i = i11;
                i2 = i10;
                i3 = 0;
            }
            while (entry2 != null && v1Var.o.a(entry2) <= i13) {
                v1Var.o.d(kksVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            Iterator it2 = it;
            long j = iB2 & i7;
            switch (i14) {
                case 0:
                    i4 = i15;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.m(i13, gis.a(t, j));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    int i19 = i15;
                    i4 = i19;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.n(i13, gis.n(t, j));
                        i4 = i19;
                    }
                    v1Var = this;
                    break;
                case 2:
                    int i20 = i15;
                    i4 = i20;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.g(i13, unsafe.getLong(t, j));
                        i4 = i20;
                    }
                    v1Var = this;
                    break;
                case 3:
                    int i21 = i15;
                    i4 = i21;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.r(i13, unsafe.getLong(t, j));
                        i4 = i21;
                    }
                    v1Var = this;
                    break;
                case 4:
                    int i22 = i15;
                    i4 = i22;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.zzc(i13, unsafe.getInt(t, j));
                        i4 = i22;
                    }
                    v1Var = this;
                    break;
                case 5:
                    int i23 = i15;
                    i4 = i23;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.l(i13, unsafe.getLong(t, j));
                        i4 = i23;
                    }
                    v1Var = this;
                    break;
                case 6:
                    int i24 = i15;
                    i4 = i24;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.zzb(i13, unsafe.getInt(t, j));
                        i4 = i24;
                    }
                    v1Var = this;
                    break;
                case 7:
                    int i25 = i15;
                    i4 = i25;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.f(i13, gis.F(t, j));
                        i4 = i25;
                    }
                    v1Var = this;
                    break;
                case 8:
                    int i26 = i15;
                    i4 = i26;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        o(i13, unsafe.getObject(t, j), kksVar);
                        i4 = i26;
                    }
                    v1Var = this;
                    break;
                case 9:
                    i4 = i15;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.z(i13, unsafe.getObject(t, j), v1Var.I(i9));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int i27 = i15;
                    i4 = i27;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.H(i13, (zzhx) unsafe.getObject(t, j));
                        i4 = i27;
                    }
                    v1Var = this;
                    break;
                case 11:
                    int i28 = i15;
                    i4 = i28;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.o(i13, unsafe.getInt(t, j));
                        i4 = i28;
                    }
                    v1Var = this;
                    break;
                case 12:
                    int i29 = i15;
                    i4 = i29;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.k(i13, unsafe.getInt(t, j));
                        i4 = i29;
                    }
                    v1Var = this;
                    break;
                case 13:
                    int i30 = i15;
                    i4 = i30;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.p(i13, unsafe.getInt(t, j));
                        i4 = i30;
                    }
                    v1Var = this;
                    break;
                case 14:
                    int i31 = i15;
                    i4 = i31;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.zzc(i13, unsafe.getLong(t, j));
                        i4 = i31;
                    }
                    v1Var = this;
                    break;
                case 15:
                    int i32 = i15;
                    i4 = i32;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.q(i13, unsafe.getInt(t, j));
                        i4 = i32;
                    }
                    v1Var = this;
                    break;
                case 16:
                    int i33 = i15;
                    i4 = i33;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.zzd(i13, unsafe.getLong(t, j));
                        i4 = i33;
                    }
                    v1Var = this;
                    break;
                case 17:
                    i4 = i15;
                    if (v1Var.u(t, i9, i, i2, i3)) {
                        kksVar.A(i13, unsafe.getObject(t, j), v1Var.I(i9));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i4 = i15;
                    fes.w(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 19:
                    i4 = i15;
                    fes.I(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 20:
                    i4 = i15;
                    fes.O(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 21:
                    i4 = i15;
                    fes.Y(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 22:
                    i4 = i15;
                    fes.L(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 23:
                    i4 = i15;
                    fes.F(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 24:
                    i4 = i15;
                    fes.C(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 25:
                    i4 = i15;
                    fes.k(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 26:
                    i4 = i15;
                    fes.u(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar);
                    break;
                case 27:
                    i4 = i15;
                    fes.v(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, v1Var.I(i9));
                    break;
                case 28:
                    i4 = i15;
                    fes.i(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar);
                    break;
                case 29:
                    i4 = i15;
                    fes.X(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 30:
                    i4 = i15;
                    fes.z(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 31:
                    i4 = i15;
                    fes.R(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 32:
                    i4 = i15;
                    fes.U(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 33:
                    i4 = i15;
                    fes.V(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 34:
                    i4 = i15;
                    fes.W(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, false);
                    break;
                case 35:
                    boolean z = i15;
                    fes.w(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z);
                    i4 = z;
                    break;
                case 36:
                    boolean z2 = i15;
                    fes.I(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z2);
                    i4 = z2;
                    break;
                case 37:
                    boolean z3 = i15;
                    fes.O(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z3);
                    i4 = z3;
                    break;
                case 38:
                    boolean z4 = i15;
                    fes.Y(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z4);
                    i4 = z4;
                    break;
                case 39:
                    boolean z5 = i15;
                    fes.L(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z5);
                    i4 = z5;
                    break;
                case 40:
                    boolean z6 = i15;
                    fes.F(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z6);
                    i4 = z6;
                    break;
                case 41:
                    boolean z7 = i15;
                    fes.C(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z7);
                    i4 = z7;
                    break;
                case 42:
                    boolean z8 = i15;
                    fes.k(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z8);
                    i4 = z8;
                    break;
                case 43:
                    boolean z9 = i15;
                    fes.X(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z9);
                    i4 = z9;
                    break;
                case 44:
                    boolean z10 = i15;
                    fes.z(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z10);
                    i4 = z10;
                    break;
                case 45:
                    boolean z11 = i15;
                    fes.R(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z11);
                    i4 = z11;
                    break;
                case 46:
                    boolean z12 = i15;
                    fes.U(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z12);
                    i4 = z12;
                    break;
                case 47:
                    boolean z13 = i15;
                    fes.V(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z13);
                    i4 = z13;
                    break;
                case 48:
                    boolean z14 = i15;
                    fes.W(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, z14);
                    i4 = z14;
                    break;
                case 49:
                    fes.j(v1Var.a[i9], (List) unsafe.getObject(t, j), kksVar, v1Var.I(i9));
                    i4 = i15;
                    break;
                case 50:
                    v1Var.q(kksVar, i13, unsafe.getObject(t, j), i9);
                    i4 = i15;
                    break;
                case 51:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.m(i13, e(t, j));
                    }
                    i4 = i15;
                    break;
                case 52:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.n(i13, w(t, j));
                    }
                    i4 = i15;
                    break;
                case 53:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.g(i13, G(t, j));
                    }
                    i4 = i15;
                    break;
                case 54:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.r(i13, G(t, j));
                    }
                    i4 = i15;
                    break;
                case 55:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.zzc(i13, C(t, j));
                    }
                    i4 = i15;
                    break;
                case 56:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.l(i13, G(t, j));
                    }
                    i4 = i15;
                    break;
                case 57:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.zzb(i13, C(t, j));
                    }
                    i4 = i15;
                    break;
                case 58:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.f(i13, K(t, j));
                    }
                    i4 = i15;
                    break;
                case 59:
                    if (v1Var.E(t, i13, i9)) {
                        o(i13, unsafe.getObject(t, j), kksVar);
                    }
                    i4 = i15;
                    break;
                case 60:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.z(i13, unsafe.getObject(t, j), v1Var.I(i9));
                    }
                    i4 = i15;
                    break;
                case 61:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.H(i13, (zzhx) unsafe.getObject(t, j));
                    }
                    i4 = i15;
                    break;
                case 62:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.o(i13, C(t, j));
                    }
                    i4 = i15;
                    break;
                case 63:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.k(i13, C(t, j));
                    }
                    i4 = i15;
                    break;
                case 64:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.p(i13, C(t, j));
                    }
                    i4 = i15;
                    break;
                case 65:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.zzc(i13, G(t, j));
                    }
                    i4 = i15;
                    break;
                case 66:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.q(i13, C(t, j));
                    }
                    i4 = i15;
                    break;
                case 67:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.zzd(i13, G(t, j));
                    }
                    i4 = i15;
                    break;
                case 68:
                    if (v1Var.E(t, i13, i9)) {
                        kksVar.A(i13, unsafe.getObject(t, j), v1Var.I(i9));
                    }
                    i4 = i15;
                    break;
                default:
                    i4 = i15;
                    break;
            }
            i9 += 3;
            i10 = i2;
            it = it2;
            i7 = 1048575;
            i11 = i;
            entry = entry2;
            i5 = i12;
            i6 = i4;
        }
        Iterator it3 = it;
        while (entry != null) {
            v1Var.o.d(kksVar, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        p(v1Var.n, t, kksVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    @Override // com.oplus.aiunit.vision.yds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(T t) {
        int i;
        int i2;
        v1<T> v1Var;
        T t2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.j) {
            int i6 = this.i[i4];
            int i7 = this.a[i6];
            int iB = this.B(i6);
            int i8 = this.a[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i5 = r.getInt(t, i9);
                }
                i2 = i5;
                i = i9;
            } else {
                i = i3;
                i2 = i5;
            }
            if ((268435456 & iB) != 0) {
                v1Var = this;
                t2 = t;
                if (!v1Var.u(t2, i6, i, i2, i10)) {
                    return false;
                }
            } else {
                v1Var = this;
                t2 = t;
            }
            int i11 = (267386880 & iB) >>> 20;
            if (i11 == 9 || i11 == 17) {
                if (v1Var.u(t2, i6, i, i2, i10) && !v(t2, iB, v1Var.I(i6))) {
                    return false;
                }
            } else if (i11 == 27) {
                List list = (List) gis.B(t2, iB & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    yds ydsVarI = v1Var.I(i6);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!ydsVarI.b(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (i11 == 60 || i11 == 68) {
                if (v1Var.E(t2, i7, i6) && !v(t2, iB, v1Var.I(i6))) {
                    return false;
                }
            } else if (i11 != 49) {
                if (i11 == 50 && !v1Var.p.b(gis.B(t2, iB & 1048575)).isEmpty()) {
                    v1Var.p.zza(v1Var.L(i6));
                    throw null;
                }
            }
            i4++;
            this = v1Var;
            t = t2;
            i3 = i;
            i5 = i2;
        }
        v1<T> v1Var2 = this;
        return !v1Var2.f || v1Var2.o.b(t).s();
    }

    @Override // com.oplus.aiunit.vision.yds
    public final void c(T t, T t2) {
        M(t);
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iB = B(i);
            long j = 1048575 & iB;
            int i2 = this.a[i];
            switch ((iB & 267386880) >>> 20) {
                case 0:
                    if (D(t2, i)) {
                        gis.f(t, j, gis.a(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (D(t2, i)) {
                        gis.g(t, j, gis.n(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (D(t2, i)) {
                        gis.i(t, j, gis.x(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (D(t2, i)) {
                        gis.i(t, j, gis.x(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (D(t2, i)) {
                        gis.h(t, j, gis.t(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (D(t2, i)) {
                        gis.i(t, j, gis.x(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (D(t2, i)) {
                        gis.h(t, j, gis.t(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (D(t2, i)) {
                        gis.v(t, j, gis.F(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (D(t2, i)) {
                        gis.j(t, j, gis.B(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    t(t, t2, i);
                    break;
                case 10:
                    if (D(t2, i)) {
                        gis.j(t, j, gis.B(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (D(t2, i)) {
                        gis.h(t, j, gis.t(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (D(t2, i)) {
                        gis.h(t, j, gis.t(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (D(t2, i)) {
                        gis.h(t, j, gis.t(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (D(t2, i)) {
                        gis.i(t, j, gis.x(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (D(t2, i)) {
                        gis.h(t, j, gis.t(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (D(t2, i)) {
                        gis.i(t, j, gis.x(t2, j));
                        y(t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    t(t, t2, i);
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
                    this.m.a(t, t2, j);
                    break;
                case 50:
                    fes.m(this.p, t, t2, j);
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
                    if (E(t2, i2, i)) {
                        gis.j(t, j, gis.B(t2, j));
                        z(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    A(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (E(t2, i2, i)) {
                        gis.j(t, j, gis.B(t2, j));
                        z(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    A(t, t2, i);
                    break;
            }
        }
        fes.n(this.n, t, t2);
        if (this.f) {
            fes.l(this.o, t, t2);
        }
    }

    @Override // com.oplus.aiunit.vision.yds
    public final void d(T t, byte[] bArr, int i, int i2, gwr gwrVar) throws IOException {
        h(t, bArr, i, i2, 0, gwrVar);
    }

    public final int f(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return g(i, 0);
    }

    public final int g(int i, int i2) {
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

    /* JADX WARN: Code restructure failed: missing block: B:513:0x0c19, code lost:
    
        if (r1 == 1048575) goto L515;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0c1b, code lost:
    
        r25.putInt(r9, r1, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0c21, code lost:
    
        r8 = r0.j;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0c28, code lost:
    
        if (r8 >= r0.k) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0c2a, code lost:
    
        r3 = (com.oplus.aiunit.vision.bis) r0.m(r9, r0.i[r8], r3, r0.n, r31);
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0c3d, code lost:
    
        r1 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0c3e, code lost:
    
        if (r3 == null) goto L522;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0c40, code lost:
    
        r0.n.h(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0c45, code lost:
    
        if (r35 != 0) goto L527;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0c47, code lost:
    
        if (r6 != r7) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0c4e, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjt.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x0c4f, code lost:
    
        if (r6 > r7) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0c51, code lost:
    
        if (r15 != r35) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0c53, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0c58, code lost:
    
        throw com.google.android.gms.internal.measurement.zzjt.zzg();
     */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0b92  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0bff  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x092a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0925 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(T t, byte[] bArr, int i, int i2, int i3, gwr gwrVar) throws IOException {
        Unsafe unsafe;
        int i4;
        T t2;
        int i5;
        int i6;
        int iF;
        gwr gwrVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        r1 r1Var;
        int i13;
        int i14;
        int i15;
        byte[] bArr2;
        Unsafe unsafe2;
        gwr gwrVar3;
        T t3;
        int i16;
        gwr gwrVar4;
        int i17;
        byte[] bArr3;
        Unsafe unsafe3;
        T t4;
        int i18;
        gwr gwrVar5;
        int i19;
        int i20;
        T t5;
        int iQ;
        int iK;
        int i21;
        byte[] bArr4;
        gwr gwrVar6;
        int i22;
        int i23;
        int i24;
        int iQ2;
        gwr gwrVar7;
        int iK2;
        int iQ3;
        byte[] bArr5;
        gwr gwrVar8;
        int i25;
        int i26;
        int i27;
        int iP;
        int i28;
        gwr gwrVar9;
        int i29;
        int i30;
        int iL;
        int i31;
        e5s e5sVar;
        int i32;
        byte[] bArr6;
        int i33;
        gwr gwrVar10;
        int iC;
        int i34;
        int i35;
        int i36;
        v1<T> v1Var = this;
        T t6 = t;
        byte[] bArr7 = bArr;
        int i37 = i2;
        gwr gwrVar11 = gwrVar;
        M(t6);
        Unsafe unsafe4 = r;
        int i38 = -1;
        int iD = i;
        int i39 = -1;
        int i40 = 0;
        int i41 = 1048575;
        int i42 = 0;
        int i43 = 0;
        while (true) {
            if (iD < i37) {
                int iE = iD + 1;
                int i44 = bArr7[iD];
                if (i44 < 0) {
                    iE = o1.e(i44, bArr7, iE, gwrVar11);
                    i44 = gwrVar11.a;
                }
                int i45 = iE;
                i43 = i44;
                int i46 = i43 >>> 3;
                int i47 = i43 & 7;
                if (i46 > i39) {
                    iF = (i46 < v1Var.c || i46 > v1Var.d) ? i38 : v1Var.g(i46, i40 / 3);
                } else {
                    iF = v1Var.f(i46);
                }
                if (iF == i38) {
                    gwrVar2 = gwrVar;
                    unsafe = unsafe4;
                    i7 = i41;
                    i8 = i42;
                    i9 = i43;
                    i10 = 0;
                    t2 = t6;
                    i11 = i46;
                    iD = i45;
                } else {
                    int[] iArr = v1Var.a;
                    int i48 = iArr[iF + 1];
                    int i49 = (i48 & 267386880) >>> 20;
                    long j = i48 & 1048575;
                    if (i49 <= 17) {
                        int i50 = iArr[iF + 2];
                        int i51 = 1 << (i50 >>> 20);
                        int i52 = i50 & 1048575;
                        if (i52 != i41) {
                            i13 = i45;
                            if (i41 != 1048575) {
                                unsafe4.putInt(t6, i41, i42);
                            }
                            i15 = i52;
                            i14 = i52 == 1048575 ? 0 : unsafe4.getInt(t6, i52);
                        } else {
                            i13 = i45;
                            i14 = i42;
                            i15 = i41;
                        }
                        switch (i49) {
                            case 0:
                                T t7 = t6;
                                unsafe3 = unsafe4;
                                t4 = t7;
                                bArr2 = bArr;
                                i10 = iF;
                                i19 = i13;
                                gwrVar5 = gwrVar;
                                if (i47 != 1) {
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    gis.f(t4, j, o1.a(bArr2, i19));
                                    iD = i19 + 8;
                                    i20 = i14 | i51;
                                    Unsafe unsafe5 = unsafe3;
                                    t6 = t4;
                                    unsafe4 = unsafe5;
                                    int i53 = i15;
                                    i42 = i20;
                                    bArr7 = bArr2;
                                    i41 = i53;
                                    i37 = i2;
                                    gwrVar11 = gwrVar5;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 1:
                                T t8 = t6;
                                unsafe3 = unsafe4;
                                t4 = t8;
                                bArr2 = bArr;
                                i10 = iF;
                                i19 = i13;
                                gwrVar5 = gwrVar;
                                if (i47 != 5) {
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    gis.g(t4, j, o1.m(bArr2, i19));
                                    iD = i19 + 4;
                                    i20 = i14 | i51;
                                    Unsafe unsafe52 = unsafe3;
                                    t6 = t4;
                                    unsafe4 = unsafe52;
                                    int i532 = i15;
                                    i42 = i20;
                                    bArr7 = bArr2;
                                    i41 = i532;
                                    i37 = i2;
                                    gwrVar11 = gwrVar5;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i10 = iF;
                                i19 = i13;
                                gwrVar5 = gwrVar;
                                if (i47 != 0) {
                                    t5 = t6;
                                    unsafe3 = unsafe4;
                                    t4 = t5;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    int iQ4 = o1.q(bArr2, i19, gwrVar5);
                                    unsafe4.putLong(t6, j, gwrVar5.b);
                                    t6 = t6;
                                    unsafe4 = unsafe4;
                                    int i54 = i15;
                                    i42 = i14 | i51;
                                    bArr7 = bArr2;
                                    i41 = i54;
                                    i37 = i2;
                                    gwrVar11 = gwrVar5;
                                    iD = iQ4;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i10 = iF;
                                i19 = i13;
                                gwrVar5 = gwrVar;
                                if (i47 != 0) {
                                    t5 = t6;
                                    unsafe3 = unsafe4;
                                    t4 = t5;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    iD = o1.p(bArr2, i19, gwrVar5);
                                    unsafe4.putInt(t6, j, gwrVar5.a);
                                    i20 = i14 | i51;
                                    int i5322 = i15;
                                    i42 = i20;
                                    bArr7 = bArr2;
                                    i41 = i5322;
                                    i37 = i2;
                                    gwrVar11 = gwrVar5;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                Unsafe unsafe6 = unsafe4;
                                i10 = iF;
                                T t9 = t6;
                                int i55 = i13;
                                if (i47 != 1) {
                                    t5 = t9;
                                    gwrVar5 = gwrVar;
                                    unsafe4 = unsafe6;
                                    i19 = i55;
                                    unsafe3 = unsafe4;
                                    t4 = t5;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    long jR = o1.r(bArr2, i55);
                                    gwrVar5 = gwrVar;
                                    unsafe4 = unsafe6;
                                    t6 = t9;
                                    unsafe4.putLong(t6, j, jR);
                                    iD = i55 + 8;
                                    i20 = i14 | i51;
                                    int i53222 = i15;
                                    i42 = i20;
                                    bArr7 = bArr2;
                                    i41 = i53222;
                                    i37 = i2;
                                    gwrVar11 = gwrVar5;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i10 = iF;
                                gwrVar3 = gwrVar;
                                t3 = t6;
                                i16 = i13;
                                if (i47 != 5) {
                                    T t10 = t3;
                                    gwrVar5 = gwrVar3;
                                    t4 = t10;
                                    Unsafe unsafe7 = unsafe2;
                                    i19 = i16;
                                    unsafe3 = unsafe7;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    unsafe2.putInt(t3, j, o1.o(bArr2, i16));
                                    iD = i16 + 4;
                                    i37 = i2;
                                    gwrVar11 = gwrVar3;
                                    unsafe4 = unsafe2;
                                    bArr7 = bArr2;
                                    i40 = i10;
                                    i41 = i15;
                                    i38 = -1;
                                    i42 = i14 | i51;
                                    t6 = t3;
                                    i39 = i46;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i10 = iF;
                                gwrVar3 = gwrVar;
                                t3 = t6;
                                i16 = i13;
                                if (i47 != 0) {
                                    T t102 = t3;
                                    gwrVar5 = gwrVar3;
                                    t4 = t102;
                                    Unsafe unsafe72 = unsafe2;
                                    i19 = i16;
                                    unsafe3 = unsafe72;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    iQ = o1.q(bArr2, i16, gwrVar3);
                                    gis.v(t3, j, gwrVar3.b != 0);
                                    int i56 = i15;
                                    i42 = i14 | i51;
                                    bArr7 = bArr2;
                                    i41 = i56;
                                    i37 = i2;
                                    gwrVar11 = gwrVar3;
                                    iD = iQ;
                                    t6 = t3;
                                    unsafe4 = unsafe2;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i10 = iF;
                                gwrVar3 = gwrVar;
                                t3 = t6;
                                i16 = i13;
                                if (i47 != 2) {
                                    T t1022 = t3;
                                    gwrVar5 = gwrVar3;
                                    t4 = t1022;
                                    Unsafe unsafe722 = unsafe2;
                                    i19 = i16;
                                    unsafe3 = unsafe722;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    if (N(i48)) {
                                        iQ = o1.n(bArr2, i16, gwrVar3);
                                    } else {
                                        iQ = o1.p(bArr2, i16, gwrVar3);
                                        int i57 = gwrVar3.a;
                                        if (i57 < 0) {
                                            throw zzjt.zzf();
                                        }
                                        if (i57 == 0) {
                                            gwrVar3.c = "";
                                        } else {
                                            gwrVar3.c = new String(bArr2, iQ, i57, p4s.a);
                                            iQ += i57;
                                        }
                                    }
                                    unsafe2.putObject(t3, j, gwrVar3.c);
                                    int i562 = i15;
                                    i42 = i14 | i51;
                                    bArr7 = bArr2;
                                    i41 = i562;
                                    i37 = i2;
                                    gwrVar11 = gwrVar3;
                                    iD = iQ;
                                    t6 = t3;
                                    unsafe4 = unsafe2;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 9:
                                T t11 = t6;
                                Unsafe unsafe8 = unsafe4;
                                i10 = iF;
                                i17 = i13;
                                if (i47 != 2) {
                                    bArr2 = bArr;
                                    gwrVar5 = gwrVar;
                                    t4 = t11;
                                    unsafe3 = unsafe8;
                                    i19 = i17;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    Object objK = v1Var.k(t11, i10);
                                    t3 = t11;
                                    unsafe2 = unsafe8;
                                    gwrVar11 = gwrVar;
                                    iQ = o1.j(objK, v1Var.I(i10), bArr, i17, i2, gwrVar11);
                                    v1Var.s(t3, i10, objK);
                                    int i58 = i15;
                                    i42 = i14 | i51;
                                    bArr7 = bArr;
                                    i41 = i58;
                                    i37 = i2;
                                    iD = iQ;
                                    t6 = t3;
                                    unsafe4 = unsafe2;
                                    i40 = i10;
                                    i39 = i46;
                                    i38 = -1;
                                    break;
                                }
                            case 10:
                                T t12 = t6;
                                unsafe3 = unsafe4;
                                t4 = t12;
                                gwrVar4 = gwrVar;
                                i10 = iF;
                                i17 = i13;
                                bArr3 = bArr;
                                if (i47 != 2) {
                                    gwr gwrVar12 = gwrVar4;
                                    bArr2 = bArr3;
                                    gwrVar5 = gwrVar12;
                                    i19 = i17;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    iK = o1.k(bArr3, i17, gwrVar4);
                                    unsafe3.putObject(t4, j, gwrVar4.c);
                                    Unsafe unsafe9 = unsafe3;
                                    t6 = t4;
                                    unsafe4 = unsafe9;
                                    iD = iK;
                                    bArr7 = bArr3;
                                    gwrVar11 = gwrVar4;
                                    i40 = i10;
                                    i41 = i15;
                                    i39 = i46;
                                    i38 = -1;
                                    i42 = i14 | i51;
                                    i37 = i2;
                                    break;
                                }
                            case 12:
                                T t13 = t6;
                                unsafe3 = unsafe4;
                                t4 = t13;
                                gwrVar4 = gwrVar;
                                i10 = iF;
                                i17 = i13;
                                bArr3 = bArr;
                                if (i47 != 0) {
                                    gwr gwrVar122 = gwrVar4;
                                    bArr2 = bArr3;
                                    gwrVar5 = gwrVar122;
                                    i19 = i17;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    iK = o1.p(bArr3, i17, gwrVar4);
                                    int i59 = gwrVar4.a;
                                    d5s d5sVarH = v1Var.H(i10);
                                    if ((Integer.MIN_VALUE & i48) != 0 && d5sVarH != null && !d5sVarH.zza(i59)) {
                                        J(t4).e(i43, Long.valueOf(i59));
                                        t6 = t4;
                                        unsafe4 = unsafe3;
                                        i37 = i2;
                                        iD = iK;
                                        bArr7 = bArr3;
                                        gwrVar11 = gwrVar4;
                                        i40 = i10;
                                        i41 = i15;
                                        i39 = i46;
                                        i42 = i14;
                                        i38 = -1;
                                        break;
                                    } else {
                                        unsafe3.putInt(t4, j, i59);
                                        Unsafe unsafe92 = unsafe3;
                                        t6 = t4;
                                        unsafe4 = unsafe92;
                                        iD = iK;
                                        bArr7 = bArr3;
                                        gwrVar11 = gwrVar4;
                                        i40 = i10;
                                        i41 = i15;
                                        i39 = i46;
                                        i38 = -1;
                                        i42 = i14 | i51;
                                        i37 = i2;
                                        break;
                                    }
                                }
                            case 15:
                                T t14 = t6;
                                unsafe3 = unsafe4;
                                t4 = t14;
                                gwrVar4 = gwrVar;
                                i10 = iF;
                                i17 = i13;
                                bArr3 = bArr;
                                if (i47 != 0) {
                                    gwr gwrVar1222 = gwrVar4;
                                    bArr2 = bArr3;
                                    gwrVar5 = gwrVar1222;
                                    i19 = i17;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    iK = o1.p(bArr3, i17, gwrVar4);
                                    unsafe3.putInt(t4, j, pzr.a(gwrVar4.a));
                                    Unsafe unsafe922 = unsafe3;
                                    t6 = t4;
                                    unsafe4 = unsafe922;
                                    iD = iK;
                                    bArr7 = bArr3;
                                    gwrVar11 = gwrVar4;
                                    i40 = i10;
                                    i41 = i15;
                                    i39 = i46;
                                    i38 = -1;
                                    i42 = i14 | i51;
                                    i37 = i2;
                                    break;
                                }
                            case 16:
                                gwrVar4 = gwrVar;
                                i10 = iF;
                                i17 = i13;
                                bArr3 = bArr;
                                if (i47 != 0) {
                                    T t15 = t6;
                                    unsafe3 = unsafe4;
                                    t4 = t15;
                                    gwr gwrVar12222 = gwrVar4;
                                    bArr2 = bArr3;
                                    gwrVar5 = gwrVar12222;
                                    i19 = i17;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    int iQ5 = o1.q(bArr3, i17, gwrVar4);
                                    unsafe4.putLong(t6, j, pzr.b(gwrVar4.b));
                                    i18 = i14 | i51;
                                    t6 = t6;
                                    unsafe4 = unsafe4;
                                    i37 = i2;
                                    iD = iQ5;
                                    gwrVar11 = gwrVar4;
                                    i40 = i10;
                                    i41 = i15;
                                    i38 = -1;
                                    i42 = i18;
                                    bArr7 = bArr3;
                                    i39 = i46;
                                    break;
                                }
                            case 17:
                                if (i47 != 3) {
                                    i10 = iF;
                                    T t16 = t6;
                                    unsafe3 = unsafe4;
                                    t4 = t16;
                                    bArr2 = bArr;
                                    gwrVar5 = gwrVar;
                                    i19 = i13;
                                    unsafe = unsafe3;
                                    iD = i19;
                                    i7 = i15;
                                    i9 = i43;
                                    i11 = i46;
                                    i8 = i14;
                                    t2 = t4;
                                    gwrVar2 = gwrVar5;
                                    break;
                                } else {
                                    Object objK2 = v1Var.k(t6, iF);
                                    int i60 = iF;
                                    int i61 = o1.i(objK2, v1Var.I(iF), bArr, i13, i2, (i46 << 3) | 4, gwrVar);
                                    bArr3 = bArr;
                                    v1Var.s(t6, i60, objK2);
                                    i18 = i14 | i51;
                                    iD = i61;
                                    gwrVar11 = gwrVar;
                                    i40 = i60;
                                    i41 = i15;
                                    i38 = -1;
                                    i37 = i2;
                                    i42 = i18;
                                    bArr7 = bArr3;
                                    i39 = i46;
                                    break;
                                }
                            default:
                                T t17 = t6;
                                unsafe3 = unsafe4;
                                t4 = t17;
                                bArr2 = bArr;
                                i10 = iF;
                                i19 = i13;
                                gwrVar5 = gwrVar;
                                unsafe = unsafe3;
                                iD = i19;
                                i7 = i15;
                                i9 = i43;
                                i11 = i46;
                                i8 = i14;
                                t2 = t4;
                                gwrVar2 = gwrVar5;
                                break;
                        }
                    } else {
                        T t18 = t6;
                        Unsafe unsafe10 = unsafe4;
                        i40 = iF;
                        if (i49 != 27) {
                            i21 = i45;
                            if (i49 > 49) {
                                bArr4 = bArr;
                                unsafe = unsafe10;
                                i7 = i41;
                                t2 = t18;
                                i11 = i46;
                                gwrVar6 = gwrVar;
                                i8 = i42;
                                i9 = i43;
                                if (i49 != 50) {
                                    Unsafe unsafe11 = r;
                                    long j2 = iArr[i40 + 2] & 1048575;
                                    switch (i49) {
                                        case 51:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 1) {
                                                unsafe11.putObject(t2, j, Double.valueOf(o1.a(bArr, i22)));
                                                i24 = i22 + 8;
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = i24;
                                                if (iD != i22) {
                                                    i12 = i9;
                                                    v1Var = this;
                                                    bArr7 = bArr;
                                                    i37 = i2;
                                                    gwrVar11 = gwrVar;
                                                    t6 = t2;
                                                    i39 = i11;
                                                    i40 = i23;
                                                    i41 = i7;
                                                    i42 = i8;
                                                    i38 = -1;
                                                    i43 = i12;
                                                    unsafe4 = unsafe;
                                                    break;
                                                } else {
                                                    i10 = i23;
                                                    break;
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                        case 52:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 5) {
                                                unsafe11.putObject(t2, j, Float.valueOf(o1.m(bArr, i22)));
                                                i24 = i22 + 4;
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = i24;
                                                if (iD != i22) {
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 0) {
                                                iQ2 = o1.q(bArr, i22, gwrVar2);
                                                unsafe11.putObject(t2, j, Long.valueOf(gwrVar2.b));
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = iQ2;
                                                if (iD != i22) {
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 0) {
                                                iQ2 = o1.p(bArr, i22, gwrVar2);
                                                unsafe11.putObject(t2, j, Integer.valueOf(gwrVar2.a));
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = iQ2;
                                                if (iD != i22) {
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 1) {
                                                unsafe11.putObject(t2, j, Long.valueOf(o1.r(bArr, i22)));
                                                i24 = i22 + 8;
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = i24;
                                                if (iD != i22) {
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 5) {
                                                unsafe11.putObject(t2, j, Integer.valueOf(o1.o(bArr, i22)));
                                                i24 = i22 + 4;
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = i24;
                                                if (iD != i22) {
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 58:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            if (i47 == 0) {
                                                iQ2 = o1.q(bArr, i22, gwrVar2);
                                                unsafe11.putObject(t2, j, Boolean.valueOf(gwrVar2.b != 0));
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = iQ2;
                                                if (iD != i22) {
                                                }
                                            }
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 59:
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            i22 = i21;
                                            if (i47 == 2) {
                                                int iP2 = o1.p(bArr, i22, gwrVar2);
                                                int i62 = gwrVar2.a;
                                                if (i62 == 0) {
                                                    unsafe11.putObject(t2, j, "");
                                                } else {
                                                    if ((i48 & 536870912) != 0 && !z1.e(bArr, iP2, iP2 + i62)) {
                                                        throw zzjt.zzd();
                                                    }
                                                    unsafe11.putObject(t2, j, new String(bArr, iP2, i62, p4s.a));
                                                    iP2 += i62;
                                                }
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = iP2;
                                            } else {
                                                iD = i22;
                                            }
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 60:
                                            i22 = i21;
                                            if (i47 == 2) {
                                                Object objL = v1Var.l(t2, i11, i40);
                                                int iJ = o1.j(objL, v1Var.I(i40), bArr, i22, i2, gwrVar);
                                                v1Var.r(t2, i11, i40, objL);
                                                iD = iJ;
                                                i23 = i40;
                                                gwrVar2 = gwrVar;
                                                if (iD != i22) {
                                                }
                                            } else {
                                                i23 = i40;
                                                gwrVar2 = gwrVar;
                                                iD = i22;
                                                if (iD != i22) {
                                                }
                                            }
                                            break;
                                        case 61:
                                            gwrVar7 = gwrVar;
                                            i22 = i21;
                                            if (i47 == 2) {
                                                iK2 = o1.k(bArr, i22, gwrVar7);
                                                unsafe11.putObject(t2, j, gwrVar7.c);
                                                unsafe11.putInt(t2, j2, i11);
                                                i23 = i40;
                                                iD = iK2;
                                                gwrVar2 = gwrVar7;
                                                if (iD != i22) {
                                                }
                                            }
                                            i23 = i40;
                                            gwrVar2 = gwrVar7;
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 63:
                                            gwrVar7 = gwrVar;
                                            i22 = i21;
                                            if (i47 == 0) {
                                                int iP3 = o1.p(bArr, i22, gwrVar7);
                                                int i63 = gwrVar7.a;
                                                iQ3 = iP3;
                                                d5s d5sVarH2 = v1Var.H(i40);
                                                if (d5sVarH2 == null || d5sVarH2.zza(i63)) {
                                                    unsafe11.putObject(t2, j, Integer.valueOf(i63));
                                                    unsafe11.putInt(t2, j2, i11);
                                                } else {
                                                    J(t2).e(i9, Long.valueOf(i63));
                                                }
                                                iD = iQ3;
                                                i23 = i40;
                                                gwrVar2 = gwrVar7;
                                                if (iD != i22) {
                                                }
                                            }
                                            i23 = i40;
                                            gwrVar2 = gwrVar7;
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 66:
                                            gwrVar7 = gwrVar;
                                            i22 = i21;
                                            if (i47 == 0) {
                                                iK2 = o1.p(bArr, i22, gwrVar7);
                                                unsafe11.putObject(t2, j, Integer.valueOf(pzr.a(gwrVar7.a)));
                                                unsafe11.putInt(t2, j2, i11);
                                                i23 = i40;
                                                iD = iK2;
                                                gwrVar2 = gwrVar7;
                                                if (iD != i22) {
                                                }
                                            }
                                            i23 = i40;
                                            gwrVar2 = gwrVar7;
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                        case 67:
                                            gwrVar7 = gwrVar;
                                            i22 = i21;
                                            if (i47 == 0) {
                                                unsafe = unsafe;
                                                iQ3 = o1.q(bArr, i22, gwrVar7);
                                                unsafe11.putObject(t2, j, Long.valueOf(pzr.b(gwrVar7.b)));
                                                unsafe11.putInt(t2, j2, i11);
                                                iD = iQ3;
                                                i23 = i40;
                                                gwrVar2 = gwrVar7;
                                                if (iD != i22) {
                                                }
                                            } else {
                                                unsafe = unsafe;
                                                i23 = i40;
                                                gwrVar2 = gwrVar7;
                                                iD = i22;
                                                if (iD != i22) {
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i47 == 3) {
                                                Object objL2 = v1Var.l(t2, i11, i40);
                                                int i64 = o1.i(objL2, v1Var.I(i40), bArr, i21, i2, (i9 & (-8)) | 4, gwrVar);
                                                i22 = i21;
                                                gwrVar7 = gwrVar;
                                                v1Var.r(t2, i11, i40, objL2);
                                                iD = i64;
                                                i23 = i40;
                                                gwrVar2 = gwrVar7;
                                                if (iD != i22) {
                                                }
                                            }
                                            break;
                                        default:
                                            i22 = i21;
                                            i23 = i40;
                                            gwrVar2 = gwrVar;
                                            iD = i22;
                                            if (iD != i22) {
                                            }
                                            break;
                                    }
                                } else if (i47 == 2) {
                                    Unsafe unsafe12 = r;
                                    Object objL3 = v1Var.L(i40);
                                    Object object = unsafe12.getObject(t2, j);
                                    if (v1Var.p.a(object)) {
                                        Object objZzb = v1Var.p.zzb(objL3);
                                        v1Var.p.c(objZzb, object);
                                        unsafe12.putObject(t2, j, objZzb);
                                        object = objZzb;
                                    }
                                    v1Var.p.zza(objL3);
                                    v1Var.p.zze(object);
                                    int iP4 = o1.p(bArr4, i21, gwrVar6);
                                    int i65 = gwrVar6.a;
                                    if (i65 < 0 || i65 > i2 - iP4) {
                                        throw zzjt.zzh();
                                    }
                                    throw null;
                                }
                            } else {
                                unsafe = unsafe10;
                                long j3 = i48;
                                Unsafe unsafe13 = r;
                                e5s e5sVarZza = (e5s) unsafe13.getObject(t18, j);
                                if (!e5sVarZza.zzc()) {
                                    int size = e5sVarZza.size();
                                    e5sVarZza = e5sVarZza.zza(size != 0 ? size << 1 : 10);
                                    unsafe13.putObject(t18, j, e5sVarZza);
                                }
                                e5s e5sVar2 = e5sVarZza;
                                switch (i49) {
                                    case 18:
                                    case 35:
                                        bArr5 = bArr;
                                        gwrVar8 = gwrVar;
                                        i25 = i21;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i8 = i42;
                                        i9 = i43;
                                        i26 = i2;
                                        if (i47 == 2) {
                                            i1s i1sVar = (i1s) e5sVar2;
                                            iP = o1.p(bArr5, i25, gwrVar8);
                                            int i66 = gwrVar8.a + iP;
                                            while (iP < i66) {
                                                i1sVar.a(o1.a(bArr5, iP));
                                                iP += 8;
                                            }
                                            if (iP != i66) {
                                                throw zzjt.zzh();
                                            }
                                            iD = iP;
                                            if (iD != i25) {
                                                gwrVar11 = gwrVar8;
                                                bArr7 = bArr5;
                                                i37 = i26;
                                                t6 = t2;
                                                i39 = i11;
                                                i41 = i7;
                                                unsafe4 = unsafe;
                                                i38 = -1;
                                                i43 = i9;
                                                i42 = i8;
                                                break;
                                            } else {
                                                i10 = i40;
                                                gwrVar2 = gwrVar8;
                                                break;
                                            }
                                        } else {
                                            if (i47 == 1) {
                                                i1s i1sVar2 = (i1s) e5sVar2;
                                                i1sVar2.a(o1.a(bArr5, i25));
                                                i27 = i25 + 8;
                                                while (i27 < i26) {
                                                    int iP5 = o1.p(bArr5, i27, gwrVar8);
                                                    if (i9 == gwrVar8.a) {
                                                        i1sVar2.a(o1.a(bArr5, iP5));
                                                        i27 = iP5 + 8;
                                                    } else {
                                                        iD = i27;
                                                        if (iD != i25) {
                                                        }
                                                    }
                                                }
                                                iD = i27;
                                                if (iD != i25) {
                                                }
                                            }
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                    case 19:
                                    case 36:
                                        bArr5 = bArr;
                                        gwrVar8 = gwrVar;
                                        i25 = i21;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i8 = i42;
                                        i9 = i43;
                                        i26 = i2;
                                        if (i47 == 2) {
                                            o3s o3sVar = (o3s) e5sVar2;
                                            iP = o1.p(bArr5, i25, gwrVar8);
                                            int i67 = gwrVar8.a + iP;
                                            while (iP < i67) {
                                                o3sVar.a(o1.m(bArr5, iP));
                                                iP += 4;
                                            }
                                            if (iP != i67) {
                                                throw zzjt.zzh();
                                            }
                                            iD = iP;
                                            if (iD != i25) {
                                            }
                                        } else {
                                            if (i47 == 5) {
                                                o3s o3sVar2 = (o3s) e5sVar2;
                                                o3sVar2.a(o1.m(bArr5, i25));
                                                i27 = i25 + 4;
                                                while (i27 < i26) {
                                                    int iP6 = o1.p(bArr5, i27, gwrVar8);
                                                    if (i9 == gwrVar8.a) {
                                                        o3sVar2.a(o1.m(bArr5, iP6));
                                                        i27 = iP6 + 4;
                                                    } else {
                                                        iD = i27;
                                                        if (iD != i25) {
                                                        }
                                                    }
                                                }
                                                iD = i27;
                                                if (iD != i25) {
                                                }
                                            }
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        bArr5 = bArr;
                                        gwrVar8 = gwrVar;
                                        i25 = i21;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i8 = i42;
                                        i9 = i43;
                                        i26 = i2;
                                        if (i47 == 2) {
                                            r8s r8sVar = (r8s) e5sVar2;
                                            iP = o1.p(bArr5, i25, gwrVar8);
                                            int i68 = gwrVar8.a + iP;
                                            while (iP < i68) {
                                                iP = o1.q(bArr5, iP, gwrVar8);
                                                r8sVar.a(gwrVar8.b);
                                            }
                                            if (iP != i68) {
                                                throw zzjt.zzh();
                                            }
                                        } else {
                                            if (i47 == 0) {
                                                r8s r8sVar2 = (r8s) e5sVar2;
                                                iP = o1.q(bArr5, i25, gwrVar8);
                                                r8sVar2.a(gwrVar8.b);
                                                while (iP < i26) {
                                                    int iP7 = o1.p(bArr5, iP, gwrVar8);
                                                    if (i9 == gwrVar8.a) {
                                                        iP = o1.q(bArr5, iP7, gwrVar8);
                                                        r8sVar2.a(gwrVar8.b);
                                                    }
                                                }
                                            }
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        iD = iP;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        bArr5 = bArr;
                                        i28 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i29 = i43;
                                        i8 = i42;
                                        i30 = i21;
                                        if (i47 == 2) {
                                            iL = o1.l(bArr5, i30, e5sVar2, gwrVar9);
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = iL;
                                            gwrVar8 = gwrVar9;
                                            if (iD != i25) {
                                            }
                                        } else {
                                            if (i47 == 0) {
                                                iD = o1.c(i29, bArr5, i30, i28, e5sVar2, gwrVar9);
                                                i9 = i29;
                                                i26 = i28;
                                                gwrVar8 = gwrVar9;
                                                i25 = i30;
                                                if (iD != i25) {
                                                }
                                            }
                                            gwrVar8 = gwrVar9;
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        bArr5 = bArr;
                                        i28 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i29 = i43;
                                        i8 = i42;
                                        i30 = i21;
                                        if (i47 == 2) {
                                            r8s r8sVar3 = (r8s) e5sVar2;
                                            iP = o1.p(bArr5, i30, gwrVar9);
                                            int i69 = gwrVar9.a + iP;
                                            while (iP < i69) {
                                                r8sVar3.a(o1.r(bArr5, iP));
                                                iP += 8;
                                            }
                                            if (iP != i69) {
                                                throw zzjt.zzh();
                                            }
                                        } else {
                                            if (i47 == 1) {
                                                r8s r8sVar4 = (r8s) e5sVar2;
                                                r8sVar4.a(o1.r(bArr5, i30));
                                                iP = i30 + 8;
                                                while (iP < i28) {
                                                    int iP8 = o1.p(bArr5, iP, gwrVar9);
                                                    if (i29 == gwrVar9.a) {
                                                        r8sVar4.a(o1.r(bArr5, iP8));
                                                        iP = iP8 + 8;
                                                    }
                                                }
                                            }
                                            gwrVar8 = gwrVar9;
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        gwrVar8 = gwrVar9;
                                        i25 = i30;
                                        i9 = i29;
                                        i26 = i28;
                                        iD = iP;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        bArr5 = bArr;
                                        i28 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i29 = i43;
                                        i8 = i42;
                                        i30 = i21;
                                        if (i47 == 2) {
                                            j4s j4sVar = (j4s) e5sVar2;
                                            iP = o1.p(bArr5, i30, gwrVar9);
                                            int i70 = gwrVar9.a + iP;
                                            while (iP < i70) {
                                                j4sVar.c(o1.o(bArr5, iP));
                                                iP += 4;
                                            }
                                            if (iP != i70) {
                                                throw zzjt.zzh();
                                            }
                                        } else {
                                            if (i47 == 5) {
                                                j4s j4sVar2 = (j4s) e5sVar2;
                                                j4sVar2.c(o1.o(bArr5, i30));
                                                iP = i30 + 4;
                                                while (iP < i28) {
                                                    int iP9 = o1.p(bArr5, iP, gwrVar9);
                                                    if (i29 == gwrVar9.a) {
                                                        j4sVar2.c(o1.o(bArr5, iP9));
                                                        iP = iP9 + 4;
                                                    }
                                                }
                                            }
                                            gwrVar8 = gwrVar9;
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        gwrVar8 = gwrVar9;
                                        i25 = i30;
                                        i9 = i29;
                                        i26 = i28;
                                        iD = iP;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        bArr5 = bArr;
                                        i28 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i29 = i43;
                                        i8 = i42;
                                        i30 = i21;
                                        if (i47 == 2) {
                                            cwr cwrVar = (cwr) e5sVar2;
                                            iP = o1.p(bArr5, i30, gwrVar9);
                                            int i71 = gwrVar9.a + iP;
                                            while (iP < i71) {
                                                iP = o1.q(bArr5, iP, gwrVar9);
                                                cwrVar.a(gwrVar9.b != 0);
                                            }
                                            if (iP != i71) {
                                                throw zzjt.zzh();
                                            }
                                        } else {
                                            if (i47 == 0) {
                                                cwr cwrVar2 = (cwr) e5sVar2;
                                                iP = o1.q(bArr5, i30, gwrVar9);
                                                cwrVar2.a(gwrVar9.b != 0);
                                                while (iP < i28) {
                                                    int iP10 = o1.p(bArr5, iP, gwrVar9);
                                                    if (i29 == gwrVar9.a) {
                                                        iP = o1.q(bArr5, iP10, gwrVar9);
                                                        cwrVar2.a(gwrVar9.b != 0);
                                                    }
                                                }
                                            }
                                            gwrVar8 = gwrVar9;
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        gwrVar8 = gwrVar9;
                                        i25 = i30;
                                        i9 = i29;
                                        i26 = i28;
                                        iD = iP;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 26:
                                        bArr5 = bArr;
                                        i28 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i29 = i43;
                                        i30 = i21;
                                        if (i47 == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                iP = o1.p(bArr5, i30, gwrVar9);
                                                int i72 = gwrVar9.a;
                                                if (i72 < 0) {
                                                    throw zzjt.zzf();
                                                }
                                                if (i72 == 0) {
                                                    e5sVar2.add("");
                                                    i8 = i42;
                                                } else {
                                                    i8 = i42;
                                                    e5sVar2.add(new String(bArr5, iP, i72, p4s.a));
                                                    iP += i72;
                                                }
                                                while (iP < i28) {
                                                    int iP11 = o1.p(bArr5, iP, gwrVar9);
                                                    if (i29 == gwrVar9.a) {
                                                        iP = o1.p(bArr5, iP11, gwrVar9);
                                                        int i73 = gwrVar9.a;
                                                        if (i73 < 0) {
                                                            throw zzjt.zzf();
                                                        }
                                                        if (i73 == 0) {
                                                            e5sVar2.add("");
                                                        } else {
                                                            e5sVar2.add(new String(bArr5, iP, i73, p4s.a));
                                                            iP += i73;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i8 = i42;
                                                iP = o1.p(bArr5, i30, gwrVar9);
                                                int i74 = gwrVar9.a;
                                                if (i74 < 0) {
                                                    throw zzjt.zzf();
                                                }
                                                if (i74 == 0) {
                                                    e5sVar2.add("");
                                                } else {
                                                    int i75 = iP + i74;
                                                    if (!z1.e(bArr5, iP, i75)) {
                                                        throw zzjt.zzd();
                                                    }
                                                    e5sVar2.add(new String(bArr5, iP, i74, p4s.a));
                                                    iP = i75;
                                                }
                                                while (iP < i28) {
                                                    int iP12 = o1.p(bArr5, iP, gwrVar9);
                                                    if (i29 == gwrVar9.a) {
                                                        iP = o1.p(bArr5, iP12, gwrVar9);
                                                        int i76 = gwrVar9.a;
                                                        if (i76 < 0) {
                                                            throw zzjt.zzf();
                                                        }
                                                        if (i76 == 0) {
                                                            e5sVar2.add("");
                                                        } else {
                                                            int i77 = iP + i76;
                                                            if (!z1.e(bArr5, iP, i77)) {
                                                                throw zzjt.zzd();
                                                            }
                                                            e5sVar2.add(new String(bArr5, iP, i76, p4s.a));
                                                            iP = i77;
                                                        }
                                                    }
                                                }
                                            }
                                            gwrVar8 = gwrVar9;
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = iP;
                                            if (iD != i25) {
                                            }
                                        } else {
                                            i8 = i42;
                                            gwrVar8 = gwrVar9;
                                            i25 = i30;
                                            i9 = i29;
                                            i26 = i28;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        break;
                                    case 27:
                                        i25 = i21;
                                        i7 = i41;
                                        i11 = i46;
                                        i31 = i43;
                                        if (i47 == 2) {
                                            t2 = t;
                                            gwrVar9 = gwrVar;
                                            i26 = i2;
                                            i8 = i42;
                                            iD = o1.f(v1Var.I(i40), i31, bArr, i25, i2, e5sVar2, gwrVar);
                                            i9 = i31;
                                            bArr5 = bArr;
                                            gwrVar8 = gwrVar9;
                                            if (iD != i25) {
                                            }
                                        } else {
                                            bArr5 = bArr;
                                            t2 = t;
                                            gwrVar8 = gwrVar;
                                            i26 = i2;
                                            i8 = i42;
                                            i9 = i31;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        break;
                                    case 28:
                                        i25 = i21;
                                        i7 = i41;
                                        i11 = i46;
                                        i31 = i43;
                                        if (i47 == 2) {
                                            int iP13 = o1.p(bArr, i25, gwrVar);
                                            int i78 = gwrVar.a;
                                            if (i78 < 0) {
                                                throw zzjt.zzf();
                                            }
                                            if (i78 > bArr.length - iP13) {
                                                throw zzjt.zzh();
                                            }
                                            if (i78 == 0) {
                                                e5sVar2.add(zzhx.zza);
                                            } else {
                                                e5sVar2.add(zzhx.zza(bArr, iP13, i78));
                                                iP13 += i78;
                                            }
                                            while (iP13 < i2) {
                                                int iP14 = o1.p(bArr, iP13, gwrVar);
                                                if (i31 == gwrVar.a) {
                                                    iP13 = o1.p(bArr, iP14, gwrVar);
                                                    int i79 = gwrVar.a;
                                                    if (i79 < 0) {
                                                        throw zzjt.zzf();
                                                    }
                                                    if (i79 > bArr.length - iP13) {
                                                        throw zzjt.zzh();
                                                    }
                                                    if (i79 == 0) {
                                                        e5sVar2.add(zzhx.zza);
                                                    } else {
                                                        e5sVar2.add(zzhx.zza(bArr, iP13, i79));
                                                        iP13 += i79;
                                                    }
                                                } else {
                                                    iD = iP13;
                                                    gwrVar8 = gwrVar;
                                                    bArr5 = bArr;
                                                    i26 = i2;
                                                    i8 = i42;
                                                    t2 = t;
                                                    i9 = i31;
                                                    if (iD != i25) {
                                                    }
                                                }
                                            }
                                            iD = iP13;
                                            gwrVar8 = gwrVar;
                                            bArr5 = bArr;
                                            i26 = i2;
                                            i8 = i42;
                                            t2 = t;
                                            i9 = i31;
                                            if (iD != i25) {
                                            }
                                        } else {
                                            gwrVar8 = gwrVar;
                                            bArr5 = bArr;
                                            i26 = i2;
                                            i8 = i42;
                                            t2 = t;
                                            i9 = i31;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        bArr5 = bArr;
                                        i7 = i41;
                                        if (i47 == 2) {
                                            int iL2 = o1.l(bArr5, i21, e5sVar2, gwrVar);
                                            i32 = i21;
                                            e5sVar = e5sVar2;
                                            i31 = i43;
                                            iC = iL2;
                                            i33 = i2;
                                            bArr6 = bArr5;
                                            gwrVar10 = gwrVar;
                                        } else if (i47 == 0) {
                                            e5sVar = e5sVar2;
                                            i31 = i43;
                                            i32 = i21;
                                            bArr6 = bArr5;
                                            i33 = i2;
                                            gwrVar10 = gwrVar;
                                            iC = o1.c(i43, bArr5, i21, i2, e5sVar, gwrVar);
                                        } else {
                                            i11 = i46;
                                            gwrVar8 = gwrVar;
                                            i8 = i42;
                                            i9 = i43;
                                            i26 = i2;
                                            i25 = i21;
                                            t2 = t;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        fes.h(t18, i46, e5sVar, v1Var.H(i40), null, v1Var.n);
                                        i11 = i46;
                                        gwrVar8 = gwrVar10;
                                        bArr5 = bArr6;
                                        i26 = i33;
                                        iD = iC;
                                        i8 = i42;
                                        i25 = i32;
                                        t2 = t;
                                        i9 = i31;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        bArr5 = bArr;
                                        i34 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        i35 = i21;
                                        if (i47 == 2) {
                                            j4s j4sVar3 = (j4s) e5sVar2;
                                            iL = o1.p(bArr5, i35, gwrVar9);
                                            int i80 = gwrVar9.a + iL;
                                            while (iL < i80) {
                                                iL = o1.p(bArr5, iL, gwrVar9);
                                                j4sVar3.c(pzr.a(gwrVar9.a));
                                            }
                                            if (iL != i80) {
                                                throw zzjt.zzh();
                                            }
                                        } else {
                                            if (i47 == 0) {
                                                j4s j4sVar4 = (j4s) e5sVar2;
                                                iL = o1.p(bArr5, i35, gwrVar9);
                                                j4sVar4.c(pzr.a(gwrVar9.a));
                                                while (iL < i34) {
                                                    int iP15 = o1.p(bArr5, iL, gwrVar9);
                                                    if (i43 == gwrVar9.a) {
                                                        iL = o1.p(bArr5, iP15, gwrVar9);
                                                        j4sVar4.c(pzr.a(gwrVar9.a));
                                                    }
                                                }
                                            }
                                            i26 = i34;
                                            i25 = i35;
                                            t2 = t18;
                                            i11 = i46;
                                            i8 = i42;
                                            i9 = i43;
                                            gwrVar8 = gwrVar9;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        i26 = i34;
                                        i25 = i35;
                                        t2 = t18;
                                        i11 = i46;
                                        i8 = i42;
                                        i9 = i43;
                                        iD = iL;
                                        gwrVar8 = gwrVar9;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        bArr5 = bArr;
                                        i34 = i2;
                                        gwrVar9 = gwrVar;
                                        i7 = i41;
                                        Unsafe unsafe14 = unsafe;
                                        i35 = i21;
                                        if (i47 == 2) {
                                            r8s r8sVar5 = (r8s) e5sVar2;
                                            iL = o1.p(bArr5, i35, gwrVar9);
                                            int i81 = gwrVar9.a + iL;
                                            while (iL < i81) {
                                                iL = o1.q(bArr5, iL, gwrVar9);
                                                r8sVar5.a(pzr.b(gwrVar9.b));
                                                unsafe14 = unsafe14;
                                            }
                                            unsafe = unsafe14;
                                            if (iL != i81) {
                                                throw zzjt.zzh();
                                            }
                                        } else {
                                            unsafe = unsafe14;
                                            if (i47 == 0) {
                                                r8s r8sVar6 = (r8s) e5sVar2;
                                                iL = o1.q(bArr5, i35, gwrVar9);
                                                r8sVar6.a(pzr.b(gwrVar9.b));
                                                while (iL < i34) {
                                                    int iP16 = o1.p(bArr5, iL, gwrVar9);
                                                    if (i43 == gwrVar9.a) {
                                                        iL = o1.q(bArr5, iP16, gwrVar9);
                                                        r8sVar6.a(pzr.b(gwrVar9.b));
                                                    }
                                                }
                                            }
                                            i26 = i34;
                                            i25 = i35;
                                            t2 = t18;
                                            i11 = i46;
                                            i8 = i42;
                                            i9 = i43;
                                            gwrVar8 = gwrVar9;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        i26 = i34;
                                        i25 = i35;
                                        t2 = t18;
                                        i11 = i46;
                                        i8 = i42;
                                        i9 = i43;
                                        iD = iL;
                                        gwrVar8 = gwrVar9;
                                        if (iD != i25) {
                                        }
                                        break;
                                    case 49:
                                        if (i47 == 3) {
                                            yds ydsVarI = v1Var.I(i40);
                                            int i82 = (i43 & (-8)) | 4;
                                            bArr5 = bArr;
                                            int iG = o1.g(ydsVarI, bArr5, i21, i2, i82, gwrVar);
                                            e5sVar2.add(gwrVar.c);
                                            while (true) {
                                                if (iG < i2) {
                                                    int i83 = i21;
                                                    int iP17 = o1.p(bArr5, iG, gwrVar);
                                                    if (i43 == gwrVar.a) {
                                                        iG = o1.g(ydsVarI, bArr5, iP17, i2, i82, gwrVar);
                                                        e5sVar2.add(gwrVar.c);
                                                        i21 = i83;
                                                        i41 = i41;
                                                    } else {
                                                        i7 = i41;
                                                        i36 = i83;
                                                    }
                                                } else {
                                                    i7 = i41;
                                                    i36 = i21;
                                                }
                                            }
                                            i26 = i2;
                                            i25 = i36;
                                            t2 = t18;
                                            i11 = i46;
                                            i8 = i42;
                                            i9 = i43;
                                            gwrVar8 = gwrVar;
                                            unsafe = unsafe;
                                            iD = iG;
                                            if (iD != i25) {
                                            }
                                        } else {
                                            i7 = i41;
                                            bArr5 = bArr;
                                            gwrVar8 = gwrVar;
                                            i25 = i21;
                                            t2 = t18;
                                            i11 = i46;
                                            i8 = i42;
                                            i9 = i43;
                                            i26 = i2;
                                            iD = i25;
                                            if (iD != i25) {
                                            }
                                        }
                                        break;
                                    default:
                                        bArr5 = bArr;
                                        gwrVar8 = gwrVar;
                                        i25 = i21;
                                        i7 = i41;
                                        t2 = t18;
                                        i11 = i46;
                                        i8 = i42;
                                        i9 = i43;
                                        i26 = i2;
                                        iD = i25;
                                        if (iD != i25) {
                                        }
                                        break;
                                }
                            }
                        } else if (i47 == 2) {
                            e5s e5sVarZza2 = (e5s) unsafe10.getObject(t18, j);
                            if (!e5sVarZza2.zzc()) {
                                int size2 = e5sVarZza2.size();
                                e5sVarZza2 = e5sVarZza2.zza(size2 != 0 ? size2 << 1 : 10);
                                unsafe10.putObject(t18, j, e5sVarZza2);
                            }
                            e5s e5sVar3 = e5sVarZza2;
                            bArr7 = bArr;
                            int iF2 = o1.f(v1Var.I(i40), i43, bArr7, i45, i2, e5sVar3, gwrVar);
                            i37 = i2;
                            gwrVar11 = gwrVar;
                            iD = iF2;
                            unsafe4 = unsafe10;
                            t6 = t;
                            i38 = -1;
                            i43 = i43;
                            i39 = i46;
                        } else {
                            i8 = i42;
                            i9 = i43;
                            i11 = i46;
                            unsafe = unsafe10;
                            i7 = i41;
                            i21 = i45;
                            bArr4 = bArr;
                            t2 = t18;
                            gwrVar6 = gwrVar;
                        }
                        iD = i21;
                        i10 = i40;
                        gwrVar2 = gwrVar6;
                    }
                }
                if (i9 != i3 || i3 == 0) {
                    v1Var = this;
                    if (!v1Var.f || (r1Var = gwrVar2.d) == r1.c) {
                        i12 = i9;
                        i37 = i2;
                        gwrVar11 = gwrVar;
                        iD = o1.d(i12, bArr, iD, i37, J(t2), gwrVar11);
                        bArr7 = bArr;
                    } else {
                        if (r1Var.b(v1Var.e, i11) != null) {
                            u1.b bVar = (u1.b) t2;
                            bVar.E();
                            o2s<u1.e> o2sVar = bVar.zzc;
                            throw new NoSuchMethodError();
                        }
                        i12 = i9;
                        iD = o1.d(i12, bArr, iD, i2, J(t2), gwrVar2);
                        bArr7 = bArr;
                        i37 = i2;
                        gwrVar11 = gwrVar;
                    }
                    t6 = t2;
                    i40 = i10;
                    i39 = i11;
                    i41 = i7;
                    i42 = i8;
                    i38 = -1;
                    i43 = i12;
                    unsafe4 = unsafe;
                } else {
                    v1Var = this;
                    i4 = i2;
                    i43 = i9;
                    i5 = iD;
                    i6 = i7;
                    i42 = i8;
                }
            } else {
                unsafe = unsafe4;
                i4 = i37;
                int i84 = i41;
                t2 = t6;
                i5 = iD;
                i6 = i84;
            }
        }
    }

    public final <K, V, UT, UB> UB j(int i, int i2, Map<K, V> map, d5s d5sVar, UB ub, rhs<UT, UB> rhsVar, Object obj) {
        this.p.zza(L(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!d5sVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = rhsVar.i(obj);
                }
                q1 q1VarZzc = zzhx.zzc(d9s.a(null, next.getKey(), next.getValue()));
                try {
                    d9s.b(q1VarZzc.b(), null, next.getKey(), next.getValue());
                    rhsVar.c(ub, i2, q1VarZzc.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object k(T t, int i) {
        yds ydsVarI = I(i);
        long jB = B(i) & 1048575;
        if (!D(t, i)) {
            return ydsVarI.zza();
        }
        Object object = r.getObject(t, jB);
        if (O(object)) {
            return object;
        }
        Object objZza = ydsVarI.zza();
        if (object != null) {
            ydsVarI.c(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object l(T t, int i, int i2) {
        yds ydsVarI = I(i2);
        if (!E(t, i, i2)) {
            return ydsVarI.zza();
        }
        Object object = r.getObject(t, B(i2) & 1048575);
        if (O(object)) {
            return object;
        }
        Object objZza = ydsVarI.zza();
        if (object != null) {
            ydsVarI.c(objZza, object);
        }
        return objZza;
    }

    public final <UT, UB> UB m(Object obj, int i, UB ub, rhs<UT, UB> rhsVar, Object obj2) {
        d5s d5sVarH;
        int i2 = this.a[i];
        Object objB = gis.B(obj, B(i) & 1048575);
        return (objB == null || (d5sVarH = H(i)) == null) ? ub : (UB) j(i, i2, this.p.zze(objB), d5sVarH, ub, rhsVar, obj2);
    }

    public final <K, V> void q(kks kksVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            this.p.zza(L(i2));
            kksVar.E(i, null, this.p.b(obj));
        }
    }

    public final void r(T t, int i, int i2, Object obj) {
        r.putObject(t, B(i2) & 1048575, obj);
        z(t, i, i2);
    }

    public final void s(T t, int i, Object obj) {
        r.putObject(t, B(i) & 1048575, obj);
        y(t, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(T t, T t2, int i) {
        if (D(t2, i)) {
            long jB = B(i) & 1048575;
            Unsafe unsafe = r;
            Object object = unsafe.getObject(t2, jB);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + String.valueOf(t2));
            }
            yds ydsVarI = I(i);
            if (!D(t, i)) {
                if (O(object)) {
                    Object objZza = ydsVarI.zza();
                    ydsVarI.c(objZza, object);
                    unsafe.putObject(t, jB, objZza);
                } else {
                    unsafe.putObject(t, jB, object);
                }
                y(t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jB);
            if (!O(object2)) {
                Object objZza2 = ydsVarI.zza();
                ydsVarI.c(objZza2, object2);
                unsafe.putObject(t, jB, objZza2);
                object2 = objZza2;
            }
            ydsVarI.c(object2, object);
        }
    }

    public final boolean u(T t, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? D(t, i) : (i3 & i4) != 0;
    }

    public final int x(int i) {
        return this.a[i + 2];
    }

    public final void y(T t, int i) {
        int iX = x(i);
        long j = 1048575 & iX;
        if (j == 1048575) {
            return;
        }
        gis.h(t, j, (1 << (iX >>> 20)) | gis.t(t, j));
    }

    public final void z(T t, int i, int i2) {
        gis.h(t, x(i2) & 1048575, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.oplus.aiunit.vision.yds
    public final int zza(T t) {
        int i;
        int iF;
        int iG;
        int iB;
        int iB2;
        int iK0;
        int iO0;
        v1<T> v1Var = this;
        T t2 = t;
        Unsafe unsafe = r;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i3 < v1Var.a.length) {
            int iB3 = v1Var.B(i3);
            int i7 = (267386880 & iB3) >>> 20;
            int[] iArr = v1Var.a;
            int i8 = iArr[i3];
            int i9 = iArr[i3 + 2];
            int i10 = i9 & i2;
            if (i7 <= 17) {
                if (i10 != i6) {
                    i4 = i10 == i2 ? 0 : unsafe.getInt(t2, i10);
                    i6 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = iB3 & i2;
            if (i7 >= zzjf.zza.zza()) {
                zzjf.zzb.zza();
            }
            int i11 = i5;
            switch (i7) {
                case 0:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iF = zzir.f(i8, AudioStats.AUDIO_AMPLITUDE_NONE);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 1:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iG = zzir.g(i8, 0.0f);
                        i5 = i11 + iG;
                        v1Var = this;
                        t2 = t;
                        break;
                    }
                    v1Var = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 2:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.B(i8, unsafe.getLong(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 3:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.i0(i8, unsafe.getLong(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 4:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.U(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 5:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iG = zzir.i(i8, 0L);
                        i5 = i11 + iG;
                        v1Var = this;
                        t2 = t;
                        break;
                    }
                    v1Var = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 6:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iG = zzir.A(i8, 0);
                        i5 = i11 + iG;
                        v1Var = this;
                        t2 = t;
                        break;
                    }
                    v1Var = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 7:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iG = zzir.o(i8, true);
                        i5 = i11 + iG;
                        v1Var = this;
                        t2 = t;
                        break;
                    }
                    v1Var = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 8:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        Object object = unsafe.getObject(t2, j);
                        iB = object instanceof zzhx ? zzir.j(i8, (zzhx) object) : zzir.n(i8, (String) object);
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 9:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iF = fes.a(i8, unsafe.getObject(t2, j), v1Var.I(i3));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 10:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.j(i8, (zzhx) unsafe.getObject(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 11:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.l0(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 12:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.h(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 13:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iG = zzir.c0(i8, 0);
                        i5 = i11 + iG;
                        v1Var = this;
                        t2 = t;
                        break;
                    }
                    v1Var = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 14:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iG = zzir.V(i8, 0L);
                        i5 = i11 + iG;
                        v1Var = this;
                        t2 = t;
                        break;
                    }
                    v1Var = this;
                    t2 = t;
                    i5 = i11;
                    break;
                case 15:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.h0(i8, unsafe.getInt(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 16:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iB = zzir.d0(i8, unsafe.getLong(t2, j));
                        i5 = i11 + iB;
                        v1Var = this;
                        break;
                    }
                    v1Var = this;
                    i5 = i11;
                    break;
                case 17:
                    if (v1Var.u(t2, i3, i6, i4, i)) {
                        iF = zzir.m(i8, (jas) unsafe.getObject(t2, j), v1Var.I(i3));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 18:
                    iF = fes.A(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 19:
                    iF = fes.x(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 20:
                    iF = fes.G(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 21:
                    iF = fes.S(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 22:
                    iF = fes.D(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 23:
                    iF = fes.A(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 24:
                    iF = fes.x(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 25:
                    iF = fes.d(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 26:
                    iF = fes.q(i8, (List) unsafe.getObject(t2, j));
                    i5 = i11 + iF;
                    break;
                case 27:
                    iF = fes.r(i8, (List) unsafe.getObject(t2, j), v1Var.I(i3));
                    i5 = i11 + iF;
                    break;
                case 28:
                    iF = fes.b(i8, (List) unsafe.getObject(t2, j));
                    i5 = i11 + iF;
                    break;
                case 29:
                    iF = fes.P(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 30:
                    iF = fes.s(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 31:
                    iF = fes.x(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 32:
                    iF = fes.A(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 33:
                    iF = fes.J(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 34:
                    iF = fes.M(i8, (List) unsafe.getObject(t2, j), false);
                    i5 = i11 + iF;
                    break;
                case 35:
                    iB2 = fes.B((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 36:
                    iB2 = fes.y((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 37:
                    iB2 = fes.H((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 38:
                    iB2 = fes.T((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 39:
                    iB2 = fes.E((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 40:
                    iB2 = fes.B((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 41:
                    iB2 = fes.y((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 42:
                    iB2 = fes.e((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 43:
                    iB2 = fes.Q((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 44:
                    iB2 = fes.t((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 45:
                    iB2 = fes.y((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 46:
                    iB2 = fes.B((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 47:
                    iB2 = fes.K((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 48:
                    iB2 = fes.N((List) unsafe.getObject(t2, j));
                    if (iB2 > 0) {
                        iK0 = zzir.k0(i8);
                        iO0 = zzir.o0(iB2);
                        i5 = i11 + iK0 + iO0 + iB2;
                        break;
                    }
                    i5 = i11;
                    break;
                case 49:
                    iF = fes.c(i8, (List) unsafe.getObject(t2, j), v1Var.I(i3));
                    i5 = i11 + iF;
                    break;
                case 50:
                    iF = v1Var.p.d(i8, unsafe.getObject(t2, j), v1Var.L(i3));
                    i5 = i11 + iF;
                    break;
                case 51:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.f(i8, AudioStats.AUDIO_AMPLITUDE_NONE);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 52:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.g(i8, 0.0f);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 53:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.B(i8, G(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 54:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.i0(i8, G(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 55:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.U(i8, C(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 56:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.i(i8, 0L);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 57:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.A(i8, 0);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 58:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.o(i8, true);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 59:
                    if (v1Var.E(t2, i8, i3)) {
                        Object object2 = unsafe.getObject(t2, j);
                        iF = object2 instanceof zzhx ? zzir.j(i8, (zzhx) object2) : zzir.n(i8, (String) object2);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 60:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = fes.a(i8, unsafe.getObject(t2, j), v1Var.I(i3));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 61:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.j(i8, (zzhx) unsafe.getObject(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 62:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.l0(i8, C(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 63:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.h(i8, C(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 64:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.c0(i8, 0);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 65:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.V(i8, 0L);
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 66:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.h0(i8, C(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 67:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.d0(i8, G(t2, j));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                case 68:
                    if (v1Var.E(t2, i8, i3)) {
                        iF = zzir.m(i8, (jas) unsafe.getObject(t2, j), v1Var.I(i3));
                        i5 = i11 + iF;
                        break;
                    }
                    i5 = i11;
                    break;
                default:
                    i5 = i11;
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        rhs<?, ?> rhsVar = v1Var.n;
        int iA = i5 + rhsVar.a(rhsVar.k(t2));
        if (!v1Var.f) {
            return iA;
        }
        o2s<T> o2sVarB = v1Var.o.b(t2);
        int iD = 0;
        for (int i12 = 0; i12 < o2sVarB.a.g(); i12++) {
            Map.Entry entryH = o2sVarB.a.h(i12);
            iD += o2s.d((x2s) entryH.getKey(), entryH.getValue());
        }
        for (Map.Entry entry : o2sVarB.a.j()) {
            iD += o2s.d((x2s) entry.getKey(), entry.getValue());
        }
        return iA + iD;
    }

    @Override // com.oplus.aiunit.vision.yds
    public final int zzb(T t) {
        int i;
        int iB;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iB2 = B(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iB2;
            int iHashCode = 37;
            switch ((iB2 & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iB = p4s.b(Double.doubleToLongBits(gis.a(t, j)));
                    i2 = i + iB;
                    break;
                case 1:
                    i = i2 * 53;
                    iB = Float.floatToIntBits(gis.n(t, j));
                    i2 = i + iB;
                    break;
                case 2:
                    i = i2 * 53;
                    iB = p4s.b(gis.x(t, j));
                    i2 = i + iB;
                    break;
                case 3:
                    i = i2 * 53;
                    iB = p4s.b(gis.x(t, j));
                    i2 = i + iB;
                    break;
                case 4:
                    i = i2 * 53;
                    iB = gis.t(t, j);
                    i2 = i + iB;
                    break;
                case 5:
                    i = i2 * 53;
                    iB = p4s.b(gis.x(t, j));
                    i2 = i + iB;
                    break;
                case 6:
                    i = i2 * 53;
                    iB = gis.t(t, j);
                    i2 = i + iB;
                    break;
                case 7:
                    i = i2 * 53;
                    iB = p4s.c(gis.F(t, j));
                    i2 = i + iB;
                    break;
                case 8:
                    i = i2 * 53;
                    iB = ((String) gis.B(t, j)).hashCode();
                    i2 = i + iB;
                    break;
                case 9:
                    Object objB = gis.B(t, j);
                    if (objB != null) {
                        iHashCode = objB.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iB = gis.B(t, j).hashCode();
                    i2 = i + iB;
                    break;
                case 11:
                    i = i2 * 53;
                    iB = gis.t(t, j);
                    i2 = i + iB;
                    break;
                case 12:
                    i = i2 * 53;
                    iB = gis.t(t, j);
                    i2 = i + iB;
                    break;
                case 13:
                    i = i2 * 53;
                    iB = gis.t(t, j);
                    i2 = i + iB;
                    break;
                case 14:
                    i = i2 * 53;
                    iB = p4s.b(gis.x(t, j));
                    i2 = i + iB;
                    break;
                case 15:
                    i = i2 * 53;
                    iB = gis.t(t, j);
                    i2 = i + iB;
                    break;
                case 16:
                    i = i2 * 53;
                    iB = p4s.b(gis.x(t, j));
                    i2 = i + iB;
                    break;
                case 17:
                    Object objB2 = gis.B(t, j);
                    if (objB2 != null) {
                        iHashCode = objB2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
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
                    i = i2 * 53;
                    iB = gis.B(t, j).hashCode();
                    i2 = i + iB;
                    break;
                case 50:
                    i = i2 * 53;
                    iB = gis.B(t, j).hashCode();
                    i2 = i + iB;
                    break;
                case 51:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.b(Double.doubleToLongBits(e(t, j)));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = Float.floatToIntBits(w(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.b(G(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.b(G(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = C(t, j);
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.b(G(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = C(t, j);
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.c(K(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = ((String) gis.B(t, j)).hashCode();
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = gis.B(t, j).hashCode();
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = gis.B(t, j).hashCode();
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = C(t, j);
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = C(t, j);
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = C(t, j);
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.b(G(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = C(t, j);
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = p4s.b(G(t, j));
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (E(t, i4, i3)) {
                        i = i2 * 53;
                        iB = gis.B(t, j).hashCode();
                        i2 = i + iB;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i2 * 53) + this.n.k(t).hashCode();
        return this.f ? (iHashCode2 * 53) + this.o.b(t).hashCode() : iHashCode2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.oplus.aiunit.vision.yds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzc(T t) {
        if (O(t)) {
            if (t instanceof u1) {
                u1 u1Var = (u1) t;
                u1Var.k(Integer.MAX_VALUE);
                u1Var.zza = 0;
                u1Var.C();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iB = B(i);
                long j = 1048575 & iB;
                int i2 = (iB & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 != 60 && i2 != 68) {
                        switch (i2) {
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
                                this.m.b(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = r;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.p.zzc(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (E(t, this.a[i], i)) {
                        I(i).zzc(r.getObject(t, j));
                    }
                } else if (D(t, i)) {
                    I(i).zzc(r.getObject(t, j));
                }
            }
            this.n.l(t);
            if (this.f) {
                this.o.g(t);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // com.oplus.aiunit.vision.yds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzb(T t, T t2) {
        int length = this.a.length;
        int i = 0;
        while (true) {
            boolean zP = true;
            if (i < length) {
                int iB = B(i);
                long j = iB & 1048575;
                switch ((iB & 267386880) >>> 20) {
                    case 0:
                        if (!F(t, t2, i) || Double.doubleToLongBits(gis.a(t, j)) != Double.doubleToLongBits(gis.a(t2, j))) {
                            zP = false;
                            break;
                        }
                        break;
                    case 1:
                        if (!F(t, t2, i) || Float.floatToIntBits(gis.n(t, j)) != Float.floatToIntBits(gis.n(t2, j))) {
                        }
                        break;
                    case 2:
                        if (!F(t, t2, i) || gis.x(t, j) != gis.x(t2, j)) {
                        }
                        break;
                    case 3:
                        if (!F(t, t2, i) || gis.x(t, j) != gis.x(t2, j)) {
                        }
                        break;
                    case 4:
                        if (!F(t, t2, i) || gis.t(t, j) != gis.t(t2, j)) {
                        }
                        break;
                    case 5:
                        if (!F(t, t2, i) || gis.x(t, j) != gis.x(t2, j)) {
                        }
                        break;
                    case 6:
                        if (!F(t, t2, i) || gis.t(t, j) != gis.t(t2, j)) {
                        }
                        break;
                    case 7:
                        if (!F(t, t2, i) || gis.F(t, j) != gis.F(t2, j)) {
                        }
                        break;
                    case 8:
                        if (!F(t, t2, i) || !fes.p(gis.B(t, j), gis.B(t2, j))) {
                        }
                        break;
                    case 9:
                        if (!F(t, t2, i) || !fes.p(gis.B(t, j), gis.B(t2, j))) {
                        }
                        break;
                    case 10:
                        if (!F(t, t2, i) || !fes.p(gis.B(t, j), gis.B(t2, j))) {
                        }
                        break;
                    case 11:
                        if (!F(t, t2, i) || gis.t(t, j) != gis.t(t2, j)) {
                        }
                        break;
                    case 12:
                        if (!F(t, t2, i) || gis.t(t, j) != gis.t(t2, j)) {
                        }
                        break;
                    case 13:
                        if (!F(t, t2, i) || gis.t(t, j) != gis.t(t2, j)) {
                        }
                        break;
                    case 14:
                        if (!F(t, t2, i) || gis.x(t, j) != gis.x(t2, j)) {
                        }
                        break;
                    case 15:
                        if (!F(t, t2, i) || gis.t(t, j) != gis.t(t2, j)) {
                        }
                        break;
                    case 16:
                        if (!F(t, t2, i) || gis.x(t, j) != gis.x(t2, j)) {
                        }
                        break;
                    case 17:
                        if (!F(t, t2, i) || !fes.p(gis.B(t, j), gis.B(t2, j))) {
                        }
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
                        zP = fes.p(gis.B(t, j), gis.B(t2, j));
                        break;
                    case 50:
                        zP = fes.p(gis.B(t, j), gis.B(t2, j));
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
                        long jX = x(i) & 1048575;
                        if (gis.t(t, jX) != gis.t(t2, jX) || !fes.p(gis.B(t, j), gis.B(t2, j))) {
                        }
                        break;
                }
                if (!zP) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.n.k(t).equals(this.n.k(t2))) {
                    return false;
                }
                if (this.f) {
                    return this.o.b(t).equals(this.o.b(t2));
                }
                return true;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yds
    public final T zza() {
        return (T) this.l.zza(this.e);
    }
}
