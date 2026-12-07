package com.heytap.health.device.tab.itemview.wearable;

import com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.itemview.wearable.PermissionItem$requestCall$2", f = "PermissionItem.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PermissionItem$requestCall$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompanionDeviceManagerApi $companionDeviceManagerApi;
    final /* synthetic */ UserDeviceInfo $userDeviceInfo;
    final /* synthetic */ Watch $watchByMac;
    int label;
    final /* synthetic */ PermissionItem this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ PermissionItem i;
        public final /* synthetic */ UserDeviceInfo j;

        public a(PermissionItem permissionItem, UserDeviceInfo userDeviceInfo) {
            this.i = permissionItem;
            this.j = userDeviceInfo;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(CompanionDeviceManagerApi.AssociationStatus associationStatus, Continuation<? super Unit> continuation) {
            gp4.d(this.i.getMTag(), d7b.a(this.j.getMac()) + " companionDeviceManagerApi associate result " + associationStatus.name());
            this.i.Q();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionItem$requestCall$2(CompanionDeviceManagerApi companionDeviceManagerApi, Watch watch, PermissionItem permissionItem, UserDeviceInfo userDeviceInfo, Continuation<? super PermissionItem$requestCall$2> continuation) {
        super(2, continuation);
        this.$companionDeviceManagerApi = companionDeviceManagerApi;
        this.$watchByMac = watch;
        this.this$0 = permissionItem;
        this.$userDeviceInfo = userDeviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PermissionItem$requestCall$2(this.$companionDeviceManagerApi, this.$watchByMac, this.this$0, this.$userDeviceInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<CompanionDeviceManagerApi.AssociationStatus> flow = this.$companionDeviceManagerApi.associate(this.$watchByMac).toFlow();
            a aVar = new a(this.this$0, this.$userDeviceInfo);
            this.label = 1;
            if (flow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PermissionItem$requestCall$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
