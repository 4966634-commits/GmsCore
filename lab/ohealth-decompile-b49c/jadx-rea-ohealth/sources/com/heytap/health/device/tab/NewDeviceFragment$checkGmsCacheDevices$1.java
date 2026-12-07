package com.heytap.health.device.tab;

import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.oplus.aiunit.vision.GmsCacheDeviceWrapper;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.NewDeviceFragment$checkGmsCacheDevices$1", f = "NewDeviceFragment.kt", i = {0, 0, 0, 0, 1, 1}, l = {478, 489}, m = "invokeSuspend", n = {"pairedWatches", "resultList", "watch", "$i$a$-runCatching-NewDeviceFragment$checkGmsCacheDevices$1$1", "pairedWatches", "resultList"}, s = {"L$0", "L$1", "L$3", "I$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class NewDeviceFragment$checkGmsCacheDevices$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ NewDeviceFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device.tab.NewDeviceFragment$checkGmsCacheDevices$1$3", f = "NewDeviceFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device.tab.NewDeviceFragment$checkGmsCacheDevices$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<GmsCacheDeviceWrapper> $resultList;
        int label;
        final /* synthetic */ NewDeviceFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(List<GmsCacheDeviceWrapper> list, NewDeviceFragment newDeviceFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$resultList = list;
            this.this$0 = newDeviceFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$resultList, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$resultList.isEmpty()) {
                gp4.d(this.this$0.TAG, this.this$0.hashCode() + " checkGmsCacheDevices: filtered " + this.$resultList.size() + " WearOS4 devices");
                DeviceTabAdapterController deviceTabAdapterController = this.this$0.controller;
                if (deviceTabAdapterController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controller");
                    deviceTabAdapterController = null;
                }
                deviceTabAdapterController.p1(this.$resultList);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDeviceFragment$checkGmsCacheDevices$1(NewDeviceFragment newDeviceFragment, Continuation<? super NewDeviceFragment$checkGmsCacheDevices$1> continuation) {
        super(2, continuation);
        this.this$0 = newDeviceFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewDeviceFragment$checkGmsCacheDevices$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x011f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r1, r11) == r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00c3 -> B:26:0x00c6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List arrayList;
        Iterator<Watch> it;
        List<Watch> list;
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Watch> listP = WearOsHelper.a.p();
            List<Watch> list2 = listP;
            if (list2 == null || list2.isEmpty()) {
                gp4.d(this.this$0.TAG, this.this$0.hashCode() + " checkGmsCacheDevices: no paired watches");
                return Unit.INSTANCE;
            }
            gp4.d(this.this$0.TAG, this.this$0.hashCode() + " checkGmsCacheDevices: found " + listP.size() + " paired watches");
            arrayList = new ArrayList();
            it = listP.iterator();
            list = listP;
            if (it.hasNext()) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        it = (Iterator) this.L$2;
        arrayList = (List) this.L$1;
        list = (List) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        NewDeviceFragment newDeviceFragment = this.this$0;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(newDeviceFragment.TAG, "checkGmsCacheDevices fail: " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (it.hasNext()) {
            Watch next = it.next();
            NewDeviceFragment newDeviceFragment2 = this.this$0;
            Result.Companion companion2 = Result.INSTANCE;
            Duration.Companion companion3 = Duration.INSTANCE;
            long duration = DurationKt.toDuration(2000, DurationUnit.MILLISECONDS);
            NewDeviceFragment$checkGmsCacheDevices$1$1$1 newDeviceFragment$checkGmsCacheDevices$1$1$1 = new NewDeviceFragment$checkGmsCacheDevices$1$1$1(next, newDeviceFragment2, arrayList, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.L$1 = arrayList;
            this.L$2 = it;
            this.L$3 = SpillingKt.nullOutSpilledVariable(next);
            this.I$0 = 0;
            this.label = 1;
            if (TimeoutKt.m6362withTimeoutKLykuaI(duration, newDeviceFragment$checkGmsCacheDevices$1$1$1, this) == coroutine_suspended) {
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            NewDeviceFragment newDeviceFragment3 = this.this$0;
            Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl2 != null) {
            }
            if (it.hasNext()) {
                CoroutineContext coroutineContextF = fw8.a.f();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(arrayList, this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewDeviceFragment$checkGmsCacheDevices$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
