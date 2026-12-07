package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class v5t extends y5t {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public v5t(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // com.oplus.aiunit.vision.y5t
    public final float a() {
        return 0.0f;
    }

    @Override // com.oplus.aiunit.vision.y5t
    public final float b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.y5t
    public final float c() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.y5t
    public final float d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.y5t
    public final float e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y5t) {
            y5t y5tVar = (y5t) obj;
            if (Float.floatToIntBits(this.a) == Float.floatToIntBits(y5tVar.c()) && Float.floatToIntBits(this.b) == Float.floatToIntBits(y5tVar.e()) && Float.floatToIntBits(this.c) == Float.floatToIntBits(y5tVar.b()) && Float.floatToIntBits(this.d) == Float.floatToIntBits(y5tVar.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                y5tVar.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c);
        return ((Float.floatToIntBits(this.d) ^ (iFloatToIntBits * 1000003)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.a + ", yMin=" + this.b + ", xMax=" + this.c + ", yMax=" + this.d + ", confidenceScore=0.0}";
    }
}
