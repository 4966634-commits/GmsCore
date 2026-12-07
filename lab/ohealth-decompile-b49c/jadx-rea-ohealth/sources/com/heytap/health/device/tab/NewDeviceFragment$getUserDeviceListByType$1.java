package com.heytap.health.device.tab;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.tab.utils.RequestDeviceListHelper;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.h3o;
import com.oplus.aiunit.vision.kxl;
import com.oplus.aiunit.vision.vn0;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"com/heytap/health/device/tab/NewDeviceFragment$getUserDeviceListByType$1", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$b;", "", "onStart", "()V", "c", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "assembleQueryResult", "b", "(Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NewDeviceFragment$getUserDeviceListByType$1 implements RequestDeviceListHelper.b {
    public final /* synthetic */ NewDeviceFragment a;

    public NewDeviceFragment$getUserDeviceListByType$1(NewDeviceFragment newDeviceFragment) {
        this.a = newDeviceFragment;
    }

    @Override // com.heytap.health.device.tab.utils.RequestDeviceListHelper.b
    public void a() {
        this.a.U0(CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b3, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r7, r0) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x015f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r7, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.device.tab.utils.RequestDeviceListHelper.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(RequestDeviceListHelper.AssembleQueryResultWrapper assembleQueryResultWrapper, Continuation<? super Unit> continuation) {
        NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1 newDeviceFragment$getUserDeviceListByType$1$onSuccess$1;
        if (continuation instanceof NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1) {
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1 = (NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1) continuation;
            int i = newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.label = i - Integer.MIN_VALUE;
            } else {
                newDeviceFragment$getUserDeviceListByType$1$onSuccess$1 = new NewDeviceFragment$getUserDeviceListByType$1$onSuccess$1(this, continuation);
            }
        }
        Object obj = newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            gp4.b(this.a.TAG, this.a.hashCode() + " user device list is empty");
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        vn0 result = assembleQueryResultWrapper.getResult();
        List<kxl> listA = result.a();
        List<UserDeviceInfo> listB = result.b();
        h3o h3oVar = assembleQueryResultWrapper.c() ? h3o.a.c : h3o.c.c;
        if (listB.isEmpty()) {
            CoroutineContext coroutineContextF = fw8.a.f();
            NewDeviceFragment$getUserDeviceListByType$1$onSuccess$2 newDeviceFragment$getUserDeviceListByType$1$onSuccess$2 = new NewDeviceFragment$getUserDeviceListByType$1$onSuccess$2(this.a, h3oVar, null);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$0 = SpillingKt.nullOutSpilledVariable(assembleQueryResultWrapper);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$1 = SpillingKt.nullOutSpilledVariable(result);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$2 = SpillingKt.nullOutSpilledVariable(listA);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$3 = SpillingKt.nullOutSpilledVariable(listB);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$4 = SpillingKt.nullOutSpilledVariable(h3oVar);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.label = 1;
        } else {
            gp4.a(this.a.TAG, "requestDeviceList supportModes:" + listA);
            NewDeviceFragment newDeviceFragment = this.a;
            Intrinsics.checkNotNull(listB);
            Intrinsics.checkNotNull(listA);
            newDeviceFragment.b1(listB, listA, h3oVar);
            gp4.a(this.a.TAG, this.a.hashCode() + " type:" + assembleQueryResultWrapper.getResultType() + " update device list" + listB);
            CoroutineContext coroutineContextF2 = fw8.a.f();
            NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3 newDeviceFragment$getUserDeviceListByType$1$onSuccess$3 = new NewDeviceFragment$getUserDeviceListByType$1$onSuccess$3(this.a, listB, listA, null);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$0 = SpillingKt.nullOutSpilledVariable(assembleQueryResultWrapper);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$1 = SpillingKt.nullOutSpilledVariable(result);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$2 = SpillingKt.nullOutSpilledVariable(listA);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$3 = SpillingKt.nullOutSpilledVariable(listB);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.L$4 = SpillingKt.nullOutSpilledVariable(h3oVar);
            newDeviceFragment$getUserDeviceListByType$1$onSuccess$1.label = 2;
        }
        return coroutine_suspended;
    }

    @Override // com.heytap.health.device.tab.utils.RequestDeviceListHelper.b
    public void c() {
    }

    @Override // com.heytap.health.device.tab.utils.RequestDeviceListHelper.b
    public void onStart() {
    }
}
