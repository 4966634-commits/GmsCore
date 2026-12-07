package com.heytap.health.devicemanager.processor;

import com.heytap.health.devicemanager.processor.CloudDeviceProcessor;
import com.heytap.health.devicemanager.processor.bean.DeviceNameRsp;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lq4;
import com.oplus.aiunit.vision.n06;
import com.oplus.aiunit.vision.o06;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.processor.CloudDeviceProcessor$getDeviceNameByType$2", f = "CloudDeviceProcessor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {95, 106}, m = "invokeSuspend", n = {"$this$launch", "name", "$this$invokeSuspend_u24lambda_u240", "req", "$i$a$-runCatching-CloudDeviceProcessor$getDeviceNameByType$2$name$1", "$this$launch", "name", "mutableMapOf", "$i$a$-runCatching-CloudDeviceProcessor$getDeviceNameByType$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class CloudDeviceProcessor$getDeviceNameByType$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CloudDeviceProcessor.a<String> $callback;
    final /* synthetic */ String $deviceType;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.devicemanager.processor.CloudDeviceProcessor$getDeviceNameByType$2$3", f = "CloudDeviceProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.devicemanager.processor.CloudDeviceProcessor$getDeviceNameByType$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudDeviceProcessor.a<String> $callback;
        final /* synthetic */ Ref.ObjectRef<String> $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(CloudDeviceProcessor.a<String> aVar, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$callback = aVar;
            this.$name = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$callback, this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudDeviceProcessor.a<String> aVar = this.$callback;
            String element = this.$name.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            aVar.a(element);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudDeviceProcessor$getDeviceNameByType$2(String str, CloudDeviceProcessor.a<String> aVar, Continuation<? super CloudDeviceProcessor$getDeviceNameByType$2> continuation) {
        super(2, continuation);
        this.$deviceType = str;
        this.$callback = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloudDeviceProcessor$getDeviceNameByType$2 cloudDeviceProcessor$getDeviceNameByType$2 = new CloudDeviceProcessor$getDeviceNameByType$2(this.$deviceType, this.$callback, continuation);
        cloudDeviceProcessor$getDeviceNameByType$2.L$0 = obj;
        return cloudDeviceProcessor$getDeviceNameByType$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        T element;
        Throwable th;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Object objM4889constructorimpl2;
        Throwable thM4892exceptionOrNullimpl2;
        T t;
        String deviceType;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = "";
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            String str2 = this.$deviceType;
            try {
                Result.Companion companion = Result.INSTANCE;
                n06 n06Var = new n06();
                n06Var.a(str2);
                n06Var.b(1);
                lq4 lq4Var = (lq4) k3h.c(lq4.class);
                this.L$0 = coroutineScope;
                this.L$1 = objectRef5;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$3 = SpillingKt.nullOutSpilledVariable(n06Var);
                this.L$4 = objectRef5;
                this.I$0 = 0;
                this.label = 1;
                Object objB = lq4Var.b(n06Var, this);
                if (objB != coroutine_suspended) {
                    objectRef = objectRef5;
                    objectRef2 = objectRef;
                    obj = objB;
                }
            } catch (Throwable th2) {
                th = th2;
                objectRef = objectRef5;
                objectRef2 = objectRef;
                Throwable th3 = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
                String str3 = this.$deviceType;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                T t2 = objM4889constructorimpl;
                if (thM4892exceptionOrNullimpl != null) {
                }
                objectRef.element = t2;
                element = objectRef2.element;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (((CharSequence) element).length() == 0) {
                }
                gp4.a("CloudDeviceProcessor", "queryDeviceNameByType " + this.$deviceType + "->" + objectRef2.element);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, objectRef2, null), 2, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef3 = (Ref.ObjectRef) this.L$3;
            objectRef4 = (Ref.ObjectRef) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                deviceType = ((DeviceNameRsp) ((BaseResponse) obj).getBody()).getDeviceType();
                if (deviceType == null) {
                    deviceType = "";
                }
                objM4889constructorimpl2 = Result.m4889constructorimpl(deviceType);
            } catch (Throwable th4) {
                th = th4;
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                objectRef2 = objectRef4;
                String str4 = this.$deviceType;
                thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                if (thM4892exceptionOrNullimpl2 != null) {
                }
                objectRef3.element = t;
                gp4.a("CloudDeviceProcessor", "queryDeviceNameByType " + this.$deviceType + "->" + objectRef2.element);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, objectRef2, null), 2, null);
                return Unit.INSTANCE;
            }
            objectRef2 = objectRef4;
            String str42 = this.$deviceType;
            thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
            if (thM4892exceptionOrNullimpl2 != null) {
                t = objM4889constructorimpl2;
            } else {
                gp4.b("CloudDeviceProcessor", "queryDeviceNameByType fail " + thM4892exceptionOrNullimpl2.getMessage() + ",deviceType:" + str42);
                t = str;
            }
            objectRef3.element = t;
            gp4.a("CloudDeviceProcessor", "queryDeviceNameByType " + this.$deviceType + "->" + objectRef2.element);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, objectRef2, null), 2, null);
            return Unit.INSTANCE;
        }
        objectRef = (Ref.ObjectRef) this.L$4;
        objectRef2 = (Ref.ObjectRef) this.L$1;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th5) {
            th = th5;
            Throwable th32 = th;
            Result.Companion companion22 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th32));
            String str32 = this.$deviceType;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            T t22 = objM4889constructorimpl;
            if (thM4892exceptionOrNullimpl != null) {
            }
            objectRef.element = t22;
            element = objectRef2.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            if (((CharSequence) element).length() == 0) {
            }
            gp4.a("CloudDeviceProcessor", "queryDeviceNameByType " + this.$deviceType + "->" + objectRef2.element);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, objectRef2, null), 2, null);
            return Unit.INSTANCE;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(((o06) ((BaseResponse) obj).getBody()).a());
        String str322 = this.$deviceType;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        T t222 = objM4889constructorimpl;
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("CloudDeviceProcessor", "queryDeviceDetail fail " + thM4892exceptionOrNullimpl.getMessage() + ",deviceType:" + str322);
            t222 = "";
        }
        objectRef.element = t222;
        element = objectRef2.element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        if (((CharSequence) element).length() == 0) {
            String str5 = this.$deviceType;
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("deviceType", str5);
                lq4 lq4Var2 = (lq4) k3h.c(lq4.class);
                this.L$0 = coroutineScope;
                this.L$1 = objectRef2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
                this.L$3 = objectRef2;
                this.L$4 = null;
                this.I$0 = 0;
                this.label = 2;
                obj = lq4Var2.a(linkedHashMap, this);
            } catch (Throwable th6) {
                th = th6;
                objectRef3 = objectRef2;
                objectRef4 = objectRef3;
                Result.Companion companion32 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                objectRef2 = objectRef4;
                String str422 = this.$deviceType;
                thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                if (thM4892exceptionOrNullimpl2 != null) {
                }
                objectRef3.element = t;
                gp4.a("CloudDeviceProcessor", "queryDeviceNameByType " + this.$deviceType + "->" + objectRef2.element);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, objectRef2, null), 2, null);
                return Unit.INSTANCE;
            }
            if (obj != coroutine_suspended) {
                objectRef3 = objectRef2;
                objectRef4 = objectRef3;
                deviceType = ((DeviceNameRsp) ((BaseResponse) obj).getBody()).getDeviceType();
                if (deviceType == null) {
                }
                objM4889constructorimpl2 = Result.m4889constructorimpl(deviceType);
                objectRef2 = objectRef4;
                String str4222 = this.$deviceType;
                thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
                if (thM4892exceptionOrNullimpl2 != null) {
                }
                objectRef3.element = t;
            }
            return coroutine_suspended;
        }
        gp4.a("CloudDeviceProcessor", "queryDeviceNameByType " + this.$deviceType + "->" + objectRef2.element);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass3(this.$callback, objectRef2, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CloudDeviceProcessor$getDeviceNameByType$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
