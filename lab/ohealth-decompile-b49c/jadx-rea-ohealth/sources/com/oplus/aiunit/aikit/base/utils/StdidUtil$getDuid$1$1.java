package com.oplus.aiunit.aikit.base.utils;

import android.content.Context;
import com.oplus.aiunit.vision.m7l;
import com.oplus.aiunit.vision.o7l;
import com.oplus.aiunit.vision.v1b;
import com.oplus.stdid.bean.StdIDInfo;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
final class StdidUtil$getDuid$1$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ CountDownLatch $locker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdidUtil$getDuid$1$1(Context context, CountDownLatch countDownLatch) {
        super(0);
        this.$context = context;
        this.$locker = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Object objM4889constructorimpl;
        o7l o7lVar = o7l.a;
        Context context = this.$context;
        try {
            Result.Companion companion = Result.INSTANCE;
            StdIDInfo stdIds = m7l.getStdIds(context, StdIDInfo.Type_DUID);
            String duid = stdIds != null ? stdIds.getDUID() : null;
            if (duid != null && duid.length() != 0) {
                o7l.b = duid;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            v1b.c("StdidUtil", "Failed to get DUID", thM4892exceptionOrNullimpl);
        }
        this.$locker.countDown();
    }
}
