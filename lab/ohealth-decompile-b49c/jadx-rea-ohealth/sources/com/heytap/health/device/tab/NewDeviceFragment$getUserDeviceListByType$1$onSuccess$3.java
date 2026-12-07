package com.heytap.health.device.tab;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.kxl;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3", f = "NewDeviceFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<kxl> $curVersionSupportedModels;
    final /* synthetic */ List<UserDeviceInfo> $userDeviceInfos;
    int label;
    final /* synthetic */ NewDeviceFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3(NewDeviceFragment newDeviceFragment, List<UserDeviceInfo> list, List<kxl> list2, Continuation<? super NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3> continuation) {
        super(2, continuation);
        this.this$0 = newDeviceFragment;
        this.$userDeviceInfos = list;
        this.$curVersionSupportedModels = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3(this.this$0, this.$userDeviceInfos, this.$curVersionSupportedModels, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NewDeviceFragment newDeviceFragment = this.this$0;
        List<UserDeviceInfo> list = this.$userDeviceInfos;
        Intrinsics.checkNotNull(list);
        List<kxl> list2 = this.$curVersionSupportedModels;
        Intrinsics.checkNotNull(list2);
        newDeviceFragment.U0(list, list2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
