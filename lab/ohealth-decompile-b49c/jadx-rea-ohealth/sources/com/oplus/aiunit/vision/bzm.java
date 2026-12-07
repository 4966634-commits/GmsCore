package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJG\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/bzm;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "device", "", "Lcom/oplus/aiunit/vision/azm;", "b", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Ljava/util/List;", "d", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/oplus/aiunit/vision/azm;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "image", "", "imageIndex", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", TtmlNode.RUBY_BASE, "Lcom/oplus/aiunit/vision/m6n;", "timeColorOptions", "g", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "options", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Lcom/oplus/aiunit/vision/f2n;", "slot", "imageItems", "f", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/f2n;", "", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "Lcom/oplus/aiunit/vision/c0n;", "scoped", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/c0n;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewFrameBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewFrameBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrameBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n1563#2:329\n1634#2,3:330\n1563#2:333\n1634#2,3:334\n1563#2:337\n1634#2,3:338\n295#2,2:341\n1617#2,9:343\n1869#2:352\n1870#2:354\n1626#2:355\n1573#2:356\n1604#2,3:357\n1617#2,9:360\n1869#2:369\n1870#2:371\n1626#2:372\n1607#2:373\n1#3:353\n1#3:370\n1#3:374\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewFrameBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrameBuilder\n*L\n40#1:329\n40#1:330,3\n70#1:333\n70#1:334,3\n74#1:337\n74#1:338,3\n122#1:341,2\n130#1:343,9\n130#1:352\n130#1:354\n130#1:355\n160#1:356\n160#1:357,3\n177#1:360,9\n177#1:369\n177#1:371\n177#1:372\n160#1:373\n130#1:353\n177#1:370\n*E\n"})
/* loaded from: classes2.dex */
public final class bzm {

    @NotNull
    public static final bzm a = new bzm();

    public static final List<TemplateTopOverlayData> c(TemplateUiState templateUiState, List<TemplateImageItem> list, boolean z, TemplateImageItem templateImageItem, Integer num, String str) {
        return qpp.a.c(qva.a.d(templateUiState, num != null ? num.intValue() : templateUiState.getSelectedPreviewPageIndex()), templateUiState, list, z, templateImageItem, num, str);
    }

    public final TemplateTimeState a(TemplateTimeState base, TemplateScopedTimeColor scoped) {
        Integer numC;
        if (scoped == null) {
            return base;
        }
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(base, null, null, null, scoped.getColorHex(), scoped.getColorShade(), scoped.getFinalColorHex(), null, null, null, null, null, null, null, null, null, null, null, null, 262087, null);
        String finalColorHex = scoped.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = scoped.getColorHex();
        }
        if (finalColorHex != null && !StringsKt.isBlank(finalColorHex) && (numC = otm.a.c(finalColorHex)) != null) {
            int iIntValue = numC.intValue();
            Bitmap timeBp = base.getTimeBp();
            if (timeBp != null) {
                if (timeBp.isRecycled()) {
                    timeBp = null;
                }
                if (timeBp != null) {
                    return TemplateTimeState.copy$default(templateTimeStateCopy$default, null, null, null, null, 0.0f, null, in1.d(timeBp, iIntValue), null, null, null, null, null, null, null, null, null, null, null, 262079, null);
                }
            }
        }
        return templateTimeStateCopy$default;
    }

    @NotNull
    public final List<TemplatePreviewFrame> b(@NotNull TemplateUiState state, @Nullable Proto.DeviceInfo device) {
        List<TemplateTopOverlayData> listEmptyList;
        ImageContentType contentType;
        List<TextColorOption> listEmptyList2;
        List<TextColorOption> listEmptyList3;
        List<TemplateImageItem> listEmptyList4;
        Object next;
        w53<ColorChoice> w53VarD;
        w53<ColorChoice> w53VarD2;
        com assetLoader;
        Intrinsics.checkNotNullParameter(state, "state");
        if (device == null) {
            hnp.g("TemplateEditPresenter", "rebuildPreview skip, deviceInfo null");
            return CollectionsKt.emptyList();
        }
        int screenWidth = device.getScreenWidth();
        int screenHeight = device.getScreenHeight();
        TemplateTimeRenderState timeRender = state.getTimeRender();
        TemplateTimeState templateTimeStateF = timeRender.f();
        List<TemplateImageItem> listB = jzm.a.b(state);
        qnm template = state.getTemplate();
        n7n textPalette = template != null ? template.getTextPalette() : null;
        List<TemplateWidgetSlotState> listB2 = state.getWidget().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TemplateWidgetSlotState) it.next()).getSlotId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        nva nvaVar = nva.a;
        boolean zE = nvaVar.e(state.getTemplate());
        qnm template2 = state.getTemplate();
        if (template2 == null || (assetLoader = template2.getAssetLoader()) == null) {
            listEmptyList = null;
        } else {
            epp eppVar = epp.a;
            List<TemplateWidgetSlotState> listB3 = state.getWidget().b();
            rpp widgetPalette = state.getTemplate().getWidgetPalette();
            listEmptyList = eppVar.a(listB3, widgetPalette != null ? widgetPalette.d() : null, assetLoader, nvaVar.e(state.getTemplate()));
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<TemplateTopOverlayData> list = listEmptyList;
        qnm template3 = state.getTemplate();
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template3 != null ? template3.getImagePalette() : null;
        if (imagePalette == null || (contentType = imagePalette.getContentType()) == null) {
            contentType = ImageContentType.NORMAL;
        }
        boolean zIsMulti = contentType.isMulti();
        if (textPalette == null || (w53VarD2 = textPalette.d()) == null) {
            listEmptyList2 = null;
        } else {
            listEmptyList2 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(w53VarD2, 10));
            for (ColorChoice colorChoice : w53VarD2) {
                listEmptyList2.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
            }
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List<TextColorOption> list2 = listEmptyList2;
        qnm template4 = state.getTemplate();
        hen timePalette = template4 != null ? template4.getTimePalette() : null;
        if (timePalette == null || (w53VarD = timePalette.d()) == null) {
            listEmptyList3 = null;
        } else {
            listEmptyList3 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
            for (ColorChoice colorChoice2 : w53VarD) {
                listEmptyList3.add(new TextColorOption(colorChoice2.getId(), colorChoice2.c()));
            }
        }
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        List<TextColorOption> list3 = listEmptyList3;
        if (!zIsMulti || imagePalette == null) {
            listEmptyList4 = CollectionsKt.emptyList();
        } else {
            qnm template5 = state.getTemplate();
            com assetLoader2 = template5 != null ? template5.getAssetLoader() : null;
            listEmptyList4 = assetLoader2 != null ? qtm.a.c(imagePalette, assetLoader2) : CollectionsKt.emptyList();
        }
        List<TemplateImageItem> listEmptyList5 = listEmptyList4;
        com.heytap.health.watchface.business.creation.category.template.preview.g gVar = com.heytap.health.watchface.business.creation.category.template.preview.g.a;
        long jB = gVar.b(listB) + gVar.b(listEmptyList5);
        if (listB.isEmpty()) {
            TemplateTimeState templateTimeStateG = g(state, null, 0, templateTimeStateF, list3);
            List listEmptyList6 = CollectionsKt.emptyList();
            if (!zIsMulti) {
                listEmptyList5 = CollectionsKt.emptyList();
            }
            List<TemplateTopOverlayData> list4 = list;
            String finalColorHex = templateTimeStateG.getFinalColorHex();
            if (finalColorHex == null) {
                finalColorHex = templateTimeStateG.getColorHex();
            }
            return CollectionsKt.listOf(new TemplatePreviewFrame("PageId0", "", screenWidth, screenHeight, listEmptyList6, zIsMulti, listEmptyList5, jB, templateTimeStateG, CollectionsKt.plus((Collection) list4, (Iterable) c(state, listB, zE, null, 0, finalColorHex)), state.getSticker()));
        }
        if (zIsMulti) {
            Iterator<T> it2 = listB.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (e((TemplateImageItem) next)) {
                    break;
                }
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) next;
            if (templateImageItem == null) {
                templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB);
            }
            TemplateImageItem templateImageItem2 = templateImageItem;
            TemplateTimeState templateTimeStateG2 = g(state, templateImageItem2, 0, templateTimeStateF, list3);
            List<TemplateTextState> listO = state.o();
            ArrayList arrayList2 = new ArrayList();
            for (TemplateTextState templateTextState : listO) {
                List<TemplateImageItem> list5 = listB;
                List<TextColorOption> list6 = list2;
                TemplateTopOverlayData templateTopOverlayDataD = a.f(state, templateImageItem2, templateTextState, list6, list5).D(textPalette != null ? textPalette.n(templateTextState.getFontId(), templateTextState.getSlotId()) : null);
                TemplateTopOverlayData templateTopOverlayDataA = templateTopOverlayDataD != null ? w4n.a(templateTopOverlayDataD, set) : null;
                if (templateTopOverlayDataA != null) {
                    arrayList2.add(templateTopOverlayDataA);
                }
                list2 = list6;
                listB = list5;
            }
            List<TemplateImageItem> list7 = listB;
            List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) list);
            String finalColorHex2 = templateTimeStateG2.getFinalColorHex();
            if (finalColorHex2 == null) {
                finalColorHex2 = templateTimeStateG2.getColorHex();
            }
            return CollectionsKt.listOf(new TemplatePreviewFrame("PageId1", "", screenWidth, screenHeight, list7, true, listEmptyList5, jB, templateTimeStateG2, CollectionsKt.plus((Collection) listPlus, (Iterable) c(state, list7, zE, templateImageItem2, 0, finalColorHex2)), state.getSticker()));
        }
        TemplateUiState templateUiState = state;
        boolean z = zE;
        int i = screenHeight;
        int i2 = screenWidth;
        List<TemplateImageItem> list8 = listB;
        List<TextColorOption> list9 = list2;
        List<TemplateImageItem> list10 = list8;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
        int i3 = 0;
        for (Object obj : list10) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem3 = (TemplateImageItem) obj;
            List<TemplateTextState> listN = com.heytap.health.watchface.business.creation.category.template.engine.apply.d.a.n(templateUiState, templateImageItem3, i3, list8.size());
            TemplateTimeState templateTimeStateG3 = timeRender.g(r1n.a(templateImageItem3, i3));
            if (templateTimeStateG3 == null) {
                templateTimeStateG3 = templateTimeStateF;
            }
            TemplateTimeState templateTimeStateG4 = a.g(state, templateImageItem3, i3, templateTimeStateG3, list3);
            int i5 = i3;
            List<TextColorOption> list11 = list3;
            ArrayList arrayList4 = new ArrayList();
            for (TemplateTextState templateTextState2 : listN) {
                ArrayList arrayList5 = arrayList4;
                List<TextColorOption> list12 = list9;
                TemplateTopOverlayData templateTopOverlayDataD2 = a.f(state, templateImageItem3, templateTextState2, list12, z ? CollectionsKt.listOfNotNull(templateImageItem3) : list8).D(textPalette != null ? textPalette.n(templateTextState2.getFontId(), templateTextState2.getSlotId()) : null);
                TemplateTopOverlayData templateTopOverlayDataA2 = templateTopOverlayDataD2 != null ? w4n.a(templateTopOverlayDataD2, set) : null;
                if (templateTopOverlayDataA2 != null) {
                    arrayList5.add(templateTopOverlayDataA2);
                }
                arrayList4 = arrayList5;
                list9 = list12;
            }
            List<TextColorOption> list13 = list9;
            List listPlus2 = CollectionsKt.plus((Collection) arrayList4, (Iterable) list);
            Integer numValueOf = Integer.valueOf(i5);
            String finalColorHex3 = templateTimeStateG4.getFinalColorHex();
            if (finalColorHex3 == null) {
                finalColorHex3 = templateTimeStateG4.getColorHex();
            }
            List<TemplateImageItem> list14 = list8;
            boolean z2 = z;
            List listPlus3 = CollectionsKt.plus((Collection) listPlus2, (Iterable) c(state, list14, z2, templateImageItem3, numValueOf, finalColorHex3));
            int i6 = i;
            ArrayList arrayList6 = arrayList3;
            int i7 = i2;
            arrayList6.add(new TemplatePreviewFrame("PageId" + i4, "", i7, i6, CollectionsKt.listOf(templateImageItem3), false, null, com.heytap.health.watchface.business.creation.category.template.preview.g.a.b(CollectionsKt.listOf(templateImageItem3)), templateTimeStateG4, listPlus3, state.getSticker(), 96, null));
            list8 = list14;
            arrayList3 = arrayList6;
            i2 = i7;
            i = i6;
            z = z2;
            textPalette = textPalette;
            list3 = list11;
            set = set;
            list9 = list13;
            i3 = i4;
            timeRender = timeRender;
            templateUiState = state;
        }
        return arrayList3;
    }

    @Nullable
    public final TemplatePreviewFrame d(@NotNull TemplateUiState state, @Nullable Proto.DeviceInfo device) {
        Intrinsics.checkNotNullParameter(state, "state");
        nva nvaVar = nva.a;
        boolean zE = nvaVar.e(state.getTemplate());
        int size = jzm.a.b(state).size();
        return (TemplatePreviewFrame) CollectionsKt.firstOrNull(nvaVar.d(zE, b(sva.a.d(TemplateUiState.b(state, null, null, null, null, null, null, null, null, (!zE || size <= 1) ? 0 : size - 1, null, 0, null, null, null, null, null, null, null, null, null, 1048319, null)), device)));
    }

    public final boolean e(TemplateImageItem image) {
        Bitmap origin = image.getOrigin();
        if (origin != null && !origin.isRecycled()) {
            return true;
        }
        Bitmap dofBitmap = image.getDofBitmap();
        return (dofBitmap == null || dofBitmap.isRecycled()) ? false : true;
    }

    public final TemplateTextState f(TemplateUiState state, TemplateImageItem image, TemplateTextState slot, List<TextColorOption> options, List<TemplateImageItem> imageItems) {
        String paintHex;
        n7n textPalette;
        m7n m7nVar = m7n.a;
        String textColorStyleCurrent = state.getTextColorStyleCurrent();
        qnm template = state.getTemplate();
        TextColorDecision textColorDecisionB = m7nVar.b(image, slot, textColorStyleCurrent, options, imageItems, (template == null || (textPalette = template.getTextPalette()) == null) ? null : textPalette.getForceTintColorHex());
        if (textColorDecisionB.getTab() == TextColorTab.AUTO || textColorDecisionB.getTab() == TextColorTab.REVERSED) {
            paintHex = textColorDecisionB.getPaintHex();
        } else {
            paintHex = textColorDecisionB.getPaintHex();
            if (paintHex == null) {
                paintHex = n6n.a.i(slot.getColorHex(), options);
            }
        }
        return TemplateTextState.b(slot, null, null, null, 0, null, null, paintHex, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null);
    }

    public final TemplateTimeState g(TemplateUiState state, TemplateImageItem image, int imageIndex, TemplateTimeState base, List<TextColorOption> timeColorOptions) {
        hen timePalette;
        TemplateTimeState templateTimeStateH = h(state, image, base, timeColorOptions);
        qnm template = state.getTemplate();
        TemplateScopedTimeColor templateScopedTimeColor = null;
        if (((template == null || (timePalette = template.getTimePalette()) == null) ? null : timePalette.getForceTintColorHex()) != null) {
            return templateTimeStateH;
        }
        String strB = r1n.b(imageIndex);
        String strA = image != null ? r1n.a(image, imageIndex) : null;
        TemplateScopedTimeColor templateScopedTimeColor2 = state.t().get(strB);
        if (templateScopedTimeColor2 != null) {
            templateScopedTimeColor = templateScopedTimeColor2;
        } else if (strA != null) {
            templateScopedTimeColor = state.t().get(strA);
        }
        return a(templateTimeStateH, templateScopedTimeColor);
    }

    public final TemplateTimeState h(TemplateUiState state, TemplateImageItem image, TemplateTimeState base, List<TextColorOption> options) {
        hen timePalette;
        String paintHex;
        qnm template = state.getTemplate();
        if (template == null || (timePalette = template.getTimePalette()) == null) {
            return base;
        }
        TimeStyleChoice timeStyleChoiceL = timePalette.l(base.getTimeStyleId());
        boolean z = timeStyleChoiceL != null && timeStyleChoiceL.getSupportColor();
        gen genVar = gen.a;
        String timeColorStyleCurrent = state.getTimeColorStyleCurrent();
        String colorHex = base.getColorHex();
        if (colorHex == null) {
            colorHex = base.getFinalColorHex();
        }
        TextColorDecision textColorDecisionC = genVar.c(image, z, timeColorStyleCurrent, options, colorHex, timePalette.getForceTintColorHex(), timeStyleChoiceL != null ? timeStyleChoiceL.getDefaultColorHex() : null);
        if (!z || textColorDecisionC.getTab() == TextColorTab.AUTO || textColorDecisionC.getTab() == TextColorTab.REVERSED) {
            paintHex = textColorDecisionC.getPaintHex();
        } else {
            paintHex = textColorDecisionC.getPaintHex();
            if (paintHex == null) {
                paintHex = n6n.a.i(base.getColorHex(), options);
            }
        }
        return genVar.a(base, paintHex);
    }
}
