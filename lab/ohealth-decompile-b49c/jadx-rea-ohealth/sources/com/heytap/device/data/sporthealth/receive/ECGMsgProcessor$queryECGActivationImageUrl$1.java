package com.heytap.device.data.sporthealth.receive;

import com.heytap.device.data.api.ECGActivationPicUrlResponse;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jn6;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.o6b;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.ECGMsgProcessor$queryECGActivationImageUrl$1", f = "ECGMsgProcessor.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {105, 129, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE}, m = "invokeSuspend", n = {"map", "map", "response", "ecgActivationImageUrlResponse", "imageUrlMap", "downloadUrl", "extension", "fileName", "filePath", "ecgPic", "map", "response", "ecgActivationImageUrlResponse", "imageUrlMap", "downloadUrl", "extension", "fileName", "filePath", "ecgPic"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* loaded from: classes8.dex */
public final class ECGMsgProcessor$queryECGActivationImageUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ String $devicePicName;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ ECGMsgProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGMsgProcessor$queryECGActivationImageUrl$1(String str, String str2, ECGMsgProcessor eCGMsgProcessor, Continuation<? super ECGMsgProcessor$queryECGActivationImageUrl$1> continuation) {
        super(2, continuation);
        this.$code = str;
        this.$devicePicName = str2;
        this.this$0 = eCGMsgProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECGMsgProcessor$queryECGActivationImageUrl$1(this.$code, this.$devicePicName, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x01ca, code lost:
    
        if (r3.s(r4, r13, r1) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x020d, code lost:
    
        if (r1 == r0) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        Object objA;
        String strSubstring;
        ECGMsgProcessor$queryECGActivationImageUrl$1 eCGMsgProcessor$queryECGActivationImageUrl$1 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = eCGMsgProcessor$queryECGActivationImageUrl$1.label;
        try {
        } catch (Exception e) {
            f2b.o("ECGMsgProcessor", "download medal pic fail " + e.getMessage());
            eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.q(2, "");
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            map = new HashMap();
            map.put("switchType", Boxing.boxInt(99));
            jn6 jn6Var = (jn6) k3h.b(jn6.class);
            eCGMsgProcessor$queryECGActivationImageUrl$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
            eCGMsgProcessor$queryECGActivationImageUrl$1.label = 1;
            objA = jn6Var.a(map, eCGMsgProcessor$queryECGActivationImageUrl$1);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            eCGMsgProcessor$queryECGActivationImageUrl$1 = eCGMsgProcessor$queryECGActivationImageUrl$1;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        }
        map = (HashMap) eCGMsgProcessor$queryECGActivationImageUrl$1.L$0;
        ResultKt.throwOnFailure(obj);
        objA = obj;
        BaseResponse baseResponse = (BaseResponse) objA;
        if (!baseResponse.isSuccess() || baseResponse.getBody() == null) {
            f2b.g("ECGMsgProcessor", "queryECGActivationImageUrl fail :" + baseResponse);
            eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.q(2, "");
            Unit unit2 = Unit.INSTANCE;
        } else {
            Object body = baseResponse.getBody();
            Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.device.data.api.ECGActivationPicUrlResponse");
            ECGActivationPicUrlResponse eCGActivationPicUrlResponse = (ECGActivationPicUrlResponse) body;
            f2b.o("ECGMsgProcessor", "query ecg activation imageUrl = :" + GsonUtil.e(eCGActivationPicUrlResponse));
            String config = eCGActivationPicUrlResponse.getConfig();
            if (config == null || config.length() == 0) {
                eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.q(2, "");
                Unit unit3 = Unit.INSTANCE;
            } else {
                Map map2 = (Map) GsonUtil.b(eCGActivationPicUrlResponse.getConfig(), Map.class);
                if (map2.containsKey(eCGMsgProcessor$queryECGActivationImageUrl$1.$code)) {
                    String str = (String) map2.get(eCGMsgProcessor$queryECGActivationImageUrl$1.$code);
                    if (str != null) {
                        strSubstring = str.substring(StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = null;
                    }
                    String str2 = o6b.g(str) + strSubstring;
                    f2b.o("ECGMsgProcessor", "fileName = " + str2);
                    String str3 = ECGMsgProcessor.INSTANCE.a() + "/" + str2;
                    if (Intrinsics.areEqual(eCGMsgProcessor$queryECGActivationImageUrl$1.$devicePicName, str2)) {
                        f2b.o("ECGMsgProcessor", "device pic is same as mobile phone");
                        eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.q(1, str2);
                        return Unit.INSTANCE;
                    }
                    File file = new File(str3);
                    if (file.exists() && eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.k(file)) {
                        f2b.o("ECGMsgProcessor", "pic is already download send to device");
                        ECGMsgProcessor eCGMsgProcessor = eCGMsgProcessor$queryECGActivationImageUrl$1.this$0;
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$1 = SpillingKt.nullOutSpilledVariable(baseResponse);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$2 = SpillingKt.nullOutSpilledVariable(eCGActivationPicUrlResponse);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$3 = SpillingKt.nullOutSpilledVariable(map2);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$5 = SpillingKt.nullOutSpilledVariable(strSubstring);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$7 = SpillingKt.nullOutSpilledVariable(str3);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$8 = SpillingKt.nullOutSpilledVariable(file);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.label = 2;
                    } else if (str != null) {
                        ECGMsgProcessor eCGMsgProcessor2 = eCGMsgProcessor$queryECGActivationImageUrl$1.this$0;
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$1 = SpillingKt.nullOutSpilledVariable(baseResponse);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$2 = SpillingKt.nullOutSpilledVariable(eCGActivationPicUrlResponse);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$3 = SpillingKt.nullOutSpilledVariable(map2);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$4 = SpillingKt.nullOutSpilledVariable(str);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$5 = SpillingKt.nullOutSpilledVariable(strSubstring);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$7 = SpillingKt.nullOutSpilledVariable(str3);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.L$8 = SpillingKt.nullOutSpilledVariable(file);
                        eCGMsgProcessor$queryECGActivationImageUrl$1.label = 3;
                        Object objM = eCGMsgProcessor2.m(str, eCGMsgProcessor$queryECGActivationImageUrl$1);
                        eCGMsgProcessor$queryECGActivationImageUrl$1 = objM;
                    } else {
                        f2b.o("ECGMsgProcessor", "download url is null");
                        eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.q(2, "");
                        Unit unit4 = Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                eCGMsgProcessor$queryECGActivationImageUrl$1.this$0.q(2, "");
                Unit unit5 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ECGMsgProcessor$queryECGActivationImageUrl$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
