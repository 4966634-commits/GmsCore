package com.heytap.health.cardiovascular.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* synthetic */ class CardiovascularRecordsViewModel$isCurDeviceSupportFeature$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public CardiovascularRecordsViewModel$isCurDeviceSupportFeature$2(Object obj) {
        super(0, obj, CardiovascularRecordsViewModel.class, "initIsSupportFeature", "initIsSupportFeature()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((CardiovascularRecordsViewModel) this.receiver).z());
    }
}
