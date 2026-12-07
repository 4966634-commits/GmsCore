package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ColorOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontWeightOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u0013J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b\u001c\u0010 R\u0017\u0010,\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u000bR\u0019\u0010.\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b)\u0010 R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u00104\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b-\u0010\u000bR\u0019\u00106\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b5\u0010 R\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u00100\u001a\u0004\b3\u00101R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000e8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b'\u00101¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/hen;", "Lcom/oplus/aiunit/vision/qym;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "element", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;Lkotlin/jvm/functions/Function0;)V", "", "k", "()Z", "", "timeStyleId", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/odn;", "c", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/w53;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/ten;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ten;", "j", "hex", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "d", "titleId", "e", "Z", "getDof", "dof", "f", "forceTintColorHex", "g", "Lcom/oplus/aiunit/vision/w53;", "()Lcom/oplus/aiunit/vision/w53;", "timeStyles", CmcdData.STREAMING_FORMAT_HLS, "showStyleList", "getSmartStyleId", "smartStyleId", "Lcom/oplus/aiunit/vision/c48;", "weights", "Lcom/oplus/aiunit/vision/jf3;", "colors", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TimePalette\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1563#2:165\n1634#2,2:166\n1636#2:169\n295#2,2:170\n1563#2:172\n1634#2,3:173\n1563#2:176\n1634#2,3:177\n295#2,2:180\n1#3:168\n*S KotlinDebug\n*F\n+ 1 TimePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TimePalette\n*L\n49#1:165\n49#1:166,2\n49#1:169\n80#1:170,2\n83#1:172\n83#1:173,3\n88#1:176\n88#1:177,3\n125#1:180,2\n*E\n"})
/* loaded from: classes2.dex */
public final class hen implements qym {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TimeElement element;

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
    public final boolean dof;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final String forceTintColorHex;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final w53<TimeStyleChoice> timeStyles;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean showStyleList;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final String smartStyleId;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final w53<FontWeightChoice> weights;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final w53<ColorChoice> colors;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.aiunit.vision.hen, java.lang.Object] */
    public hen(@NotNull TimeElement element, @NotNull Function0<com> function0) {
        TimeStyleChoice next;
        char c;
        boolean z;
        boolean z2;
        Function0<com> loaderProvider = function0;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(loaderProvider, "loaderProvider");
        ?? obj = new Object();
        obj.element = element;
        obj.id = element.getId();
        obj.type = element.getType();
        obj.titleId = element.getTitleId();
        obj.dof = element.getDof();
        String forceTintColor = element.getForceTintColor();
        obj.forceTintColorHex = (forceTintColor == null || StringsKt.isBlank(forceTintColor) || ColorChoice.INSTANCE.a(forceTintColor) == null) ? null : forceTintColor;
        List<TimeStyleOption> options = element.getTimeStyles().getOptions();
        char c2 = '\n';
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
        hen henVar = obj;
        for (TimeStyleOption timeStyleOption : options) {
            ArrayList arrayList2 = arrayList;
            String id = timeStyleOption.getId();
            char c3 = c2;
            String source = timeStyleOption.getSource();
            boolean zIsSmartComposition = timeStyleOption.isSmartComposition();
            String preview = timeStyleOption.getPreview();
            String type = timeStyleOption.getType();
            TemplateRect rect = timeStyleOption.getRect();
            String background = timeStyleOption.getBackground();
            background = (background == null || StringsKt.isBlank(background)) ? null : background;
            if (timeStyleOption.getSupportColor() || timeStyleOption.isSmartComposition()) {
                c = c3;
                z = true;
                z2 = true;
            } else {
                c = c3;
                z2 = true;
                z = false;
            }
            boolean supportFont = timeStyleOption.getSupportFont();
            if (!timeStyleOption.getSupportWeight() && !timeStyleOption.isSmartComposition()) {
                z2 = false;
            }
            arrayList2.add(new TimeStyleChoice(id, source, zIsSmartComposition, preview, type, rect, background, z, supportFont, z2, timeStyleOption.getDefaultColor(), timeStyleOption.getPictureLayout(), ien.b(timeStyleOption.getFontStyles(), loaderProvider), loaderProvider));
            c2 = '\n';
            loaderProvider = function0;
            arrayList = arrayList2;
            henVar = this;
        }
        hen henVar2 = henVar;
        w53<TimeStyleChoice> w53Var = new w53<>(arrayList, henVar2.element.getTimeStyles().getCurrent());
        henVar2.timeStyles = w53Var;
        Boolean showStyleList = henVar2.element.getTimeStyles().getShowStyleList();
        henVar2.showStyleList = showStyleList != null ? showStyleList.booleanValue() : true;
        Iterator<TimeStyleChoice> it = w53Var.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getIsSmartComposition()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TimeStyleChoice timeStyleChoice = next;
        henVar2.smartStyleId = timeStyleChoice != null ? timeStyleChoice.getId() : null;
        List<FontWeightOption> options2 = henVar2.element.getFontWeight().getOptions();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(options2, 10));
        for (FontWeightOption fontWeightOption : options2) {
            arrayList3.add(new FontWeightChoice(fontWeightOption.getId(), fontWeightOption.getValue()));
        }
        henVar2.weights = new w53<>(arrayList3, henVar2.element.getFontWeight().getCurrent());
        List<ColorOption> options3 = henVar2.element.getColorStyle().getOptions();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(options3, 10));
        for (ColorOption colorOption : options3) {
            arrayList4.add(new ColorChoice(colorOption.getId(), colorOption.getValue()));
        }
        henVar2.colors = new w53<>(arrayList4, henVar2.element.getColorStyle().getCurrent());
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTitleId() {
        return this.titleId;
    }

    @Nullable
    public final Integer b(@Nullable String hex) {
        ColorChoice next;
        Iterator<ColorChoice> it = this.colors.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(next.getRawValue(), hex)) {
                break;
            }
        }
        ColorChoice jf3Var = next;
        return jf3Var != null ? jf3Var.getArgb() : ColorChoice.INSTANCE.a(hex);
    }

    @NotNull
    public final w53<TimeFontChoice> c(@Nullable String timeStyleId) {
        w53<TimeFontChoice> w53VarD;
        TimeStyleChoice timeStyleChoice = (TimeStyleChoice) this.timeStyles.h(timeStyleId);
        return (timeStyleChoice == null || (w53VarD = timeStyleChoice.d()) == null) ? w53.INSTANCE.a() : w53VarD;
    }

    @NotNull
    public final w53<ColorChoice> d() {
        return this.colors;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getForceTintColorHex() {
        return this.forceTintColorHex;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShowStyleList() {
        return this.showStyleList;
    }

    @NotNull
    public final w53<TimeStyleChoice> g() {
        return this.timeStyles;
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

    @NotNull
    public final w53<FontWeightChoice> h() {
        return this.weights;
    }

    public final boolean i(@Nullable String timeStyleId) {
        TimeStyleChoice timeStyleChoice = (TimeStyleChoice) this.timeStyles.h(timeStyleId);
        if (timeStyleChoice != null) {
            return timeStyleChoice.getSupportFont();
        }
        return false;
    }

    public final boolean j(@Nullable String timeStyleId) {
        String str = this.smartStyleId;
        return (str == null || timeStyleId == null || StringsKt.isBlank(timeStyleId) || !Intrinsics.areEqual(str, timeStyleId)) ? false : true;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getDof() {
        return this.dof;
    }

    @Nullable
    public final TimeStyleChoice l(@Nullable String timeStyleId) {
        return (TimeStyleChoice) this.timeStyles.h(timeStyleId);
    }
}
