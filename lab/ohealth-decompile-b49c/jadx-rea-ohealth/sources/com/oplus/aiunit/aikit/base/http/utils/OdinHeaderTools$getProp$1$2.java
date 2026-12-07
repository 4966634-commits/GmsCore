package com.oplus.aiunit.aikit.base.http.utils;

import com.oplus.aiunit.vision.tpl;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nOdinHeaderTools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OdinHeaderTools.kt\ncom/oplus/aiunit/aikit/base/http/utils/OdinHeaderTools$getProp$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1#2:243\n*E\n"})
/* loaded from: classes7.dex */
final class OdinHeaderTools$getProp$1$2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ CountDownLatch $locker;
    public final /* synthetic */ Map<String, String> $output;
    public final /* synthetic */ Process $process;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdinHeaderTools$getProp$1$2(Process process, CountDownLatch countDownLatch, Map<String, String> map) {
        super(0);
        this.$process = process;
        this.$locker = countDownLatch;
        this.$output = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.$process.getInputStream()));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.length() == 0) {
                break;
            }
            if (line != null) {
                Map<String, String> map = this.$output;
                String[] strArrA = tpl.a(line, ": ");
                if (strArrA.length >= 2) {
                    String strSubstring = strArrA[0];
                    String strSubstring2 = strArrA[1];
                    if (strSubstring.length() >= 2) {
                        Intrinsics.checkNotNull(strSubstring);
                        strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    if (strSubstring2.length() >= 2) {
                        Intrinsics.checkNotNull(strSubstring2);
                        strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    }
                    Intrinsics.checkNotNull(strSubstring);
                    Intrinsics.checkNotNull(strSubstring2);
                    map.put(strSubstring, strSubstring2);
                }
            }
        }
        this.$locker.countDown();
    }
}
