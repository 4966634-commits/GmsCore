package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public class kd0 extends h41<ui8, ui8> {
    public kd0(List<hla<ui8>> list) {
        super(e(list));
    }

    public static hla<ui8> d(hla<ui8> hlaVar) {
        ui8 ui8Var = hlaVar.b;
        ui8 ui8Var2 = hlaVar.c;
        if (ui8Var == null || ui8Var2 == null || ui8Var.e().length == ui8Var2.e().length) {
            return hlaVar;
        }
        float[] fArrF = f(ui8Var.e(), ui8Var2.e());
        return hlaVar.b(ui8Var.b(fArrF), ui8Var2.b(fArrF));
    }

    public static List<hla<ui8>> e(List<hla<ui8>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, d(list.get(i)));
        }
        return list;
    }

    public static float[] f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.oplus.aiunit.vision.me0
    public ib1<ui8, ui8> a() {
        return new wi8(this.a);
    }

    @Override // com.oplus.aiunit.vision.h41, com.oplus.aiunit.vision.me0
    public /* bridge */ /* synthetic */ List b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.h41, com.oplus.aiunit.vision.me0
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.h41
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
