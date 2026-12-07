package com.oplus.aiunit.aikit.base.http.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
final class OdinHeaderTools$getProp$1$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ CountDownLatch $locker;
    public final /* synthetic */ Process $process;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdinHeaderTools$getProp$1$1(Process process, CountDownLatch countDownLatch) {
        super(0);
        this.$process = process;
        this.$locker = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        new BufferedReader(new InputStreamReader(this.$process.getErrorStream()));
        this.$locker.countDown();
    }
}
