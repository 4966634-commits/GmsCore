package com.heytap.device.sleep;

import androidx.core.app.NotificationCompat;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.sleep.DoNotDisturbRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.sleep.DoNotDisturbRepository$Companion", f = "DoNotDisturbRepository.kt", i = {0, 0, 0}, l = {62}, m = "readDNDFromDevice", n = {IDeviceEvent.FLAG_MAC, NotificationCompat.CATEGORY_MESSAGE, "$i$a$-runCatching-DoNotDisturbRepository$Companion$readDNDFromDevice$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes8.dex */
public final class DoNotDisturbRepository$Companion$readDNDFromDevice$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DoNotDisturbRepository.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoNotDisturbRepository$Companion$readDNDFromDevice$1(DoNotDisturbRepository.Companion companion, Continuation<? super DoNotDisturbRepository$Companion$readDNDFromDevice$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(this);
    }
}
