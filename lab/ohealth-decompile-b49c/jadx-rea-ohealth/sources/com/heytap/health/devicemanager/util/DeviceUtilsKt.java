package com.heytap.health.devicemanager.util;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.oplus.aiunit.vision.em0;
import com.oplus.aiunit.vision.fm0;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pn4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a6\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\b\u0004H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\u0003*\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001aX\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"R", "Lcom/oplus/aiunit/vision/em0;", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/uv5;", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Lcom/oplus/aiunit/vision/em0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/fm0;", "Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/fm0;)Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/em0;)Lcom/oplus/aiunit/vision/uv5;", "", IDeviceEvent.FLAG_MAC, "c", "(Ljava/lang/String;)Ljava/lang/String;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "parse", "Lcom/oplus/aiunit/vision/kq4;", "rspType", "", "timeOut", "", "retry", "d", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/kq4;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventTag", "device_manager_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceUtilsKt {
    public static final <R> R b(@NotNull em0 em0Var, @NotNull Function1<? super uv5, ? extends R> block) {
        Intrinsics.checkNotNullParameter(em0Var, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (em0Var instanceof uv5) {
            return block.invoke(em0Var);
        }
        throw new RuntimeException(em0Var + " not is " + uv5.class.getCanonicalName());
    }

    @NotNull
    public static final String c(@Nullable String str) {
        if (str == null || str.length() == 0 || str.length() < 5) {
            return "";
        }
        String strSubstring = str.substring(str.length() - 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.replace$default(strSubstring, ":", "", false, 4, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object d(@NotNull String str, @NotNull final MessageEvent messageEvent, @NotNull Function1<? super byte[], ? extends T> function1, @NotNull kq4 kq4Var, long j, int i, @NotNull Continuation<? super T> continuation) throws IllegalStateException {
        DeviceUtilsKt$sendMessageWithCoroutine$1 deviceUtilsKt$sendMessageWithCoroutine$1;
        Exception exc;
        Lazy lazy;
        if (continuation instanceof DeviceUtilsKt$sendMessageWithCoroutine$1) {
            deviceUtilsKt$sendMessageWithCoroutine$1 = (DeviceUtilsKt$sendMessageWithCoroutine$1) continuation;
            int i2 = deviceUtilsKt$sendMessageWithCoroutine$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deviceUtilsKt$sendMessageWithCoroutine$1.label = i2 - Integer.MIN_VALUE;
            } else {
                deviceUtilsKt$sendMessageWithCoroutine$1 = new DeviceUtilsKt$sendMessageWithCoroutine$1(continuation);
            }
        }
        DeviceUtilsKt$sendMessageWithCoroutine$1 deviceUtilsKt$sendMessageWithCoroutine$12 = deviceUtilsKt$sendMessageWithCoroutine$1;
        Object objD = deviceUtilsKt$sendMessageWithCoroutine$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = deviceUtilsKt$sendMessageWithCoroutine$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.i66
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DeviceUtilsKt.f(messageEvent);
                }
            });
            try {
                pn4 pn4Var = lo4.deviceMultiple.callApi;
                tq5.a aVar = tq5.a.c;
                deviceUtilsKt$sendMessageWithCoroutine$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                deviceUtilsKt$sendMessageWithCoroutine$12.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent);
                deviceUtilsKt$sendMessageWithCoroutine$12.L$2 = function1;
                deviceUtilsKt$sendMessageWithCoroutine$12.L$3 = SpillingKt.nullOutSpilledVariable(kq4Var);
                deviceUtilsKt$sendMessageWithCoroutine$12.L$4 = lazy2;
                deviceUtilsKt$sendMessageWithCoroutine$12.J$0 = j;
                deviceUtilsKt$sendMessageWithCoroutine$12.I$0 = i;
                deviceUtilsKt$sendMessageWithCoroutine$12.label = 1;
                objD = pn4Var.d(aVar, str, messageEvent, kq4Var, j, i, deviceUtilsKt$sendMessageWithCoroutine$12);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lazy = lazy2;
            } catch (Exception e) {
                exc = e;
                lazy = lazy2;
                throw new IllegalStateException(g(lazy) + " send message error:" + exc.getMessage());
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lazy = (Lazy) deviceUtilsKt$sendMessageWithCoroutine$12.L$4;
            function1 = (Function1) deviceUtilsKt$sendMessageWithCoroutine$12.L$2;
            try {
                ResultKt.throwOnFailure(objD);
            } catch (Exception e2) {
                exc = e2;
                throw new IllegalStateException(g(lazy) + " send message error:" + exc.getMessage());
            }
        }
        MessageEvent messageEvent2 = (MessageEvent) objD;
        if (messageEvent2 == null) {
            throw new IllegalStateException(g(lazy) + " rsp is null");
        }
        try {
            Object data = messageEvent2.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            T tInvoke = function1.invoke(data);
            if (tInvoke != null) {
                return tInvoke;
            }
            throw new IllegalStateException(g(lazy) + " parseFrom is null");
        } catch (InvalidProtocolBufferException e3) {
            throw new IllegalStateException(g(lazy) + " rsp parse error:" + e3.getMessage());
        }
    }

    public static /* synthetic */ Object e(String str, MessageEvent messageEvent, Function1 function1, kq4 kq4Var, long j, int i, Continuation continuation, int i2, Object obj) throws IllegalStateException {
        if ((i2 & 8) != 0) {
            kq4Var = kq4.c.a;
        }
        kq4 kq4Var2 = kq4Var;
        if ((i2 & 16) != 0) {
            j = 5000;
        }
        long j2 = j;
        if ((i2 & 32) != 0) {
            i = 0;
        }
        return d(str, messageEvent, function1, kq4Var2, j2, i, continuation);
    }

    public static final String f(MessageEvent messageEvent) {
        return "sid:" + messageEvent.getServiceId() + " cid:" + messageEvent.getCommandId();
    }

    public static final String g(Lazy<String> lazy) {
        return lazy.getValue();
    }

    @NotNull
    public static final uv5 h(@NotNull em0 em0Var) {
        Intrinsics.checkNotNullParameter(em0Var, "<this>");
        if (em0Var instanceof uv5) {
            return (uv5) em0Var;
        }
        throw new RuntimeException(em0Var + " not is " + uv5.class.getCanonicalName());
    }

    @NotNull
    public static final DeviceModel i(@NotNull fm0 fm0Var) {
        Intrinsics.checkNotNullParameter(fm0Var, "<this>");
        if (fm0Var instanceof DeviceModel) {
            return (DeviceModel) fm0Var;
        }
        throw new RuntimeException(fm0Var + " not is " + DeviceModel.class.getCanonicalName());
    }
}
