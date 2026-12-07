package com.oplus.aisubsystem.sdk.common.tasks;

import com.oplus.aiunit.vision.xlm;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/xlm;", "invoke", "()Lcom/oplus/aiunit/vision/xlm;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes11.dex */
final class TaskExecutors$immediateExecutor$2 extends Lambda implements Function0<xlm> {
    public static final TaskExecutors$immediateExecutor$2 INSTANCE = new TaskExecutors$immediateExecutor$2();

    public TaskExecutors$immediateExecutor$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final xlm invoke() {
        return new xlm();
    }
}
