package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$applyVideoSaveWarmInPlace$1", f = "TemplateVpPageBinder.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {3054, 1560}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$applyVideoSaveWarmInPlace$1$1", "updatedInPlace"}, s = {"L$0", "L$1", "I$2", "L$0", "L$1", "I$1", "I$2", "Z$0"})
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$applyVideoSaveWarmInPlace$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3048:1\n116#2,8:3049\n125#2,2:3058\n1#3:3057\n*S KotlinDebug\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$applyVideoSaveWarmInPlace$1\n*L\n1532#1:3049,8\n1532#1:3058,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$applyVideoSaveWarmInPlace$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ int $mutationGen;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$applyVideoSaveWarmInPlace$1(TemplateVpPageBinder templateVpPageBinder, int i, int i2, TemplatePreviewFrame templatePreviewFrame, Continuation<? super TemplateVpPageBinder$applyVideoSaveWarmInPlace$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$mutationGen = i;
        this.$generation = i2;
        this.$frame = templatePreviewFrame;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpPageBinder$applyVideoSaveWarmInPlace$1 templateVpPageBinder$applyVideoSaveWarmInPlace$1 = new TemplateVpPageBinder$applyVideoSaveWarmInPlace$1(this.this$0, this.$mutationGen, this.$generation, this.$frame, continuation);
        templateVpPageBinder$applyVideoSaveWarmInPlace$1.L$0 = obj;
        return templateVpPageBinder$applyVideoSaveWarmInPlace$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01b7 A[Catch: all -> 0x01d7, TryCatch #3 {all -> 0x01d7, blocks: (B:69:0x01b3, B:71:0x01b7, B:74:0x01da, B:68:0x01aa, B:65:0x019a), top: B:94:0x019a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01da A[Catch: all -> 0x01d7, TRY_LEAVE, TryCatch #3 {all -> 0x01d7, blocks: (B:69:0x01b3, B:71:0x01b7, B:74:0x01da, B:68:0x01aa, B:65:0x019a), top: B:94:0x019a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ea A[DONT_GENERATE] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        TemplateVpPageBinder templateVpPageBinder;
        int i2;
        int i3;
        TemplatePreviewFrame templatePreviewFrame;
        Mutex mutex;
        TemplateVpPageBinder templateVpPageBinder2;
        Throwable th;
        Mutex mutex2;
        TemplateVpPageBinder templateVpPageBinder3;
        boolean zI1;
        Object objO;
        TemplatePreviewFrame templatePreviewFrame2;
        int i4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        try {
            try {
                if (i5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex3 = this.this$0.liveMaskMutationMutex;
                    i = this.$mutationGen;
                    templateVpPageBinder = this.this$0;
                    int i6 = this.$generation;
                    TemplatePreviewFrame templatePreviewFrame3 = this.$frame;
                    this.L$0 = coroutineScope;
                    this.L$1 = mutex3;
                    this.L$2 = templateVpPageBinder;
                    this.L$3 = templatePreviewFrame3;
                    this.I$0 = i;
                    this.I$1 = i6;
                    this.I$2 = 0;
                    this.label = 1;
                    if (mutex3.lock(null, this) != coroutine_suspended) {
                        i2 = 0;
                        i3 = i6;
                        templatePreviewFrame = templatePreviewFrame3;
                        mutex = mutex3;
                    }
                    return coroutine_suspended;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = this.I$0;
                    templatePreviewFrame2 = (TemplatePreviewFrame) this.L$3;
                    templateVpPageBinder3 = (TemplateVpPageBinder) this.L$2;
                    mutex2 = (Mutex) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objO = ((Result) obj).getValue();
                        ResultKt.throwOnFailure(objO);
                        templateVpPageBinder3.h0(templatePreviewFrame2);
                        templateVpPageBinder3.g0(templatePreviewFrame2);
                        if (i4 == templateVpPageBinder3.getBindGeneration() && templateVpPageBinder3.getActive()) {
                            templateVpPageBinder3.session.play();
                        }
                        hnp.a(templateVpPageBinder3.logTag, "vp_preview videoSave WarmInPlace commit ok page=" + templatePreviewFrame2.getPageId());
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                templateVpPageBinder3.session.z();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m4889constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (!(th instanceof CancellationException)) {
                                throw th;
                            }
                            hnp.b(templateVpPageBinder3.logTag, "vp_preview videoSave WarmInPlace mutation failed: " + th.getMessage() + " (no ColdStart bypass)");
                            mutex = mutex2;
                            Unit unit = Unit.INSTANCE;
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th4) {
                            th = th4;
                            mutex = mutex2;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    mutex = mutex2;
                    Unit unit2 = Unit.INSTANCE;
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                }
                int i7 = this.I$2;
                int i8 = this.I$1;
                i = this.I$0;
                TemplatePreviewFrame templatePreviewFrame4 = (TemplatePreviewFrame) this.L$3;
                templateVpPageBinder = (TemplateVpPageBinder) this.L$2;
                mutex = (Mutex) this.L$1;
                ResultKt.throwOnFailure(obj);
                i3 = i8;
                templatePreviewFrame = templatePreviewFrame4;
                i2 = i7;
                if (i == templateVpPageBinder2.liveMaskMutationGeneration && i3 == templateVpPageBinder2.getBindGeneration()) {
                    if (templateVpPageBinder2.session.t()) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            templateVpPageBinder2.session.z();
                            Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th5));
                        }
                    }
                    templateVpPageBinder2.session.w();
                    try {
                        zI1 = TemplateVpPageBinder.I1(templateVpPageBinder2, templatePreviewFrame, i3, null, 4, null);
                    } catch (Throwable th6) {
                        th = th6;
                        mutex2 = mutex;
                        templateVpPageBinder3 = templateVpPageBinder2;
                        Result.Companion companion5 = Result.INSTANCE;
                        templateVpPageBinder3.session.z();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        if (!(th instanceof CancellationException)) {
                        }
                    }
                    if (zI1) {
                        if (i == templateVpPageBinder2.liveMaskMutationGeneration && templateVpPageBinder2.session.t()) {
                            a aVar = templateVpPageBinder2.session;
                            this.L$0 = coroutineScope;
                            this.L$1 = mutex;
                            this.L$2 = templateVpPageBinder2;
                            this.L$3 = templatePreviewFrame;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.I$2 = 0;
                            this.Z$0 = zI1;
                            this.label = 2;
                            objO = aVar.o(this);
                            if (objO != coroutine_suspended) {
                                mutex2 = mutex;
                                templateVpPageBinder3 = templateVpPageBinder2;
                                templatePreviewFrame2 = templatePreviewFrame;
                                i4 = i3;
                                ResultKt.throwOnFailure(objO);
                                templateVpPageBinder3.h0(templatePreviewFrame2);
                                templateVpPageBinder3.g0(templatePreviewFrame2);
                                if (i4 == templateVpPageBinder3.getBindGeneration()) {
                                    templateVpPageBinder3.session.play();
                                }
                                hnp.a(templateVpPageBinder3.logTag, "vp_preview videoSave WarmInPlace commit ok page=" + templatePreviewFrame2.getPageId());
                                mutex = mutex2;
                            }
                            return coroutine_suspended;
                        }
                        hnp.a(templateVpPageBinder2.logTag, "vp_preview videoSave WarmInPlace skip commit aborted page=" + templatePreviewFrame.getPageId());
                    } else {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            templateVpPageBinder2.session.z();
                            Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th7) {
                            Result.Companion companion7 = Result.INSTANCE;
                            Result.m4889constructorimpl(ResultKt.createFailure(th7));
                        }
                        hnp.b(templateVpPageBinder2.logTag, "vp_preview videoSave WarmInPlace inplace failed page=" + templatePreviewFrame.getPageId() + " (no ColdStart bypass)");
                    }
                }
                Unit unit22 = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th8) {
                th = th8;
                mutex.unlock(null);
                throw th;
            }
            templateVpPageBinder2 = templateVpPageBinder;
        } finally {
            if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                this.this$0.liveMaskPresentationMutationInFlight = false;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$applyVideoSaveWarmInPlace$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
