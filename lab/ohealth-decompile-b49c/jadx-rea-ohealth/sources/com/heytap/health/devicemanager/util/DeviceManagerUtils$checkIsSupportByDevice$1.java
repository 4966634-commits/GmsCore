package com.heytap.health.devicemanager.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.api.WatchPairService;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.DeviceTypeChoiceBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.DeviceManagerUtils$checkIsSupportByDevice$1;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jk3;
import com.oplus.aiunit.vision.kk3;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.qz5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vv4;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "Lkotlin/Result;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.util.DeviceManagerUtils$checkIsSupportByDevice$1", f = "DeviceManagerUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DeviceManagerUtils$checkIsSupportByDevice$1 extends SuspendLambda implements Function2<Function1<? super Result<? extends Boolean>, ? extends Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<DeviceModel, Boolean> $block;
    /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/heytap/health/devicemanager/util/DeviceManagerUtils$checkIsSupportByDevice$1$a", "Lcom/oplus/aiunit/vision/vv4;", "Lcom/heytap/health/devicemanager/processor/bean/DeviceTypeChoiceBean;", "", "result", "", "b", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends vv4<DeviceTypeChoiceBean> {
        public final /* synthetic */ Function1<Result<Boolean>, Unit> a;
        public final /* synthetic */ Function1<DeviceModel, Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Result<Boolean>, Unit> function1, Function1<? super DeviceModel, Boolean> function12) {
            this.a = function1;
            this.b = function12;
        }

        public static final boolean e(Function1 function1, DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return ((Boolean) function1.invoke(applyMode)).booleanValue();
        }

        public static final String f(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.getModel();
        }

        @Override // com.oplus.aiunit.vision.vv4
        public void a() {
            super.a();
            gp4.b(qz5.TAG, "checkSupportDevice requestDeviceTypeDatas onFail");
            Function1<Result<Boolean>, Unit> function1 = this.a;
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
        }

        @Override // com.oplus.aiunit.vision.vv4
        public void b(List<DeviceTypeChoiceBean> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            super.b(result);
            Iterator<DeviceTypeChoiceBean> it = result.iterator();
            while (it.hasNext()) {
                String title = it.next().getTitle();
                Intrinsics.checkNotNull(title);
                String upperCase = title.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, "OPPO BAND")) {
                    title = "OPPO BAND";
                }
                kk3 kk3VarA = ur5.a(title + " 0000");
                final Function1<DeviceModel, Boolean> function1 = this.b;
                if (((Boolean) kk3VarA.a(new Function1() { // from class: com.oplus.aiunit.vision.oz5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DeviceManagerUtils$checkIsSupportByDevice$1.a.e(function1, (DeviceModel) obj));
                    }
                })).booleanValue()) {
                    gp4.d(qz5.TAG, "checkIsSupportByDevice cloud find " + kk3VarA.a(new Function1() { // from class: com.oplus.aiunit.vision.pz5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceManagerUtils$checkIsSupportByDevice$1.a.f((DeviceModel) obj);
                        }
                    }));
                    Function1<Result<Boolean>, Unit> function12 = this.a;
                    Result.Companion companion = Result.INSTANCE;
                    function12.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.TRUE)));
                    return;
                }
            }
            Function1<Result<Boolean>, Unit> function13 = this.a;
            Result.Companion companion2 = Result.INSTANCE;
            function13.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boolean.FALSE)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeviceManagerUtils$checkIsSupportByDevice$1(Function1<? super DeviceModel, Boolean> function1, Continuation<? super DeviceManagerUtils$checkIsSupportByDevice$1> continuation) {
        super(2, continuation);
        this.$block = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(Function1 function1, uv5 uv5Var) {
        return ((Boolean) function1.invoke(uv5Var)).booleanValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeviceManagerUtils$checkIsSupportByDevice$1 deviceManagerUtils$checkIsSupportByDevice$1 = new DeviceManagerUtils$checkIsSupportByDevice$1(this.$block, continuation);
        deviceManagerUtils$checkIsSupportByDevice$1.L$0 = obj;
        return deviceManagerUtils$checkIsSupportByDevice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Function1<? super Result<? extends Boolean>, ? extends Unit> function1, Continuation<? super Unit> continuation) {
        return invoke2((Function1<? super Result<Boolean>, Unit>) function1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1 = (Function1) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Iterator<UserDeviceInfo> it = lo4.managerApi.getBoundDeviceInfos().iterator();
        while (it.hasNext()) {
            jk3 jk3VarB = ur5.b(it.next());
            final Function1<DeviceModel, Boolean> function12 = this.$block;
            if (((Boolean) jk3VarB.a(new Function1() { // from class: com.heytap.health.devicemanager.util.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(DeviceManagerUtils$checkIsSupportByDevice$1.invokeSuspend$lambda$0(function12, (uv5) obj2));
                }
            })).booleanValue()) {
                gp4.d(qz5.TAG, "checkIsSupportByDevice find " + jk3VarB.a(new Function1() { // from class: com.heytap.health.devicemanager.util.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((uv5) obj2).getModel();
                    }
                }));
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boxing.boxBoolean(true))));
                return Unit.INSTANCE;
            }
        }
        Object objNavigation = u1.c().a("/watch/WatchPairServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.WatchPairService");
        ((WatchPairService) objNavigation).j(new a(function1, this.$block));
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Function1<? super Result<Boolean>, Unit> function1, Continuation<? super Unit> continuation) {
        return ((DeviceManagerUtils$checkIsSupportByDevice$1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
