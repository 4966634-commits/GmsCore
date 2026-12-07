package com.heytap.health.menstrual_period.device;

import android.util.Base64;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.menstrual.data.SentCycleDataInfo;
import com.heytap.health.menstrual_period.device.a;
import com.heytap.health.protocol.familydevice.FamilyDeviceProto$SID;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleData;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.r0c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.CycleDeviceApi$sendDeviceCycleData$1", f = "CycleDeviceApi.kt", i = {1, 1, 2, 2, 2, 2, 2, 2}, l = {262, FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE, 293}, m = "invokeSuspend", n = {"defaultCycleDays", "defaultPeriodDays", "allCycle", "cycleDataBytes", "macAddress", "lastSentDataStr", "defaultCycleDays", "defaultPeriodDays"}, s = {"I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class CycleDeviceApi$sendDeviceCycleData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ CycleDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleDeviceApi$sendDeviceCycleData$1(CycleDeviceApi cycleDeviceApi, Continuation<? super CycleDeviceApi$sendDeviceCycleData$1> continuation) {
        super(2, continuation);
        this.this$0 = cycleDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleDeviceApi$sendDeviceCycleData$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
    
        if (r15.f0(r14) == r0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MenstrualCycle$CycleData.Builder builderNewBuilder;
        int i;
        int i2;
        String activeNodeId;
        String strN;
        int i3;
        int i4;
        byte[] bArr;
        String str;
        MessageEvent messageEvent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.S()) {
                CycleDeviceApi cycleDeviceApi = this.this$0;
                this.label = 1;
            } else {
                fl4.Companion companion = fl4.INSTANCE;
                int iR = companion.r();
                int iS = companion.s();
                builderNewBuilder = MenstrualCycle$CycleData.newBuilder();
                CycleDeviceApi cycleDeviceApi2 = this.this$0;
                this.L$0 = builderNewBuilder;
                this.I$0 = iR;
                this.I$1 = iS;
                this.label = 2;
                Object objW = cycleDeviceApi2.W(this);
                if (objW != coroutine_suspended) {
                    i = iS;
                    obj = objW;
                    i2 = iR;
                    MenstrualCycle$CycleData menstrualCycle$CycleDataBuild = builderNewBuilder.addAllCycleList((Iterable) obj).build();
                    byte[] byteArray = menstrualCycle$CycleDataBuild.toByteArray();
                    activeNodeId = lo4.managerApi.getActiveNodeId();
                    if (activeNodeId == null) {
                    }
                    strN = r0c.n();
                    Intrinsics.checkNotNull(strN);
                    if (strN.length() > 0) {
                    }
                    bk4.Companion companion2 = bk4.INSTANCE;
                    a.Companion companion3 = a.INSTANCE;
                    Intrinsics.checkNotNull(menstrualCycle$CycleDataBuild);
                    companion2.b("CycleDeviceApi", "sendDeviceCycleData send cycle:" + companion3.e(menstrualCycle$CycleDataBuild));
                    CycleDeviceApi cycleDeviceApi3 = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(menstrualCycle$CycleDataBuild);
                    this.L$1 = byteArray;
                    this.L$2 = activeNodeId;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(strN);
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.label = 3;
                    obj = cycleDeviceApi3.h0(130, byteArray, this);
                    if (obj != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i5 == 2) {
                i = this.I$1;
                i2 = this.I$0;
                builderNewBuilder = (MenstrualCycle$CycleData.Builder) this.L$0;
                ResultKt.throwOnFailure(obj);
                MenstrualCycle$CycleData menstrualCycle$CycleDataBuild2 = builderNewBuilder.addAllCycleList((Iterable) obj).build();
                byte[] byteArray2 = menstrualCycle$CycleDataBuild2.toByteArray();
                activeNodeId = lo4.managerApi.getActiveNodeId();
                if (activeNodeId == null) {
                    activeNodeId = "";
                }
                strN = r0c.n();
                Intrinsics.checkNotNull(strN);
                if (strN.length() > 0) {
                    try {
                        SentCycleDataInfo sentCycleDataInfo = (SentCycleDataInfo) GsonUtil.a(strN, SentCycleDataInfo.class);
                        if (sentCycleDataInfo != null && Arrays.equals(Base64.decode(sentCycleDataInfo.getCycleDataBase64(), 0), byteArray2) && Intrinsics.areEqual(sentCycleDataInfo.getMacAddress(), activeNodeId) && sentCycleDataInfo.getCycleDays() == i2 && sentCycleDataInfo.getPeriodDays() == i) {
                            f2b.o("CycleDeviceApi", "sendDeviceCycleData: data is the same as last sent (including mac, cycleDays, periodDays), skip send");
                            return Unit.INSTANCE;
                        }
                    } catch (Exception e) {
                        f2b.g("CycleDeviceApi", "sendDeviceCycleData: decode last sent data error: " + e.getMessage());
                    }
                }
                bk4.Companion companion22 = bk4.INSTANCE;
                a.Companion companion32 = a.INSTANCE;
                Intrinsics.checkNotNull(menstrualCycle$CycleDataBuild2);
                companion22.b("CycleDeviceApi", "sendDeviceCycleData send cycle:" + companion32.e(menstrualCycle$CycleDataBuild2));
                CycleDeviceApi cycleDeviceApi32 = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(menstrualCycle$CycleDataBuild2);
                this.L$1 = byteArray2;
                this.L$2 = activeNodeId;
                this.L$3 = SpillingKt.nullOutSpilledVariable(strN);
                this.I$0 = i2;
                this.I$1 = i;
                this.label = 3;
                obj = cycleDeviceApi32.h0(130, byteArray2, this);
                if (obj != coroutine_suspended) {
                    i3 = i;
                    i4 = i2;
                    bArr = byteArray2;
                    str = activeNodeId;
                    messageEvent = (MessageEvent) obj;
                    if (messageEvent != null) {
                    }
                }
                return coroutine_suspended;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.I$1;
            i4 = this.I$0;
            str = (String) this.L$2;
            bArr = (byte[]) this.L$1;
            ResultKt.throwOnFailure(obj);
            messageEvent = (MessageEvent) obj;
            if (messageEvent != null) {
                bk4.INSTANCE.b("CycleDeviceApi", "sendDeviceCycleData :" + messageEvent);
                String strEncodeToString = Base64.encodeToString(bArr, 0);
                Intrinsics.checkNotNull(strEncodeToString);
                r0c.e0(GsonUtil.e(new SentCycleDataInfo(strEncodeToString, str, i4, i3)));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CycleDeviceApi$sendDeviceCycleData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
