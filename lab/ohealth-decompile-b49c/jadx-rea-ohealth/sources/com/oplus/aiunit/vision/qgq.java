package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class qgq implements lfd {
    public final /* synthetic */ nlm a;
    public final /* synthetic */ ybq b;

    public qgq(ybq ybqVar, nlm nlmVar) {
        this.a = nlmVar;
        Objects.requireNonNull(ybqVar);
        this.b = ybqVar;
    }

    @Override // com.oplus.aiunit.vision.lfd
    public final void onComplete(@NonNull nkm nkmVar) {
        this.b.g().remove(this.a);
    }
}
