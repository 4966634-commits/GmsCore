package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1", f = "TemplateVpVideoTrackHolder.kt", i = {2, 3}, l = {783, 784, 795, 796}, m = "invokeSuspend", n = {"committed", "committed"}, s = {"Z$0", "Z$0"})
@SourceDebugExtension({"SMAP\nTemplateVpVideoTrackHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpVideoTrackHolder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,930:1\n1#2:931\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpVideoTrackHolder this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1$3", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1$3, reason: invalid class name */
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
            if (!this.this$0.packExportCoverActive) {
                throw new IllegalStateException("pack export cover lost before OES presented");
            }
            this.this$0.presentedAwaitJob = null;
            this.this$0.z();
            this.this$0.previewSession.play();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpVideoTrackHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r5, r8) != r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[Catch: Exception -> 0x001c, CancellationException -> 0x001f, TryCatch #2 {CancellationException -> 0x001f, Exception -> 0x001c, blocks: (B:8:0x0017, B:17:0x002c, B:35:0x0087, B:18:0x0030, B:30:0x006e, B:32:0x0076, B:38:0x00a1, B:39:0x00a8, B:19:0x0034, B:27:0x0056, B:22:0x003b, B:24:0x0047, B:40:0x00a9, B:41:0x00b0), top: B:47:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1 A[Catch: Exception -> 0x001c, CancellationException -> 0x001f, TryCatch #2 {CancellationException -> 0x001f, Exception -> 0x001c, blocks: (B:8:0x0017, B:17:0x002c, B:35:0x0087, B:18:0x0030, B:30:0x006e, B:32:0x0076, B:38:0x00a1, B:39:0x00a8, B:19:0x0034, B:27:0x0056, B:22:0x003b, B:24:0x0047, B:40:0x00a9, B:41:0x00b0), top: B:47:0x000d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (CancellationException e) {
            hnp.a("TemplateEditActivity", "vp_preview packExportCover await cancelled");
            throw e;
        } catch (Exception e2) {
            hnp.b("TemplateEditActivity", "vp_preview packExportCover await/commit failed: " + e2.getMessage());
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.previewSession.O()) {
                throw new IllegalStateException("pack export resume requires active ColdStart CompositeHold");
            }
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar = this.this$0.previewSession;
            this.label = 1;
            if (aVar.G(this) == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    throw new IllegalStateException("pack export cover lost before CompositeHold commit");
                }
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = this.this$0.previewSession;
                this.Z$0 = zBooleanValue;
                this.label = 3;
                if (aVar2.H(this) != coroutine_suspended) {
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
                    this.Z$0 = zBooleanValue;
                    this.label = 4;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zBooleanValue = this.Z$0;
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher immediate2 = Dispatchers.getMain().getImmediate();
            AnonymousClass3 anonymousClass32 = new AnonymousClass3(this.this$0, null);
            this.Z$0 = zBooleanValue;
            this.label = 4;
        }
        MainCoroutineDispatcher immediate3 = Dispatchers.getMain().getImmediate();
        TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1$committed$1 templateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1$committed$1 = new TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1$committed$1(this.this$0, null);
        this.label = 2;
        obj = BuildersKt.withContext(immediate3, templateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1$committed$1, this);
        if (obj != coroutine_suspended) {
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpVideoTrackHolder$awaitPackExportCoverPresentedThenDismiss$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
