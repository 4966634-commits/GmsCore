package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$requestCompose$3", f = "TemplateEditPlaceholderController.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 139, 157}, m = "invokeSuspend", n = {"$this$launch", "ownershipTransferred", "$this$launch", "produced", "ownershipTransferred", "result", "entry", "$this$launch", "ownershipTransferred", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderController$requestCompose$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateEditPlaceholderController.PlaceholderKey $key;
    final /* synthetic */ CompletableDeferred<TemplateEditPlaceholderController.Entry> $ready;
    final /* synthetic */ TemplateEditPlaceholderComposer.Request $request;
    final /* synthetic */ long $taskGeneration;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ TemplateEditPlaceholderController this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$requestCompose$3$1", f = "TemplateEditPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$requestCompose$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplateEditPlaceholderController.Entry $entry;
        final /* synthetic */ TemplateEditPlaceholderController.PlaceholderKey $key;
        final /* synthetic */ Ref.BooleanRef $ownershipTransferred;
        final /* synthetic */ long $taskGeneration;
        int label;
        final /* synthetic */ TemplateEditPlaceholderController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, TemplateEditPlaceholderController templateEditPlaceholderController, TemplateEditPlaceholderController.PlaceholderKey placeholderKey, TemplateEditPlaceholderController.Entry entry, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$taskGeneration = j;
            this.this$0 = templateEditPlaceholderController;
            this.$key = placeholderKey;
            this.$entry = entry;
            this.$ownershipTransferred = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskGeneration, this.this$0, this.$key, this.$entry, this.$ownershipTransferred, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$taskGeneration != this.this$0.generation || !Intrinsics.areEqual(this.this$0.pendingKey, this.$key)) {
                return Unit.INSTANCE;
            }
            TemplateEditPlaceholderController.Entry entryC = this.this$0.C(this.$entry);
            this.$ownershipTransferred.element = true;
            this.this$0.pendingKey = null;
            this.this$0.pendingReady = null;
            this.this$0.composeJob = null;
            if (this.this$0.holding && Intrinsics.areEqual(this.this$0.desiredKey, this.$key)) {
                this.this$0.F(this.$entry);
            }
            if (entryC != null && (bitmap = entryC.getBitmap()) != null) {
                this.this$0.z(bitmap);
            }
            hnp.a("TemplateEditPlaceholderCtrl", "edit placeholder ready key=" + this.$key);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$requestCompose$3$2", f = "TemplateEditPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$requestCompose$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplateEditPlaceholderController.PlaceholderKey $key;
        final /* synthetic */ TemplateEditPlaceholderComposer.h $result;
        final /* synthetic */ long $taskGeneration;
        int label;
        final /* synthetic */ TemplateEditPlaceholderController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, TemplateEditPlaceholderController templateEditPlaceholderController, TemplateEditPlaceholderController.PlaceholderKey placeholderKey, TemplateEditPlaceholderComposer.h hVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$taskGeneration = j;
            this.this$0 = templateEditPlaceholderController;
            this.$key = placeholderKey;
            this.$result = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$taskGeneration, this.this$0, this.$key, this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$taskGeneration == this.this$0.generation && Intrinsics.areEqual(this.this$0.pendingKey, this.$key)) {
                this.this$0.pendingKey = null;
                this.this$0.pendingReady = null;
                this.this$0.composeJob = null;
                String reason = ((TemplateEditPlaceholderComposer.h.Failure) this.$result).getReason();
                Throwable cause = ((TemplateEditPlaceholderComposer.h.Failure) this.$result).getCause();
                hnp.b("TemplateEditPlaceholderCtrl", reason + ", cause=" + (cause != null ? cause.getMessage() : null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPlaceholderController$requestCompose$3(TemplateEditPlaceholderController templateEditPlaceholderController, TemplateEditPlaceholderComposer.Request request, TemplateEditPlaceholderController.PlaceholderKey placeholderKey, CompletableDeferred<TemplateEditPlaceholderController.Entry> completableDeferred, long j, Continuation<? super TemplateEditPlaceholderController$requestCompose$3> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPlaceholderController;
        this.$request = request;
        this.$key = placeholderKey;
        this.$ready = completableDeferred;
        this.$taskGeneration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateEditPlaceholderController$requestCompose$3 templateEditPlaceholderController$requestCompose$3 = new TemplateEditPlaceholderController$requestCompose$3(this.this$0, this.$request, this.$key, this.$ready, this.$taskGeneration, continuation);
        templateEditPlaceholderController$requestCompose$3.L$0 = obj;
        return templateEditPlaceholderController$requestCompose$3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0147 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.BooleanRef booleanRef;
        Bitmap bitmap;
        Object objP;
        Ref.BooleanRef booleanRef2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = this.label;
        try {
            try {
                if (r3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                    TemplateEditPlaceholderComposer templateEditPlaceholderComposer = TemplateEditPlaceholderComposer.a;
                    Context context = this.this$0.appContext;
                    Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
                    TemplateEditPlaceholderComposer.Request request = this.$request;
                    this.L$0 = coroutineScope;
                    this.L$1 = booleanRef3;
                    this.label = 1;
                    objP = templateEditPlaceholderComposer.p(context, request, this);
                    r3 = booleanRef3;
                    if (objP != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r3 != 1) {
                    if (r3 == 2) {
                        booleanRef = (Ref.BooleanRef) this.L$2;
                        bitmap = (Bitmap) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (!booleanRef.element) {
                                this.this$0.B(bitmap);
                            }
                            if (!this.$ready.isCompleted()) {
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            if (!booleanRef.element) {
                                this.this$0.B(bitmap);
                            }
                            if (!this.$ready.isCompleted()) {
                            }
                            throw th;
                        }
                    }
                    if (r3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        bitmap = null;
                        if (!booleanRef.element && bitmap != null) {
                            this.this$0.B(bitmap);
                        }
                        if (!this.$ready.isCompleted()) {
                            this.$ready.complete(null);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                        if (!booleanRef.element && bitmap != null) {
                            this.this$0.B(bitmap);
                        }
                        if (!this.$ready.isCompleted()) {
                            this.$ready.complete(null);
                        }
                        throw th;
                    }
                }
                Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                objP = obj;
                r3 = booleanRef4;
                TemplateEditPlaceholderComposer.h hVar = (TemplateEditPlaceholderComposer.h) objP;
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                if (hVar instanceof TemplateEditPlaceholderComposer.h.Success) {
                    bitmap = ((TemplateEditPlaceholderComposer.h.Success) hVar).getBitmap();
                    try {
                        TemplateEditPlaceholderController.Entry entryA = TemplateEditPlaceholderController.Entry.INSTANCE.a(this.$key, (TemplateEditPlaceholderComposer.h.Success) hVar);
                        booleanRef2.element = true;
                        this.$ready.complete(entryA);
                        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$taskGeneration, this.this$0, this.$key, entryA, booleanRef2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = bitmap;
                        this.L$2 = booleanRef2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(hVar);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(entryA);
                        this.label = 2;
                        if (BuildersKt.withContext(immediate, anonymousClass1, this) != coroutine_suspended) {
                            booleanRef = booleanRef2;
                            if (!booleanRef.element) {
                            }
                            if (!this.$ready.isCompleted()) {
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        booleanRef = booleanRef2;
                        if (!booleanRef.element) {
                        }
                        if (!this.$ready.isCompleted()) {
                        }
                        throw th;
                    }
                } else {
                    if (!(hVar instanceof TemplateEditPlaceholderComposer.h.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.$ready.complete(null);
                    MainCoroutineDispatcher immediate2 = Dispatchers.getMain().getImmediate();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$taskGeneration, this.this$0, this.$key, hVar, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = booleanRef2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(hVar);
                    this.label = 3;
                    if (BuildersKt.withContext(immediate2, anonymousClass2, this) != coroutine_suspended) {
                        booleanRef = booleanRef2;
                        bitmap = null;
                        if (!booleanRef.element) {
                        }
                        if (!this.$ready.isCompleted()) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                bitmap = null;
            }
            booleanRef2 = r3;
        } catch (Throwable th5) {
            th = th5;
            booleanRef = r3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPlaceholderController$requestCompose$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
