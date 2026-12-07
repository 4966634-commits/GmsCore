package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$recreateAndBind$1", f = "TemplateVpPageBinder.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {797, 830, 833}, m = "invokeSuspend", n = {"placeholderRevision", TypedValues.AttributesType.S_TARGET, "placeholderRevision", "targetRevision", TypedValues.AttributesType.S_TARGET, "placeholderRevision", "targetRevision"}, s = {"J$0", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$recreateAndBind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VpBindMode $effectiveMode;
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ VpBindMode $previousMode;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$recreateAndBind$1(int i, TemplateVpPageBinder templateVpPageBinder, VpBindMode vpBindMode, VpBindMode vpBindMode2, TemplatePreviewFrame templatePreviewFrame, Continuation<? super TemplateVpPageBinder$recreateAndBind$1> continuation) {
        super(2, continuation);
        this.$generation = i;
        this.this$0 = templateVpPageBinder;
        this.$effectiveMode = vpBindMode;
        this.$previousMode = vpBindMode2;
        this.$frame = templatePreviewFrame;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVpPageBinder$recreateAndBind$1(this.$generation, this.this$0, this.$effectiveMode, this.$previousMode, this.$frame, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0075, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0249 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0198 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cb A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01da A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0212 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:88:0x0200, B:94:0x0212, B:96:0x0220, B:98:0x0226, B:103:0x0249, B:105:0x0257, B:107:0x025d, B:64:0x018e, B:66:0x0198, B:68:0x01a0, B:69:0x01a2, B:73:0x01c1, B:75:0x01cb, B:80:0x01da, B:82:0x01e4, B:84:0x01ec, B:15:0x0034, B:18:0x003b, B:28:0x006a, B:33:0x0077, B:21:0x0046, B:23:0x0050, B:25:0x005e, B:35:0x0081, B:37:0x008f, B:39:0x0095, B:44:0x00bb, B:46:0x00c5, B:51:0x00d3, B:53:0x00f1, B:54:0x00fa, B:56:0x010b, B:58:0x0111, B:59:0x011a, B:61:0x0131, B:63:0x0137), top: B:118:0x000c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0066 -> B:28:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01ff -> B:88:0x0200). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x020d -> B:93:0x0210). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        FrameLayout previewHost;
        Unit unit;
        long j2;
        long j3;
        TemplatePreviewFrame templatePreviewFrame;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j = 0;
                if (this.$generation == this.this$0.getBindGeneration()) {
                }
                if (this.$generation == this.this$0.getBindGeneration()) {
                }
            } else {
                if (i == 1) {
                    j = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    Object objU = obj;
                    boolean z = !((Boolean) objU).booleanValue();
                    if (!z) {
                        if (j == this.this$0.recreateRequestRevision) {
                            String str = this.this$0.logTag;
                            TemplatePreviewFrame templatePreviewFrame2 = this.this$0.boundFrame;
                            hnp.b(str, "vp_preview recreate aborted placeholder failed page=" + (templatePreviewFrame2 != null ? templatePreviewFrame2.getPageId() : null));
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                        if (this.$generation == this.this$0.getBindGeneration()) {
                            j = this.this$0.recreateRequestRevision;
                            i iVar = this.this$0.callbacks;
                            if (iVar != null) {
                                this.J$0 = j;
                                this.label = 1;
                                objU = iVar.u(this);
                                if (objU == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (!((Boolean) objU).booleanValue()) {
                                }
                                if (!z) {
                                }
                            }
                        }
                        if (this.$generation == this.this$0.getBindGeneration()) {
                        }
                    } else {
                        if (this.$generation == this.this$0.getBindGeneration()) {
                            this.this$0.session.j0();
                            this.this$0.session.b();
                            if (this.this$0.session.O()) {
                                this.this$0.session.J();
                            }
                            this.this$0.session.release();
                            i iVar2 = this.this$0.callbacks;
                            if (iVar2 != null && (previewHost = iVar2.getPreviewHost()) != null) {
                                this.this$0.session.B0(previewHost);
                            }
                            this.this$0.session.s(false);
                            String str2 = this.this$0.logTag;
                            TemplatePreviewFrame templatePreviewFrame3 = this.this$0.boundFrame;
                            String pageId = templatePreviewFrame3 != null ? templatePreviewFrame3.getPageId() : null;
                            hnp.a(str2, "fact vp_preview recreate page=" + pageId + " mode=" + this.$effectiveMode + " prevMode=" + this.$previousMode + " gen=" + this.$generation + " active=" + this.this$0.getActive() + " attached=" + this.this$0.session.G0() + " (?pixels)");
                            if (this.$generation == this.this$0.getBindGeneration()) {
                            }
                            if (this.$generation == this.this$0.getBindGeneration()) {
                            }
                            return Unit.INSTANCE;
                        }
                        unit = Unit.INSTANCE;
                        if (this.$generation != this.this$0.getBindGeneration()) {
                            return unit;
                        }
                    }
                    return unit;
                }
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    Object objU2 = obj;
                    boolean z2 = !((Boolean) objU2).booleanValue();
                    if (!z2) {
                        String str3 = this.this$0.logTag;
                        TemplatePreviewFrame templatePreviewFrame4 = this.this$0.boundFrame;
                        hnp.b(str3, "vp_preview recreate coalesce placeholder failed page=" + (templatePreviewFrame4 != null ? templatePreviewFrame4.getPageId() : null));
                        unit = Unit.INSTANCE;
                        if (this.$generation != this.this$0.getBindGeneration()) {
                            return unit;
                        }
                        return unit;
                    }
                    String str4 = this.this$0.logTag;
                    TemplatePreviewFrame templatePreviewFrame5 = this.this$0.boundFrame;
                    String pageId2 = templatePreviewFrame5 != null ? templatePreviewFrame5.getPageId() : null;
                    hnp.a(str4, "vp_preview recreate coalesce renderLatest page=" + pageId2 + " revision=" + this.this$0.recreateRequestRevision);
                    if (this.$generation == this.this$0.getBindGeneration()) {
                        templatePreviewFrame = this.this$0.boundFrame;
                        if (templatePreviewFrame == null) {
                            templatePreviewFrame = this.$frame;
                        }
                        long j4 = this.this$0.recreateRequestRevision;
                        TemplateVpPageBinder templateVpPageBinder = this.this$0;
                        int i2 = this.$generation;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
                        this.J$0 = j;
                        this.J$1 = j4;
                        this.label = 2;
                        if (templateVpPageBinder.j1(templatePreviewFrame, i2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = j;
                        j3 = j4;
                        if (this.$generation != this.this$0.getBindGeneration()) {
                            unit = Unit.INSTANCE;
                            if (this.$generation != this.this$0.getBindGeneration()) {
                                return unit;
                            }
                            return unit;
                        }
                        if (j3 != this.this$0.recreateRequestRevision) {
                            i iVar3 = this.this$0.callbacks;
                            if (iVar3 != null) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
                                this.J$0 = j2;
                                this.J$1 = j3;
                                this.label = 3;
                                objU2 = iVar3.u(this);
                                if (objU2 != coroutine_suspended) {
                                    j = j2;
                                    if (!((Boolean) objU2).booleanValue()) {
                                    }
                                    if (!z2) {
                                    }
                                }
                                return coroutine_suspended;
                            }
                            z2 = false;
                            j = j2;
                            if (!z2) {
                            }
                        }
                    }
                    if (this.$generation == this.this$0.getBindGeneration()) {
                        this.this$0.recreateBindingActive = false;
                    }
                    return Unit.INSTANCE;
                }
                j3 = this.J$1;
                j2 = this.J$0;
                templatePreviewFrame = (TemplatePreviewFrame) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (this.$generation != this.this$0.getBindGeneration()) {
                }
            }
        } finally {
            if (this.$generation == this.this$0.getBindGeneration()) {
                this.this$0.recreateBindingActive = false;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$recreateAndBind$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
