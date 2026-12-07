package com.heytap.health.watchface.business.creation.category.template.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class LinkageQuotaDialog$initData$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public LinkageQuotaDialog$initData$1(Object obj) {
        super(1, obj, LinkageQuotaDialog.class, "onRowClicked", "onRowClicked(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LinkageQuotaDialog) this.receiver).D(p0);
    }
}
