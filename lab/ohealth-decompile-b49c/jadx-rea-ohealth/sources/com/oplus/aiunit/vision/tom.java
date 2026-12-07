package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/tom;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/oplus/aiunit/vision/som;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x2n;)Lcom/oplus/aiunit/vision/som;", "baseline", "current", "", "d", "(Lcom/oplus/aiunit/vision/som;Lcom/oplus/aiunit/vision/som;)Z", "", "b", "(Lcom/oplus/aiunit/vision/som;Lcom/oplus/aiunit/vision/som;)Ljava/lang/String;", "", "", "c", "(Ljava/util/List;Ljava/util/List;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateConfigSnapshotBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateConfigSnapshotBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateConfigSnapshotBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1563#2:188\n1634#2,3:189\n1563#2:192\n1634#2,3:193\n1252#2,4:198\n1563#2:202\n1634#2,3:203\n1563#2:206\n1634#2,3:207\n1563#2:210\n1634#2,3:211\n463#3:196\n413#3:197\n1#4:214\n*S KotlinDebug\n*F\n+ 1 TemplateConfigSnapshotBuilder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateConfigSnapshotBuilder\n*L\n15#1:188\n15#1:189,3\n54#1:192\n54#1:193,3\n69#1:198,4\n77#1:202\n77#1:203,3\n106#1:206\n106#1:207,3\n126#1:210\n126#1:211,3\n69#1:196\n69#1:197\n*E\n"})
/* loaded from: classes2.dex */
public final class tom {

    @NotNull
    public static final tom a = new tom();

    @NotNull
    public final TemplateConfigSnapshot a(@NotNull TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        boolean zE = nva.a.e(state.getTemplate());
        String templateId = state.getTemplateId();
        String dataSourceCategoryId = state.getDataSourceCategoryId();
        List<TemplateImageItem> listB = state.getImage().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        for (TemplateImageItem templateImageItem : listB) {
            arrayList.add(new TemplateImageSnapshot(templateImageItem.getWidgetId(), templateImageItem.getRelatedId(), templateImageItem.getDataSourceId(), templateImageItem.getText(), templateImageItem.getSourceUri(), templateImageItem.getPresetImagePath(), templateImageItem.getUserImagePath(), templateImageItem.getUserImageReplaced(), templateImageItem.getBgPath(), templateImageItem.getFgPath(), templateImageItem.getDofBitmapPath(), templateImageItem.getDofMaskPath(), templateImageItem.getStrokeParams().getEnabled(), templateImageItem.getStrokeParams().getColor(), templateImageItem.getStrokeParams().getStrokeWidth(), templateImageItem.getStrokeParams().getStrokeOffset(), templateImageItem.getStrokeParams().getStyle(), templateImageItem.getStrokeParams().getCapStyle(), templateImageItem.getBorderDofBitmapPath(), templateImageItem.getDofEnabled(), templateImageItem.getCutoutEnabled(), templateImageItem.getContentScale(), templateImageItem.getContentTranslateX(), templateImageItem.getContentTranslateY(), templateImageItem.getFgStatus().name(), templateImageItem.getPositionX(), templateImageItem.getPositionY(), templateImageItem.getWidthPx(), templateImageItem.getHeightPx(), templateImageItem.getBgColor(), templateImageItem.getBgShadeMask(), templateImageItem.getBgShadeNotTint()));
        }
        String strName = state.getTimeRender().getMode().name();
        String entryStyleId = state.getTimeRender().getEntryStyleId();
        List<TemplateTimeRenderItem> listD = state.getTimeRender().d();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        for (TemplateTimeRenderItem templateTimeRenderItem : listD) {
            arrayList2.add(new TemplateTimeRenderItemSnapshot(templateTimeRenderItem.getImageKey(), templateTimeRenderItem.getMatchedTimeStyleId(), new TemplateTimeStateSnapshot(templateTimeRenderItem.getTimeState().getTimeStyleId(), templateTimeRenderItem.getTimeState().getFontId(), templateTimeRenderItem.getTimeState().getFontWeightId(), templateTimeRenderItem.getTimeState().getColorHex(), templateTimeRenderItem.getTimeState().getColorShade(), templateTimeRenderItem.getTimeState().getFinalColorHex())));
        }
        TemplateTimeRenderSnapshot templateTimeRenderSnapshot = new TemplateTimeRenderSnapshot(strName, entryStyleId, arrayList2);
        Map<String, TemplateScopedTimeColor> mapT = state.t();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapT.size()));
        Iterator<T> it = mapT.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            TemplateScopedTimeColor templateScopedTimeColor = (TemplateScopedTimeColor) entry.getValue();
            linkedHashMap.put(key, new TemplateScopedTimeColorSnapshot(templateScopedTimeColor.getColorHex(), templateScopedTimeColor.getColorShade(), templateScopedTimeColor.getFinalColorHex()));
        }
        String textColorStyleCurrent = state.getTextColorStyleCurrent();
        List<TemplateTextState> listO = state.o();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listO, 10));
        for (TemplateTextState templateTextState : listO) {
            arrayList3.add(new TemplateTextSnapshot(templateTextState.getSlotId(), templateTextState.getSlotName(), templateTextState.getRelatedId(), templateTextState.getMaxLength(), templateTextState.getDataSourceId(), templateTextState.getText(), templateTextState.getColorHex(), templateTextState.getFontFamily(), templateTextState.getFontId(), templateTextState.getFontWeight(), templateTextState.getTextSize(), templateTextState.u(), templateTextState.v(), templateTextState.getRectW(), templateTextState.getRectH(), templateTextState.getChanged(), templateTextState.getMaxFontSize(), templateTextState.getMinFontSize(), templateTextState.getMaxWidth(), templateTextState.getDrawableLeftPath(), templateTextState.getDrawableRightPath(), templateTextState.getDrawableSpacing(), templateTextState.getAlign()));
        }
        Map<String, Map<String, String>> mapP = state.p();
        String selectedTextSlotId = state.getSelectedTextSlotId();
        List<TemplateWidgetSlotState> listB2 = state.getWidget().b();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, 10));
        Iterator<T> it2 = listB2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) it2.next();
            arrayList4.add(new TemplateWidgetSnapshot(templateWidgetSlotState.getSlotId(), templateWidgetSlotState.getWidgetId(), templateWidgetSlotState.getProviderId(), templateWidgetSlotState.getPreviewPath(), templateWidgetSlotState.getFont(), zE ? null : templateWidgetSlotState.getColor(), templateWidgetSlotState.getAlign(), templateWidgetSlotState.getTextSize(), templateWidgetSlotState.getEnabled(), templateWidgetSlotState.getPositionX(), templateWidgetSlotState.getPositionY(), templateWidgetSlotState.getWidth(), templateWidgetSlotState.getHeight()));
        }
        TemplateFrameItem selectedItem = state.getFrame().getSelectedItem();
        TemplateFrameSnapshot templateFrameSnapshot = new TemplateFrameSnapshot(selectedItem != null ? selectedItem.getId() : null);
        TemplateStickerLayer sticker = state.getSticker();
        List<StickerSnapshot> listB3 = sticker != null ? sticker.b() : null;
        if (listB3 == null) {
            listB3 = CollectionsKt.emptyList();
        }
        List<StickerSnapshot> list = listB3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StickerSnapshot stickerSnapshot : list) {
            arrayList5.add(new TemplateStickerSnapshot(stickerSnapshot.getId(), stickerSnapshot.getPath(), stickerSnapshot.getScale(), stickerSnapshot.getRotation(), stickerSnapshot.getCenterX(), stickerSnapshot.getCenterY()));
        }
        return new TemplateConfigSnapshot(templateId, dataSourceCategoryId, arrayList, templateTimeRenderSnapshot, linkedHashMap, textColorStyleCurrent, arrayList3, mapP, selectedTextSlotId, arrayList4, templateFrameSnapshot, arrayList5);
    }

    @NotNull
    public final String b(@NotNull TemplateConfigSnapshot baseline, @NotNull TemplateConfigSnapshot current) {
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(current, "current");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!Intrinsics.areEqual(baseline.getTemplateId(), current.getTemplateId())) {
            listCreateListBuilder.add("templateId");
        }
        if (!Intrinsics.areEqual(baseline.getDataSourceCategoryId(), current.getDataSourceCategoryId())) {
            listCreateListBuilder.add("category");
        }
        if (!Intrinsics.areEqual(baseline.c(), current.c())) {
            listCreateListBuilder.add("image(" + a.c(baseline.c(), current.c()) + ")");
        }
        if (!Intrinsics.areEqual(baseline.getTimeRender(), current.getTimeRender())) {
            listCreateListBuilder.add("time");
        }
        if (!Intrinsics.areEqual(baseline.k(), current.k())) {
            listCreateListBuilder.add("timeScopedColor");
        }
        if (!Intrinsics.areEqual(baseline.getTextColorStyleCurrent(), current.getTextColorStyleCurrent())) {
            listCreateListBuilder.add("textColorStyle");
        }
        if (!Intrinsics.areEqual(baseline.h(), current.h())) {
            listCreateListBuilder.add("text(" + a.c(baseline.h(), current.h()) + ")");
        }
        if (!Intrinsics.areEqual(baseline.i(), current.i())) {
            listCreateListBuilder.add("textScopedColor");
        }
        if (!Intrinsics.areEqual(baseline.getSelectedTextSlotId(), current.getSelectedTextSlotId())) {
            listCreateListBuilder.add("selectedText");
        }
        if (!Intrinsics.areEqual(baseline.l(), current.l())) {
            listCreateListBuilder.add("widget(" + a.c(baseline.l(), current.l()) + ")");
        }
        if (!Intrinsics.areEqual(baseline.getFrame(), current.getFrame())) {
            listCreateListBuilder.add(TypedValues.AttributesType.S_FRAME);
        }
        if (!Intrinsics.areEqual(baseline.e(), current.e())) {
            listCreateListBuilder.add("sticker(" + a.c(baseline.e(), current.e()) + ")");
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
        return StringsKt.isBlank(strJoinToString$default) ? "unknown" : strJoinToString$default;
    }

    public final int c(List<? extends Object> baseline, List<? extends Object> current) {
        int iAbs = Math.abs(baseline.size() - current.size());
        int iMin = Math.min(baseline.size(), current.size());
        for (int i = 0; i < iMin; i++) {
            if (!Intrinsics.areEqual(baseline.get(i), current.get(i))) {
                iAbs++;
            }
        }
        return iAbs;
    }

    public final boolean d(@NotNull TemplateConfigSnapshot baseline, @NotNull TemplateConfigSnapshot current) {
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(current, "current");
        return !Intrinsics.areEqual(current, baseline);
    }
}
