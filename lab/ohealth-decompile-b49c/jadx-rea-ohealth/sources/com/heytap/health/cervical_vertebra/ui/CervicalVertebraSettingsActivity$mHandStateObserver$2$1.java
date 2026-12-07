package com.heytap.health.cervical_vertebra.ui;

import com.heytap.health.cervical_vertebra.bean.HandsetState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* synthetic */ class CervicalVertebraSettingsActivity$mHandStateObserver$2$1 extends FunctionReferenceImpl implements Function1<HandsetState, Unit> {
    public CervicalVertebraSettingsActivity$mHandStateObserver$2$1(Object obj) {
        super(1, obj, CervicalVertebraSettingsActivity.class, "onHandStateResult", "onHandStateResult(Lcom/heytap/health/cervical_vertebra/bean/HandsetState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(HandsetState handsetState) {
        invoke2(handsetState);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(HandsetState handsetState) {
        ((CervicalVertebraSettingsActivity) this.receiver).Xa(handsetState);
    }
}
