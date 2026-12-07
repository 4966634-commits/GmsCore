package com.oplus.aiunit.aikit.base.plugin.common;

import com.oplus.aiunit.tools.transmit.task.Task;
import com.oplus.aiunit.tools.transmit.task.upload.UploadResult;
import com.oplus.aiunit.vision.i3o;
import com.oplus.aiunit.vision.od1;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
final class BaseTask$uploadFile$1$1 extends Lambda implements Function1<UploadResult, Unit> {
    public final /* synthetic */ i3o $data;
    public final /* synthetic */ Ref.ObjectRef<Task> $task;
    public final /* synthetic */ CountDownLatch $uploadLatch;
    public final /* synthetic */ long $uploadStartSingleTime;
    public final /* synthetic */ a<od1> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTask$uploadFile$1$1(a<od1> aVar, i3o i3oVar, Ref.ObjectRef<Task> objectRef, long j, CountDownLatch countDownLatch) {
        super(1);
        this.$task = objectRef;
        this.$uploadStartSingleTime = j;
        this.$uploadLatch = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UploadResult uploadResult) {
        invoke2(uploadResult);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull UploadResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        throw null;
    }
}
