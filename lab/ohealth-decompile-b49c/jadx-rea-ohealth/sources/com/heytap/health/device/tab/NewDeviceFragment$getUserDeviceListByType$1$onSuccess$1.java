package com.heytap.health.device.tab;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.NewDeviceFragment$getUserDeviceListByType$1", f = "NewDeviceFragment.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {367, 383}, m = "onSuccess", n = {"assembleQueryResult", "result", "curVersionSupportedModels", "userDeviceInfos", "updateType", "assembleQueryResult", "result", "curVersionSupportedModels", "userDeviceInfos", "updateType"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes10.dex */
public final class NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NewDeviceFragment$getUserDeviceListByType$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1(NewDeviceFragment$getUserDeviceListByType$1 newDeviceFragment$getUserDeviceListByType$1, Continuation<? super NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1> continuation) {
        super(continuation);
        this.this$0 = newDeviceFragment$getUserDeviceListByType$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, this);
    }
}
