package com.heytap.sports.record.details.running;

import android.view.View;
import com.oplus.aiunit.vision.ov7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class RunningAdvancedFragment$initData$1$1 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public RunningAdvancedFragment$initData$1$1(Object obj) {
        super(1, obj, ov7.class, "initInstructionView", "initInstructionView(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ov7) this.receiver).f(p0);
    }
}
