package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetBgDrawable;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetOptionGroupItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetOptionItem;
import com.oplus.aiunit.vision.ColorChoice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u000b\u0010\u0010R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0019\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/rpp;", "Lcom/oplus/aiunit/vision/qym;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", "element", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;)V", "", "slotId", "Lcom/oplus/aiunit/vision/tpp;", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/tpp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "c", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "d", "titleId", "defaultTintColorHex", "", "f", "Ljava/lang/Integer;", "getDefaultTintColorArgb", "()Ljava/lang/Integer;", "defaultTintColorArgb", "g", "forceTintColorHex", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", "()Ljava/util/List;", "slots", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/WidgetPalette\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1#2:120\n1563#3:121\n1634#3,2:122\n1374#3:124\n1460#3,2:125\n1563#3:127\n1634#3,3:128\n1462#3,3:131\n1636#3:134\n295#3,2:135\n*S KotlinDebug\n*F\n+ 1 WidgetPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/WidgetPalette\n*L\n27#1:121\n27#1:122,2\n39#1:124\n39#1:125,2\n44#1:127\n44#1:128,3\n39#1:131,3\n27#1:134\n90#1:135,2\n*E\n"})
/* loaded from: classes2.dex */
public final class rpp implements qym {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WidgetElement element;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TemplateElementType type;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String titleId;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final String defaultTintColorHex;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final Integer defaultTintColorArgb;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final String forceTintColorHex;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<WidgetSlot> slots;

    public rpp(@NotNull WidgetElement element) {
        Iterator it;
        Iterator it2;
        Collection collectionEmptyList;
        Intrinsics.checkNotNullParameter(element, "element");
        this.element = element;
        this.id = element.getId();
        this.type = element.getType();
        this.titleId = element.getTitleId();
        String defaultTintColor = element.getDefaultTintColor();
        String str = null;
        defaultTintColor = (defaultTintColor == null || StringsKt.isBlank(defaultTintColor)) ? null : defaultTintColor;
        this.defaultTintColorHex = defaultTintColor;
        ColorChoice.Companion aVar = ColorChoice.INSTANCE;
        this.defaultTintColorArgb = aVar.a(defaultTintColor);
        String forceTintColor = element.getForceTintColor();
        this.forceTintColorHex = (forceTintColor == null || StringsKt.isBlank(forceTintColor) || aVar.a(forceTintColor) == null) ? null : forceTintColor;
        List<WidgetContentItem> content = element.getContent();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(content, 10));
        Iterator it3 = content.iterator();
        while (it3.hasNext()) {
            WidgetContentItem widgetContentItem = (WidgetContentItem) it3.next();
            String slotId = widgetContentItem.getSlotId();
            String nameId = widgetContentItem.getNameId();
            String widgetId = widgetContentItem.getWidgetId();
            int iE = spp.e(spp.a, widgetContentItem.getCurrentProviderId(), str, 2, str);
            boolean zIsLinkage = widgetContentItem.isLinkage();
            WidgetBgDrawable bgDrawable = widgetContentItem.getBgDrawable();
            TemplateRect position = widgetContentItem.getPosition();
            int x = position != null ? position.getX() : 0;
            TemplateRect position2 = widgetContentItem.getPosition();
            int y = position2 != null ? position2.getY() : 0;
            TemplateRect position3 = widgetContentItem.getPosition();
            int w = position3 != null ? position3.getW() : 0;
            TemplateRect position4 = widgetContentItem.getPosition();
            int h = position4 != null ? position4.getH() : 0;
            List<WidgetOptionGroupItem> options = widgetContentItem.getOptions();
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = options.iterator();
            while (it4.hasNext()) {
                WidgetOptionGroupItem widgetOptionGroupItem = (WidgetOptionGroupItem) it4.next();
                String groudId = widgetOptionGroupItem.getGroudId();
                String groudNameId = widgetOptionGroupItem.getGroudNameId();
                if (widgetOptionGroupItem.getWidgets().isEmpty()) {
                    it = it3;
                    it2 = it4;
                    Integer providerId = widgetOptionGroupItem.getProviderId();
                    collectionEmptyList = providerId == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new WidgetOption(spp.a.d(providerId.intValue(), widgetOptionGroupItem.getNameId()), widgetOptionGroupItem.getNameId(), widgetOptionGroupItem.getPreview(), groudId, groudNameId, widgetOptionGroupItem.getEnabled(), null, null, null, null));
                } else {
                    List<WidgetOptionItem> widgets = widgetOptionGroupItem.getWidgets();
                    it = it3;
                    it2 = it4;
                    collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(widgets, i));
                    for (Iterator it5 = widgets.iterator(); it5.hasNext(); it5 = it5) {
                        WidgetOptionItem widgetOptionItem = (WidgetOptionItem) it5.next();
                        collectionEmptyList.add(new WidgetOption(spp.a.d(widgetOptionItem.getProviderId(), widgetOptionItem.getNameId()), widgetOptionItem.getNameId(), widgetOptionItem.getPreview(), groudId, groudNameId, widgetOptionItem.getEnabled(), widgetOptionItem.getFont(), widgetOptionItem.getColor(), widgetOptionItem.getAlign(), widgetOptionItem.getTextSize()));
                    }
                }
                CollectionsKt.addAll(arrayList2, collectionEmptyList);
                it3 = it;
                it4 = it2;
                i = 10;
            }
            arrayList.add(new WidgetSlot(slotId, nameId, widgetId, iE, zIsLinkage, bgDrawable, x, y, w, h, arrayList2));
            it3 = it3;
            str = null;
            i = 10;
        }
        this.slots = arrayList;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTitleId() {
        return this.titleId;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getDefaultTintColorHex() {
        return this.defaultTintColorHex;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getForceTintColorHex() {
        return this.forceTintColorHex;
    }

    @NotNull
    public final List<WidgetSlot> d() {
        return this.slots;
    }

    @Nullable
    public final WidgetSlot e(@Nullable String slotId) {
        Object next;
        Iterator<T> it = this.slots.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((WidgetSlot) next).getSlotId(), slotId)) {
                break;
            }
        }
        return (WidgetSlot) next;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    public TemplateElementType getType() {
        return this.type;
    }
}
