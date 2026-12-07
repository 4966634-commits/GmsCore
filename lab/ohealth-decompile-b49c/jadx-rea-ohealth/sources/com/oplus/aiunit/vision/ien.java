package com.oplus.aiunit.vision;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StylePicker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "source", "value", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", "picker", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/odn;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lkotlin/jvm/functions/Function0;)Lcom/oplus/aiunit/vision/w53;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TimePaletteKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1563#2:165\n1634#2,3:166\n*S KotlinDebug\n*F\n+ 1 TimePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TimePaletteKt\n*L\n149#1:165\n149#1:166,3\n*E\n"})
/* loaded from: classes2.dex */
public final class ien {
    public static final w53<TimeFontChoice> b(StylePicker<FontOption> stylePicker, Function0<com> function0) {
        List<FontOption> options = stylePicker.getOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
        for (FontOption fontOption : options) {
            arrayList.add(new TimeFontChoice(fontOption.getId(), fontOption.getValue(), c(stylePicker.getSource(), fontOption.getFont()), fontOption.getType(), fontOption.getFont(), fontOption.getAlign(), fontOption.getTextSize(), function0));
        }
        return new w53<>(arrayList, stylePicker.getCurrent());
    }

    @Nullable
    public static final String c(@Nullable String str, @Nullable String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        if (str == null || StringsKt.isBlank(str)) {
            return str2;
        }
        return StringsKt.trimEnd(str, '/') + "/" + StringsKt.trimStart(str2, '/');
    }
}
