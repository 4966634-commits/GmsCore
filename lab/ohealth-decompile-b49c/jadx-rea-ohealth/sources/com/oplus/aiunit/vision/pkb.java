package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 Z2\u00020\u0001:\u00012Bc\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\u00020\u000b*\u00020\u00142\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u0004\u0018\u00010%*\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020-2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010I\u001a\u0004\bN\u0010K\"\u0004\bO\u0010MR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010C\u001a\u0004\bU\u0010E\"\u0004\bV\u0010GR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010X¨\u0006["}, d2 = {"Lcom/oplus/aiunit/vision/pkb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "Lcom/oplus/aiunit/vision/tre;", "position", "Lcom/oplus/aiunit/vision/q80;", "align", "", "Lcom/oplus/aiunit/vision/bk8;", "groupPicture", "", "modeMask", "num", "", "reserved", "Lcom/oplus/aiunit/vision/wj8;", "info", "<init>", "(Lcom/oplus/aiunit/vision/vq8;Lcom/oplus/aiunit/vision/tre;Lcom/oplus/aiunit/vision/q80;Ljava/util/List;II[BLjava/util/List;)V", "Lkotlinx/serialization/json/JsonObject;", "json", "Lcom/oplus/aiunit/vision/ix6;", "context", "c", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)Ljava/util/List;", "index", "b", "(Lkotlinx/serialization/json/JsonObject;I)Lcom/oplus/aiunit/vision/bk8;", "checkbox", "value", "g", "(II)I", "Lkotlinx/serialization/json/JsonPrimitive;", "id", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonPrimitive;)I", "", "key", "default", "d", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "jsonObject", "", "f", "(Lkotlinx/serialization/json/JsonObject;Lcom/oplus/aiunit/vision/ix6;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "Lcom/oplus/aiunit/vision/tre;", "getPosition", "()Lcom/oplus/aiunit/vision/tre;", "setPosition", "(Lcom/oplus/aiunit/vision/tre;)V", "Lcom/oplus/aiunit/vision/q80;", "getAlign", "()Lcom/oplus/aiunit/vision/q80;", "setAlign", "(Lcom/oplus/aiunit/vision/q80;)V", "Ljava/util/List;", "getGroupPicture", "()Ljava/util/List;", "setGroupPicture", "(Ljava/util/List;)V", "e", "I", "getModeMask", "()I", "setModeMask", "(I)V", "getNum", "setNum", "[B", "getReserved", "()[B", "setReserved", "([B)V", "getInfo", "setInfo", "Lcom/oplus/aiunit/vision/o3a;", "Lcom/oplus/aiunit/vision/o3a;", "imageSizeReader", "j", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetGroupPic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetGroupPic.kt\ncom/heytap/facekit/mcuWidget/McuWidgetGroupPic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,234:1\n1549#2:235\n1620#2,3:236\n1855#2,2:242\n1559#2:244\n1590#2,4:245\n1#3:239\n13586#4,2:240\n*S KotlinDebug\n*F\n+ 1 McuWidgetGroupPic.kt\ncom/heytap/facekit/mcuWidget/McuWidgetGroupPic\n*L\n84#1:235\n84#1:236,3\n119#1:242,2\n152#1:244\n152#1:245,4\n116#1:240,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pkb implements at9 {

    @NotNull
    public static final WatchFaceWidgetType k = WatchFaceWidgetType.GROUP_PIC;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Position position;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Align align;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<GroupTextItem> groupPicture;

    /* renamed from: e, reason: from kotlin metadata */
    public int modeMask;

    /* renamed from: f, reason: from kotlin metadata */
    public int num;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public byte[] reserved;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<GroupPictureInfo> info;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final o3a imageSizeReader;

    public pkb(@NotNull Header header, @NotNull Position position, @NotNull Align align, @NotNull List<GroupTextItem> groupPicture, int i, int i2, @NotNull byte[] reserved, @NotNull List<GroupPictureInfo> info) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(groupPicture, "groupPicture");
        Intrinsics.checkNotNullParameter(reserved, "reserved");
        Intrinsics.checkNotNullParameter(info, "info");
        this.header = header;
        this.position = position;
        this.align = align;
        this.groupPicture = groupPicture;
        this.modeMask = i;
        this.num = i2;
        this.reserved = reserved;
        this.info = info;
        this.imageSizeReader = new o3a();
    }

    private final int d(JsonObject jsonObject, String str, int i) {
        return eb1.f(jsonObject, str, i);
    }

    public static /* synthetic */ int e(pkb pkbVar, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return pkbVar.d(jsonObject, str, i);
    }

    private final int h(JsonPrimitive id) {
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
        List<GroupPictureInfo> listListOf = this.info;
        if (listListOf.isEmpty()) {
            listListOf = CollectionsKt.listOf(new GroupPictureInfo(0, 0, 0, 0, 15, null));
        }
        List<GroupPictureInfo> list = listListOf;
        if (this.num != list.size()) {
            throw new IllegalStateException(("McuWidgetGroupPic num mismatch, num=" + this.num + " infoSize=" + list.size()).toString());
        }
        byte[] bArr = this.reserved;
        if (bArr.length != 22) {
            throw new IllegalStateException(("McuWidgetGroupPic reserved size mismatch, expect=22 actual=" + bArr.length).toString());
        }
        this.header.b(writer);
        this.position.a(writer);
        this.align.a(writer);
        for (int i = 0; i < 4; i++) {
            GroupTextItem groupTextItem = (GroupTextItem) CollectionsKt.getOrNull(this.groupPicture, i);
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
        writer.c(this.modeMask);
        writer.c(this.num);
        for (byte b : this.reserved) {
            writer.c(b & 255);
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((GroupPictureInfo) it.next()).a(writer);
        }
    }

    public final GroupTextItem b(JsonObject json, int index) {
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

    public final List<GroupPictureInfo> c(JsonObject json, EncodingContext context) {
        String strI = i(json, "widget_group_name");
        String str = strI == null ? "" : strI;
        Object obj = json.get("img_path_arr");
        List listEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        int iE = e(this, json, "img_format", 0, 2, null);
        int i = 0;
        int iD = d(json, "tint_color", 0);
        List list2 = list;
        List<GroupPictureInfo> arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i2 = 0;
        for (Object obj2 : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Object obj3 = list.get(i2);
            JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
            if (content == null) {
                content = "";
            }
            ImageSize imageSizeA = this.imageSizeReader.a(r0h.a.e(context.getPackageResourceRoot(), content));
            int width = imageSizeA != null ? imageSizeA.getWidth() : i;
            int height = imageSizeA != null ? imageSizeA.getHeight() : i;
            Character orNull = StringsKt.getOrNull(str, i2);
            arrayList.add(new GroupPictureInfo(width, height, orNull != null ? orNull.charValue() : CharCompanionObject.MAX_VALUE, context.getImagePool().d(content, iE, context.getEncodingMode(), iD)));
            i2 = i3;
            i = 0;
        }
        if (arrayList.isEmpty()) {
            arrayList = CollectionsKt.listOf(new GroupPictureInfo(0, 0, 0, 0, 15, null));
        }
        return arrayList;
    }

    public void f(@NotNull JsonObject jsonObject, @NotNull EncodingContext context) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        int iA = rkb.a.a(d(jsonObject, "align", 65535));
        List<GroupPictureInfo> listC = c(jsonObject, context);
        int size = (listC.size() * 12) + 104;
        int iD = d(jsonObject, "widget_type", k.getValue());
        Object obj = jsonObject.get("id");
        this.header = new Header(iD, 0, 0, size, h(obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null), 0, d(jsonObject, "color_id", 0), 0, 0);
        this.position = new Position(e(this, jsonObject, "x", 0, 2, null), e(this, jsonObject, "y", 0, 2, null));
        this.align = new Align(iA, d(jsonObject, "alian_obj", 0));
        IntRange intRangeUntil = RangesKt.until(0, 4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(b(jsonObject, ((IntIterator) it).nextInt()));
        }
        this.groupPicture = arrayList;
        rkb rkbVar = rkb.a;
        Object obj2 = jsonObject.get("mode");
        this.modeMask = rkbVar.b(obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null);
        this.num = listC.size();
        this.info = listC;
        this.reserved = new byte[22];
    }

    public final int g(int checkbox, int value) {
        if (checkbox == 2) {
            return value;
        }
        return 65535;
    }

    public final String i(JsonObject jsonObject, String str) {
        return eb1.h(jsonObject, str);
    }

    public /* synthetic */ pkb(Header header, Position position, Align align, List list, int i, int i2, byte[] bArr, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new Header(k.getValue(), 0, 0, 116, 0, 0, 0, 0, 0, 502, null) : header, (i3 & 2) != 0 ? new Position(0, 0, 3, null) : position, (i3 & 4) != 0 ? new Align(0, 0, 3, null) : align, (i3 & 8) != 0 ? CollectionsKt.emptyList() : list, (i3 & 16) == 0 ? i : 0, (i3 & 32) != 0 ? 1 : i2, (i3 & 64) != 0 ? new byte[22] : bArr, (i3 & 128) != 0 ? CollectionsKt.listOf(new GroupPictureInfo(0, 0, 0, 0, 15, null)) : list2);
    }
}
