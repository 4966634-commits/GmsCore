package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.qcc;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes9.dex */
public class zbd extends qcc<b> {
    public static boolean h = false;
    public final oy7 d;
    public final oy7 e;
    public final oy7 f;
    public final bn0<a> g;

    public static class a {
        public final String a;
        public boolean e;
        public boolean f;
        public bn0<Integer> c = new bn0<>(200);
        public int d = 0;
        public qab g = new qab("");
        public String b = "default";

        public a(String str) {
            this.a = str;
        }
    }

    public static class b extends qcc.a {
        public boolean c;
    }

    public zbd(um7 um7Var) {
        super(um7Var);
        this.d = new oy7(300);
        this.e = new oy7(300);
        this.f = new oy7(200);
        this.g = new bn0<>(10);
    }

    public static /* synthetic */ cco[] j(int i) {
        return new cco[i];
    }

    public final int k(String str, int i) throws NumberFormatException {
        if (str == null || str.length() == 0) {
            return 0;
        }
        int i2 = Integer.parseInt(str);
        return i2 < 0 ? i + i2 : i2 - 1;
    }

    @Override // com.oplus.aiunit.vision.qcc
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public occ h(rm7 rm7Var, b bVar) {
        return m(rm7Var, bVar != null && bVar.c);
    }

    public occ m(rm7 rm7Var, boolean z) throws IOException {
        int i;
        int i2;
        int i3;
        char cCharAt;
        if (h) {
            ec8.a.error("ObjLoader", "Wavefront (OBJ) is not fully supported, consult the documentation for more information");
        }
        ujc ujcVar = new ujc();
        a aVar = new a("default");
        this.g.a(aVar);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(rm7Var.m()), 4096);
        while (true) {
            try {
                String line = bufferedReader.readLine();
                i = 3;
                i2 = 2;
                if (line == null) {
                    break;
                }
                String[] strArrSplit = line.split("\\s+");
                if (strArrSplit.length < 1) {
                    break;
                }
                if (strArrSplit[0].length() != 0 && (cCharAt = strArrSplit[0].toLowerCase().charAt(0)) != '#') {
                    if (cCharAt == 'v') {
                        if (strArrSplit[0].length() == 1) {
                            this.d.a(Float.parseFloat(strArrSplit[1]));
                            this.d.a(Float.parseFloat(strArrSplit[2]));
                            this.d.a(Float.parseFloat(strArrSplit[3]));
                        } else if (strArrSplit[0].charAt(1) == 'n') {
                            this.e.a(Float.parseFloat(strArrSplit[1]));
                            this.e.a(Float.parseFloat(strArrSplit[2]));
                            this.e.a(Float.parseFloat(strArrSplit[3]));
                        } else if (strArrSplit[0].charAt(1) == 't') {
                            this.f.a(Float.parseFloat(strArrSplit[1]));
                            this.f.a(z ? 1.0f - Float.parseFloat(strArrSplit[2]) : Float.parseFloat(strArrSplit[2]));
                        }
                    } else if (cCharAt == 'f') {
                        bn0<Integer> bn0Var = aVar.c;
                        for (int i4 = 1; i4 < strArrSplit.length - 2; i4++) {
                            String[] strArrSplit2 = strArrSplit[1].split("/");
                            bn0Var.a(Integer.valueOf(k(strArrSplit2[0], this.d.b)));
                            if (strArrSplit2.length > 2) {
                                if (i4 == 1) {
                                    aVar.e = true;
                                }
                                bn0Var.a(Integer.valueOf(k(strArrSplit2[2], this.e.b)));
                            }
                            if (strArrSplit2.length > 1 && strArrSplit2[1].length() > 0) {
                                if (i4 == 1) {
                                    aVar.f = true;
                                }
                                bn0Var.a(Integer.valueOf(k(strArrSplit2[1], this.f.b)));
                            }
                            String[] strArrSplit3 = strArrSplit[i4 + 1].split("/");
                            bn0Var.a(Integer.valueOf(k(strArrSplit3[0], this.d.b)));
                            if (strArrSplit3.length > 2) {
                                bn0Var.a(Integer.valueOf(k(strArrSplit3[2], this.e.b)));
                            }
                            if (strArrSplit3.length > 1 && strArrSplit3[1].length() > 0) {
                                bn0Var.a(Integer.valueOf(k(strArrSplit3[1], this.f.b)));
                            }
                            String[] strArrSplit4 = strArrSplit[i4 + 2].split("/");
                            bn0Var.a(Integer.valueOf(k(strArrSplit4[0], this.d.b)));
                            if (strArrSplit4.length > 2) {
                                bn0Var.a(Integer.valueOf(k(strArrSplit4[2], this.e.b)));
                            }
                            if (strArrSplit4.length > 1 && strArrSplit4[1].length() > 0) {
                                bn0Var.a(Integer.valueOf(k(strArrSplit4[1], this.f.b)));
                            }
                            aVar.d++;
                        }
                    } else if (cCharAt == 'o' || cCharAt == 'g') {
                        aVar = strArrSplit.length > 1 ? n(strArrSplit[1]) : n("default");
                    } else if (strArrSplit[0].equals("mtllib")) {
                        ujcVar.b(rm7Var.i().a(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("usemtl")) {
                        if (strArrSplit.length == 1) {
                            aVar.b = "default";
                        } else {
                            aVar.b = strArrSplit[1].replace('.', '_');
                        }
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        bufferedReader.close();
        int i5 = 0;
        while (true) {
            bn0<a> bn0Var2 = this.g;
            i3 = bn0Var2.j;
            if (i5 >= i3) {
                break;
            }
            if (bn0Var2.get(i5).d < 1) {
                this.g.i(i5);
                i5--;
            }
            i5++;
        }
        if (i3 < 1) {
            return null;
        }
        occ occVar = new occ();
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3) {
            a aVar2 = this.g.get(i6);
            bn0<Integer> bn0Var3 = aVar2.c;
            int i8 = bn0Var3.j;
            int i9 = aVar2.d;
            boolean z2 = aVar2.e;
            boolean z3 = aVar2.f;
            int i10 = i9 * i;
            int i11 = i2;
            float[] fArr = new float[i10 * ((z2 ? i : 0) + 3 + (z3 ? i2 : 0))];
            int i12 = i;
            int i13 = 0;
            int i14 = 0;
            while (i13 < i8) {
                int i15 = i13 + 1;
                int i16 = i6;
                int iIntValue = bn0Var3.get(i13).intValue() * 3;
                int i17 = i3;
                int i18 = i7;
                fArr[i14] = this.d.c(iIntValue);
                int i19 = iIntValue + 2;
                fArr[i14 + 1] = this.d.c(iIntValue + 1);
                int i20 = i14 + 3;
                fArr[i14 + 2] = this.d.c(i19);
                if (z2) {
                    int iIntValue2 = bn0Var3.get(i15).intValue() * 3;
                    fArr[i20] = this.e.c(iIntValue2);
                    fArr[i14 + 4] = this.e.c(iIntValue2 + 1);
                    i20 = i14 + 6;
                    fArr[i14 + 5] = this.e.c(iIntValue2 + 2);
                    i15 = i13 + 2;
                }
                if (z3) {
                    int iIntValue3 = bn0Var3.get(i15).intValue() * 2;
                    int i21 = i20;
                    fArr[i21] = this.f.c(iIntValue3);
                    fArr[i20 + 1] = this.f.c(iIntValue3 + 1);
                    i13 = i15 + 1;
                    i14 = i21 + 2;
                } else {
                    i14 = i20;
                    i13 = i15;
                }
                i6 = i16;
                i3 = i17;
                i7 = i18;
            }
            int i22 = i6;
            int i23 = i3;
            int i24 = i7;
            if (i10 >= 32767) {
                i10 = 0;
            }
            short[] sArr = new short[i10];
            if (i10 > 0) {
                for (int i25 = 0; i25 < i10; i25++) {
                    sArr[i25] = (short) i25;
                }
            }
            bn0 bn0Var4 = new bn0();
            bn0Var4.a(new cco(1, i12, "a_position"));
            if (z2) {
                bn0Var4.a(new cco(8, i12, "a_normal"));
            }
            if (z3) {
                bn0Var4.a(new cco(16, i11, "a_texCoord0"));
            }
            i7 = i24 + 1;
            String string = Integer.toString(i7);
            String str = "default".equals(aVar2.a) ? "node" + string : aVar2.a;
            String str2 = "default".equals(aVar2.a) ? "mesh" + string : aVar2.a;
            String str3 = "default".equals(aVar2.a) ? "part" + string : aVar2.a;
            wcc wccVar = new wcc();
            wccVar.a = str;
            wccVar.e = str2;
            wccVar.d = new Vector3(1.0f, 1.0f, 1.0f);
            wccVar.b = new Vector3();
            wccVar.c = new Quaternion();
            zcc zccVar = new zcc();
            zccVar.b = str3;
            zccVar.a = aVar2.b;
            wccVar.f = new zcc[]{zccVar};
            vcc vccVar = new vcc();
            vccVar.a = str3;
            vccVar.b = sArr;
            vccVar.c = 4;
            ucc uccVar = new ucc();
            uccVar.a = str2;
            uccVar.b = (cco[]) bn0Var4.n(new in0() { // from class: com.oplus.aiunit.vision.ybd
                @Override // com.oplus.aiunit.vision.in0
                public final Object get(int i26) {
                    return zbd.j(i26);
                }
            });
            uccVar.c = fArr;
            uccVar.d = new vcc[]{vccVar};
            occVar.e.a(wccVar);
            occVar.c.a(uccVar);
            occVar.d.a(ujcVar.a(aVar2.b));
            i6 = i22 + 1;
            i3 = i23;
            i = i12;
            i2 = 2;
        }
        oy7 oy7Var = this.d;
        if (oy7Var.b > 0) {
            oy7Var.b();
        }
        oy7 oy7Var2 = this.e;
        if (oy7Var2.b > 0) {
            oy7Var2.b();
        }
        oy7 oy7Var3 = this.f;
        if (oy7Var3.b > 0) {
            oy7Var3.b();
        }
        bn0<a> bn0Var5 = this.g;
        if (bn0Var5.j > 0) {
            bn0Var5.clear();
        }
        return occVar;
    }

    public final a n(String str) {
        bn0.b<a> it = this.g.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.a.equals(str)) {
                return next;
            }
        }
        a aVar = new a(str);
        this.g.a(aVar);
        return aVar;
    }
}
