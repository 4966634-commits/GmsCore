package com.heytap.health.cervical_vertebra.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* synthetic */ class CalibrationDetectActivity$mCalibrationDetectObserver$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public CalibrationDetectActivity$mCalibrationDetectObserver$1(Object obj) {
        super(1, obj, CalibrationDetectActivity.class, "toShowResultActivity", "toShowResultActivity(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws IllegalStateException {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) throws IllegalStateException {
        ((CalibrationDetectActivity) this.receiver).Ba(num);
    }
}
