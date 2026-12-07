package com.heytap.device.data.sporthealth.receive;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.ECGMsgProcessor$splitPicAndSendDevice$2$1", f = "ECGMsgProcessor.kt", i = {0, 0, 0, 0, 0, 0}, l = {313}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "splitECGPic", "$i$f$forEach", "$i$a$-forEach-ECGMsgProcessor$splitPicAndSendDevice$2$1$1"}, s = {"L$0", "L$4", "L$5", "L$6", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nECGMsgProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ECGMsgProcessor.kt\ncom/heytap/device/data/sporthealth/receive/ECGMsgProcessor$splitPicAndSendDevice$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,373:1\n1869#2,2:374\n*S KotlinDebug\n*F\n+ 1 ECGMsgProcessor.kt\ncom/heytap/device/data/sporthealth/receive/ECGMsgProcessor$splitPicAndSendDevice$2$1\n*L\n311#1:374,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ECGMsgProcessor$splitPicAndSendDevice$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $ecgPicList;
    final /* synthetic */ String $fileName;
    final /* synthetic */ Ref.BooleanRef $sendResult;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ECGMsgProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGMsgProcessor$splitPicAndSendDevice$2$1(List<String> list, Ref.BooleanRef booleanRef, ECGMsgProcessor eCGMsgProcessor, String str, Continuation<? super ECGMsgProcessor$splitPicAndSendDevice$2$1> continuation) {
        super(2, continuation);
        this.$ecgPicList = list;
        this.$sendResult = booleanRef;
        this.this$0 = eCGMsgProcessor;
        this.$fileName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECGMsgProcessor$splitPicAndSendDevice$2$1(this.$ecgPicList, this.$sendResult, this.this$0, this.$fileName, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0081 -> B:14:0x0084). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Iterator it;
        Iterable iterable;
        ECGMsgProcessor eCGMsgProcessor;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> list = this.$ecgPicList;
            ECGMsgProcessor eCGMsgProcessor2 = this.this$0;
            booleanRef = this.$sendResult;
            it = list.iterator();
            iterable = list;
            eCGMsgProcessor = eCGMsgProcessor2;
            i = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            it = (Iterator) this.L$3;
            booleanRef = (Ref.BooleanRef) this.L$2;
            eCGMsgProcessor = (ECGMsgProcessor) this.L$1;
            iterable = (Iterable) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                booleanRef.element = false;
            }
            if (it.hasNext()) {
                Object next = it.next();
                String str = (String) next;
                File file = new File(str);
                this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$1 = eCGMsgProcessor;
                this.L$2 = booleanRef;
                this.L$3 = it;
                this.L$4 = SpillingKt.nullOutSpilledVariable(next);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                this.L$6 = SpillingKt.nullOutSpilledVariable(file);
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 1;
                obj = eCGMsgProcessor.p(file, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) obj).booleanValue()) {
                }
                if (it.hasNext()) {
                    if (this.$sendResult.element) {
                        this.this$0.q(1, this.$fileName);
                    } else {
                        this.this$0.q(2, this.$fileName);
                    }
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ECGMsgProcessor$splitPicAndSendDevice$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
