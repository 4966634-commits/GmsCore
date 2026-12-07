package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.heytap.health.watchface.business.creation.category.template.preview.h;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k1n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000f\u0010\u0010Jb\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 JP\u0010(\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\t2\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b(\u0010)JF\u0010*\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotPreviewPipeline;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "screenW", "screenH", "", "includeBackground", "isMultiImage", "", "backplateItems", "Landroid/graphics/Bitmap;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIZZLjava/util/List;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "Landroid/widget/FrameLayout;", "previewHost", "template", "shouldPlay", "", "maskOutsideVideoAlpha", "Lkotlin/Function0;", "onFocusedOverlayAdded", "Lkotlin/Function1;", "", "", "onFocusedOverlayId", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Landroid/widget/FrameLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "logTag", "liveMask", "previewHostWidth", "previewHostHeight", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;ZIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/azm;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSlotPreviewPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSlotPreviewPipeline.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotPreviewPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateSlotPreviewPipeline {

    @NotNull
    public static final TemplateSlotPreviewPipeline a = new TemplateSlotPreviewPipeline();

    public static /* synthetic */ Object e(TemplateSlotPreviewPipeline templateSlotPreviewPipeline, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, FrameLayout frameLayout, TemplateImageItem templateImageItem, boolean z, float f, Function0 function0, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            f = 0.5f;
        }
        return templateSlotPreviewPipeline.d(aVar, frameLayout, templateImageItem, z2, f, (i & 32) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.o1n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TemplateSlotPreviewPipeline.f());
            }
        } : function0, (i & 64) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.p1n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TemplateSlotPreviewPipeline.g(((Long) obj2).longValue());
            }
        } : function1, continuation);
    }

    public static final boolean f() {
        return true;
    }

    public static final Unit g(long j) {
        return Unit.INSTANCE;
    }

    public static final Unit h(Ref.LongRef longRef, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, dzd.MaskedSlotVideo maskedSlotVideo, int i, Function0 function0, Function1 function1) {
        long jC1 = aVar.c1(maskedSlotVideo, i);
        longRef.element = jC1;
        if (jC1 >= 0) {
            aVar.i0(jC1);
            if (((Boolean) function0.invoke()).booleanValue()) {
                function1.invoke(Long.valueOf(longRef.element));
            } else {
                longRef.element = -1L;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Bitmap l(TemplateSlotPreviewPipeline templateSlotPreviewPipeline, TemplateImageItem templateImageItem, int i, int i2, boolean z, boolean z2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            templateImageItem = null;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        if ((i3 & 32) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        return templateSlotPreviewPipeline.k(templateImageItem, i, i2, z, z2, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04c4  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, @NotNull FrameLayout frameLayout, @NotNull TemplateImageItem templateImageItem, boolean z, float f, @NotNull Function0<Boolean> function0, @NotNull Function1<? super Long, Unit> function1, @NotNull Continuation<? super Boolean> continuation) {
        TemplateSlotPreviewPipeline$renderEditVideo$1 templateSlotPreviewPipeline$renderEditVideo$1;
        String sourceUri;
        int width;
        boolean z2;
        int height;
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        FrameLayout frameLayout2;
        Function0<Boolean> function02;
        Pair<Integer, Integer> pair;
        int i;
        int i2;
        Function1<? super Long, Unit> function12;
        TemplateImageItem templateImageItem2;
        dzd.MaskedSlotVideo maskedSlotVideo;
        boolean z3;
        Bitmap bitmap;
        float f2;
        boolean z4;
        Bitmap bitmap2;
        boolean z5;
        int i3;
        TemplateImageItem templateImageItem3;
        dzd.MaskedSlotVideo maskedSlotVideo2;
        TemplateSlotLivePreviewRenderer templateSlotLivePreviewRenderer;
        String str;
        Bitmap bitmap3;
        final com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        final int i4;
        float f3;
        FrameLayout frameLayout3;
        TemplateImageItem templateImageItem4;
        boolean z6;
        int i5;
        final dzd.MaskedSlotVideo maskedSlotVideo3;
        String str2;
        int i6;
        boolean z7;
        Object objV0;
        int i7;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3;
        boolean z8;
        float f4;
        TemplateImageItem templateImageItem5;
        int i8;
        Ref.LongRef longRef;
        int i9;
        Function0<Boolean> function03;
        Function1<? super Long, Unit> function13;
        int i10;
        FrameLayout frameLayout4;
        boolean zBooleanValue;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z9;
        Ref.LongRef longRef2;
        TemplateImageItem templateImageItem6;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar4;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar5 = aVar;
        if (continuation instanceof TemplateSlotPreviewPipeline$renderEditVideo$1) {
            templateSlotPreviewPipeline$renderEditVideo$1 = (TemplateSlotPreviewPipeline$renderEditVideo$1) continuation;
            int i15 = templateSlotPreviewPipeline$renderEditVideo$1.label;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                templateSlotPreviewPipeline$renderEditVideo$1.label = i15 - Integer.MIN_VALUE;
            } else {
                templateSlotPreviewPipeline$renderEditVideo$1 = new TemplateSlotPreviewPipeline$renderEditVideo$1(this, continuation);
            }
        }
        TemplateSlotPreviewPipeline$renderEditVideo$1 templateSlotPreviewPipeline$renderEditVideo$12 = templateSlotPreviewPipeline$renderEditVideo$1;
        Object obj = templateSlotPreviewPipeline$renderEditVideo$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i16 = templateSlotPreviewPipeline$renderEditVideo$12.label;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hnp.d("TemplateSlotPreviewPipeline", "renderEditVideo widgetId=" + templateImageItem.getWidgetId() + " stage+overlay dof=" + templateImageItem.getDofEnabled() + " stroke=" + templateImageItem.getStrokeParams().getEnabled());
            if (!templateImageItem.isVideoSlot() || (sourceUri = templateImageItem.getSourceUri()) == null || StringsKt.isBlank(sourceUri)) {
                return Boxing.boxBoolean(false);
            }
            int iCoerceAtLeast3 = RangesKt.coerceAtLeast(frameLayout.getWidth(), 1);
            int iCoerceAtLeast4 = RangesKt.coerceAtLeast(frameLayout.getHeight(), 1);
            dzd.MaskedSlotVideo maskedSlotVideoA = k1n.a.a(templateImageItem, iCoerceAtLeast3, iCoerceAtLeast4, frameLayout.getContext(), f);
            if (maskedSlotVideoA == null) {
                hnp.g("TemplateSlotPreviewPipeline", "renderEditVideo buildOverlay failed widgetId=" + templateImageItem.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            Pair<Integer, Integer> pairK = erm.a.k(frameLayout.getContext(), templateImageItem, e3n.j(templateImageItem), g3n.a.b(templateImageItem));
            Bitmap origin = templateImageItem.getOrigin();
            if (origin == null || origin.isRecycled() || origin.getWidth() <= 0 || origin.getHeight() <= 0) {
                origin = null;
            }
            if (pairK != null) {
                Integer numBoxInt = Boxing.boxInt(pairK.getFirst().intValue());
                if (numBoxInt.intValue() <= 0) {
                    numBoxInt = null;
                }
                if (numBoxInt != null) {
                    width = numBoxInt.intValue();
                }
                if (pairK != null) {
                    Integer numBoxInt2 = Boxing.boxInt(pairK.getSecond().intValue());
                    if (numBoxInt2.intValue() <= 0) {
                        numBoxInt2 = null;
                    }
                    if (numBoxInt2 != null) {
                        height = numBoxInt2.intValue();
                    }
                    z2 = false;
                    aVar5.l(z2);
                    aVar5.e0(z2, null);
                    iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar5;
                    frameLayout2 = frameLayout;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$1 = frameLayout2;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem;
                    function02 = function0;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$3 = function02;
                    pair = pairK;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$4 = function1;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$5 = maskedSlotVideoA;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(origin);
                    templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z;
                    templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$0 = iCoerceAtLeast3;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$1 = iCoerceAtLeast4;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$2 = width;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$3 = height;
                    templateSlotPreviewPipeline$renderEditVideo$12.label = 1;
                    if (aVar5.p(iCoerceAtLeast, iCoerceAtLeast2, templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
                        i = iCoerceAtLeast3;
                        i2 = iCoerceAtLeast4;
                        function12 = function1;
                        templateImageItem2 = templateImageItem;
                        maskedSlotVideo = maskedSlotVideoA;
                        z3 = z;
                        bitmap = origin;
                        f2 = f;
                    }
                    return coroutine_suspended;
                }
                if (origin == null) {
                    height = origin.getHeight();
                    z2 = false;
                    aVar5.l(z2);
                    aVar5.e0(z2, null);
                    iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar5;
                    frameLayout2 = frameLayout;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$1 = frameLayout2;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem;
                    function02 = function0;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$3 = function02;
                    pair = pairK;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$4 = function1;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$5 = maskedSlotVideoA;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(origin);
                    templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z;
                    templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$0 = iCoerceAtLeast3;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$1 = iCoerceAtLeast4;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$2 = width;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$3 = height;
                    templateSlotPreviewPipeline$renderEditVideo$12.label = 1;
                    if (aVar5.p(iCoerceAtLeast, iCoerceAtLeast2, templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                z2 = false;
                height = iCoerceAtLeast4;
                aVar5.l(z2);
                aVar5.e0(z2, null);
                iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
                iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
                templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar5;
                frameLayout2 = frameLayout;
                templateSlotPreviewPipeline$renderEditVideo$12.L$1 = frameLayout2;
                templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem;
                function02 = function0;
                templateSlotPreviewPipeline$renderEditVideo$12.L$3 = function02;
                pair = pairK;
                templateSlotPreviewPipeline$renderEditVideo$12.L$4 = function1;
                templateSlotPreviewPipeline$renderEditVideo$12.L$5 = maskedSlotVideoA;
                templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(origin);
                templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z;
                templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f;
                templateSlotPreviewPipeline$renderEditVideo$12.I$0 = iCoerceAtLeast3;
                templateSlotPreviewPipeline$renderEditVideo$12.I$1 = iCoerceAtLeast4;
                templateSlotPreviewPipeline$renderEditVideo$12.I$2 = width;
                templateSlotPreviewPipeline$renderEditVideo$12.I$3 = height;
                templateSlotPreviewPipeline$renderEditVideo$12.label = 1;
                if (aVar5.p(iCoerceAtLeast, iCoerceAtLeast2, templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            width = origin != null ? origin.getWidth() : iCoerceAtLeast3;
            if (pairK != null) {
            }
            if (origin == null) {
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    int i17 = templateSlotPreviewPipeline$renderEditVideo$12.I$3;
                    i3 = templateSlotPreviewPipeline$renderEditVideo$12.I$2;
                    i2 = templateSlotPreviewPipeline$renderEditVideo$12.I$1;
                    i = templateSlotPreviewPipeline$renderEditVideo$12.I$0;
                    f2 = templateSlotPreviewPipeline$renderEditVideo$12.F$0;
                    boolean z10 = templateSlotPreviewPipeline$renderEditVideo$12.Z$0;
                    Bitmap bitmap4 = (Bitmap) templateSlotPreviewPipeline$renderEditVideo$12.L$7;
                    Pair<Integer, Integer> pair2 = (Pair) templateSlotPreviewPipeline$renderEditVideo$12.L$6;
                    maskedSlotVideo2 = (dzd.MaskedSlotVideo) templateSlotPreviewPipeline$renderEditVideo$12.L$5;
                    function12 = (Function1) templateSlotPreviewPipeline$renderEditVideo$12.L$4;
                    function02 = (Function0) templateSlotPreviewPipeline$renderEditVideo$12.L$3;
                    templateImageItem3 = (TemplateImageItem) templateSlotPreviewPipeline$renderEditVideo$12.L$2;
                    FrameLayout frameLayout5 = (FrameLayout) templateSlotPreviewPipeline$renderEditVideo$12.L$1;
                    aVar5 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateSlotPreviewPipeline$renderEditVideo$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    z4 = false;
                    z5 = z10;
                    pair = pair2;
                    height = i17;
                    frameLayout2 = frameLayout5;
                    bitmap2 = bitmap4;
                    templateSlotLivePreviewRenderer = TemplateSlotLivePreviewRenderer.a;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar5;
                    str = "TemplateSlotPreviewPipeline";
                    templateSlotPreviewPipeline$renderEditVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout2);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem3;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$3 = function02;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$4 = function12;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$5 = maskedSlotVideo2;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap2);
                    templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z5;
                    templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f2;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$0 = i;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$1 = i2;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$2 = i3;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$3 = height;
                    templateSlotPreviewPipeline$renderEditVideo$12.label = 3;
                    if (templateSlotLivePreviewRenderer.a(aVar5, frameLayout2, templateImageItem3, templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
                        bitmap3 = bitmap2;
                        aVar2 = aVar5;
                        i4 = i;
                        f3 = f2;
                        frameLayout3 = frameLayout2;
                        templateImageItem4 = templateImageItem3;
                        z6 = z5;
                        i5 = height;
                        maskedSlotVideo3 = maskedSlotVideo2;
                        final Function1<? super Long, Unit> function14 = function12;
                        final Function0<Boolean> function04 = function02;
                        final Ref.LongRef longRef3 = new Ref.LongRef();
                        longRef3.element = -1L;
                        String str3 = "edit_" + templateImageItem4.getWidgetId();
                        Function0 function05 = new Function0() { // from class: com.oplus.aiunit.vision.n1n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TemplateSlotPreviewPipeline.h(longRef3, aVar2, maskedSlotVideo3, i4, function04, function14);
                            }
                        };
                        templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar2;
                        templateSlotPreviewPipeline$renderEditVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout3);
                        templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem4;
                        templateSlotPreviewPipeline$renderEditVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(function04);
                        templateSlotPreviewPipeline$renderEditVideo$12.L$4 = SpillingKt.nullOutSpilledVariable(function14);
                        templateSlotPreviewPipeline$renderEditVideo$12.L$5 = SpillingKt.nullOutSpilledVariable(maskedSlotVideo3);
                        templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                        templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap3);
                        templateSlotPreviewPipeline$renderEditVideo$12.L$8 = longRef3;
                        templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z6;
                        templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f3;
                        templateSlotPreviewPipeline$renderEditVideo$12.I$0 = i4;
                        templateSlotPreviewPipeline$renderEditVideo$12.I$1 = i2;
                        templateSlotPreviewPipeline$renderEditVideo$12.I$2 = i3;
                        templateSlotPreviewPipeline$renderEditVideo$12.I$3 = i5;
                        templateSlotPreviewPipeline$renderEditVideo$12.label = 4;
                        float f5 = f3;
                        TemplateImageItem templateImageItem7 = templateImageItem4;
                        boolean z11 = z6;
                        int i18 = i2;
                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar6 = aVar2;
                        str2 = str;
                        FrameLayout frameLayout6 = frameLayout3;
                        i6 = 5;
                        z7 = true;
                        objV0 = com.heytap.health.watchface.business.creation.category.template.preview.session.a.V0(aVar6, "editVideoStageOverlay", str3, false, 0, false, false, null, function05, templateSlotPreviewPipeline$renderEditVideo$12, 64, null);
                        if (objV0 != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i16 == 3) {
                    int i19 = templateSlotPreviewPipeline$renderEditVideo$12.I$3;
                    i3 = templateSlotPreviewPipeline$renderEditVideo$12.I$2;
                    i2 = templateSlotPreviewPipeline$renderEditVideo$12.I$1;
                    int i20 = templateSlotPreviewPipeline$renderEditVideo$12.I$0;
                    float f6 = templateSlotPreviewPipeline$renderEditVideo$12.F$0;
                    boolean z12 = templateSlotPreviewPipeline$renderEditVideo$12.Z$0;
                    Bitmap bitmap5 = (Bitmap) templateSlotPreviewPipeline$renderEditVideo$12.L$7;
                    Pair<Integer, Integer> pair3 = (Pair) templateSlotPreviewPipeline$renderEditVideo$12.L$6;
                    maskedSlotVideo2 = (dzd.MaskedSlotVideo) templateSlotPreviewPipeline$renderEditVideo$12.L$5;
                    function12 = (Function1) templateSlotPreviewPipeline$renderEditVideo$12.L$4;
                    function02 = (Function0) templateSlotPreviewPipeline$renderEditVideo$12.L$3;
                    TemplateImageItem templateImageItem8 = (TemplateImageItem) templateSlotPreviewPipeline$renderEditVideo$12.L$2;
                    FrameLayout frameLayout7 = (FrameLayout) templateSlotPreviewPipeline$renderEditVideo$12.L$1;
                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar7 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateSlotPreviewPipeline$renderEditVideo$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    i5 = i19;
                    z4 = false;
                    aVar2 = aVar7;
                    i4 = i20;
                    f3 = f6;
                    z6 = z12;
                    bitmap3 = bitmap5;
                    templateImageItem4 = templateImageItem8;
                    pair = pair3;
                    str = "TemplateSlotPreviewPipeline";
                    frameLayout3 = frameLayout7;
                    maskedSlotVideo3 = maskedSlotVideo2;
                    final Function1 function142 = function12;
                    final Function0 function042 = function02;
                    final Ref.LongRef longRef32 = new Ref.LongRef();
                    longRef32.element = -1L;
                    String str32 = "edit_" + templateImageItem4.getWidgetId();
                    Function0 function052 = new Function0() { // from class: com.oplus.aiunit.vision.n1n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TemplateSlotPreviewPipeline.h(longRef32, aVar2, maskedSlotVideo3, i4, function042, function142);
                        }
                    };
                    templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar2;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout3);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem4;
                    templateSlotPreviewPipeline$renderEditVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(function042);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$4 = SpillingKt.nullOutSpilledVariable(function142);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$5 = SpillingKt.nullOutSpilledVariable(maskedSlotVideo3);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap3);
                    templateSlotPreviewPipeline$renderEditVideo$12.L$8 = longRef32;
                    templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z6;
                    templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f3;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$0 = i4;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$1 = i2;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$2 = i3;
                    templateSlotPreviewPipeline$renderEditVideo$12.I$3 = i5;
                    templateSlotPreviewPipeline$renderEditVideo$12.label = 4;
                    float f52 = f3;
                    TemplateImageItem templateImageItem72 = templateImageItem4;
                    boolean z112 = z6;
                    int i182 = i2;
                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar62 = aVar2;
                    str2 = str;
                    FrameLayout frameLayout62 = frameLayout3;
                    i6 = 5;
                    z7 = true;
                    objV0 = com.heytap.health.watchface.business.creation.category.template.preview.session.a.V0(aVar62, "editVideoStageOverlay", str32, false, 0, false, false, null, function052, templateSlotPreviewPipeline$renderEditVideo$12, 64, null);
                    if (objV0 != coroutine_suspended) {
                        i7 = i3;
                        aVar3 = aVar62;
                        z8 = z112;
                        f4 = f52;
                        templateImageItem5 = templateImageItem72;
                        i8 = i182;
                        longRef = longRef32;
                        i9 = i4;
                        function03 = function042;
                        function13 = function142;
                        i10 = i5;
                        frameLayout4 = frameLayout62;
                        zBooleanValue = ((Boolean) objV0).booleanValue();
                        if (zBooleanValue) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i16 != 4) {
                    if (i16 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = templateSlotPreviewPipeline$renderEditVideo$12.I$3;
                    i12 = templateSlotPreviewPipeline$renderEditVideo$12.I$2;
                    i13 = templateSlotPreviewPipeline$renderEditVideo$12.I$1;
                    i14 = templateSlotPreviewPipeline$renderEditVideo$12.I$0;
                    z9 = templateSlotPreviewPipeline$renderEditVideo$12.Z$0;
                    longRef2 = (Ref.LongRef) templateSlotPreviewPipeline$renderEditVideo$12.L$8;
                    templateImageItem6 = (TemplateImageItem) templateSlotPreviewPipeline$renderEditVideo$12.L$2;
                    aVar4 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateSlotPreviewPipeline$renderEditVideo$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = "TemplateSlotPreviewPipeline";
                    z7 = true;
                    z4 = false;
                    if (longRef2.element >= 0) {
                        hnp.g(str2, "renderEditVideo addOverlay failed widgetId=" + templateImageItem6.getWidgetId());
                        return Boxing.boxBoolean(z4);
                    }
                    String str4 = str2;
                    if (z9) {
                        aVar4.play();
                    }
                    hnp.a(str4, "renderEditVideo done widgetId=" + templateImageItem6.getWidgetId() + " overlayId=" + longRef2.element + " dof=" + templateImageItem6.getDofEnabled() + " play=" + z9 + " host=" + i14 + "x" + i13 + " stageAspect=" + i12 + "x" + i11);
                    return Boxing.boxBoolean(z7);
                }
                int i21 = templateSlotPreviewPipeline$renderEditVideo$12.I$3;
                int i22 = templateSlotPreviewPipeline$renderEditVideo$12.I$2;
                int i23 = templateSlotPreviewPipeline$renderEditVideo$12.I$1;
                int i24 = templateSlotPreviewPipeline$renderEditVideo$12.I$0;
                float f7 = templateSlotPreviewPipeline$renderEditVideo$12.F$0;
                boolean z13 = templateSlotPreviewPipeline$renderEditVideo$12.Z$0;
                Ref.LongRef longRef4 = (Ref.LongRef) templateSlotPreviewPipeline$renderEditVideo$12.L$8;
                Bitmap bitmap6 = (Bitmap) templateSlotPreviewPipeline$renderEditVideo$12.L$7;
                Pair<Integer, Integer> pair4 = (Pair) templateSlotPreviewPipeline$renderEditVideo$12.L$6;
                dzd.MaskedSlotVideo maskedSlotVideo4 = (dzd.MaskedSlotVideo) templateSlotPreviewPipeline$renderEditVideo$12.L$5;
                function13 = (Function1) templateSlotPreviewPipeline$renderEditVideo$12.L$4;
                function03 = (Function0) templateSlotPreviewPipeline$renderEditVideo$12.L$3;
                TemplateImageItem templateImageItem9 = (TemplateImageItem) templateSlotPreviewPipeline$renderEditVideo$12.L$2;
                FrameLayout frameLayout8 = (FrameLayout) templateSlotPreviewPipeline$renderEditVideo$12.L$1;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar8 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateSlotPreviewPipeline$renderEditVideo$12.L$0;
                ResultKt.throwOnFailure(obj);
                z4 = false;
                maskedSlotVideo3 = maskedSlotVideo4;
                bitmap3 = bitmap6;
                pair = pair4;
                str2 = "TemplateSlotPreviewPipeline";
                z7 = true;
                templateImageItem5 = templateImageItem9;
                aVar3 = aVar8;
                z8 = z13;
                longRef = longRef4;
                i6 = 5;
                i9 = i24;
                f4 = f7;
                objV0 = obj;
                i8 = i23;
                frameLayout4 = frameLayout8;
                i7 = i22;
                i10 = i21;
                zBooleanValue = ((Boolean) objV0).booleanValue();
                if (zBooleanValue) {
                    return Boxing.boxBoolean(z4);
                }
                templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar3;
                templateSlotPreviewPipeline$renderEditVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout4);
                templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem5;
                templateSlotPreviewPipeline$renderEditVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(function03);
                templateSlotPreviewPipeline$renderEditVideo$12.L$4 = SpillingKt.nullOutSpilledVariable(function13);
                templateSlotPreviewPipeline$renderEditVideo$12.L$5 = SpillingKt.nullOutSpilledVariable(maskedSlotVideo3);
                templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap3);
                templateSlotPreviewPipeline$renderEditVideo$12.L$8 = longRef;
                templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z8;
                templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f4;
                templateSlotPreviewPipeline$renderEditVideo$12.I$0 = i9;
                templateSlotPreviewPipeline$renderEditVideo$12.I$1 = i8;
                templateSlotPreviewPipeline$renderEditVideo$12.I$2 = i7;
                templateSlotPreviewPipeline$renderEditVideo$12.I$3 = i10;
                templateSlotPreviewPipeline$renderEditVideo$12.Z$1 = zBooleanValue;
                templateSlotPreviewPipeline$renderEditVideo$12.label = i6;
                if (aVar3.K(templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
                    i11 = i10;
                    i12 = i7;
                    i13 = i8;
                    i14 = i9;
                    z9 = z8;
                    longRef2 = longRef;
                    templateImageItem6 = templateImageItem5;
                    aVar4 = aVar3;
                    if (longRef2.element >= 0) {
                    }
                }
                return coroutine_suspended;
            }
            int i25 = templateSlotPreviewPipeline$renderEditVideo$12.I$3;
            int i26 = templateSlotPreviewPipeline$renderEditVideo$12.I$2;
            i2 = templateSlotPreviewPipeline$renderEditVideo$12.I$1;
            i = templateSlotPreviewPipeline$renderEditVideo$12.I$0;
            f2 = templateSlotPreviewPipeline$renderEditVideo$12.F$0;
            boolean z14 = templateSlotPreviewPipeline$renderEditVideo$12.Z$0;
            Bitmap bitmap7 = (Bitmap) templateSlotPreviewPipeline$renderEditVideo$12.L$7;
            Pair<Integer, Integer> pair5 = (Pair) templateSlotPreviewPipeline$renderEditVideo$12.L$6;
            dzd.MaskedSlotVideo maskedSlotVideo5 = (dzd.MaskedSlotVideo) templateSlotPreviewPipeline$renderEditVideo$12.L$5;
            function12 = (Function1) templateSlotPreviewPipeline$renderEditVideo$12.L$4;
            function02 = (Function0) templateSlotPreviewPipeline$renderEditVideo$12.L$3;
            templateImageItem2 = (TemplateImageItem) templateSlotPreviewPipeline$renderEditVideo$12.L$2;
            FrameLayout frameLayout9 = (FrameLayout) templateSlotPreviewPipeline$renderEditVideo$12.L$1;
            aVar5 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateSlotPreviewPipeline$renderEditVideo$12.L$0;
            ResultKt.throwOnFailure(obj);
            pair = pair5;
            maskedSlotVideo = maskedSlotVideo5;
            height = i25;
            bitmap = bitmap7;
            width = i26;
            z3 = z14;
            frameLayout2 = frameLayout9;
        }
        z4 = false;
        FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, Boxing.boxBoolean(false), null, null, null, 119, null);
        bitmap2 = bitmap;
        templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar5;
        templateSlotPreviewPipeline$renderEditVideo$12.L$1 = frameLayout2;
        templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem2;
        templateSlotPreviewPipeline$renderEditVideo$12.L$3 = function02;
        templateSlotPreviewPipeline$renderEditVideo$12.L$4 = function12;
        templateSlotPreviewPipeline$renderEditVideo$12.L$5 = maskedSlotVideo;
        dzd.MaskedSlotVideo maskedSlotVideo6 = maskedSlotVideo;
        templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
        templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap2);
        templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z3;
        templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f2;
        templateSlotPreviewPipeline$renderEditVideo$12.I$0 = i;
        templateSlotPreviewPipeline$renderEditVideo$12.I$1 = i2;
        templateSlotPreviewPipeline$renderEditVideo$12.I$2 = width;
        templateSlotPreviewPipeline$renderEditVideo$12.I$3 = height;
        templateSlotPreviewPipeline$renderEditVideo$12.label = 2;
        if (aVar5.e(fusedStageApplySpec, templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
            z5 = z3;
            i3 = width;
            templateImageItem3 = templateImageItem2;
            maskedSlotVideo2 = maskedSlotVideo6;
            templateSlotLivePreviewRenderer = TemplateSlotLivePreviewRenderer.a;
            templateSlotPreviewPipeline$renderEditVideo$12.L$0 = aVar5;
            str = "TemplateSlotPreviewPipeline";
            templateSlotPreviewPipeline$renderEditVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout2);
            templateSlotPreviewPipeline$renderEditVideo$12.L$2 = templateImageItem3;
            templateSlotPreviewPipeline$renderEditVideo$12.L$3 = function02;
            templateSlotPreviewPipeline$renderEditVideo$12.L$4 = function12;
            templateSlotPreviewPipeline$renderEditVideo$12.L$5 = maskedSlotVideo2;
            templateSlotPreviewPipeline$renderEditVideo$12.L$6 = SpillingKt.nullOutSpilledVariable(pair);
            templateSlotPreviewPipeline$renderEditVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmap2);
            templateSlotPreviewPipeline$renderEditVideo$12.Z$0 = z5;
            templateSlotPreviewPipeline$renderEditVideo$12.F$0 = f2;
            templateSlotPreviewPipeline$renderEditVideo$12.I$0 = i;
            templateSlotPreviewPipeline$renderEditVideo$12.I$1 = i2;
            templateSlotPreviewPipeline$renderEditVideo$12.I$2 = i3;
            templateSlotPreviewPipeline$renderEditVideo$12.I$3 = height;
            templateSlotPreviewPipeline$renderEditVideo$12.label = 3;
            if (templateSlotLivePreviewRenderer.a(aVar5, frameLayout2, templateImageItem3, templateSlotPreviewPipeline$renderEditVideo$12) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0195, code lost:
    
        if (r17.A0(r4, null, r11, r12, r7) == r8) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0282, code lost:
    
        if (r17.A0(r12, r2, r3, r4, r7) == r8) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, @NotNull TemplateImageItem templateImageItem, @NotNull TemplatePreviewFrame templatePreviewFrame, @NotNull String str, boolean z, int i, int i2, @NotNull Continuation<? super Boolean> continuation) {
        TemplateSlotPreviewPipeline$renderVpStatic$1 templateSlotPreviewPipeline$renderVpStatic$1;
        TemplateSlotPreviewPipeline templateSlotPreviewPipeline;
        boolean z2;
        if (continuation instanceof TemplateSlotPreviewPipeline$renderVpStatic$1) {
            templateSlotPreviewPipeline$renderVpStatic$1 = (TemplateSlotPreviewPipeline$renderVpStatic$1) continuation;
            int i3 = templateSlotPreviewPipeline$renderVpStatic$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateSlotPreviewPipeline$renderVpStatic$1.label = i3 - Integer.MIN_VALUE;
                templateSlotPreviewPipeline = this;
            } else {
                templateSlotPreviewPipeline = this;
                templateSlotPreviewPipeline$renderVpStatic$1 = new TemplateSlotPreviewPipeline$renderVpStatic$1(templateSlotPreviewPipeline, continuation);
            }
        }
        TemplateSlotPreviewPipeline$renderVpStatic$1 templateSlotPreviewPipeline$renderVpStatic$12 = templateSlotPreviewPipeline$renderVpStatic$1;
        Object obj = templateSlotPreviewPipeline$renderVpStatic$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateSlotPreviewPipeline$renderVpStatic$12.label;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i4 == 2) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z2 = true;
            return Boxing.boxBoolean(z2);
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            templateSlotPreviewPipeline$renderVpStatic$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            templateSlotPreviewPipeline$renderVpStatic$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            templateSlotPreviewPipeline$renderVpStatic$12.L$2 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
            templateSlotPreviewPipeline$renderVpStatic$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
            templateSlotPreviewPipeline$renderVpStatic$12.Z$0 = z;
            templateSlotPreviewPipeline$renderVpStatic$12.I$0 = i;
            templateSlotPreviewPipeline$renderVpStatic$12.I$1 = i2;
            templateSlotPreviewPipeline$renderVpStatic$12.label = 1;
            Object objJ = templateSlotPreviewPipeline.j(aVar, templateImageItem, templatePreviewFrame, str, i, i2, templateSlotPreviewPipeline$renderVpStatic$12);
            if (objJ != coroutine_suspended) {
                return objJ;
            }
        } else {
            ?? r11 = 0;
            r11 = 0;
            if (!templateImageItem.getStrokeParams().getEnabled() || templateImageItem.getDofEnabled()) {
                h.StaticRenderState aVarE = h.a.e(templateImageItem, templatePreviewFrame.getScreenWidth(), templatePreviewFrame.getScreenHeight());
                if (aVarE == null) {
                    hnp.b(str, "resolveVpStaticState is null");
                    return Boxing.boxBoolean(false);
                }
                g.VpStaticPreviewLayers aVarS = g.a.s(templateImageItem, templatePreviewFrame.getScreenWidth(), templatePreviewFrame.getScreenHeight());
                Bitmap bitmapA = aVarE.getBackground();
                if (aVarE.getDepthEnabled() && templateImageItem.getDofEnabled()) {
                    r11 = 1;
                }
                z2 = true;
                hnp.a(str, "vp_preview staticStage page=" + templatePreviewFrame.getPageId() + " mode=" + aVarS.getMode() + " source=" + aVarE.getSourceKind() + " depthOn=" + ((boolean) r11) + " bgSource=" + aVarS.getBgSource() + " fgSource=" + aVarS.getFgSource());
                Bitmap bitmapC = aVarE.getForeground();
                int screenWidth = templatePreviewFrame.getScreenWidth();
                int screenHeight = templatePreviewFrame.getScreenHeight();
                templateSlotPreviewPipeline$renderVpStatic$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                templateSlotPreviewPipeline$renderVpStatic$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateSlotPreviewPipeline$renderVpStatic$12.L$2 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
                templateSlotPreviewPipeline$renderVpStatic$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                templateSlotPreviewPipeline$renderVpStatic$12.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateSlotPreviewPipeline$renderVpStatic$12.L$5 = SpillingKt.nullOutSpilledVariable(aVarE);
                templateSlotPreviewPipeline$renderVpStatic$12.L$6 = SpillingKt.nullOutSpilledVariable(aVarS);
                templateSlotPreviewPipeline$renderVpStatic$12.L$7 = SpillingKt.nullOutSpilledVariable(bitmapA);
                templateSlotPreviewPipeline$renderVpStatic$12.Z$0 = z;
                templateSlotPreviewPipeline$renderVpStatic$12.I$0 = i;
                templateSlotPreviewPipeline$renderVpStatic$12.I$1 = i2;
                templateSlotPreviewPipeline$renderVpStatic$12.I$2 = r11;
                templateSlotPreviewPipeline$renderVpStatic$12.label = 3;
            } else {
                h.StaticRenderState aVarE2 = h.a.e(templateImageItem, templatePreviewFrame.getScreenWidth(), templatePreviewFrame.getScreenHeight());
                if (aVarE2 == null) {
                    hnp.b(str, "resolveVpStaticState is null stroke widgetId=" + templateImageItem.getWidgetId());
                    return Boxing.boxBoolean(false);
                }
                hnp.a(str, "vp_preview staticStrokeBaked page=" + templatePreviewFrame.getPageId() + " widgetId=" + templateImageItem.getWidgetId() + " bg=" + aVarE2.getBackground().getWidth() + "x" + aVarE2.getBackground().getHeight());
                Bitmap bitmapA2 = aVarE2.getBackground();
                int screenWidth2 = templatePreviewFrame.getScreenWidth();
                int screenHeight2 = templatePreviewFrame.getScreenHeight();
                templateSlotPreviewPipeline$renderVpStatic$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                templateSlotPreviewPipeline$renderVpStatic$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateSlotPreviewPipeline$renderVpStatic$12.L$2 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
                templateSlotPreviewPipeline$renderVpStatic$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                templateSlotPreviewPipeline$renderVpStatic$12.L$4 = SpillingKt.nullOutSpilledVariable(aVarE2);
                templateSlotPreviewPipeline$renderVpStatic$12.Z$0 = z;
                templateSlotPreviewPipeline$renderVpStatic$12.I$0 = i;
                templateSlotPreviewPipeline$renderVpStatic$12.I$1 = i2;
                templateSlotPreviewPipeline$renderVpStatic$12.label = 2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, @NotNull TemplateImageItem templateImageItem, @NotNull TemplatePreviewFrame templatePreviewFrame, @NotNull String str, int i, int i2, @NotNull Continuation<? super Boolean> continuation) {
        TemplateSlotPreviewPipeline$renderVpStaticLive$1 templateSlotPreviewPipeline$renderVpStaticLive$1;
        if (continuation instanceof TemplateSlotPreviewPipeline$renderVpStaticLive$1) {
            templateSlotPreviewPipeline$renderVpStaticLive$1 = (TemplateSlotPreviewPipeline$renderVpStaticLive$1) continuation;
            int i3 = templateSlotPreviewPipeline$renderVpStaticLive$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateSlotPreviewPipeline$renderVpStaticLive$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateSlotPreviewPipeline$renderVpStaticLive$1 = new TemplateSlotPreviewPipeline$renderVpStaticLive$1(this, continuation);
            }
        }
        TemplateSlotPreviewPipeline$renderVpStaticLive$1 templateSlotPreviewPipeline$renderVpStaticLive$12 = templateSlotPreviewPipeline$renderVpStaticLive$1;
        Object obj = templateSlotPreviewPipeline$renderVpStaticLive$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateSlotPreviewPipeline$renderVpStaticLive$12.label;
        boolean z = true;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            h.StaticRenderState aVarH = h.a.h(templateImageItem, templatePreviewFrame.getScreenWidth(), templatePreviewFrame.getScreenHeight());
            if (aVarH == null) {
                hnp.b(str, "resolveVpStaticStateLive is null widgetId=" + templateImageItem.getWidgetId());
                return Boxing.boxBoolean(false);
            }
            Integer numBoxInt = Boxing.boxInt(templateImageItem.getWidthPx());
            if (numBoxInt.intValue() <= 0) {
                numBoxInt = null;
            }
            int iIntValue = numBoxInt != null ? numBoxInt.intValue() : RangesKt.coerceAtLeast(templatePreviewFrame.getScreenWidth(), 1);
            Integer numBoxInt2 = Boxing.boxInt(templateImageItem.getHeightPx());
            if (numBoxInt2.intValue() <= 0) {
                numBoxInt2 = null;
            }
            int iIntValue2 = numBoxInt2 != null ? numBoxInt2.intValue() : RangesKt.coerceAtLeast(templatePreviewFrame.getScreenHeight(), 1);
            Integer numBoxInt3 = Boxing.boxInt(i);
            if (numBoxInt3.intValue() <= 0) {
                numBoxInt3 = null;
            }
            int iIntValue3 = numBoxInt3 != null ? numBoxInt3.intValue() : iIntValue;
            Integer numBoxInt4 = Boxing.boxInt(i2);
            Integer num = numBoxInt4.intValue() > 0 ? numBoxInt4 : null;
            int iIntValue4 = num != null ? num.intValue() : iIntValue2;
            String str2 = aVarH.getBackground().getWidth() + "x" + aVarH.getBackground().getHeight() + "|live";
            String strK = erm.a.K(templateImageItem, str2);
            String bgColor = templateImageItem.getBgColor();
            if (bgColor == null) {
                bgColor = "#000000";
            }
            hnp.a(str, "vp_preview staticLive page=" + templatePreviewFrame.getPageId() + " widgetId=" + templateImageItem.getWidgetId() + " source=" + aVarH.getSourceKind() + " host=" + iIntValue3 + "x" + iIntValue4 + " bg=" + aVarH.getBackground().getWidth() + "x" + aVarH.getBackground().getHeight() + " plate=null(overlay)");
            Bitmap bitmapA = aVarH.getBackground();
            Bitmap bitmapC = aVarH.getForeground();
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$2 = SpillingKt.nullOutSpilledVariable(templatePreviewFrame);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$4 = SpillingKt.nullOutSpilledVariable(aVarH);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$5 = SpillingKt.nullOutSpilledVariable(str2);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$6 = SpillingKt.nullOutSpilledVariable(strK);
            templateSlotPreviewPipeline$renderVpStaticLive$12.L$7 = SpillingKt.nullOutSpilledVariable(bgColor);
            templateSlotPreviewPipeline$renderVpStaticLive$12.I$0 = i;
            templateSlotPreviewPipeline$renderVpStaticLive$12.I$1 = i2;
            templateSlotPreviewPipeline$renderVpStaticLive$12.I$2 = iIntValue;
            templateSlotPreviewPipeline$renderVpStaticLive$12.I$3 = iIntValue2;
            templateSlotPreviewPipeline$renderVpStaticLive$12.I$4 = iIntValue3;
            templateSlotPreviewPipeline$renderVpStaticLive$12.I$5 = iIntValue4;
            z = true;
            templateSlotPreviewPipeline$renderVpStaticLive$12.label = 1;
            if (aVar.C0(templateImageItem, bitmapA, bitmapC, strK, false, bgColor, iIntValue3, iIntValue4, null, null, templateSlotPreviewPipeline$renderVpStaticLive$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }

    @Nullable
    public final Bitmap k(@Nullable TemplateImageItem item, int screenW, int screenH, boolean includeBackground, boolean isMultiImage, @NotNull List<TemplateImageItem> backplateItems) {
        Integer numValueOf;
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        if (!includeBackground) {
            hnp.a("TemplateSlotPreviewPipeline", "resolveVideoStaticBaseLayers skip edit includeBg=false");
            return null;
        }
        if (isMultiImage) {
            Bitmap bitmapB = b.a.b(backplateItems, screenW, screenH);
            Integer numValueOf2 = bitmapB != null ? Integer.valueOf(bitmapB.getWidth()) : null;
            numValueOf = bitmapB != null ? Integer.valueOf(bitmapB.getHeight()) : null;
            hnp.a("TemplateSlotPreviewPipeline", "resolveVideoStaticBaseLayers multi backplate=" + numValueOf2 + "x" + numValueOf + " items=" + backplateItems.size());
            return bitmapB;
        }
        if (item == null) {
            hnp.a("TemplateSlotPreviewPipeline", "resolveVideoStaticBaseLayers single missing item → null");
            return null;
        }
        if (item.isVideoSlot() && ((bgShadeMask = item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask))) {
            hnp.a("TemplateSlotPreviewPipeline", "resolveVideoStaticBaseLayers skip stale video bgPath widgetId=" + item.getWidgetId());
            return null;
        }
        Bitmap bitmapA = g.a.s(item, screenW, screenH).getBackground();
        if (bitmapA == null || bitmapA.isRecycled()) {
            bitmapA = null;
        }
        String widgetId = item.getWidgetId();
        Integer numValueOf3 = bitmapA != null ? Integer.valueOf(bitmapA.getWidth()) : null;
        numValueOf = bitmapA != null ? Integer.valueOf(bitmapA.getHeight()) : null;
        String bgPath = item.getBgPath();
        boolean z = bgPath == null || StringsKt.isBlank(bgPath);
        StringBuilder sb = new StringBuilder();
        sb.append("resolveVideoStaticBaseLayers single widgetId=");
        sb.append(widgetId);
        sb.append(" bg=");
        sb.append(numValueOf3);
        sb.append("x");
        sb.append(numValueOf);
        sb.append(" bgPath=");
        sb.append(!z);
        hnp.a("TemplateSlotPreviewPipeline", sb.toString());
        return bitmapA;
    }
}
