package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1", f = "TemplateVpPageBinder.kt", i = {1}, l = {1635, 1636}, m = "invokeSuspend", n = {"rebuilt"}, s = {"Z$0"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ String $reason;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1$1", f = "TemplateVpPageBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TemplatePreviewFrame $frame;
        final /* synthetic */ int $generation;
        final /* synthetic */ String $reason;
        final /* synthetic */ boolean $rebuilt;
        int label;
        final /* synthetic */ TemplateVpPageBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, TemplateVpPageBinder templateVpPageBinder, boolean z, TemplatePreviewFrame templatePreviewFrame, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$generation = i;
            this.this$0 = templateVpPageBinder;
            this.$rebuilt = z;
            this.$frame = templatePreviewFrame;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$generation, this.this$0, this.$rebuilt, this.$frame, this.$reason, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$generation != this.this$0.getBindGeneration()) {
                return Unit.INSTANCE;
            }
            if (this.$rebuilt) {
                this.this$0.P0(this.$frame, this.$generation, this.$reason);
                this.this$0.h0(this.$frame);
                this.this$0.videoSaveOverlayRebuildInFlight = false;
                this.this$0.q0(this.$frame, this.$generation);
                return Unit.INSTANCE;
            }
            hnp.g(this.this$0.logTag, "vp_preview videoSave slotRebuild failed page=" + this.$frame.getPageId() + " reason=" + this.$reason + " gen=" + this.$generation);
            this.this$0.videoSaveOverlayRebuildInFlight = false;
            this.this$0.r1(this.$frame, this.$generation);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, String str, int i, Continuation<? super TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$frame = templatePreviewFrame;
        this.$reason = str;
        this.$generation = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1(this.this$0, this.$frame, this.$reason, this.$generation, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r11, r3, r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateVpPageBinder templateVpPageBinder = this.this$0;
            TemplatePreviewFrame templatePreviewFrame = this.$frame;
            String str = this.$reason;
            int i2 = this.$generation;
            this.label = 1;
            obj = templateVpPageBinder.W0(templatePreviewFrame, str, i2, this);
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$generation, this.this$0, zBooleanValue, this.$frame, this.$reason, null);
        this.Z$0 = zBooleanValue;
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$launchMultiSlotMediaOverlayRebuild$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
