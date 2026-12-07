package com.oplus.aiunit.vision;

import android.app.Dialog;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class tfq extends cdq {
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ yfq b;

    public tfq(yfq yfqVar, Dialog dialog) {
        this.a = dialog;
        Objects.requireNonNull(yfqVar);
        this.b = yfqVar;
    }

    @Override // com.oplus.aiunit.vision.cdq
    public final void a() {
        this.b.j.r();
        Dialog dialog = this.a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
