package com.heytap.health.devicemanager.client.impl.multiple;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.call.CallException;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.client.impl.multiple.DMCallMulitipleImpl;
import com.oplus.aiunit.vision.a5c;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.eo2;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.hz6;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pn4;
import com.oplus.aiunit.vision.tn4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.yc9;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJB\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013JG\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMCallMulitipleImpl;", "Lcom/oplus/aiunit/vision/pn4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tq5;", "role", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "request", "Lcom/oplus/aiunit/vision/kq4;", "rspType", "", "timeOut", "", "retry", "k", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", IDeviceEvent.FLAG_MAC, "d", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/kp4;", "rspCallback", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kp4;Lcom/oplus/aiunit/vision/kq4;JI)V", "e", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/kq4;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "b", "(Ljava/lang/Throwable;)Lcom/heytap/health/devicemanager/client/call/DMCallException;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DMCallMulitipleImpl implements pn4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DMCallMulitipleImpl";

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMCallMulitipleImpl$a;", "Lcom/oplus/aiunit/vision/a5c;", "Lcom/oplus/aiunit/vision/kp4;", "callback", "<init>", "(Lcom/heytap/health/devicemanager/client/impl/multiple/DMCallMulitipleImpl;Lcom/oplus/aiunit/vision/kp4;)V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/connect/rawapi/call/CallException;", "throwable", "b", "(Lcom/heytap/health/connect/rawapi/call/CallException;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/oplus/aiunit/vision/kp4;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a implements a5c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final kp4 callback;
        public final /* synthetic */ DMCallMulitipleImpl b;

        public a(@NotNull DMCallMulitipleImpl dMCallMulitipleImpl, kp4 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.b = dMCallMulitipleImpl;
            this.callback = callback;
        }

        public static final Unit e(a aVar, DMCallMulitipleImpl dMCallMulitipleImpl, CallException callException) {
            aVar.callback.b(dMCallMulitipleImpl.b(callException));
            return Unit.INSTANCE;
        }

        public static final Unit f(a aVar, String str, MessageEvent messageEvent) {
            aVar.callback.a(str, messageEvent);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void a(@NotNull final String mac, @NotNull final MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            kn4.a("mess callbakc onSuccess", this.callback, new Function0() { // from class: com.oplus.aiunit.vision.qn4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMCallMulitipleImpl.a.f(this.i, mac, response);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void b(@NotNull final CallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            kp4 kp4Var = this.callback;
            final DMCallMulitipleImpl dMCallMulitipleImpl = this.b;
            kn4.a("mess callbakc onError", kp4Var, new Function0() { // from class: com.oplus.aiunit.vision.rn4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMCallMulitipleImpl.a.e(this.i, dMCallMulitipleImpl, throwable);
                }
            });
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.multiple.DMCallMulitipleImpl.MessageCallbackWrapper");
            return Intrinsics.areEqual(this.callback, ((a) other).callback);
        }

        public int hashCode() {
            return this.callback.hashCode();
        }
    }

    public final DMCallException b(Throwable th) {
        tn4 tn4Var;
        if (!(th instanceof CallException)) {
            return new DMCallException(tn4.b.b, th.getMessage());
        }
        hz6 errorCode = ((CallException) th).getErrorCode();
        if (Intrinsics.areEqual(errorCode, hz6.a.b)) {
            tn4Var = tn4.a.b;
        } else if (Intrinsics.areEqual(errorCode, hz6.c.b)) {
            tn4Var = tn4.c.b;
        } else {
            if (!Intrinsics.areEqual(errorCode, hz6.b.b)) {
                throw new NoWhenBranchMatchedException();
            }
            tn4Var = tn4.b.b;
        }
        return new DMCallException(tn4Var, th.getMessage());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.oplus.aiunit.vision.pn4
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(@NotNull tq5 tq5Var, @NotNull String str, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws DMCallException {
        DMCallMulitipleImpl$sendMessageWithCoroutine$2 dMCallMulitipleImpl$sendMessageWithCoroutine$2;
        Object objM4889constructorimpl;
        if (continuation instanceof DMCallMulitipleImpl$sendMessageWithCoroutine$2) {
            dMCallMulitipleImpl$sendMessageWithCoroutine$2 = (DMCallMulitipleImpl$sendMessageWithCoroutine$2) continuation;
            int i2 = dMCallMulitipleImpl$sendMessageWithCoroutine$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dMCallMulitipleImpl$sendMessageWithCoroutine$2.label = i2 - Integer.MIN_VALUE;
            } else {
                dMCallMulitipleImpl$sendMessageWithCoroutine$2 = new DMCallMulitipleImpl$sendMessageWithCoroutine$2(this, continuation);
            }
        }
        DMCallMulitipleImpl$sendMessageWithCoroutine$2 dMCallMulitipleImpl$sendMessageWithCoroutine$22 = dMCallMulitipleImpl$sendMessageWithCoroutine$2;
        Object objG = dMCallMulitipleImpl$sendMessageWithCoroutine$22.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dMCallMulitipleImpl$sendMessageWithCoroutine$22.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objG);
                tq5.c cVarC = lo4.managerApi.c(str);
                if (!tq5Var.b(cVarC)) {
                    gp4.b(this.TAG, "sendMessageWithCoroutine fail,deviceRole:" + cVarC + ",sendRole:" + tq5Var + "(" + d7b.a(str) + "),message:" + messageEvent);
                    return null;
                }
                Result.Companion companion = Result.INSTANCE;
                eo2 eo2Var = yc9.CallApi;
                h2h h2hVarA = kq4Var.a();
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.L$0 = SpillingKt.nullOutSpilledVariable(tq5Var);
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.L$1 = SpillingKt.nullOutSpilledVariable(str);
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.L$2 = SpillingKt.nullOutSpilledVariable(messageEvent);
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.L$3 = SpillingKt.nullOutSpilledVariable(kq4Var);
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.L$4 = SpillingKt.nullOutSpilledVariable(cVarC);
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.J$0 = j;
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.I$0 = i;
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.I$1 = 0;
                dMCallMulitipleImpl$sendMessageWithCoroutine$22.label = 1;
                objG = eo2Var.g(str, messageEvent, h2hVarA, j, i, dMCallMulitipleImpl$sendMessageWithCoroutine$22);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            objM4889constructorimpl = Result.m4889constructorimpl((MessageEvent) objG);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return (MessageEvent) objM4889constructorimpl;
        }
        throw b(thM4892exceptionOrNullimpl);
    }

    @Override // com.oplus.aiunit.vision.pn4
    @Nullable
    public MessageEvent e(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent request, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        tq5.c cVarC = lo4.managerApi.c(mac);
        if (role.b(cVarC)) {
            return yc9.CallApi.b(mac, request, rspType.a(), timeOut, retry);
        }
        gp4.b(this.TAG, "sendMessageWithThreadBlock fail,deviceRole:" + cVarC + ",sendRole:" + role + "(" + d7b.a(mac) + "),message:" + request);
        return null;
    }

    @Override // com.oplus.aiunit.vision.pn4
    public void i(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        tq5.c cVarC = lo4.managerApi.c(mac);
        if (role.b(cVarC)) {
            yc9.CallApi.d(mac, request, new a(this, rspCallback), rspType.a(), timeOut, retry);
            return;
        }
        gp4.b(this.TAG, "sendMessageWithCallback fail,deviceRole:" + cVarC + ",sendRole:" + role + "(" + d7b.a(mac) + "),message:" + request);
    }

    @Override // com.oplus.aiunit.vision.pn4
    @Nullable
    public Object k(@NotNull tq5 tq5Var, @NotNull MessageEvent messageEvent, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) {
        return d(tq5Var, lo4.managerApi.p(tq5.a.c), messageEvent, kq4Var, j, i, continuation);
    }

    @Override // com.oplus.aiunit.vision.pn4
    public void l(@NotNull tq5 role, @NotNull MessageEvent request, @NotNull kp4 rspCallback, @NotNull kq4 rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        i(role, lo4.managerApi.p(tq5.a.c), request, rspCallback, rspType, timeOut, retry);
    }
}
