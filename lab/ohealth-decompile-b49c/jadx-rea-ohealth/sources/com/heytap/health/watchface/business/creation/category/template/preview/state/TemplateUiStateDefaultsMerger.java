package com.heytap.health.watchface.business.creation.category.template.preview.state;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger;
import com.oplus.aiunit.vision.ColorChoice;
import com.oplus.aiunit.vision.FrameSlot;
import com.oplus.aiunit.vision.FrameSubSlot;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateFrameState;
import com.oplus.aiunit.vision.TemplateFrameSubContent;
import com.oplus.aiunit.vision.TemplateImageState;
import com.oplus.aiunit.vision.TemplateMultiCompositeState;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.TemplateWidgetState;
import com.oplus.aiunit.vision.TextColorOption;
import com.oplus.aiunit.vision.TextSlot;
import com.oplus.aiunit.vision.WidgetOption;
import com.oplus.aiunit.vision.WidgetSlot;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l78;
import com.oplus.aiunit.vision.n6n;
import com.oplus.aiunit.vision.n7n;
import com.oplus.aiunit.vision.ntm;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.spp;
import com.oplus.aiunit.vision.w53;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ]\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2>\u0010\u0019\u001a:\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010&\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0000¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)J9\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060,2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0012H\u0002¢\u0006\u0004\b-\u0010.J)\u00101\u001a\u00020/2\u0006\u0010\f\u001a\u00020/2\u0006\u0010\n\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u0002032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105JQ\u0010:\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u00010\u00042\u0006\u00108\u001a\u00020\u00042\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00122\u0006\u0010$\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u0010;J1\u0010=\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00120<2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020?2\u0006\u0010\f\u001a\u00020?2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010AJ!\u0010E\u001a\u0004\u0018\u00010C2\u000e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0BH\u0002¢\u0006\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger;", "", "<init>", "()V", "", "defaultColorId", "", "w", "(Ljava/lang/String;)I", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "current", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;)Lcom/oplus/aiunit/vision/x2n;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function2;", "", "Lcom/oplus/aiunit/vision/itm;", "Lkotlin/ParameterName;", "name", "loaded", "selected", "", "onLoaded", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/aiunit/vision/qnm;Lkotlin/jvm/functions/Function2;)V", "v", "(Lcom/oplus/aiunit/vision/qnm;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/s78;", "sub", "Lcom/oplus/aiunit/vision/com;", "loader", "", "loadBitmaps", "forceNoTint", "Lcom/oplus/aiunit/vision/mtm;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/s78;Lcom/oplus/aiunit/vision/com;ZZ)Lcom/oplus/aiunit/vision/mtm;", "y", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;)I", "Lcom/oplus/aiunit/vision/f2n;", "slots", "", "x", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/util/List;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/j2n;", "timeColorStyleCurrent", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/j2n;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)Lcom/oplus/aiunit/vision/j2n;", "Lcom/oplus/aiunit/vision/ltm;", "q", "(Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/qnm;)Lcom/oplus/aiunit/vision/ltm;", "id", "relatedId", "previewRel", "subSlots", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLcom/oplus/aiunit/vision/com;Z)Lcom/oplus/aiunit/vision/itm;", "Lkotlin/Pair;", "r", "(Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/qnm;)Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/z4n;", "u", "(Lcom/oplus/aiunit/vision/z4n;Lcom/oplus/aiunit/vision/qnm;)Lcom/oplus/aiunit/vision/z4n;", "Lkotlin/Function0;", "Landroid/graphics/Bitmap;", "block", "j", "(Lkotlin/jvm/functions/Function0;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateUiStateDefaultsMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateUiStateDefaultsMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,456:1\n1#2:457\n1869#3,2:458\n1761#3,3:460\n1563#3:463\n1634#3,3:464\n1208#3,2:467\n1236#3,4:469\n1563#3:473\n1634#3,3:474\n295#3,2:477\n295#3,2:479\n295#3,2:481\n1563#3:483\n1634#3,3:484\n1208#3,2:487\n1236#3,4:489\n1563#3:493\n1634#3,2:494\n1563#3:496\n1634#3,3:497\n1636#3:500\n1563#3:501\n1634#3,3:502\n1761#3,3:505\n295#3,2:508\n295#3,2:510\n1208#3,2:512\n1236#3,4:514\n1563#3:518\n1634#3,2:519\n295#3,2:521\n295#3,2:523\n295#3,2:525\n295#3,2:527\n1636#3:529\n*S KotlinDebug\n*F\n+ 1 TemplateUiStateDefaultsMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger\n*L\n119#1:458,2\n151#1:460,3\n163#1:463\n163#1:464,3\n196#1:467,2\n196#1:469,4\n197#1:473\n197#1:474,3\n211#1:477,2\n214#1:479,2\n215#1:481,2\n243#1:483\n243#1:484,3\n295#1:487,2\n295#1:489,4\n296#1:493\n296#1:494,2\n312#1:496\n312#1:497,3\n296#1:500\n364#1:501\n364#1:502,3\n385#1:505,3\n387#1:508,2\n400#1:510,2\n406#1:512,2\n406#1:514,4\n407#1:518\n407#1:519,2\n414#1:521,2\n415#1:523,2\n418#1:525,2\n419#1:527,2\n407#1:529\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateUiStateDefaultsMerger {

    @NotNull
    public static final TemplateUiStateDefaultsMerger a = new TemplateUiStateDefaultsMerger();

    public static final String k(com comVar, String rel) {
        String strD;
        Intrinsics.checkNotNullParameter(rel, "rel");
        if (StringsKt.isBlank(rel)) {
            return null;
        }
        return (comVar == null || (strD = comVar.d(rel)) == null) ? rel : strD;
    }

    public static final Bitmap l(com comVar, FrameSubSlot frameSubSlot) {
        return comVar.a(frameSubSlot.getBgMask());
    }

    public static final Bitmap m(com comVar, FrameSubSlot frameSubSlot) {
        return comVar.a(frameSubSlot.getFgMask());
    }

    public static final Bitmap n(com comVar, FrameSubSlot frameSubSlot) {
        return comVar.a(frameSubSlot.getVideoFgMask());
    }

    public static final Bitmap o(com comVar, FrameSubSlot frameSubSlot) {
        return comVar.a(frameSubSlot.getBorder());
    }

    public static final String t(boolean z, List<TextColorOption> list, String str) {
        return z ? n6n.a.i(str, list) : str;
    }

    public final TemplateFrameItem g(String id, String relatedId, String previewRel, List<FrameSubSlot> subSlots, boolean forceNoTint, com loader, boolean loadBitmaps) {
        String strD = StringsKt.isBlank(previewRel) ? null : loader != null ? loader.d(previewRel) : previewRel;
        List<FrameSubSlot> list = subSlots;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.p((FrameSubSlot) it.next(), loader, loadBitmaps, forceNoTint));
        }
        return new TemplateFrameItem(id, relatedId, strD, null, null, null, null, null, null, null, null, null, null, arrayList, 8184, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[PHI: r5
  0x002e: PHI (r5v7 java.lang.String) = (r5v4 java.lang.String), (r5v8 java.lang.String) binds: [B:18:0x0046, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8 A[PHI: r0
  0x00b8: PHI (r0v6 java.lang.String) = (r0v4 java.lang.String), (r0v7 java.lang.String) binds: [B:40:0x00d1, B:30:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bb  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateUiState h(@NotNull qnm template, @NotNull TemplateUiState current) {
        Pair<TemplateTextState, List<TemplateTextState>> pair;
        w53<ColorChoice> w53VarD;
        w53<ColorChoice> w53VarD2;
        String str;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(current, "current");
        Pair<TemplateTextState, List<TemplateTextState>> pairR = r(current, template);
        String strV = v(template);
        TemplateFrameState templateFrameStateQ = q(current, template);
        String timeColorStyleCurrent = current.getTimeColorStyleCurrent();
        if (timeColorStyleCurrent == null) {
            hen timePalette = template.getTimePalette();
            if (timePalette == null || (w53VarD = timePalette.d()) == null || (timeColorStyleCurrent = w53VarD.getDefaultId()) == null || StringsKt.isBlank(timeColorStyleCurrent)) {
                pair = pairR;
                timeColorStyleCurrent = null;
            } else {
                pair = pairR;
            }
        } else {
            if (StringsKt.isBlank(timeColorStyleCurrent)) {
                timeColorStyleCurrent = null;
            }
            if (timeColorStyleCurrent == null) {
            }
        }
        String strJ = template.j();
        TemplateImageState image = current.getImage();
        TemplateTimeRenderState templateTimeRenderStateS = s(current.getTimeRender(), template, timeColorStyleCurrent);
        TemplateTextState first = pair.getFirst();
        List<TemplateTextState> second = pair.getSecond();
        String slotId = pair.getFirst().getSlotId();
        if (StringsKt.isBlank(slotId)) {
            slotId = current.getSelectedTextSlotId();
        }
        TemplateWidgetState templateWidgetStateU = u(current.getWidget(), template);
        TemplateMultiCompositeState templateMultiCompositeState = new TemplateMultiCompositeState(null, null, null, 0L, null, 31, null);
        String str2 = slotId;
        int iY = y(template, current);
        Map<String, Integer> mapX = x(template, current, pair.getSecond());
        String textColorStyleCurrent = current.getTextColorStyleCurrent();
        if (textColorStyleCurrent == null) {
            n7n textPalette = template.getTextPalette();
            str = (textPalette == null || (w53VarD2 = textPalette.d()) == null || (textColorStyleCurrent = w53VarD2.getDefaultId()) == null || StringsKt.isBlank(textColorStyleCurrent)) ? null : textColorStyleCurrent;
        } else {
            if (StringsKt.isBlank(textColorStyleCurrent)) {
                textColorStyleCurrent = null;
            }
            if (textColorStyleCurrent == null) {
            }
        }
        return TemplateUiState.b(current, strJ, template, strV, image, templateTimeRenderStateS, first, second, str2, 0, null, iY, null, mapX, templateFrameStateQ, templateWidgetStateU, null, templateMultiCompositeState, null, str, timeColorStyleCurrent, 166656, null);
    }

    public final void i(@NotNull CoroutineScope scope, @NotNull qnm template, @NotNull Function2<? super List<TemplateFrameItem>, ? super TemplateFrameItem, Unit> onLoaded) {
        com assetLoader;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(onLoaded, "onLoaded");
        l78 framePalette = template.getFramePalette();
        if (framePalette == null || (assetLoader = template.getAssetLoader()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TemplateUiStateDefaultsMerger$loadFrameBitmaps$1(framePalette, onLoaded, assetLoader, null), 3, null);
    }

    public final Bitmap j(Function0<Bitmap> block) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(block.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateEditViewModel", "loadSafe failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        return (Bitmap) objM4889constructorimpl;
    }

    @NotNull
    public final TemplateFrameSubContent p(@NotNull final FrameSubSlot sub, @Nullable final com loader, boolean loadBitmaps, boolean forceNoTint) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.y2n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateUiStateDefaultsMerger.k(loader, (String) obj);
            }
        };
        String str = (String) function1.invoke(sub.getBgMask());
        String str2 = (String) function1.invoke(sub.getBgShadeMask());
        String str3 = (String) function1.invoke(sub.getFgMask());
        String str4 = (String) function1.invoke(sub.getVideoFgMask());
        String str5 = (String) function1.invoke(sub.getBorder());
        Bitmap bitmapJ = null;
        Bitmap bitmapJ2 = (!loadBitmaps || loader == null) ? null : j(new Function0() { // from class: com.oplus.aiunit.vision.z2n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateUiStateDefaultsMerger.l(loader, sub);
            }
        });
        Bitmap bitmapJ3 = (!loadBitmaps || loader == null) ? null : j(new Function0() { // from class: com.oplus.aiunit.vision.a3n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateUiStateDefaultsMerger.m(loader, sub);
            }
        });
        Bitmap bitmapJ4 = (!loadBitmaps || loader == null) ? null : j(new Function0() { // from class: com.oplus.aiunit.vision.b3n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateUiStateDefaultsMerger.n(loader, sub);
            }
        });
        if (loadBitmaps && loader != null) {
            bitmapJ = j(new Function0() { // from class: com.oplus.aiunit.vision.c3n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TemplateUiStateDefaultsMerger.o(loader, sub);
                }
            });
        }
        return new TemplateFrameSubContent(str, str2, forceNoTint, str3, str4, str5, bitmapJ2, bitmapJ3, bitmapJ4, bitmapJ, ntm.b(sub.e()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateFrameState q(TemplateUiState current, qnm template) {
        TemplateFrameItem templateFrameItem;
        TemplateFrameItem next;
        l78 framePalette = template.getFramePalette();
        if (framePalette == null) {
            return current.getFrame();
        }
        com assetLoader = template.getAssetLoader();
        List<TemplateFrameItem> listC = current.getFrame().c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listC, 10)), 16));
        for (Object obj : listC) {
            linkedHashMap.put(((TemplateFrameItem) obj).getId(), obj);
        }
        List<FrameSlot> listD = framePalette.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        for (FrameSlot frameSlot : listD) {
            TemplateFrameItem templateFrameItemG = (TemplateFrameItem) linkedHashMap.get(frameSlot.getId());
            if (templateFrameItemG == null) {
                templateFrameItemG = a.g(frameSlot.getId(), frameSlot.getRelatedId(), frameSlot.j(), frameSlot.p(), frameSlot.f(), assetLoader, false);
            }
            arrayList.add(templateFrameItemG);
        }
        String strE = framePalette.e();
        TemplateFrameItem templateFrameItem2 = null;
        if (framePalette.getShowTab()) {
            TemplateFrameItem selectedItem = current.getFrame().getSelectedItem();
            if (selectedItem != null) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = 0;
                        break;
                    }
                    next = it.next();
                    TemplateFrameItem templateFrameItem3 = (TemplateFrameItem) next;
                    if (templateFrameItem3.getId() != null && Intrinsics.areEqual(templateFrameItem3.getId(), selectedItem.getId())) {
                        break;
                    }
                }
                TemplateFrameItem templateFrameItem4 = next;
                if (templateFrameItem4 != null) {
                    templateFrameItem = templateFrameItem4;
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ?? next2 = it2.next();
                        if (Intrinsics.areEqual(((TemplateFrameItem) next2).getId(), strE)) {
                            templateFrameItem2 = next2;
                            break;
                        }
                    }
                    templateFrameItem = templateFrameItem2;
                    if (templateFrameItem == null) {
                        templateFrameItem = (TemplateFrameItem) CollectionsKt.firstOrNull((List) arrayList);
                    }
                }
            }
        } else {
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                ?? next3 = it3.next();
                if (Intrinsics.areEqual(((TemplateFrameItem) next3).getId(), strE)) {
                    templateFrameItem2 = next3;
                    break;
                }
            }
            templateFrameItem = templateFrameItem2;
            if (templateFrameItem == null) {
                templateFrameItem = (TemplateFrameItem) CollectionsKt.firstOrNull((List) arrayList);
            }
        }
        return new TemplateFrameState(arrayList, templateFrameItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0100 A[LOOP:2: B:50:0x00fa->B:52:0x0100, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<TemplateTextState, List<TemplateTextState>> r(TemplateUiState current, qnm template) {
        Object obj;
        String relatedId;
        String dataSourceId;
        String text;
        boolean z;
        Iterator<ColorChoice> it;
        Iterator it2;
        String colorHex;
        ColorChoice colorChoice;
        TextSlot textSlot;
        String textColor;
        String fontId;
        Integer fontWeight;
        Float fontSize;
        Float centerX;
        Float centerY;
        Float widthPx;
        Float heightPx;
        n7n textPalette = template.getTextPalette();
        if (textPalette == null) {
            return TuplesKt.to(current.getText(), current.o());
        }
        boolean zE = nva.a.e(template);
        List<TemplateTextState> listO = current.o();
        int i = 10;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listO, 10)), 16));
        for (Object obj2 : listO) {
            linkedHashMap.put(((TemplateTextState) obj2).getSlotId(), obj2);
        }
        List<TextSlot> listJ = textPalette.j();
        List<TemplateTextState> arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(listJ, 10));
        Iterator it3 = listJ.iterator();
        while (it3.hasNext()) {
            TextSlot textSlot2 = (TextSlot) it3.next();
            TemplateTextState templateTextState = (TemplateTextState) linkedHashMap.get(textSlot2.getSlotId());
            String slotId = textSlot2.getSlotId();
            String slotName = textSlot2.getSlotName();
            if (templateTextState == null || (relatedId = templateTextState.getRelatedId()) == null) {
                relatedId = textSlot2.getRelatedId();
            }
            String str = relatedId;
            int maxLength = textSlot2.getMaxLength();
            if (templateTextState == null || (dataSourceId = templateTextState.getDataSourceId()) == null) {
                dataSourceId = textSlot2.getDataSourceId();
            }
            String str2 = dataSourceId;
            if (templateTextState == null || (text = templateTextState.getText()) == null) {
                text = textSlot2.getText();
            }
            String str3 = text;
            if (zE) {
                if (templateTextState == null || (textColor = templateTextState.getColorHex()) == null) {
                    textColor = textSlot2.getTextColor();
                }
                z = zE;
                it2 = it3;
                textSlot = textSlot2;
            } else {
                String textColorStyleCurrent = current.getTextColorStyleCurrent();
                if (textColorStyleCurrent == null) {
                    textColorStyleCurrent = textPalette.d().getDefaultId();
                    z = zE;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(textPalette.d(), i));
                    for (it = r9.iterator(); it.hasNext(); it = it) {
                        ColorChoice next = it.next();
                        arrayList2.add(new TextColorOption(next.getId(), next.c()));
                    }
                    it2 = it3;
                    boolean z2 = !StringsKt.equals(textColorStyleCurrent, "AUTO", true) || StringsKt.equals(textColorStyleCurrent, "REVERSED", true);
                    colorHex = z2 ? templateTextState != null ? templateTextState.getColorHex() : null : n6n.a.i(templateTextState != null ? templateTextState.getColorHex() : null, arrayList2);
                    colorChoice = (ColorChoice) textPalette.d().c();
                    boolean z3 = z2;
                    if (colorChoice == null) {
                        textSlot = textSlot2;
                        if (StringsKt.equals(colorChoice.getId(), "AUTO", true) || StringsKt.equals(colorChoice.getId(), "REVERSED", true)) {
                            colorChoice = null;
                        }
                        String strC = colorChoice != null ? colorChoice.c() : null;
                        if (colorHex != null) {
                            textColor = colorHex;
                        } else if (strC != null) {
                            textColor = strC;
                        } else {
                            strC = textSlot.getTextColor();
                            if (strC != null) {
                                if (z3) {
                                    strC = n6n.a.i(strC, arrayList2);
                                }
                                textColor = strC;
                            } else {
                                textColor = null;
                            }
                        }
                    } else {
                        textSlot = textSlot2;
                    }
                    if (colorHex != null) {
                    }
                } else {
                    if (StringsKt.isBlank(textColorStyleCurrent)) {
                        textColorStyleCurrent = null;
                    }
                    if (textColorStyleCurrent == null) {
                    }
                    z = zE;
                    ArrayList arrayList22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(textPalette.d(), i));
                    while (it.hasNext()) {
                    }
                    it2 = it3;
                    if (StringsKt.equals(textColorStyleCurrent, "AUTO", true)) {
                        if (z2) {
                        }
                        colorChoice = (ColorChoice) textPalette.d().c();
                        boolean z32 = z2;
                        if (colorChoice == null) {
                        }
                        if (colorHex != null) {
                        }
                    }
                }
            }
            String fontFamily = templateTextState != null ? templateTextState.getFontFamily() : null;
            if ((templateTextState == null || (fontId = templateTextState.getFontId()) == null) && (fontId = textSlot.getFontId()) == null) {
                fontId = textPalette.c(textSlot.getSlotId()).i(null);
            }
            String str4 = fontId;
            int iIntValue = ((templateTextState == null || (fontWeight = templateTextState.getFontWeight()) == null) && (fontWeight = textSlot.getFontWeight()) == null) ? 400 : fontWeight.intValue();
            if (templateTextState == null || (fontSize = templateTextState.getTextSize()) == null) {
                fontSize = textSlot.getFontSize();
            }
            Float f = fontSize;
            if (templateTextState == null || (centerX = templateTextState.u()) == null) {
                centerX = textSlot.getCenterX();
            }
            Float f2 = centerX;
            if (templateTextState == null || (centerY = templateTextState.v()) == null) {
                centerY = textSlot.getCenterY();
            }
            Float f3 = centerY;
            if (templateTextState == null || (widthPx = templateTextState.getRectW()) == null) {
                widthPx = textSlot.getWidthPx();
            }
            Float f4 = widthPx;
            if (templateTextState == null || (heightPx = templateTextState.getRectH()) == null) {
                heightPx = textSlot.getHeightPx();
            }
            arrayList.add(new TemplateTextState(slotId, slotName, str, maxLength, str2, str3, textColor, fontFamily, str4, Integer.valueOf(iIntValue), f, f2, f3, f4, heightPx, templateTextState != null ? templateTextState.getChanged() : textSlot.getChanged(), textSlot.getMaxFontSize(), textSlot.getMinFontSize(), textSlot.getMaxWidth(), textPalette.e(), textPalette.f(), textPalette.getDrawableSpacing(), textSlot.getAlign(), textSlot.getSupportColor(), textPalette.getForceNoTint()));
            zE = z;
            it3 = it2;
            i = 10;
        }
        nva nvaVar = nva.a;
        if (nvaVar.e(template)) {
            List<TemplateTextState> listA = nvaVar.a(arrayList, template, v(template));
            arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(listA, 10));
            for (TemplateTextState templateTextStateB : listA) {
                TemplateTextState templateTextState2 = (TemplateTextState) linkedHashMap.get(templateTextStateB.getSlotId());
                if (templateTextState2 != null && templateTextState2.getChanged()) {
                    templateTextStateB = TemplateTextState.b(templateTextStateB, null, null, null, 0, null, templateTextState2.getText(), null, null, null, null, null, null, null, null, null, true, null, null, null, null, null, null, null, false, false, 33521631, null);
                }
                arrayList.add(templateTextStateB);
            }
            if (!current.getImage().b().isEmpty()) {
                arrayList = nva.a.b(arrayList, current.getImage().b(), textPalette.j(), template);
            }
        }
        String selectedTextSlotId = current.getSelectedTextSlotId();
        if (selectedTextSlotId != null) {
            List<TemplateTextState> list = arrayList;
            if ((list instanceof Collection) && list.isEmpty()) {
                selectedTextSlotId = null;
                if (selectedTextSlotId == null) {
                }
            } else {
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual(((TemplateTextState) it4.next()).getSlotId(), selectedTextSlotId)) {
                        break;
                    }
                }
                selectedTextSlotId = null;
                if (selectedTextSlotId == null) {
                    TemplateTextState templateTextState3 = (TemplateTextState) CollectionsKt.firstOrNull((List) arrayList);
                    selectedTextSlotId = templateTextState3 != null ? templateTextState3.getSlotId() : null;
                }
            }
        }
        Iterator<T> it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj = null;
                break;
            }
            Object next2 = it5.next();
            if (Intrinsics.areEqual(((TemplateTextState) next2).getSlotId(), selectedTextSlotId)) {
                obj = next2;
                break;
            }
        }
        TemplateTextState templateTextState4 = (TemplateTextState) obj;
        if (templateTextState4 == null) {
            templateTextState4 = new TemplateTextState(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554431, null);
        }
        return TuplesKt.to(templateTextState4, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateTimeRenderState s(TemplateTimeRenderState current, qnm template, String timeColorStyleCurrent) {
        String defaultId;
        String strC;
        hen timePalette = template.getTimePalette();
        if (timePalette == null) {
            return current;
        }
        TemplateTimeState templateTimeStateF = current.f();
        String timeStyleId = templateTimeStateF.getTimeStyleId();
        if (timeStyleId == null) {
            timeStyleId = timePalette.g().i(null);
        }
        w53<ColorChoice> w53VarD = timePalette.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
        for (ColorChoice colorChoice : w53VarD) {
            arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
        }
        if (timeColorStyleCurrent == null) {
            defaultId = timePalette.d().getDefaultId();
        } else {
            defaultId = !StringsKt.isBlank(timeColorStyleCurrent) ? timeColorStyleCurrent : null;
            if (defaultId == null) {
            }
        }
        boolean z = StringsKt.equals(defaultId, "AUTO", true) || StringsKt.equals(defaultId, "REVERSED", true);
        ColorChoice colorChoice2 = (ColorChoice) timePalette.d().c();
        if (colorChoice2 == null) {
            strC = null;
        } else {
            if (StringsKt.equals(colorChoice2.getId(), "AUTO", true) || StringsKt.equals(colorChoice2.getId(), "REVERSED", true)) {
                colorChoice2 = null;
            }
            if (colorChoice2 != null) {
                strC = colorChoice2.c();
            }
        }
        String strT = t(z, arrayList, templateTimeStateF.getColorHex());
        if (strT == null) {
            strT = t(z, arrayList, strC);
        }
        String fontId = templateTimeStateF.getFontId();
        if (fontId == null) {
            fontId = timePalette.c(timeStyleId).i(null);
        }
        String fontWeightId = templateTimeStateF.getFontWeightId();
        if (fontWeightId == null) {
            fontWeightId = timePalette.h().i(null);
        }
        String str = fontId;
        float colorShade = templateTimeStateF.getColorShade();
        String strT2 = t(z, arrayList, templateTimeStateF.getFinalColorHex());
        if (strT2 == null) {
            strT2 = strT;
        }
        return current.h(TemplateTimeState.copy$default(templateTimeStateF, timeStyleId, str, fontWeightId, strT, colorShade, strT2, null, null, null, null, null, null, null, null, null, null, null, null, 262080, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01be  */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateWidgetState u(TemplateWidgetState current, qnm template) {
        Integer providerId;
        Object next;
        WidgetOption widgetOption;
        WidgetOption next2;
        String str;
        String previewPath;
        String preview;
        Object next3;
        WidgetOption next4;
        String strV;
        DataSource dataSource;
        List<DataSourceCategory> options;
        Object next5;
        rpp widgetPalette = template.getWidgetPalette();
        if (widgetPalette == null) {
            return current;
        }
        if (!nva.a.e(template) || (strV = v(template)) == null || (dataSource = template.getConfig().getDataSource()) == null || (options = dataSource.getOptions()) == null) {
            providerId = null;
        } else {
            Iterator it = options.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it.next();
                if (Intrinsics.areEqual(((DataSourceCategory) next5).getCategoryId(), strV)) {
                    break;
                }
            }
            DataSourceCategory dataSourceCategory = (DataSourceCategory) next5;
            if (dataSourceCategory != null) {
                providerId = dataSourceCategory.getProviderId();
            }
        }
        List<TemplateWidgetSlotState> listB = current.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listB, 10)), 16));
        for (Object obj : listB) {
            linkedHashMap.put(((TemplateWidgetSlotState) obj).getSlotId(), obj);
        }
        List<WidgetSlot> listD = widgetPalette.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        for (WidgetSlot widgetSlot : listD) {
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) linkedHashMap.get(widgetSlot.getSlotId());
            spp sppVar = spp.a;
            int iE = spp.e(sppVar, templateWidgetSlotState != null ? templateWidgetSlotState.getProviderId() : widgetSlot.getCurrentProviderId(), null, 2, null);
            if (!widgetSlot.getIsLinkage() || providerId == null) {
                Iterator it2 = widgetSlot.e().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (((WidgetOption) next).getProviderId() == iE) {
                        break;
                    }
                }
                widgetOption = (WidgetOption) next;
                if (widgetOption == null) {
                    Iterator it3 = widgetSlot.e().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next2 = 0;
                            break;
                        }
                        next2 = it3.next();
                        if (((WidgetOption) next2).getProviderId() == widgetSlot.getCurrentProviderId()) {
                            break;
                        }
                    }
                    widgetOption = next2;
                    if (widgetOption == null) {
                        widgetOption = (WidgetOption) CollectionsKt.firstOrNull((List) widgetSlot.e());
                    }
                }
            } else {
                int iE2 = spp.e(sppVar, providerId.intValue(), null, 2, null);
                Iterator it4 = widgetSlot.e().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                    if (((WidgetOption) next3).getProviderId() == iE2) {
                        break;
                    }
                }
                widgetOption = (WidgetOption) next3;
                if (widgetOption == null) {
                    Iterator it5 = widgetSlot.e().iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next4 = 0;
                            break;
                        }
                        next4 = it5.next();
                        if (((WidgetOption) next4).getProviderId() == widgetSlot.getCurrentProviderId()) {
                            break;
                        }
                    }
                    widgetOption = next4;
                    if (widgetOption == null) {
                        widgetOption = (WidgetOption) CollectionsKt.firstOrNull((List) widgetSlot.e());
                    }
                }
            }
            spp sppVar2 = spp.a;
            if (widgetOption != null) {
                iE = widgetOption.getProviderId();
            }
            int iD = sppVar2.d(iE, widgetOption != null ? widgetOption.getNameId() : null);
            if (widgetOption != null && (preview = widgetOption.getPreview()) != null) {
                if (StringsKt.isBlank(preview)) {
                    preview = null;
                }
                if (preview != null) {
                    File fileC = template.getAssetLoader().c(preview);
                    previewPath = fileC != null ? fileC.getAbsolutePath() : null;
                    if (previewPath != null) {
                        str = previewPath;
                    }
                }
            } else if (templateWidgetSlotState != null) {
                previewPath = templateWidgetSlotState.getPreviewPath();
                str = previewPath;
            } else {
                str = null;
            }
            arrayList.add(new TemplateWidgetSlotState(widgetSlot.getSlotId(), widgetSlot.getNameId(), widgetSlot.getWidgetId(), iD, widgetOption != null ? widgetOption.getNameId() : null, widgetOption != null ? widgetOption.getFont() : null, widgetOption != null ? widgetOption.getColor() : null, widgetOption != null ? widgetOption.getAlign() : null, widgetOption != null ? widgetOption.getTextSize() : null, str, widgetSlot.getPositionX(), widgetSlot.getPositionY(), widgetSlot.getWidth(), widgetSlot.getHeight(), (sppVar2.b(iD) || str == null || StringsKt.isBlank(str)) ? false : true));
        }
        return current.a(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String v(@NotNull qnm template) {
        Intrinsics.checkNotNullParameter(template, "template");
        DataSource dataSource = template.getConfig().getDataSource();
        if (dataSource == null) {
            return null;
        }
        List<DataSourceCategory> options = dataSource.getOptions();
        if (options.isEmpty()) {
            return null;
        }
        String current = dataSource.getCurrent();
        if (current != null) {
            List<DataSourceCategory> list = options;
            if ((list instanceof Collection) && list.isEmpty()) {
                current = null;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((DataSourceCategory) it.next()).getCategoryId(), current)) {
                        break;
                    }
                }
                current = null;
            }
        }
        if (current != null) {
            return current;
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) CollectionsKt.firstOrNull((List) options);
        if (dataSourceCategory != null) {
            return dataSourceCategory.getCategoryId();
        }
        return null;
    }

    public final int w(@Nullable String defaultColorId) {
        if (StringsKt.equals(defaultColorId, "AUTO", true)) {
            return 1;
        }
        return StringsKt.equals(defaultColorId, "REVERSED", true) ? 3 : 0;
    }

    public final Map<String, Integer> x(qnm template, TemplateUiState current, List<TemplateTextState> slots) {
        int iW;
        n7n textPalette = template.getTextPalette();
        if (textPalette != null && (iW = w(textPalette.d().getDefaultId())) != 0) {
            Map<String, Integer> mutableMap = MapsKt.toMutableMap(current.m());
            for (TemplateTextState templateTextState : slots) {
                if (mutableMap.get(templateTextState.getSlotId()) == null) {
                    mutableMap.put(templateTextState.getSlotId(), Integer.valueOf(iW));
                }
            }
            return mutableMap;
        }
        return current.m();
    }

    public final int y(qnm template, TemplateUiState current) {
        w53<ColorChoice> w53VarD;
        if (current.getTimeColorPickSource() != 0) {
            return current.getTimeColorPickSource();
        }
        hen timePalette = template.getTimePalette();
        return w((timePalette == null || (w53VarD = timePalette.d()) == null) ? null : w53VarD.getDefaultId());
    }
}
