package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.lli;

/* loaded from: classes12.dex */
enum SingleInternalHelper$ToFlowable implements g98<lli, j4f> {
    INSTANCE;

    @Override // com.oplus.aiunit.vision.g98
    public j4f apply(lli lliVar) {
        return new SingleToFlowable(lliVar);
    }
}
