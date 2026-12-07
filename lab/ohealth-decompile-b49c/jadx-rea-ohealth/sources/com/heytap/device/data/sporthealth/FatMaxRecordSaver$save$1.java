package com.heytap.device.data.sporthealth;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.FatMaxRecordSaver", f = "FatMaxRecordSaver.kt", i = {0, 0, 0, 0, 0}, l = {37}, m = "save", n = {IDeviceEvent.FLAG_MAC, "list", "ssoid", "metrics", "insertOption"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes8.dex */
public final class FatMaxRecordSaver$save$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FatMaxRecordSaver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxRecordSaver$save$1(FatMaxRecordSaver fatMaxRecordSaver, Continuation<? super FatMaxRecordSaver$save$1> continuation) {
        super(continuation);
        this.this$0 = fatMaxRecordSaver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, this);
    }
}
