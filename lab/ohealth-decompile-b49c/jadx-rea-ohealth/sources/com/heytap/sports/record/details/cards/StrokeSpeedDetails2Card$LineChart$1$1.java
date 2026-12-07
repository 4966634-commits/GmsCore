package com.heytap.sports.record.details.cards;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class StrokeSpeedDetails2Card$LineChart$1$1 extends FunctionReferenceImpl implements Function1<Float, Float> {
    public StrokeSpeedDetails2Card$LineChart$1$1(Object obj) {
        super(1, obj, StrokeSpeedDetails2Card.class, "checkValue", "checkValue(F)F", 0);
    }

    public final Float invoke(float f) {
        return Float.valueOf(((StrokeSpeedDetails2Card) this.receiver).d0(f));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Float f) {
        return invoke(f.floatValue());
    }
}
