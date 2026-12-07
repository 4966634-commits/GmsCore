package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u0004\u0018\u00010\u00142\b\u0010'\u001a\u0004\u0018\u00010\u00142\b\u0010(\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u0004\u0018\u00010\u00142\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J/\u00102\u001a\u0004\u0018\u00010\u00142\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010/\u001a\u0004\u0018\u00010 2\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J%\u00105\u001a\u0004\u0018\u00010\u00142\b\u0010,\u001a\u0004\u0018\u00010+2\b\u00104\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b5\u00106J+\u0010:\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u00010\u00142\b\u00109\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b:\u0010;JI\u0010?\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020+0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010>\u001a\b\u0012\u0004\u0012\u0002000\u000b¢\u0006\u0004\b?\u0010@JG\u0010A\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020+0\u000b2\f\u0010>\u001a\b\u0012\u0004\u0012\u0002000\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/nva;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qnm;", "template", "", "e", "(Lcom/oplus/aiunit/vision/qnm;)Z", ExifInterface.GPS_DIRECTION_TRUE, "isLinkage", "", "items", "d", "(ZLjava/util/List;)Ljava/util/List;", "", "index", DataCollection.COUNT, "f", "(ZII)I", "", "categoryId", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "g", "(Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "slotIndex", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "k", "(Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;I)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "option", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/qnm;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/f2n;", "slot", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/f2n;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;Lcom/oplus/aiunit/vision/qnm;)Ljava/lang/String;", "slots", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)Ljava/util/List;", "primaryColor", "slotFallbackColor", "j", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "image", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "textSlot", "Lcom/oplus/aiunit/vision/s7n;", "textPaletteSlot", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;Lcom/oplus/aiunit/vision/s7n;)Ljava/lang/String;", "textFallback", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;)Ljava/lang/String;", "supportColor", "matchedColor", "currentHex", "c", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "textSlots", "imageItems", "textPaletteSlots", TtmlNode.TAG_P, "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/qnm;Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/qnm;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkageSlotBindingResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageSlotBindingResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/LinkageSlotBindingResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n295#2,2:186\n1573#2:189\n1604#2,4:190\n1573#2:194\n1604#2,4:195\n1563#2:199\n1634#2,3:200\n1#3:188\n*S KotlinDebug\n*F\n+ 1 LinkageSlotBindingResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/LinkageSlotBindingResolver\n*L\n42#1:186,2\n84#1:189\n84#1:190,4\n147#1:194\n147#1:195,4\n178#1:199\n178#1:200,3\n*E\n"})
/* loaded from: classes2.dex */
public final class nva {

    @NotNull
    public static final nva a = new nva();

    public static /* synthetic */ String n(nva nvaVar, TemplateImageItem templateImageItem, TemplateTextState templateTextState, TextSlot textSlot, int i, Object obj) {
        if ((i & 4) != 0) {
            textSlot = null;
        }
        return nvaVar.m(templateImageItem, templateTextState, textSlot);
    }

    @NotNull
    public final List<TemplateTextState> a(@NotNull List<TemplateTextState> slots, @Nullable qnm template, @Nullable String categoryId) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        if (!e(template)) {
            return slots;
        }
        List<TemplateTextState> list = slots;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateTextState templateTextState = (TemplateTextState) obj;
            nva nvaVar = a;
            arrayList.add(TemplateTextState.b(templateTextState, null, nvaVar.l(template, nvaVar.k(template, categoryId, i)), null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554429, null));
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    public final List<TemplateTextState> b(@NotNull List<TemplateTextState> textSlots, @NotNull List<TemplateImageItem> imageItems, @NotNull List<TextSlot> textPaletteSlots, @Nullable qnm template) {
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        Intrinsics.checkNotNullParameter(textPaletteSlots, "textPaletteSlots");
        return p(textSlots, imageItems, template, textPaletteSlots);
    }

    @Nullable
    public final String c(boolean supportColor, @Nullable String matchedColor, @Nullable String currentHex) {
        String string;
        if (!supportColor && matchedColor != null && (string = StringsKt.trim((CharSequence) matchedColor).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return currentHex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> List<T> d(boolean isLinkage, @NotNull List<? extends T> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return (!isLinkage || items.size() <= 1) ? items : CollectionsKt.reversed(items);
    }

    public final boolean e(@Nullable qnm template) {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        ImageContentType contentType;
        return (template == null || (imagePalette = template.getImagePalette()) == null || (contentType = imagePalette.getContentType()) == null || !contentType.isLinkage()) ? false : true;
    }

    public final int f(boolean isLinkage, int index, int count) {
        if (!isLinkage || count <= 1) {
            return index;
        }
        int i = count - 1;
        return RangesKt.coerceIn(i - index, 0, i);
    }

    @Nullable
    public final DataSourceCategory g(@Nullable qnm template, @Nullable String categoryId) {
        TemplateConfig config;
        DataSource dataSource;
        Object obj = null;
        if (template == null || (config = template.getConfig()) == null || (dataSource = config.getDataSource()) == null) {
            return null;
        }
        List<DataSourceCategory> options = dataSource.getOptions();
        if (options.isEmpty()) {
            return null;
        }
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), categoryId)) {
                obj = next;
                break;
            }
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) obj;
        return dataSourceCategory == null ? (DataSourceCategory) CollectionsKt.firstOrNull((List) options) : dataSourceCategory;
    }

    @NotNull
    public final String h(@NotNull TemplateTextState slot, @Nullable DataSourceOption option, @Nullable qnm template) {
        String strA;
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (slot.getChanged()) {
            String text = slot.getText();
            return text == null ? "" : text;
        }
        if (option == null) {
            return "";
        }
        xzm resourceResolver = template != null ? template.getResourceResolver() : null;
        String defaultTextId = option.getDefaultTextId();
        String str = StringsKt.isBlank(defaultTextId) ? null : defaultTextId;
        return str != null ? (resourceResolver == null || (strA = resourceResolver.a(str)) == null) ? str : strA : option.getId();
    }

    @Nullable
    public final String i(@Nullable TemplateImageItem image) {
        MatchedColorInfo matchedColors;
        return j((image == null || (matchedColors = image.getMatchedColors()) == null) ? null : matchedColors.getPrimaryColor(), image != null ? image.getBgColor() : null);
    }

    @Nullable
    public final String j(@Nullable String primaryColor, @Nullable String slotFallbackColor) {
        if (primaryColor != null) {
            if (StringsKt.isBlank(primaryColor)) {
                primaryColor = null;
            }
            if (primaryColor != null) {
                return primaryColor;
            }
        }
        if (slotFallbackColor == null || StringsKt.isBlank(slotFallbackColor)) {
            return null;
        }
        return slotFallbackColor;
    }

    @Nullable
    public final DataSourceOption k(@Nullable qnm template, @Nullable String categoryId, int slotIndex) {
        DataSourceCategory dataSourceCategoryG = g(template, categoryId);
        if (dataSourceCategoryG == null) {
            return null;
        }
        return (DataSourceOption) CollectionsKt.getOrNull(dataSourceCategoryG.getOptions(), slotIndex);
    }

    @NotNull
    public final String l(@Nullable qnm template, @Nullable DataSourceOption option) {
        String strA;
        if (option == null) {
            return "";
        }
        xzm resourceResolver = template != null ? template.getResourceResolver() : null;
        String textTitleId = option.getTextTitleId();
        String str = StringsKt.isBlank(textTitleId) ? null : textTitleId;
        return str != null ? (resourceResolver == null || (strA = resourceResolver.a(str)) == null) ? str : strA : option.getId();
    }

    @Nullable
    public final String m(@Nullable TemplateImageItem image, @Nullable TemplateTextState textSlot, @Nullable TextSlot textPaletteSlot) {
        String colorHex;
        MatchedColorInfo matchedColors;
        String textColor = null;
        String primaryColor = (image == null || (matchedColors = image.getMatchedColors()) == null) ? null : matchedColors.getPrimaryColor();
        if (textSlot != null && (colorHex = textSlot.getColorHex()) != null) {
            textColor = colorHex;
        } else if (textPaletteSlot != null) {
            textColor = textPaletteSlot.getTextColor();
        }
        return j(primaryColor, textColor);
    }

    @Deprecated(message = "Use resolveTextSlotColor", replaceWith = @ReplaceWith(expression = "resolveTextSlotColor(image, textFallback)", imports = {}))
    @Nullable
    public final String o(@Nullable TemplateImageItem image, @Nullable TemplateTextState textFallback) {
        return n(this, image, textFallback, null, 4, null);
    }

    @NotNull
    public final List<TemplateTextState> p(@NotNull List<TemplateTextState> textSlots, @NotNull List<TemplateImageItem> imageItems, @Nullable qnm template, @NotNull List<TextSlot> textPaletteSlots) {
        MatchedColorInfo matched;
        n7n textPalette;
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        Intrinsics.checkNotNullParameter(textPaletteSlots, "textPaletteSlots");
        if (e(template)) {
            if (((template == null || (textPalette = template.getTextPalette()) == null) ? null : textPalette.getForceTintColorHex()) == null) {
                List<TemplateTextState> list = textSlots;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    TemplateTextState templateTextStateB = (TemplateTextState) obj;
                    nva nvaVar = a;
                    boolean supportColor = templateTextStateB.getSupportColor();
                    TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(imageItems, i);
                    String strC = nvaVar.c(supportColor, (templateImageItem == null || (matched = templateImageItem.getMatched()) == null) ? null : matched.getColor(), templateTextStateB.getColorHex());
                    if (!Intrinsics.areEqual(strC, templateTextStateB.getColorHex())) {
                        templateTextStateB = TemplateTextState.b(templateTextStateB, null, null, null, 0, null, null, strC, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null);
                    }
                    arrayList.add(templateTextStateB);
                    i = i2;
                }
                return arrayList;
            }
        }
        return textSlots;
    }
}
