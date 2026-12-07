package com.heytap.sports.record.details.running.pager;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class VerticalStrideRatioPageKt$ChartCard$3$1$2$1 extends FunctionReferenceImpl implements Function1<Float, Float> {
    public static final VerticalStrideRatioPageKt$ChartCard$3$1$2$1 INSTANCE = new VerticalStrideRatioPageKt$ChartCard$3$1$2$1();

    public VerticalStrideRatioPageKt$ChartCard$3$1$2$1() {
        super(1, VerticalStrideRatioPageKt.class, "checkValue", "checkValue(F)F", 1);
    }

    public final Float invoke(float f) {
        return Float.valueOf(VerticalStrideRatioPageKt.D(f));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Float f) {
        return invoke(f.floatValue());
    }
}
