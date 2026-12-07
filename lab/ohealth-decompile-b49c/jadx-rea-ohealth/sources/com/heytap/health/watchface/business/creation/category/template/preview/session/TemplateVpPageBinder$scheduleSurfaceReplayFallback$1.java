package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.widget.FrameLayout;
import androidx.media3.common.C;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$scheduleSurfaceReplayFallback$1", f = "TemplateVpPageBinder.kt", i = {1}, l = {284, 285}, m = "invokeSuspend", n = {"ready"}, s = {"Z$0"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$scheduleSurfaceReplayFallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $trigger;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$scheduleSurfaceReplayFallback$1$2", f = "TemplateVpPageBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$scheduleSurfaceReplayFallback$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $ready;
        final /* synthetic */ String $trigger;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TemplateVpPageBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TemplateVpPageBinder templateVpPageBinder, String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = templateVpPageBinder;
            this.$trigger = str;
            this.$ready = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$trigger, this.$ready, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TemplatePreviewFrame templatePreviewFrame = this.this$0.boundFrame;
            if (templatePreviewFrame == null) {
                TemplateVpPageBinder templateVpPageBinder = this.this$0;
                String str = this.$trigger;
                hnp.a(templateVpPageBinder.logTag, "vp_preview surfaceReplayFallback abort noFrame trigger=" + str);
                return Unit.INSTANCE;
            }
            if (!this.this$0.getActive()) {
                hnp.a(this.this$0.logTag, "vp_preview surfaceReplayFallback abort inactive trigger=" + this.$trigger + " page=" + templatePreviewFrame.getPageId());
                return Unit.INSTANCE;
            }
            boolean z = (this.this$0.pendingFirstFrameReplayPageId == null && !this.this$0.v0() && this.this$0.getRenderCompletedForBind()) ? false : true;
            hnp.a(this.this$0.logTag, "vp_preview surfaceReplayFallback trigger=" + this.$trigger + " ready=" + this.$ready + " needsReplay=" + z + " pendingReplay=" + this.this$0.pendingFirstFrameReplayPageId + " page=" + templatePreviewFrame.getPageId());
            if (!z && this.this$0.session.f()) {
                return Unit.INSTANCE;
            }
            if (this.$ready && this.this$0.k1(templatePreviewFrame, this.$trigger)) {
                return Unit.INSTANCE;
            }
            if (this.$ready) {
                this.this$0.o1(this.$trigger);
            } else if (this.this$0.v0() || Intrinsics.areEqual(this.this$0.pendingFirstFrameReplayPageId, templatePreviewFrame.getPageId())) {
                hnp.a(this.this$0.logTag, "vp_preview surfaceReplayFallback recreate page=" + templatePreviewFrame.getPageId() + " trigger=" + this.$trigger);
                TemplateVpPageBinder templateVpPageBinder2 = this.this$0;
                templateVpPageBinder2.a1(templatePreviewFrame, templateVpPageBinder2.getBindMode());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$scheduleSurfaceReplayFallback$1(TemplateVpPageBinder templateVpPageBinder, String str, Continuation<? super TemplateVpPageBinder$scheduleSurfaceReplayFallback$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$trigger = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(TemplateVpPageBinder templateVpPageBinder) {
        FrameLayout previewHost;
        i iVar = templateVpPageBinder.callbacks;
        if (iVar == null || (previewHost = iVar.getPreviewHost()) == null) {
            return;
        }
        previewHost.requestLayout();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$scheduleSurfaceReplayFallback$1(this.this$0, this.$trigger, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r7) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FrameLayout previewHost;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar = this.this$0.callbacks;
            if (iVar != null && (previewHost = iVar.getPreviewHost()) != null) {
                final TemplateVpPageBinder templateVpPageBinder = this.this$0;
                Boxing.boxBoolean(previewHost.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.session.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateVpPageBinder$scheduleSurfaceReplayFallback$1.invokeSuspend$lambda$0(templateVpPageBinder);
                    }
                }));
            }
            a aVar = this.this$0.session;
            this.label = 1;
            obj = aVar.h0(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, this);
            if (obj != coroutine_suspended) {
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
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$trigger, zBooleanValue, null);
        this.Z$0 = zBooleanValue;
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$scheduleSurfaceReplayFallback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
