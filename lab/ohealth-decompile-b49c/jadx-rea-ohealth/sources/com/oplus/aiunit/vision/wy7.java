package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class wy7 extends vy7<rxn> {
    public float f;

    public wy7(float f) {
        this("floatValue", f);
    }

    @Override // com.oplus.aiunit.vision.vy7
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public float a(rxn rxnVar) {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.vy7
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void b(rxn rxnVar, float f) {
        this.f = f;
    }

    @Override // com.oplus.aiunit.vision.vy7
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void e(rxn rxnVar) {
        d(rxnVar, rxnVar.h.a);
    }

    @Override // com.oplus.aiunit.vision.vy7
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void f(rxn rxnVar) {
        super.f(rxnVar);
        rxnVar.e.a = this.d;
    }

    public String toString() {
        return "FloatValueHolder{mValue=" + this.f + ", mPropertyType=" + this.a + ", mPropertyName=" + this.b + ", mValueThreshold=" + this.c + ", mIsStartValueSet=" + this.e + "}@" + hashCode();
    }

    public wy7(String str, float f) {
        this(str, f, 1.0f);
    }

    public wy7(String str, float f, float f2) {
        super(str, f2);
        this.f = f;
    }
}
