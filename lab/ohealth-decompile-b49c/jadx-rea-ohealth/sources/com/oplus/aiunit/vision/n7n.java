package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ColorOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StylePicker;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TextContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TextElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00162\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0019\u0010\u0018J%\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010)\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010/\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00101\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b \u0010(R\u0017\u00106\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010;\u001a\u0004\u0018\u0001078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b0\u0010:R\u0019\u0010=\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b8\u0010(R\u0017\u0010>\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b2\u00105R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b$\u0010@R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\bB\u0010@R\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00100D8\u0006¢\u0006\f\n\u0004\b\u001c\u0010E\u001a\u0004\b<\u0010FR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\"\u001a\u0004\bI\u0010@R\u0013\u0010K\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b%\u0010(R\u0013\u0010L\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b+\u0010(¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/n7n;", "Lcom/oplus/aiunit/vision/qym;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "element", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/c25;", "sharedDataSources", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "Lcom/oplus/aiunit/vision/xzm;", "resolverProvider", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;Lcom/oplus/aiunit/vision/w53;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "slotId", "Lcom/oplus/aiunit/vision/s7n;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/s7n;", "Lcom/oplus/aiunit/vision/y38;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/w53;", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Z", "k", "fontId", "Landroid/graphics/Typeface;", "n", "(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Typeface;", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "Lcom/oplus/aiunit/vision/w53;", "Lkotlin/jvm/functions/Function0;", "d", "e", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "f", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "g", "titleId", CmcdData.STREAMING_FORMAT_HLS, "Z", "getDof", "()Z", "dof", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Float;", "()Ljava/lang/Float;", "drawableSpacing", "j", "forceTintColorHex", "forceNoTint", "Lcom/oplus/aiunit/vision/jf3;", "()Lcom/oplus/aiunit/vision/w53;", "colors", "getDataSources", "dataSources", "", "Ljava/util/List;", "()Ljava/util/List;", "slots", "o", "getFonts", "fonts", "drawableLeftPath", "drawableRightPath", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TextPalette\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,244:1\n1#2:245\n1563#3:246\n1634#3,3:247\n1573#3:250\n1604#3,4:251\n295#3,2:255\n295#3,2:257\n295#3,2:259\n295#3,2:261\n*S KotlinDebug\n*F\n+ 1 TextPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TextPalette\n*L\n71#1:246\n71#1:247,3\n77#1:250\n77#1:251,4\n113#1:255,2\n116#1:257,2\n146#1:259,2\n169#1:261,2\n*E\n"})
/* loaded from: classes2.dex */
public final class n7n implements qym {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TextElement element;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final w53<DataSourceChoice> sharedDataSources;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<com> loaderProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<xzm> resolverProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TemplateElementType type;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String titleId;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean dof;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final Float drawableSpacing;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final String forceTintColorHex;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean forceNoTint;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final w53<ColorChoice> colors;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final w53<DataSourceChoice> dataSources;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<TextSlot> slots;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final w53<FontChoice> fonts;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n7n(@NotNull TextElement element, @NotNull w53<DataSourceChoice> sharedDataSources, @NotNull Function0<com> loaderProvider, @NotNull Function0<? extends xzm> resolverProvider) {
        Float fValueOf;
        w53<FontChoice> w53VarI;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(sharedDataSources, "sharedDataSources");
        Intrinsics.checkNotNullParameter(loaderProvider, "loaderProvider");
        Intrinsics.checkNotNullParameter(resolverProvider, "resolverProvider");
        this.element = element;
        this.sharedDataSources = sharedDataSources;
        this.loaderProvider = loaderProvider;
        this.resolverProvider = resolverProvider;
        this.id = element.getId();
        this.type = element.getType();
        this.titleId = element.getTitleId();
        this.dof = element.getDof();
        Integer drawableSpacing = element.getDrawableSpacing();
        Object obj = null;
        if (drawableSpacing == null) {
            fValueOf = null;
        } else {
            if ((drawableSpacing.intValue() < 0 ? null : drawableSpacing) != null) {
                fValueOf = Float.valueOf(r2.intValue());
            }
        }
        this.drawableSpacing = fValueOf;
        String forceTintColor = element.getForceTintColor();
        this.forceTintColorHex = (forceTintColor == null || StringsKt.isBlank(forceTintColor) || ColorChoice.INSTANCE.a(forceTintColor) == null) ? null : forceTintColor;
        this.forceNoTint = element.getForceNoTint();
        List<ColorOption> options = element.getColorStyle().getOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
        for (ColorOption colorOption : options) {
            arrayList.add(new ColorChoice(colorOption.getId(), colorOption.getValue()));
        }
        this.colors = new w53<>(arrayList, this.element.getColorStyle().getCurrent());
        this.dataSources = this.sharedDataSources;
        List<TextContentItem> content = this.element.getContent();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(content, 10));
        int i = 0;
        for (Object obj2 : content) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextContentItem textContentItem = (TextContentItem) obj2;
            StylePicker<FontOption> fontStyle = textContentItem.getFontStyle();
            if (fontStyle == null) {
                fontStyle = new StylePicker<>(null, null, null, null, null, 31, null);
            } else {
                fontStyle = fontStyle.getOptions().isEmpty() ? null : fontStyle;
                if (fontStyle == null) {
                }
            }
            w53 w53VarC = o7n.c(fontStyle, this.loaderProvider);
            String nameId = textContentItem.getNameId();
            if (nameId == null) {
                nameId = null;
            } else {
                nameId = StringsKt.isBlank(nameId) ? null : nameId;
                if (nameId != null) {
                    String strA = this.resolverProvider.invoke().a(nameId);
                    if (strA != null) {
                        nameId = strA;
                    }
                }
            }
            if (nameId == null) {
                nameId = textContentItem.getSlotName();
                if (StringsKt.isBlank(nameId)) {
                    nameId = "slot_" + i2;
                }
            }
            String str = nameId;
            String text = textContentItem.getText();
            String str2 = getId() + "_" + i;
            String relatedId = textContentItem.getRelatedId();
            String strE = o7n.e(fontStyle.getCurrent(), fontStyle.getOptions());
            String strI = strE == null ? w53VarC.i(null) : strE;
            Integer fontWeight = textContentItem.getFontWeight();
            Integer numValueOf = Integer.valueOf(textContentItem.getFontSize());
            Float fValueOf5 = (numValueOf.intValue() <= 0 ? null : numValueOf) != null ? Float.valueOf(r4.intValue()) : null;
            String textColor = textContentItem.getTextColor();
            Integer numValueOf2 = Integer.valueOf(textContentItem.getMaxLength());
            numValueOf2 = numValueOf2.intValue() <= 0 ? null : numValueOf2;
            int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 6;
            String dataSourceId = textContentItem.getDataSourceId();
            TemplateRect rect = textContentItem.getRect();
            String strC = d2n.a.c(textContentItem.getAlign());
            boolean zAreEqual = Intrinsics.areEqual(fontStyle.getHideOption(), Boolean.TRUE);
            Integer maxFontSize = textContentItem.getMaxFontSize();
            if (maxFontSize == null) {
                fValueOf2 = null;
            } else {
                if ((maxFontSize.intValue() <= 0 ? null : maxFontSize) != null) {
                    fValueOf2 = Float.valueOf(r4.intValue());
                }
            }
            Integer minFontSize = textContentItem.getMinFontSize();
            if (minFontSize == null) {
                fValueOf3 = null;
            } else {
                if ((minFontSize.intValue() <= 0 ? null : minFontSize) != null) {
                    fValueOf3 = Float.valueOf(r4.intValue());
                }
            }
            Integer maxWidth = textContentItem.getMaxWidth();
            if (maxWidth == null) {
                fValueOf4 = null;
            } else {
                if ((maxWidth.intValue() <= 0 ? null : maxWidth) != null) {
                    fValueOf4 = Float.valueOf(r4.intValue());
                }
            }
            arrayList2.add(new TextSlot(str2, str, relatedId, text, strI, fontWeight, fValueOf5, textColor, iIntValue, dataSourceId, rect, strC, w53VarC, zAreEqual, fValueOf2, fValueOf3, fValueOf4, textContentItem.getChanged(), textContentItem.getSupportColor()));
            i = i2;
        }
        this.slots = arrayList2;
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!((TextSlot) next).i().isEmpty()) {
                obj = next;
                break;
            }
        }
        TextSlot s7nVar = (TextSlot) obj;
        this.fonts = (s7nVar == null || (w53VarI = s7nVar.i()) == null) ? w53.INSTANCE.a() : w53VarI;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTitleId() {
        return this.titleId;
    }

    @Nullable
    public final String b(@Nullable String fontId, @Nullable String slotId) {
        FontChoice y38Var = (FontChoice) c(slotId).h(fontId);
        if (y38Var != null) {
            return y38Var.getRelativePath();
        }
        return null;
    }

    @NotNull
    public final w53<FontChoice> c(@Nullable String slotId) {
        TextSlot s7nVarM;
        w53<FontChoice> w53VarI;
        return (slotId == null || (s7nVarM = m(slotId)) == null || (w53VarI = s7nVarM.i()) == null) ? w53.INSTANCE.a() : w53VarI;
    }

    @NotNull
    public final w53<ColorChoice> d() {
        return this.colors;
    }

    @Nullable
    public final String e() {
        com comVarInvoke = this.loaderProvider.invoke();
        String str = null;
        if (comVarInvoke == null) {
            return null;
        }
        String drawableLeft = this.element.getDrawableLeft();
        if (drawableLeft != null && !StringsKt.isBlank(drawableLeft)) {
            str = drawableLeft;
        }
        return comVarInvoke.d(str);
    }

    @Nullable
    public final String f() {
        com comVarInvoke = this.loaderProvider.invoke();
        String str = null;
        if (comVarInvoke == null) {
            return null;
        }
        String drawableRight = this.element.getDrawableRight();
        if (drawableRight != null && !StringsKt.isBlank(drawableRight)) {
            str = drawableRight;
        }
        return comVarInvoke.d(str);
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Float getDrawableSpacing() {
        return this.drawableSpacing;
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

    /* renamed from: h, reason: from getter */
    public final boolean getForceNoTint() {
        return this.forceNoTint;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final String getForceTintColorHex() {
        return this.forceTintColorHex;
    }

    @NotNull
    public final List<TextSlot> j() {
        return this.slots;
    }

    public final boolean k(@Nullable String slotId) {
        Object next;
        if (this.forceTintColorHex != null || this.element.getColorStyle().getOptions().isEmpty() || Intrinsics.areEqual(this.element.getColorStyle().getHideOption(), Boolean.TRUE) || this.colors.isEmpty()) {
            return false;
        }
        Iterator<T> it = this.slots.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TextSlot) next).getSlotId(), slotId)) {
                break;
            }
        }
        TextSlot s7nVar = (TextSlot) next;
        if (s7nVar == null && (s7nVar = (TextSlot) CollectionsKt.firstOrNull((List) this.slots)) == null) {
            return false;
        }
        return s7nVar.getSupportColor();
    }

    public final boolean l(@Nullable String slotId) {
        TextSlot s7nVarM;
        return (slotId == null || (s7nVarM = m(slotId)) == null || s7nVarM.i().isEmpty() || s7nVarM.getHideFontOptions()) ? false : true;
    }

    @Nullable
    public final TextSlot m(@NotNull String slotId) {
        Object next;
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Iterator<T> it = this.slots.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TextSlot) next).getSlotId(), slotId)) {
                break;
            }
        }
        return (TextSlot) next;
    }

    @Nullable
    public final Typeface n(@Nullable String fontId, @Nullable String slotId) {
        FontChoice y38Var = (FontChoice) c(slotId).h(fontId);
        if (y38Var != null) {
            return y38Var.d();
        }
        return null;
    }
}
