package com.oplus.aiunit.vision;

import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StylePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u001a3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", "picker", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/y38;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lkotlin/jvm/functions/Function0;)Lcom/oplus/aiunit/vision/w53;", "option", "", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;)Ljava/lang/String;", "current", "", "options", "e", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TextPaletteKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1563#2:245\n1634#2,2:246\n1636#2:249\n295#2,2:250\n1#3:248\n*S KotlinDebug\n*F\n+ 1 TextPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TextPaletteKt\n*L\n181#1:245\n181#1:246,2\n181#1:249\n206#1:250,2\n*E\n"})
/* loaded from: classes2.dex */
public final class o7n {
    public static final w53<FontChoice> c(StylePicker<FontOption> stylePicker, Function0<com> function0) {
        List<FontOption> options = stylePicker.getOptions();
        List<FontOption> list = options;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FontOption fontOption : list) {
            String strD = d(fontOption);
            String font = fontOption.getFont();
            String str = null;
            if (StringsKt.isBlank(font)) {
                font = null;
            }
            if (font == null) {
                String value = fontOption.getValue();
                if (!StringsKt.isBlank(value)) {
                    str = value;
                }
            } else {
                str = font;
            }
            arrayList.add(new FontChoice(strD, str == null ? strD : str, ien.c(stylePicker.getSource(), str), function0));
        }
        return new w53<>(arrayList, e(stylePicker.getCurrent(), options));
    }

    public static final String d(FontOption fontOption) {
        String id = fontOption.getId();
        if (StringsKt.isBlank(id)) {
            id = null;
        }
        if (id == null) {
            id = fontOption.getValue();
            if (StringsKt.isBlank(id)) {
                id = null;
            }
            if (id == null) {
                String font = fontOption.getFont();
                String str = StringsKt.isBlank(font) ? null : font;
                return str == null ? "" : str;
            }
        }
        return id;
    }

    public static final String e(String str, List<FontOption> list) {
        String string;
        Object next;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    FontOption fontOption = (FontOption) next;
                    if (StringsKt.equals(string, fontOption.getId(), true) || StringsKt.equals(string, fontOption.getValue(), true) || StringsKt.equals(string, fontOption.getFont(), true)) {
                        break;
                    }
                }
                FontOption fontOption2 = (FontOption) next;
                if (fontOption2 == null) {
                    return null;
                }
                String strD = d(fontOption2);
                if (!StringsKt.isBlank(strD)) {
                    return strD;
                }
            }
        }
        return null;
    }
}
