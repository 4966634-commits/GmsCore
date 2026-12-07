package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import java.util.concurrent.CancellationException;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {822, 833, 834, 835, 841, 842, 852}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TemplateVpVideoTrackHolder this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$1", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTemplateVpVideoTrackHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,930:1\n1#2:931\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TemplateVpVideoTrackHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = templateVpVideoTrackHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.packExportCoverActive) {
                return Unit.INSTANCE;
            }
            if (!this.this$0.G()) {
                TemplatePreviewFrame templatePreviewFrame = this.this$0.coverHoldFrame;
                if (templatePreviewFrame != null) {
                    this.this$0.B(templatePreviewFrame);
                } else {
                    this.this$0.A();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$2", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TemplateVpVideoTrackHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = templateVpVideoTrackHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.packExportCoverActive && this.this$0.previewSession.O()) {
                this.this$0.previewSession.q();
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$3", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ TemplateVpVideoTrackHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = templateVpVideoTrackHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.packExportCoverActive) {
                return Unit.INSTANCE;
            }
            if (this.this$0.G()) {
                this.this$0.J();
            }
            this.this$0.previewSession.play();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpVideoTrackHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
    
        if (r5.r(r4) == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[Catch: all -> 0x00bf, TryCatch #0 {all -> 0x00bf, blocks: (B:6:0x0012, B:7:0x0017, B:30:0x009a, B:8:0x001c, B:27:0x008a, B:9:0x0020, B:24:0x0071, B:10:0x0024, B:21:0x0061, B:16:0x0049, B:18:0x0055, B:33:0x00b3), top: B:44:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[Catch: all -> 0x00bf, TryCatch #0 {all -> 0x00bf, blocks: (B:6:0x0012, B:7:0x0017, B:30:0x009a, B:8:0x001c, B:27:0x008a, B:9:0x0020, B:24:0x0071, B:10:0x0024, B:21:0x0061, B:16:0x0049, B:18:0x0055, B:33:0x00b3), top: B:44:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[Catch: all -> 0x00bf, TryCatch #0 {all -> 0x00bf, blocks: (B:6:0x0012, B:7:0x0017, B:30:0x009a, B:8:0x001c, B:27:0x008a, B:9:0x0020, B:24:0x0071, B:10:0x0024, B:21:0x0061, B:16:0x0049, B:18:0x0055, B:33:0x00b3), top: B:44:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a A[Catch: all -> 0x00bf, TryCatch #0 {all -> 0x00bf, blocks: (B:6:0x0012, B:7:0x0017, B:30:0x009a, B:8:0x001c, B:27:0x008a, B:9:0x0020, B:24:0x0071, B:10:0x0024, B:21:0x0061, B:16:0x0049, B:18:0x0055, B:33:0x00b3), top: B:44:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #0 {all -> 0x00bf, blocks: (B:6:0x0012, B:7:0x0017, B:30:0x009a, B:8:0x001c, B:27:0x008a, B:9:0x0020, B:24:0x0071, B:10:0x0024, B:21:0x0061, B:16:0x0049, B:18:0x0055, B:33:0x00b3), top: B:44:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
        MainCoroutineDispatcher immediate;
        AnonymousClass2 anonymousClass2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        MainCoroutineDispatcher immediate2;
        AnonymousClass3 anonymousClass3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                hnp.a("TemplateEditActivity", "vp_preview coldStartHold await cancelled");
                throw th;
            }
            hnp.b("TemplateEditActivity", "vp_preview coldStartHold await/commit failed: " + th.getMessage());
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                MainCoroutineDispatcher immediate3 = Dispatchers.getMain().getImmediate();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(immediate3, anonymousClass1, this) != coroutine_suspended) {
                    if (this.this$0.previewSession.O()) {
                        TemplateVpVideoTrackHolder templateVpVideoTrackHolder = this.this$0;
                        this.label = 7;
                        break;
                    } else {
                        TemplateVpVideoTrackHolder templateVpVideoTrackHolder2 = this.this$0;
                        this.label = 2;
                        if (templateVpVideoTrackHolder2.K(this) != coroutine_suspended) {
                            aVar = this.this$0.previewSession;
                            this.label = 3;
                            if (aVar.G(this) == coroutine_suspended) {
                                immediate = Dispatchers.getMain().getImmediate();
                                anonymousClass2 = new AnonymousClass2(this.this$0, null);
                                this.label = 4;
                                if (BuildersKt.withContext(immediate, anonymousClass2, this) == coroutine_suspended) {
                                    aVar2 = this.this$0.previewSession;
                                    this.label = 5;
                                    if (aVar2.H(this) == coroutine_suspended) {
                                        immediate2 = Dispatchers.getMain().getImmediate();
                                        anonymousClass3 = new AnonymousClass3(this.this$0, null);
                                        this.label = 6;
                                        if (BuildersKt.withContext(immediate2, anonymousClass3, this) == coroutine_suspended) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                if (this.this$0.previewSession.O()) {
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(obj);
                aVar = this.this$0.previewSession;
                this.label = 3;
                if (aVar.G(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                ResultKt.throwOnFailure(obj);
                immediate = Dispatchers.getMain().getImmediate();
                anonymousClass2 = new AnonymousClass2(this.this$0, null);
                this.label = 4;
                if (BuildersKt.withContext(immediate, anonymousClass2, this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                ResultKt.throwOnFailure(obj);
                aVar2 = this.this$0.previewSession;
                this.label = 5;
                if (aVar2.H(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(obj);
                immediate2 = Dispatchers.getMain().getImmediate();
                anonymousClass3 = new AnonymousClass3(this.this$0, null);
                this.label = 6;
                if (BuildersKt.withContext(immediate2, anonymousClass3, this) == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            case 6:
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpVideoTrackHolder$awaitCompositeHoldThenMark$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
