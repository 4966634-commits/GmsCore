package com.oplus.aiunit.vision;

import androidx.constraintlayout.motion.widget.Key;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b4\b\u0000\u0018\u0000 d2\u00020\u0001:\u00013B\u008f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u000b*\u00020\u00172\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020.2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010K\u001a\u0004\bP\u0010M\"\u0004\bQ\u0010OR\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010K\u001a\u0004\bR\u0010M\"\u0004\bS\u0010OR\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010K\u001a\u0004\bT\u0010M\"\u0004\bU\u0010OR\"\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010K\u001a\u0004\bV\u0010M\"\u0004\bW\u0010OR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010K\u001a\u0004\bY\u0010M\"\u0004\bZ\u0010OR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010K\u001a\u0004\b\\\u0010M\"\u0004\b]\u0010OR\"\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010K\u001a\u0004\b_\u0010M\"\u0004\b`\u0010OR\"\u0010\u0014\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010K\u001a\u0004\bb\u0010M\"\u0004\bc\u0010O¨\u0006e"}, d2 = {"Lcom/oplus/aiunit/vision/qkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/qm0;", "area", "Lcom/oplus/aiunit/vision/q80;", "align", "", "Lcom/oplus/aiunit/vision/bk8;", "groupText", "", "languageMask", "fontColor", Key.ROTATION, TtmlNode.ATTR_TTS_FONT_SIZE, "modeMask", "fontSpace", "canvasFlag", "fontType", "reserved", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/qm0;Lcom/oplus/aiunit/vision/q80;Ljava/util/List;IIIIIIIII)V", "Lkotlinx/serialization/json/JsonObject;", "json", "index", "c", "(Lkotlinx/serialization/json/JsonObject;I)Lcom/oplus/aiunit/vision/bk8;", "checkbox", "value", "g", "(II)I", "Lkotlinx/serialization/json/JsonPrimitive;", "id", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonPrimitive;)I", "default", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonPrimitive;I)I", "", "key", "d", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "jsonObject", "Lcom/oplus/aiunit/vision/ix6;", "context", "", "f", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "b", "Lcom/oplus/aiunit/vision/qm0;", "getArea", "()Lcom/oplus/aiunit/vision/qm0;", "setArea", "(Lcom/oplus/aiunit/vision/qm0;)V", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "Ljava/util/List;", "getGroupText", "()Ljava/util/List;", "setGroupText", "(Ljava/util/List;)V", "e", "I", "getLanguageMask", "()I", "setLanguageMask", "(I)V", "getFontColor", "setFontColor", "getRotation", "setRotation", "getFontSize", "setFontSize", "getModeMask", "setModeMask", "j", "getFontSpace", "setFontSpace", "k", "getCanvasFlag", "setCanvasFlag", CmcdData.STREAM_TYPE_LIVE, "getFontType", "setFontType", CmcdData.OBJECT_TYPE_MANIFEST, "getReserved", "setReserved", "n", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetGroupText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetGroupText.kt\ncom/heytap/facekit/mcuWidget/McuWidgetGroupText\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1549#2:228\n1620#2,3:229\n1#3:232\n*S KotlinDebug\n*F\n+ 1 McuWidgetGroupText.kt\ncom/heytap/facekit/mcuWidget/McuWidgetGroupText\n*L\n87#1:228\n87#1:229,3\n*E\n"})
/* loaded from: classes8.dex */
public final class qkb implements at9 {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final WatchFaceWidgetType o = WatchFaceWidgetType.GROUP_TEXT;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Area area;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Align align;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<GroupTextItem> groupText;

    /* renamed from: e, reason: from kotlin metadata */
    public int languageMask;

    /* renamed from: f, reason: from kotlin metadata */
    public int fontColor;

    /* renamed from: g, reason: from kotlin metadata */
    public int rotation;

    /* renamed from: h, reason: from kotlin metadata */
    public int fontSize;

    /* renamed from: i, reason: from kotlin metadata */
    public int modeMask;

    /* renamed from: j, reason: from kotlin metadata */
    public int fontSpace;

    /* renamed from: k, reason: from kotlin metadata */
    public int canvasFlag;

    /* renamed from: l, reason: from kotlin metadata */
    public int fontType;

    /* renamed from: m, reason: from kotlin metadata */
    public int reserved;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/qkb$a;", "", "<init>", "()V", "Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "TYPE", "Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "", "ALL_LANGUAGE_MASK", "I", "BYTE_SIZE", "GROUP_SIZE", "QT_CHECKED", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.qkb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WatchFaceWidgetType a() {
            return qkb.o;
        }

        public Companion() {
        }
    }

    public qkb(@NotNull Header header, @NotNull Area area, @NotNull Align align, @NotNull List<GroupTextItem> groupText, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(groupText, "groupText");
        this.header = header;
        this.area = area;
        this.align = align;
        this.groupText = groupText;
        this.languageMask = i;
        this.fontColor = i2;
        this.rotation = i3;
        this.fontSize = i4;
        this.modeMask = i5;
        this.fontSpace = i6;
        this.canvasFlag = i7;
        this.fontType = i8;
        this.reserved = i9;
    }

    private final GroupTextItem c(JsonObject json, int index) {
        String str = "group[" + index + "].";
        int iD = d(json, str + "group_type_combox", 0);
        int iD2 = d(json, str + "group_show_byte_combox", 0);
        if (iD == 0) {
            iD = 65535;
        }
        int i = iD;
        int iG = g(d(json, str + "group_cont_checkbox0", 0), d(json, str + "group_cont_text0", 0));
        int iG2 = g(d(json, str + "group_cont_checkbox1", 0), d(json, str + "group_cont_text1", 0));
        int iG3 = g(d(json, str + "group_cont_checkbox", 0), d(json, str + "group_cont_text", 0));
        int iD3 = d(json, str + "group_digit_en_combox", 0);
        if (iD2 == 0) {
            iD2 = 255;
        }
        return new GroupTextItem(i, iG, iG2, iG3, iD3, iD2, 0, 0);
    }

    private final int d(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int e(qkb qkbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return qkbVar.d(jsonObject, str, i);
    }

    private final int g(int checkbox, int value) {
        if (checkbox == 2) {
            return value;
        }
        return 65535;
    }

    private final int i(JsonPrimitive id) {
        if (id == null) {
            return 0;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(id);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        Integer intOrNull2 = StringsKt.toIntOrNull(id.getContent());
        if (intOrNull2 != null) {
            return intOrNull2.intValue();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Unit unit;
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.header.b(writer);
        this.area.c(writer);
        this.align.a(writer);
        for (int i = 0; i < 4; i++) {
            GroupTextItem groupTextItem = (GroupTextItem) CollectionsKt.getOrNull(this.groupText, i);
            if (groupTextItem != null) {
                groupTextItem.a(writer);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                new GroupTextItem(0, 0, 0, 0, 0, 0, 0, 0, 255, null).a(writer);
            }
        }
        writer.f(this.languageMask);
        writer.f(this.fontColor);
        writer.h(this.rotation);
        writer.c(this.fontSize);
        writer.c(this.modeMask);
        writer.c(this.fontSpace);
        writer.c(this.canvasFlag);
        writer.c(this.fontType);
        writer.c(this.reserved);
    }

    public void f(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iD = d(jsonObject, "font_type", 0);
        int iD2 = d(jsonObject, "font_type_obj", 0);
        int iD3 = d(jsonObject, "font_size", 0);
        rkb rkbVar = rkb.a;
        Object obj = jsonObject.get("mode");
        int iB = rkbVar.b(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null);
        int iA = rkbVar.a(d(jsonObject, "align", 65535));
        int iD4 = d(jsonObject, "widget_type", o.getValue());
        Object obj2 = jsonObject.get("id");
        this.header = new Header(iD4, 0, 0, 100, i(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null), 0, d(jsonObject, "color_id", 0), 0, 0);
        this.area = new Area(e(this, jsonObject, "x", 0, 2, null), e(this, jsonObject, "y", 0, 2, null), e(this, jsonObject, "w", 0, 2, null), e(this, jsonObject, CmcdData.STREAMING_FORMAT_HLS, 0, 2, null));
        this.align = new Align(iA, d(jsonObject, "alian_obj", 0));
        IntRange intRangeUntil = RangesKt.until(0, 4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(c(jsonObject, ((IntIterator) it).nextInt()));
        }
        this.groupText = arrayList;
        Object obj3 = jsonObject.get("language");
        this.languageMask = h(obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null, -1);
        this.fontColor = e(this, jsonObject, "color", 0, 2, null);
        this.rotation = e(this, jsonObject, "angle", 0, 2, null);
        if (iD != 0) {
            iD2 = iD3;
        }
        this.fontSize = iD2;
        this.modeMask = iB;
        this.fontSpace = d(jsonObject, "font_space", 0);
        this.canvasFlag = d(jsonObject, "canvas_flag", 0);
        this.fontType = iD;
        this.reserved = 0;
    }

    public final int h(JsonPrimitive value, int i) {
        if (value != null) {
            Integer intOrNull = JsonElementKt.getIntOrNull(value);
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
            String string = StringsKt.trim((CharSequence) value.getContent()).toString();
            if (StringsKt.startsWith(string, "0x", true)) {
                Long longOrNull = StringsKt.toLongOrNull(StringsKt.removePrefix(StringsKt.removePrefix(string, (CharSequence) "0x"), (CharSequence) "0X"), 16);
                if (longOrNull != null) {
                    return (int) longOrNull.longValue();
                }
            } else {
                Integer intOrNull2 = StringsKt.toIntOrNull(string);
                if (intOrNull2 != null) {
                    return intOrNull2.intValue();
                }
            }
        }
        return i;
    }

    public /* synthetic */ qkb(Header header, Area area, Align align, List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Header(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, null) : header, (i10 & 2) != 0 ? new Area(0, 0, 0, 0, 15, null) : area, (i10 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i10 & 8) != 0 ? CollectionsKt.emptyList() : list, (i10 & 16) != 0 ? -1 : i, (i10 & 32) != 0 ? 0 : i2, (i10 & 64) != 0 ? 0 : i3, (i10 & 128) != 0 ? 0 : i4, (i10 & 256) != 0 ? 0 : i5, (i10 & 512) != 0 ? 0 : i6, (i10 & 1024) != 0 ? 0 : i7, (i10 & 2048) != 0 ? 0 : i8, (i10 & 4096) != 0 ? 0 : i9);
    }
}
