package com.oplus.aiunit.aikit.base.plugin.common;

import com.oplus.aiunit.tools.transmit.task.Task;
import com.oplus.aiunit.tools.transmit.task.download.DownloadResult;
import com.oplus.aiunit.vision.od1;
import com.oplus.aiunit.vision.wi6;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nBaseTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTask.kt\ncom/oplus/aiunit/aikit/base/plugin/common/BaseTask$downloadFile$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,633:1\n1#2:634\n*E\n"})
/* loaded from: classes7.dex */
final class BaseTask$downloadFile$1 extends Lambda implements Function1<DownloadResult, Unit> {
    public final /* synthetic */ String $backUri;
    public final /* synthetic */ AtomicInteger $downloadCount;
    public final /* synthetic */ wi6 $downloadData;
    public final /* synthetic */ CountDownLatch $downloadLatch;
    public final /* synthetic */ long $downloadSingleStartTime;
    public final /* synthetic */ String $downloadUrl;
    public final /* synthetic */ Ref.ObjectRef<String> $msg;
    public final /* synthetic */ Ref.ObjectRef<Task> $task;
    public final /* synthetic */ a<od1> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTask$downloadFile$1(a<od1> aVar, wi6 wi6Var, Ref.ObjectRef<Task> objectRef, long j, Ref.ObjectRef<String> objectRef2, String str, CountDownLatch countDownLatch, String str2, AtomicInteger atomicInteger) {
        super(1);
        this.$task = objectRef;
        this.$downloadSingleStartTime = j;
        this.$msg = objectRef2;
        this.$downloadUrl = str;
        this.$downloadLatch = countDownLatch;
        this.$backUri = str2;
        this.$downloadCount = atomicInteger;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DownloadResult downloadResult) {
        invoke2(downloadResult);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull DownloadResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        throw null;
    }
}
