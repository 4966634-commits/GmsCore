package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.zgo;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$moveCoopMaskBand$1", f = "TemplateEditPreviewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$moveCoopMaskBand$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ Function2<Boolean, Boolean, Unit> $onResult;
    final /* synthetic */ int $opGen;
    final /* synthetic */ boolean $previousOn;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ boolean $targetOn;
    final /* synthetic */ TemplateImageItem $template;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController$moveCoopMaskBand$1(TemplateEditPreviewController templateEditPreviewController, int i, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i2, TemplateImageItem templateImageItem, Function2<? super Boolean, ? super Boolean, Unit> function2, boolean z, boolean z2, Continuation<? super TemplateEditPreviewController$moveCoopMaskBand$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$opGen = i;
        this.$session = aVar;
        this.$generation = i2;
        this.$template = templateImageItem;
        this.$onResult = function2;
        this.$previousOn = z;
        this.$targetOn = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$moveCoopMaskBand$1(this.this$0, this.$opGen, this.$session, this.$generation, this.$template, this.$onResult, this.$previousOn, this.$targetOn, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x030a A[Catch: all -> 0x027d, CancellationException -> 0x0282, TryCatch #13 {CancellationException -> 0x0282, all -> 0x027d, blocks: (B:70:0x026e, B:81:0x0291, B:83:0x02bf, B:88:0x0300, B:90:0x030a, B:91:0x0319, B:87:0x02e0, B:98:0x0332), top: B:152:0x026c }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0327 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        Unit unit;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            try {
                if (this.this$0.Q1(this.$opGen) && this.$session.X(this.$generation)) {
                    z = true;
                    if (this.this$0.P0(this.$session, "moveCoopMaskBand", this.$template)) {
                        if (this.this$0.Q1(this.$opGen)) {
                            this.$onResult.invoke(Boxing.boxBoolean(this.$previousOn), Boxing.boxBoolean(true));
                        }
                        return Unit.INSTANCE;
                    }
                    try {
                        this.$session.W0(true);
                        this.this$0.s0();
                        this.this$0.u0();
                        int width = this.this$0.previewHost.getWidth();
                        int height = this.this$0.previewHost.getHeight();
                        if (width <= 0 || height <= 0) {
                            try {
                                hnp.b("TemplateEditPreviewCtrl", "moveCoopMaskBand host empty widgetId=" + this.$template.getWidgetId());
                                if (this.this$0.Q1(this.$opGen)) {
                                    z2 = true;
                                    try {
                                        this.$onResult.invoke(Boxing.boxBoolean(this.$previousOn), Boxing.boxBoolean(true));
                                    } catch (CancellationException e) {
                                        e = e;
                                        hnp.d("TemplateEditPreviewCtrl", "moveCoopMaskBand cancel gen=" + this.$opGen + " current=" + this.this$0.videoFocusGen);
                                        throw e;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = z2;
                                        if (z) {
                                            this.$session.W0(false);
                                            this.this$0.u0();
                                        }
                                        throw th;
                                    }
                                } else {
                                    z2 = true;
                                }
                                unit = Unit.INSTANCE;
                                if (!this.$session.X(this.$generation)) {
                                    return unit;
                                }
                                this.$session.W0(false);
                                this.this$0.u0();
                            } catch (CancellationException e2) {
                                e = e2;
                                z2 = true;
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = true;
                            }
                        } else {
                            try {
                                TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(this.$template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, this.$targetOn, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
                                k1n k1nVar = k1n.a;
                                dzd.MaskedSlotVideo maskedSlotVideoA = k1nVar.a(templateImageItemCopy$default, width, height, this.this$0.context, this.this$0.S0());
                                try {
                                    if (maskedSlotVideoA == null) {
                                        hnp.b("TemplateEditPreviewCtrl", "moveCoopMaskBand spec missing widgetId=" + this.$template.getWidgetId() + " dof=" + this.$targetOn);
                                        if (this.this$0.Q1(this.$opGen)) {
                                            this.$onResult.invoke(Boxing.boxBoolean(this.$previousOn), Boxing.boxBoolean(true));
                                        }
                                        unit = Unit.INSTANCE;
                                        if (this.$session.X(this.$generation)) {
                                        }
                                    } else if (!this.this$0.Q1(this.$opGen)) {
                                        unit = Unit.INSTANCE;
                                        if (!this.$session.X(this.$generation)) {
                                            return unit;
                                        }
                                    } else if (this.$session.X(this.$generation)) {
                                        long j = this.this$0.focusedVideoOverlayId;
                                        if (zgo.u0(this.$session.m1(), j, Boxing.boxInt(maskedSlotVideoA.getLayerZ()), null, null, null, 28, null)) {
                                            hnp.d("TemplateEditPreviewCtrl", "moveCoopMaskBand widgetId=" + this.$template.getWidgetId() + " dof=" + this.$targetOn + " layerZ=" + maskedSlotVideoA.getLayerZ() + " id=" + j);
                                            try {
                                                if (!this.this$0.Q1(this.$opGen)) {
                                                    unit = Unit.INSTANCE;
                                                    if (!this.$session.X(this.$generation)) {
                                                        return unit;
                                                    }
                                                } else if (!this.this$0.V0(this.$session, templateImageItemCopy$default)) {
                                                    hnp.b("TemplateEditPreviewCtrl", "moveCoopMaskBand sibling layerZ failed widgetId=" + this.$template.getWidgetId());
                                                    dzd.MaskedSlotVideo maskedSlotVideoA2 = k1nVar.a(this.$template, width, height, this.this$0.context, this.this$0.S0());
                                                    if (maskedSlotVideoA2 != null) {
                                                        xgo xgoVarM1 = this.$session.m1();
                                                        Integer numBoxInt = Boxing.boxInt(maskedSlotVideoA2.getLayerZ());
                                                        str = " widgetId=";
                                                        if (zgo.u0(xgoVarM1, j, numBoxInt, null, null, null, 28, null)) {
                                                        }
                                                        if (this.this$0.Q1(this.$opGen)) {
                                                            this.$onResult.invoke(Boxing.boxBoolean(this.$previousOn), Boxing.boxBoolean(true));
                                                        }
                                                        unit = Unit.INSTANCE;
                                                        if (!this.$session.X(this.$generation)) {
                                                            return unit;
                                                        }
                                                    } else {
                                                        str = " widgetId=";
                                                    }
                                                    hnp.b("TemplateEditPreviewCtrl", "moveCoopMaskBand revert layerZ failed id=" + j + str + this.$template.getWidgetId());
                                                    if (this.this$0.Q1(this.$opGen)) {
                                                    }
                                                    unit = Unit.INSTANCE;
                                                    if (!this.$session.X(this.$generation)) {
                                                    }
                                                } else {
                                                    if (this.this$0.Q1(this.$opGen)) {
                                                        String strR0 = this.this$0.r0(templateImageItemCopy$default);
                                                        if (strR0 != null) {
                                                            TemplateEditPreviewController templateEditPreviewController = this.this$0;
                                                            templateEditPreviewController.lastLoadKey = strR0;
                                                            templateEditPreviewController.lastVideoComposeSucceeded = true;
                                                        }
                                                        this.this$0.callbacks.g(templateImageItemCopy$default);
                                                        if (this.this$0.Q1(this.$opGen)) {
                                                            this.$onResult.invoke(Boxing.boxBoolean(this.$targetOn), Boxing.boxBoolean(true));
                                                        }
                                                        if (this.$session.X(this.$generation)) {
                                                            this.$session.W0(false);
                                                            this.this$0.u0();
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                    unit = Unit.INSTANCE;
                                                    if (!this.$session.X(this.$generation)) {
                                                        return unit;
                                                    }
                                                }
                                            } catch (CancellationException e3) {
                                                e = e3;
                                                hnp.d("TemplateEditPreviewCtrl", "moveCoopMaskBand cancel gen=" + this.$opGen + " current=" + this.this$0.videoFocusGen);
                                                throw e;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                z = true;
                                                if (z && this.$session.X(this.$generation)) {
                                                    this.$session.W0(false);
                                                    this.this$0.u0();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            hnp.b("TemplateEditPreviewCtrl", "moveCoopMaskBand updateOverlayView failed id=" + j + " z=" + maskedSlotVideoA.getLayerZ() + " widgetId=" + this.$template.getWidgetId());
                                            if (this.this$0.Q1(this.$opGen)) {
                                                this.$onResult.invoke(Boxing.boxBoolean(this.$previousOn), Boxing.boxBoolean(true));
                                            }
                                            unit = Unit.INSTANCE;
                                            if (!this.$session.X(this.$generation)) {
                                                return unit;
                                            }
                                        }
                                    } else {
                                        unit = Unit.INSTANCE;
                                        if (!this.$session.X(this.$generation)) {
                                            return unit;
                                        }
                                    }
                                    this.$session.W0(false);
                                    this.this$0.u0();
                                } catch (CancellationException e4) {
                                    e = e4;
                                }
                            } catch (CancellationException e5) {
                                e = e5;
                            } catch (Throwable th4) {
                                th = th4;
                                z = true;
                            }
                        }
                        return unit;
                    } catch (CancellationException e6) {
                        e = e6;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (CancellationException e7) {
            e = e7;
        } catch (Throwable th7) {
            th = th7;
            z = false;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$moveCoopMaskBand$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
