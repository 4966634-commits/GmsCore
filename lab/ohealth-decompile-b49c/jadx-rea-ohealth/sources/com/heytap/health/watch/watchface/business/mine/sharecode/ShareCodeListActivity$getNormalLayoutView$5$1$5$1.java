package com.heytap.health.watch.watchface.business.mine.sharecode;

import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.oplus.aiunit.vision.dai;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class ShareCodeListActivity$getNormalLayoutView$5$1$5$1 extends FunctionReferenceImpl implements Function1<ShareCodeDto, Unit> {
    public ShareCodeListActivity$getNormalLayoutView$5$1$5$1(Object obj) {
        super(1, obj, dai.class, "onResumeShare", "onResumeShare(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ShareCodeDto shareCodeDto) {
        invoke2(shareCodeDto);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ShareCodeDto p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((dai) this.receiver).o(p0);
    }
}
