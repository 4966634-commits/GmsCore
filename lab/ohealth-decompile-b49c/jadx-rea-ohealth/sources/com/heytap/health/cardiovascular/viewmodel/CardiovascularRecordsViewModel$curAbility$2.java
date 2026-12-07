package com.heytap.health.cardiovascular.viewmodel;

import com.oplus.aiunit.vision.ey2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* synthetic */ class CardiovascularRecordsViewModel$curAbility$2 extends FunctionReferenceImpl implements Function0<ey2> {
    public CardiovascularRecordsViewModel$curAbility$2(Object obj) {
        super(0, obj, CardiovascularRecordsViewModel.class, "initCurDeviceAbility", "initCurDeviceAbility()Lcom/heytap/health/cardiovascular/ability/CardiovascularAbility;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ey2 invoke() {
        return ((CardiovascularRecordsViewModel) this.receiver).y();
    }
}
