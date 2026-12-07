package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes9.dex */
public class yva extends vd2 {
    public yva y;
    public yva z;

    public yva(Context context, int i, yva yvaVar) {
        super(context, i);
        this.y = null;
        this.z = null;
        if (yvaVar == null) {
            this.y = new yva(context, i, this);
        } else {
            this.z = yvaVar;
        }
        B(false);
        x(false);
    }

    public yva I() {
        return this.y;
    }

    public final void J() {
        super.a();
    }

    public final void K() {
        super.f();
    }

    @Override // com.oplus.aiunit.vision.y5l, com.oplus.aiunit.vision.bl6
    public void a() {
        yva yvaVar = this.y;
        if (yvaVar != null) {
            yvaVar.J();
        }
        yva yvaVar2 = this.z;
        if (yvaVar2 != null) {
            yvaVar2.J();
        }
        J();
    }

    @Override // com.oplus.aiunit.vision.y5l, com.oplus.aiunit.vision.bl6
    public void f() {
        yva yvaVar = this.y;
        if (yvaVar != null) {
            yvaVar.K();
        }
        yva yvaVar2 = this.z;
        if (yvaVar2 != null) {
            yvaVar2.K();
        }
        K();
    }
}
