package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import androidx.core.view.ViewCompat;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.oplus.aiunit.vision.BRingLayout;
import com.oplus.aiunit.vision.dzd;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer$compose$2", f = "TemplateEditPlaceholderComposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateEditPlaceholderComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$compose$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,913:1\n1#2:914\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderComposer$compose$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateEditPlaceholderComposer.h>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TemplateEditPlaceholderComposer.Request $request;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPlaceholderComposer$compose$2(TemplateEditPlaceholderComposer.Request request, Context context, Continuation<? super TemplateEditPlaceholderComposer$compose$2> continuation) {
        super(2, continuation);
        this.$request = request;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateEditPlaceholderComposer$compose$2 templateEditPlaceholderComposer$compose$2 = new TemplateEditPlaceholderComposer$compose$2(this.$request, this.$context, continuation);
        templateEditPlaceholderComposer$compose$2.L$0 = obj;
        return templateEditPlaceholderComposer$compose$2;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x020e: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:79:0x021e, block:B:72:0x020e */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String sourceUri;
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$request.getHostWidth() <= 0 || this.$request.getHostHeight() <= 0) {
            return new TemplateEditPlaceholderComposer.h.Failure("edit placeholder invalid host=" + this.$request.getHostWidth() + "x" + this.$request.getHostHeight(), null, 2, null);
        }
        if (!this.$request.getItem().isVideoSlot() || (sourceUri = this.$request.getItem().getSourceUri()) == null || StringsKt.isBlank(sourceUri)) {
            return new TemplateEditPlaceholderComposer.h.Failure("edit placeholder video slot missing widgetId=" + this.$request.getItem().getWidgetId(), null, 2, null);
        }
        try {
            if (this.$request.getSlotOnly()) {
                return TemplateEditPlaceholderComposer.a.q(this.$context, this.$request);
            }
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                BRingLayout bRingLayoutL = this.$request.getRingPreviewParams().l(this.$request.getHostWidth(), this.$request.getHostHeight());
                TemplateEditPlaceholderComposer templateEditPlaceholderComposer = TemplateEditPlaceholderComposer.a;
                TemplateEditPlaceholderComposer.f fVarC = templateEditPlaceholderComposer.C(this.$request, bRingLayoutL);
                bitmapCreateBitmap = Bitmap.createBitmap(fVarC.getOutW(), fVarC.getOutH(), Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint(3);
                    dzd.MaskedSlotVideo maskedSlotVideoM = templateEditPlaceholderComposer.m(this.$context, this.$request, bRingLayoutL);
                    try {
                        if (maskedSlotVideoM == null) {
                            TemplateEditPlaceholderComposer.Request request = this.$request;
                            bitmapCreateBitmap.recycle();
                            try {
                                return new TemplateEditPlaceholderComposer.h.Failure("edit placeholder overlay spec missing widgetId=" + request.getItem().getWidgetId(), null, 2, null);
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                bitmapCreateBitmap = null;
                                TemplateEditPlaceholderComposer.h.Failure failure = new TemplateEditPlaceholderComposer.h.Failure("edit placeholder compose failed widgetId=" + this.$request.getItem().getWidgetId() + ": " + th.getMessage(), th);
                                if (bitmapCreateBitmap != null) {
                                    Bitmap bitmap2 = !bitmapCreateBitmap.isRecycled() ? bitmapCreateBitmap : null;
                                    if (bitmap2 != null) {
                                        bitmap2.recycle();
                                    }
                                }
                                return failure;
                            }
                        }
                        if (fVarC.getDrawARingContent()) {
                            templateEditPlaceholderComposer.x(canvas, this.$request, maskedSlotVideoM.getTextureWindow(), bRingLayoutL, paint);
                        } else {
                            canvas.drawColor(0);
                        }
                        canvas.save();
                        canvas.clipPath(templateEditPlaceholderComposer.k(fVarC.getBDest(), this.$request.getPresentationShape()));
                        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
                        TemplateEditPlaceholderComposer.c cVarT = templateEditPlaceholderComposer.t(this.$context, this.$request, maskedSlotVideoM, bRingLayoutL, fVarC.getBDest(), fVarC.getChromeOriginX(), fVarC.getChromeOriginY(), canvas, paint);
                        canvas.restore();
                        if (bitmapCreateBitmap == null) {
                            TemplateEditPlaceholderComposer.h.Failure failure2 = new TemplateEditPlaceholderComposer.h.Failure("edit placeholder output missing", null, 2, null);
                            if (bitmapCreateBitmap != null) {
                                Bitmap bitmap3 = bitmapCreateBitmap.isRecycled() ? null : bitmapCreateBitmap;
                                if (bitmap3 != null) {
                                    bitmap3.recycle();
                                }
                            }
                            return failure2;
                        }
                        hnp.d("TemplateEditPlaceholderComposer", "fact compose out=" + fVarC.getOutW() + "x" + fVarC.getOutH() + " aRing=" + fVarC.getDrawARingContent() + " siblingMs=" + cVarT.getSiblingMs() + " recipeMs=" + cVarT.getRecipeMs() + " chromeMs=" + cVarT.getChromeMs() + " chromeMemHit=" + cVarT.getChromeMemHit() + " totalMs=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                        return new TemplateEditPlaceholderComposer.h.Success(bitmapCreateBitmap, fVarC.getViewLeftPx(), fVarC.getViewTopPx(), fVarC.getOutW(), fVarC.getOutH());
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (CancellationException e4) {
                throw e4;
            } catch (Throwable th4) {
                th = th4;
                bitmapCreateBitmap = null;
            }
        } catch (Throwable th5) {
            if (bitmap != null) {
                Bitmap bitmap4 = !bitmap.isRecycled() ? bitmap : null;
                if (bitmap4 != null) {
                    bitmap4.recycle();
                }
            }
            throw th5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateEditPlaceholderComposer.h> continuation) {
        return ((TemplateEditPlaceholderComposer$compose$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
