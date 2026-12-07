package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.api.model.style.HealthBoundType;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.type.WatchFaceAttributeType;
import com.heytap.facekit.converter.type.WatchFaceWidgetType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000 !2\u00020\u0001:\u0002\u000e\u0015B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/ikb;", "Lcom/oplus/aiunit/vision/at9;", "Lcom/oplus/aiunit/vision/vq8;", "header", "", "num", "", "Lcom/oplus/aiunit/vision/ikb$b;", "items", "<init>", "(Lcom/oplus/aiunit/vision/vq8;ILjava/util/List;)V", "Lcom/oplus/aiunit/vision/alb;", "writer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/alb;)V", "Lcom/oplus/aiunit/vision/vq8;", "getHeader", "()Lcom/oplus/aiunit/vision/vq8;", "setHeader", "(Lcom/oplus/aiunit/vision/vq8;)V", "b", "I", "getNum", "()I", "setNum", "(I)V", "c", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWidgetCustomColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetCustomColor.kt\ncom/heytap/facekit/mcuWidget/McuWidgetCustomColor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
/* loaded from: classes8.dex */
public final class ikb implements at9 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final WatchFaceWidgetType e = WatchFaceWidgetType.CUSTOM_COLOR;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Header header;

    /* renamed from: b, reason: from kotlin metadata */
    public int num;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<Item> items;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ikb$a;", "", "<init>", "()V", "", "num", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "Lcom/oplus/aiunit/vision/jpp;", "spec", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "profile", "Lcom/oplus/aiunit/vision/ikb;", "b", "(Lcom/oplus/aiunit/vision/jpp;Lcom/heytap/facekit/converter/context/DeviceProfile;)Lcom/oplus/aiunit/vision/ikb;", "Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "TYPE", "Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "c", "()Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "BLOCK_RESERVED_COUNT", "I", "FIXED_BYTE_SIZE", "ITEM_BYTE_SIZE", "ITEM_RESERVED_COUNT", "U16_MAX", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMcuWidgetCustomColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWidgetCustomColor.kt\ncom/heytap/facekit/mcuWidget/McuWidgetCustomColor$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1549#2:145\n1620#2,3:146\n*S KotlinDebug\n*F\n+ 1 McuWidgetCustomColor.kt\ncom/heytap/facekit/mcuWidget/McuWidgetCustomColor$Companion\n*L\n118#1:145\n118#1:146,3\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.ikb$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int num) {
            if (num < 1) {
                throw new IllegalArgumentException("McuWidgetCustomColor num 须 >= 1，实际 " + num);
            }
            int i = (num * 44) + 60;
            if (i <= 65535) {
                return i;
            }
            throw new IllegalArgumentException("McuWidgetCustomColor next_offset 溢出 u16: num=" + num + " total=" + i);
        }

        @NotNull
        public final ikb b(@NotNull WidgetCustomColorSpec spec, @NotNull DeviceProfile profile) {
            WatchFaceAttributeType attribute;
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(profile, "profile");
            int size = spec.b().size();
            int iA = a(size);
            HealthBoundType boundType = spec.getBoundType();
            int value = (boundType == null || (attribute = boundType.getAttribute()) == null) ? 0 : attribute.getValue();
            List<WidgetCustomColorRow> listB = spec.b();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
            for (WidgetCustomColorRow widgetCustomColorRow : listB) {
                arrayList.add(new Item(nr5.b(widgetCustomColorRow.getTint(), profile), nr5.b(widgetCustomColorRow.getBg(), profile), nr5.b(widgetCustomColorRow.getData(), profile), widgetCustomColorRow.getEndValue()));
            }
            return new ikb(new Header(c().getValue(), value, 0, iA, 0, 0, 0, 0, 0), size, arrayList);
        }

        @NotNull
        public final WatchFaceWidgetType c() {
            return ikb.e;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/ikb$b;", "", "", "tint", "bg", "data", "endValue", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ikb$b, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int tint;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int bg;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int data;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int endValue;

        public Item() {
            this(0, 0, 0, 0, 15, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getBg() {
            return this.bg;
        }

        /* renamed from: b, reason: from getter */
        public final int getData() {
            return this.data;
        }

        /* renamed from: c, reason: from getter */
        public final int getEndValue() {
            return this.endValue;
        }

        /* renamed from: d, reason: from getter */
        public final int getTint() {
            return this.tint;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return this.tint == item.tint && this.bg == item.bg && this.data == item.data && this.endValue == item.endValue;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.tint) * 31) + Integer.hashCode(this.bg)) * 31) + Integer.hashCode(this.data)) * 31) + Integer.hashCode(this.endValue);
        }

        @NotNull
        public String toString() {
            return "Item(tint=" + this.tint + ", bg=" + this.bg + ", data=" + this.data + ", endValue=" + this.endValue + ")";
        }

        public Item(int i, int i2, int i3, int i4) {
            this.tint = i;
            this.bg = i2;
            this.data = i3;
            this.endValue = i4;
        }

        public /* synthetic */ Item(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
        }
    }

    public ikb(@NotNull Header header, int i, @NotNull List<Item> items) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(items, "items");
        this.header = header;
        this.num = i;
        this.items = items;
    }

    @Override // com.oplus.aiunit.vision.at9
    public void a(@NotNull alb writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.num != this.items.size()) {
            throw new IllegalStateException("McuWidgetCustomColor num/items mismatch: num=" + this.num + " items=" + this.items.size());
        }
        this.header.b(writer);
        writer.f(this.num);
        for (int i = 0; i < 8; i++) {
            writer.f(0);
        }
        for (Item item : this.items) {
            writer.f(item.getTint());
            writer.f(item.getBg());
            writer.f(item.getData());
            writer.f(item.getEndValue());
            for (int i2 = 0; i2 < 7; i2++) {
                writer.f(0);
            }
        }
    }
}
