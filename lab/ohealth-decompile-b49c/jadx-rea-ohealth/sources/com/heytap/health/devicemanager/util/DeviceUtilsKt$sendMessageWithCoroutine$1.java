package com.heytap.health.devicemanager.util;

import androidx.core.app.NotificationCompat;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.util.DeviceUtilsKt", f = "DeviceUtils.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {93}, m = "sendMessageWithCoroutine", n = {IDeviceEvent.FLAG_MAC, NotificationCompat.CATEGORY_EVENT, "parse", "rspType", "eventTag$delegate", "timeOut", "retry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0"})
/* loaded from: classes10.dex */
public final class DeviceUtilsKt$sendMessageWithCoroutine$1<T> extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    public DeviceUtilsKt$sendMessageWithCoroutine$1(Continuation<? super DeviceUtilsKt$sendMessageWithCoroutine$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DeviceUtilsKt.d(null, null, null, null, 0L, 0, this);
    }
}
