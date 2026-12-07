package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$request$3", f = "TemplateVpPlaceholderController.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {FitnessProto$FitnessCmdId.CMD_RELAX_DATA_BIG_CORE_DETAIL_VALUE, 183, 207}, m = "invokeSuspend", n = {"$this$launch", "ownershipTransferred", "$this$launch", "produced", "ownershipTransferred", "result", "$this$launch", "produced", "ownershipTransferred", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class TemplateVpPlaceholderController$request$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $hostHeight;
    final /* synthetic */ int $hostWidth;
    final /* synthetic */ TemplateVpPlaceholderController.PlaceholderKey $key;
    final /* synthetic */ CompletableDeferred<TemplateVpPlaceholderController.Entry> $ready;
    final /* synthetic */ long $taskGeneration;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ TemplateVpPlaceholderController this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$request$3$1", f = "TemplateVpPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$request$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplateVpPlaceholderController.PlaceholderKey $key;
        final /* synthetic */ Ref.BooleanRef $ownershipTransferred;
        final /* synthetic */ CompletableDeferred<TemplateVpPlaceholderController.Entry> $ready;
        final /* synthetic */ TemplateVpPlaceholderComposer.b $result;
        final /* synthetic */ long $taskGeneration;
        int label;
        final /* synthetic */ TemplateVpPlaceholderController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, TemplateVpPlaceholderController templateVpPlaceholderController, TemplateVpPlaceholderController.PlaceholderKey placeholderKey, CompletableDeferred<TemplateVpPlaceholderController.Entry> completableDeferred, TemplateVpPlaceholderComposer.b bVar, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$taskGeneration = j;
            this.this$0 = templateVpPlaceholderController;
            this.$key = placeholderKey;
            this.$ready = completableDeferred;
            this.$result = bVar;
            this.$ownershipTransferred = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskGeneration, this.this$0, this.$key, this.$ready, this.$result, this.$ownershipTransferred, continuation);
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
                this.$ready.complete(null);
                return Unit.INSTANCE;
            }
            TemplateVpPlaceholderController.Entry entry = new TemplateVpPlaceholderController.Entry(this.$key, ((TemplateVpPlaceholderComposer.b.Success) this.$result).getBitmap());
            TemplateVpPlaceholderController.Entry entryY = this.this$0.y(entry);
            this.$ownershipTransferred.element = true;
            this.this$0.pendingKey = null;
            this.this$0.pendingReady = null;
            this.this$0.composeJob = null;
            if (this.this$0.holding && Intrinsics.areEqual(this.this$0.desiredKey, this.$key)) {
                this.this$0.B(entry);
            }
            if (entryY != null && (bitmap = entryY.getBitmap()) != null) {
                this.this$0.v(bitmap);
            }
            this.$ready.complete(entry);
            hnp.a("TemplateVpPlaceholder", "vp_preview placeholder ready page=" + this.$key.getPageId() + " host=" + this.$key.getHostWidth() + "x" + this.$key.getHostHeight());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$request$3$2", f = "TemplateVpPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$request$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ TemplateVpPlaceholderController.PlaceholderKey $key;
        final /* synthetic */ CompletableDeferred<TemplateVpPlaceholderController.Entry> $ready;
        final /* synthetic */ TemplateVpPlaceholderComposer.b $result;
        final /* synthetic */ long $taskGeneration;
        int label;
        final /* synthetic */ TemplateVpPlaceholderController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, TemplateVpPlaceholderController templateVpPlaceholderController, TemplateVpPlaceholderController.PlaceholderKey placeholderKey, TemplateVpPlaceholderComposer.b bVar, CompletableDeferred<TemplateVpPlaceholderController.Entry> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$taskGeneration = j;
            this.this$0 = templateVpPlaceholderController;
            this.$key = placeholderKey;
            this.$result = bVar;
            this.$ready = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$taskGeneration, this.this$0, this.$key, this.$result, this.$ready, continuation);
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
                if (this.this$0.holding && Intrinsics.areEqual(this.this$0.desiredKey, this.$key)) {
                    this.this$0.n();
                }
                String reason = ((TemplateVpPlaceholderComposer.b.Failure) this.$result).getReason();
                Throwable cause = ((TemplateVpPlaceholderComposer.b.Failure) this.$result).getCause();
                hnp.b("TemplateVpPlaceholder", reason + ", cause=" + (cause != null ? cause.getMessage() : null));
            }
            return Boxing.boxBoolean(this.$ready.complete(null));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPlaceholderController$request$3(TemplateVpPlaceholderController templateVpPlaceholderController, TemplatePreviewFrame templatePreviewFrame, int i, int i2, CompletableDeferred<TemplateVpPlaceholderController.Entry> completableDeferred, long j, TemplateVpPlaceholderController.PlaceholderKey placeholderKey, Continuation<? super TemplateVpPlaceholderController$request$3> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPlaceholderController;
        this.$frame = templatePreviewFrame;
        this.$hostWidth = i;
        this.$hostHeight = i2;
        this.$ready = completableDeferred;
        this.$taskGeneration = j;
        this.$key = placeholderKey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpPlaceholderController$request$3 templateVpPlaceholderController$request$3 = new TemplateVpPlaceholderController$request$3(this.this$0, this.$frame, this.$hostWidth, this.$hostHeight, this.$ready, this.$taskGeneration, this.$key, continuation);
        templateVpPlaceholderController$request$3.L$0 = obj;
        return templateVpPlaceholderController$request$3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016c  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v26, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmap;
        Ref.BooleanRef booleanRef;
        Object objE;
        Ref.BooleanRef booleanRef2;
        TemplateVpPlaceholderComposer.b bVar;
        Ref.BooleanRef booleanRef3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Ref.BooleanRef booleanRef4 = 1;
        try {
            try {
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            booleanRef = new Ref.BooleanRef();
                            try {
                                TemplateVpPlaceholderComposer templateVpPlaceholderComposer = TemplateVpPlaceholderComposer.a;
                                Context context = this.this$0.appContext;
                                Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
                                TemplatePreviewFrame templatePreviewFrame = this.$frame;
                                int i2 = this.$hostWidth;
                                int i3 = this.$hostHeight;
                                this.L$0 = coroutineScope;
                                this.L$1 = booleanRef;
                                this.label = 1;
                                objE = templateVpPlaceholderComposer.e(context, templatePreviewFrame, i2, i3, this);
                                if (objE != coroutine_suspended) {
                                    booleanRef2 = booleanRef;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th) {
                                th = th;
                                bitmap = null;
                                booleanRef4 = booleanRef;
                                if (!booleanRef4.element) {
                                }
                                if (!this.$ready.isCompleted()) {
                                }
                                throw th;
                            }
                        }
                        if (i != 1) {
                            if (i == 2) {
                                booleanRef3 = (Ref.BooleanRef) this.L$2;
                                bitmap = (Bitmap) this.L$1;
                                ResultKt.throwOnFailure(obj);
                                Unit unit = Unit.INSTANCE;
                                if (!booleanRef3.element) {
                                    this.this$0.x(bitmap);
                                }
                                if (!this.$ready.isCompleted()) {
                                }
                                return Unit.INSTANCE;
                            }
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            booleanRef3 = (Ref.BooleanRef) this.L$2;
                            bitmap = (Bitmap) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            if (!booleanRef3.element && bitmap != null) {
                                this.this$0.x(bitmap);
                            }
                            if (!this.$ready.isCompleted()) {
                                this.$ready.complete(null);
                            }
                            return Unit.INSTANCE;
                        }
                        booleanRef4 = (Ref.BooleanRef) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objE = obj;
                            booleanRef2 = booleanRef4;
                        } catch (Throwable th2) {
                            th = th2;
                            bitmap = null;
                            if (!booleanRef4.element) {
                            }
                            if (!this.$ready.isCompleted()) {
                            }
                            throw th;
                        }
                        if (bVar instanceof TemplateVpPlaceholderComposer.b.Success) {
                            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$taskGeneration, this.this$0, this.$key, this.$ready, bVar, booleanRef2, null);
                            Ref.BooleanRef booleanRef5 = booleanRef2;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = bitmap;
                            this.L$2 = booleanRef5;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                            this.label = 2;
                            if (BuildersKt.withContext(immediate, anonymousClass1, this) != coroutine_suspended) {
                                booleanRef3 = booleanRef5;
                                Unit unit2 = Unit.INSTANCE;
                                if (!booleanRef3.element) {
                                }
                                if (!this.$ready.isCompleted()) {
                                }
                                return Unit.INSTANCE;
                            }
                        } else {
                            Ref.BooleanRef booleanRef6 = booleanRef2;
                            if (!(bVar instanceof TemplateVpPlaceholderComposer.b.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            MainCoroutineDispatcher immediate2 = Dispatchers.getMain().getImmediate();
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$taskGeneration, this.this$0, this.$key, bVar, this.$ready, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = bitmap;
                            this.L$2 = booleanRef6;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                            this.label = 3;
                            if (BuildersKt.withContext(immediate2, anonymousClass2, this) != coroutine_suspended) {
                                booleanRef3 = booleanRef6;
                                if (!booleanRef3.element) {
                                }
                                if (!this.$ready.isCompleted()) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        booleanRef4 = booleanRef;
                        if (!booleanRef4.element) {
                            this.this$0.x(bitmap);
                        }
                        if (!this.$ready.isCompleted()) {
                        }
                        throw th;
                    }
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                } catch (Throwable th4) {
                    th = th4;
                    booleanRef = booleanRef2;
                }
                bVar = (TemplateVpPlaceholderComposer.b) objE;
                if (bVar instanceof TemplateVpPlaceholderComposer.b.Success) {
                    try {
                        bitmap = ((TemplateVpPlaceholderComposer.b.Success) bVar).getBitmap();
                    } catch (Throwable th5) {
                        th = th5;
                        bitmap = null;
                        booleanRef4 = booleanRef2;
                        if (!booleanRef4.element) {
                        }
                        if (!this.$ready.isCompleted()) {
                        }
                        throw th;
                    }
                } else {
                    bitmap = null;
                }
            } catch (Throwable th6) {
                th = th6;
                booleanRef = booleanRef2;
                bitmap = null;
                booleanRef4 = booleanRef;
                if (!booleanRef4.element && bitmap != null) {
                    this.this$0.x(bitmap);
                }
                if (!this.$ready.isCompleted()) {
                    this.$ready.complete(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPlaceholderController$request$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
