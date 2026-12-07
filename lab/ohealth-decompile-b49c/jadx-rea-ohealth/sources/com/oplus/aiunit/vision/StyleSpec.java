package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jsl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/ctl;", "", "", "Lcom/oplus/aiunit/vision/jsl;", "elements", "Lcom/oplus/aiunit/vision/jpp;", "widgetCustomColor", "<init>", "(Ljava/util/List;Lcom/oplus/aiunit/vision/jpp;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lcom/oplus/aiunit/vision/jpp;", "c", "()Lcom/oplus/aiunit/vision/jpp;", "Lcom/oplus/aiunit/vision/btl;", "resources", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleSpec.kt\ncom/heytap/facekit/api/model/style/StyleSpec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n800#2,11:55\n1549#2:66\n1620#2,3:67\n800#2,11:70\n1549#2:81\n1620#2,3:82\n800#2,11:85\n1549#2:96\n1620#2,3:97\n800#2,11:100\n1549#2:111\n1620#2,3:112\n*S KotlinDebug\n*F\n+ 1 StyleSpec.kt\ncom/heytap/facekit/api/model/style/StyleSpec\n*L\n40#1:55,11\n40#1:66\n40#1:67,3\n44#1:70,11\n44#1:81\n44#1:82,3\n48#1:85,11\n48#1:96\n48#1:97,3\n52#1:100,11\n52#1:111\n52#1:112,3\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.ctl, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class StyleSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<jsl> elements;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final WidgetCustomColorSpec widgetCustomColor;

    /* JADX WARN: Multi-variable type inference failed */
    public StyleSpec() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<jsl> a() {
        return this.elements;
    }

    @NotNull
    public final List<btl> b() {
        List<jsl> list = this.elements;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof jsl.Resource) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((jsl.Resource) it.next()).getSpec());
        }
        return arrayList2;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final WidgetCustomColorSpec getWidgetCustomColor() {
        return this.widgetCustomColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleSpec)) {
            return false;
        }
        StyleSpec styleSpec = (StyleSpec) other;
        return Intrinsics.areEqual(this.elements, styleSpec.elements) && Intrinsics.areEqual(this.widgetCustomColor, styleSpec.widgetCustomColor);
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        WidgetCustomColorSpec widgetCustomColorSpec = this.widgetCustomColor;
        return iHashCode + (widgetCustomColorSpec == null ? 0 : widgetCustomColorSpec.hashCode());
    }

    @NotNull
    public String toString() {
        return "StyleSpec(elements=" + this.elements + ", widgetCustomColor=" + this.widgetCustomColor + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StyleSpec(@NotNull List<? extends jsl> elements, @Nullable WidgetCustomColorSpec widgetCustomColorSpec) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
        this.widgetCustomColor = widgetCustomColorSpec;
    }

    public /* synthetic */ StyleSpec(List list, WidgetCustomColorSpec widgetCustomColorSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : widgetCustomColorSpec);
    }
}
