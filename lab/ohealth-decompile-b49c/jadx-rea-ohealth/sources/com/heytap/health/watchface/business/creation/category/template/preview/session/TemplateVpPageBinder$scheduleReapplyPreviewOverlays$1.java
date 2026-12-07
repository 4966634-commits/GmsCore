package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1", f = "TemplateVpPageBinder.kt", i = {0, 0, 1, 1, 1}, l = {3054, 2000}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1"}, s = {"L$0", "I$1", "L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,3048:1\n116#2,11:3049\n*S KotlinDebug\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1\n*L\n1999#1:3049,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ TemplatePreviewFrame $overlayFrame;
    final /* synthetic */ boolean $preserveMultiSlotOverlays;
    final /* synthetic */ String $reason;
    final /* synthetic */ VpOverlayRefreshPlan $refreshPlan;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1(TemplateVpPageBinder templateVpPageBinder, int i, TemplatePreviewFrame templatePreviewFrame, String str, boolean z, VpOverlayRefreshPlan vpOverlayRefreshPlan, Continuation<? super TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$generation = i;
        this.$overlayFrame = templatePreviewFrame;
        this.$reason = str;
        this.$preserveMultiSlotOverlays = z;
        this.$refreshPlan = vpOverlayRefreshPlan;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1(this.this$0, this.$generation, this.$overlayFrame, this.$reason, this.$preserveMultiSlotOverlays, this.$refreshPlan, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        int i;
        TemplatePreviewFrame templatePreviewFrame;
        String str;
        TemplateVpPageBinder templateVpPageBinder;
        int i2;
        VpOverlayRefreshPlan vpOverlayRefreshPlan;
        boolean z;
        int i3;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.this$0.overlayReapplyMutex;
                i = this.$generation;
                TemplateVpPageBinder templateVpPageBinder2 = this.this$0;
                templatePreviewFrame = this.$overlayFrame;
                String str2 = this.$reason;
                boolean z2 = this.$preserveMultiSlotOverlays;
                VpOverlayRefreshPlan vpOverlayRefreshPlan2 = this.$refreshPlan;
                this.L$0 = mutex;
                this.L$1 = templateVpPageBinder2;
                this.L$2 = templatePreviewFrame;
                this.L$3 = str2;
                this.L$4 = vpOverlayRefreshPlan2;
                this.I$0 = i;
                this.Z$0 = z2;
                this.I$1 = 0;
                this.label = 1;
                if (mutex.lock(null, this) != coroutine_suspended) {
                    str = str2;
                    templateVpPageBinder = templateVpPageBinder2;
                    i2 = 0;
                    vpOverlayRefreshPlan = vpOverlayRefreshPlan2;
                    z = z2;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            int i5 = this.I$1;
            boolean z3 = this.Z$0;
            i = this.I$0;
            VpOverlayRefreshPlan vpOverlayRefreshPlan3 = (VpOverlayRefreshPlan) this.L$4;
            String str3 = (String) this.L$3;
            templatePreviewFrame = (TemplatePreviewFrame) this.L$2;
            TemplateVpPageBinder templateVpPageBinder3 = (TemplateVpPageBinder) this.L$1;
            Mutex mutex3 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i5;
            mutex = mutex3;
            z = z3;
            str = str3;
            templateVpPageBinder = templateVpPageBinder3;
            vpOverlayRefreshPlan = vpOverlayRefreshPlan3;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1 = new TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1(i3, templateVpPageBinder, templatePreviewFrame, str, z, vpOverlayRefreshPlan, null);
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.I$0 = i2;
            this.I$1 = 0;
            this.label = 2;
            if (BuildersKt.withContext(main, templateVpPageBinder$scheduleReapplyPreviewOverlays$1$1$1, this) != coroutine_suspended) {
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
        i3 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$scheduleReapplyPreviewOverlays$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
