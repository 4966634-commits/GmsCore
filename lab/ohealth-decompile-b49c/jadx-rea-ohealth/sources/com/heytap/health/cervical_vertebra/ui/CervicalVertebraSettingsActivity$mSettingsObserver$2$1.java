package com.heytap.health.cervical_vertebra.ui;

import com.heytap.health.cervical_vertebra.bean.CervicalVertebraSettings;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* synthetic */ class CervicalVertebraSettingsActivity$mSettingsObserver$2$1 extends FunctionReferenceImpl implements Function1<Pair<? extends Integer, ? extends CervicalVertebraSettings>, Unit> {
    public CervicalVertebraSettingsActivity$mSettingsObserver$2$1(Object obj) {
        super(1, obj, CervicalVertebraSettingsActivity.class, "onSettingsResult", "onSettingsResult(Lkotlin/Pair;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends CervicalVertebraSettings> pair) {
        invoke2((Pair<Integer, CervicalVertebraSettings>) pair);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<Integer, CervicalVertebraSettings> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CervicalVertebraSettingsActivity) this.receiver).Ya(p0);
    }
}
