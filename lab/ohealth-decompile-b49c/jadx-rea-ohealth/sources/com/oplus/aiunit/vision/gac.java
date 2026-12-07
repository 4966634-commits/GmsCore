package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class gac extends l85 {
    public boolean c;

    public gac(ylf ylfVar) {
        super(ylfVar);
        this.c = true;
    }

    @Override // com.oplus.aiunit.vision.l85
    public xk1 e(j6b j6bVar) {
        if (this.c) {
            this.c = false;
            return new xk1(new co9(j6bVar.e()));
        }
        this.c = true;
        return new xk1(new co9(j6bVar));
    }
}
