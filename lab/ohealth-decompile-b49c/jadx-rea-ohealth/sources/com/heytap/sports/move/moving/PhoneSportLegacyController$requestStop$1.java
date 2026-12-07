package com.heytap.sports.move.moving;

import com.oplus.aiunit.vision.qfc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
final /* synthetic */ class PhoneSportLegacyController$requestStop$1 extends FunctionReferenceImpl implements Function1<qfc, Unit> {
    public static final PhoneSportLegacyController$requestStop$1 INSTANCE = new PhoneSportLegacyController$requestStop$1();

    public PhoneSportLegacyController$requestStop$1() {
        super(1, qfc.class, "stop", "stop()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qfc qfcVar) {
        invoke2(qfcVar);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(qfc p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.stop();
    }
}
