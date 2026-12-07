package com.oplus.aiunit.vision;

/* loaded from: classes.dex */
public final class ega extends j6b {
    public final j6b c;

    public ega(j6b j6bVar) {
        super(j6bVar.d(), j6bVar.a());
        this.c = j6bVar;
    }

    @Override // com.oplus.aiunit.vision.j6b
    public byte[] b() {
        byte[] bArrB = this.c.b();
        int iD = d() * a();
        byte[] bArr = new byte[iD];
        for (int i = 0; i < iD; i++) {
            bArr[i] = (byte) (255 - (bArrB[i] & 255));
        }
        return bArr;
    }

    @Override // com.oplus.aiunit.vision.j6b
    public byte[] c(int i, byte[] bArr) {
        byte[] bArrC = this.c.c(i, bArr);
        int iD = d();
        for (int i2 = 0; i2 < iD; i2++) {
            bArrC[i2] = (byte) (255 - (bArrC[i2] & 255));
        }
        return bArrC;
    }

    @Override // com.oplus.aiunit.vision.j6b
    public j6b e() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.j6b
    public boolean f() {
        return this.c.f();
    }

    @Override // com.oplus.aiunit.vision.j6b
    public j6b g() {
        return new ega(this.c.g());
    }
}
