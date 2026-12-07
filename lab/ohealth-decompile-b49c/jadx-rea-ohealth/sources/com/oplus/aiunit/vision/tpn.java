package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class tpn implements Runnable {
    public final /* synthetic */ Function0 i;

    public tpn(Function0 function0) {
        this.i = function0;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        Intrinsics.checkExpressionValueIsNotNull(this.i.invoke(), "invoke(...)");
    }
}
