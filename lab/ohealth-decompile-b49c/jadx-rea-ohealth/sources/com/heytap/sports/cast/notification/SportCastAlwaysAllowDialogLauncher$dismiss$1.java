package com.heytap.sports.cast.notification;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportCastAlwaysAllowDialogLauncher$dismiss$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SportCastAlwaysAllowDialogLauncher$dismiss$1(Object obj) {
        super(0, obj, SportCastAlwaysAllowDialogLauncher.class, "dismissOnMain", "dismissOnMain()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((SportCastAlwaysAllowDialogLauncher) this.receiver).g();
    }
}
