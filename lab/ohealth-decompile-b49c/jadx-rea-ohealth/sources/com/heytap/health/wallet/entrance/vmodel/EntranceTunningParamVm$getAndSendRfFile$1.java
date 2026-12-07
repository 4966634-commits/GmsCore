package com.heytap.health.wallet.entrance.vmodel;

import android.net.Uri;
import com.heytap.health.wallet.healthcloud.response.RfFileDownloadRsp;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.heytap.health.wallet.utils.WalletDevInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hz5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.EntranceTunningParamVm$getAndSendRfFile$1", f = "EntranceTunningParamVm.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {140, 156}, m = "invokeSuspend", n = {"deviceInfo", "model", "deviceInfo", "model", "queryNfcFileResult", "fileUrl", "version"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes10.dex */
public final class EntranceTunningParamVm$getAndSendRfFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ EntranceTunningParamVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntranceTunningParamVm$getAndSendRfFile$1(EntranceTunningParamVm entranceTunningParamVm, Continuation<? super EntranceTunningParamVm$getAndSendRfFile$1> continuation) {
        super(2, continuation);
        this.this$0 = entranceTunningParamVm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntranceTunningParamVm$getAndSendRfFile$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0124  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String model;
        WalletDevInfo walletDevInfo;
        String str;
        Float f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.innerLoading.postValue(Boxing.boxBoolean(true));
            WalletDevInfo walletDevInfoA = hz5.b().a();
            model = walletDevInfoA.getModel();
            f2b.c("TunningParamVm", "queryRfFile model: " + model);
            this.L$0 = SpillingKt.nullOutSpilledVariable(walletDevInfoA);
            this.L$1 = SpillingKt.nullOutSpilledVariable(model);
            this.label = 1;
            Object objK = OperateCardRepositoryKt.k(model, this);
            if (objK != coroutine_suspended) {
                walletDevInfo = walletDevInfoA;
                obj = objK;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$3;
            ResultKt.throwOnFailure(obj);
            f = (Float) obj;
            f2b.c("TunningParamVm", "queryRfFile downLoadProgress = " + f);
            if (Intrinsics.areEqual(f, 100.0f)) {
                this.this$0.innerLoading.postValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            this.this$0.fileName = Uri.parse(str).getLastPathSegment();
            f2b.c("TunningParamVm", "queryRfFile fileName = " + this.this$0.fileName);
            EntranceTunningParamVm entranceTunningParamVm = this.this$0;
            entranceTunningParamVm.I(entranceTunningParamVm.fileName);
            return Unit.INSTANCE;
        }
        model = (String) this.L$1;
        walletDevInfo = (WalletDevInfo) this.L$0;
        ResultKt.throwOnFailure(obj);
        RfFileDownloadRsp rfFileDownloadRsp = (RfFileDownloadRsp) obj;
        f2b.c("TunningParamVm", "queryRfFile queryNfcFileResult: " + rfFileDownloadRsp);
        if (rfFileDownloadRsp == null) {
            f2b.c("TunningParamVm", "queryRfFile queryNfcFileResult = null");
            this.this$0.innerLoading.postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
        String fileUrl = rfFileDownloadRsp.getFileUrl();
        if (fileUrl == null || fileUrl.length() == 0) {
            f2b.c("TunningParamVm", "queryRfFile fileUrl = " + fileUrl);
            this.this$0.innerLoading.postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
        long version = rfFileDownloadRsp.getVersion();
        f2b.c("TunningParamVm", "queryRfFile version = " + version);
        this.L$0 = SpillingKt.nullOutSpilledVariable(walletDevInfo);
        this.L$1 = SpillingKt.nullOutSpilledVariable(model);
        this.L$2 = SpillingKt.nullOutSpilledVariable(rfFileDownloadRsp);
        this.L$3 = fileUrl;
        this.J$0 = version;
        this.label = 2;
        obj = OperateCardRepositoryKt.c(fileUrl, this);
        if (obj != coroutine_suspended) {
            str = fileUrl;
            f = (Float) obj;
            f2b.c("TunningParamVm", "queryRfFile downLoadProgress = " + f);
            if (Intrinsics.areEqual(f, 100.0f)) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EntranceTunningParamVm$getAndSendRfFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
