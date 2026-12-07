package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0019\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\bR\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010*\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/szn;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "values", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Object;)V", "f", "()Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/szn;", "value", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "name", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "type", "Ljava/lang/Object;", "getValues", "setValues", "", "Z", "e", "()Z", "k", "(Z)V", "updateDirty", "Lcom/oplus/aiunit/vision/rx9;", "Lcom/oplus/aiunit/vision/rx9;", "getUpdate", "()Lcom/oplus/aiunit/vision/rx9;", "j", "(Lcom/oplus/aiunit/vision/rx9;)V", "update", "", "I", "getPassId", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "passId", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUniformData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UniformData.kt\ncom/oplus/vfxsdk/common/UniformData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,54:1\n1549#2:55\n1620#2,2:56\n1622#2:59\n1208#2,2:60\n1238#2,4:62\n1#3:58\n11065#4:66\n11400#4,3:67\n37#5,2:70\n*S KotlinDebug\n*F\n+ 1 UniformData.kt\ncom/oplus/vfxsdk/common/UniformData\n*L\n48#1:55\n48#1:56,2\n48#1:59\n49#1:60,2\n49#1:62,4\n50#1:66\n50#1:67,3\n50#1:70,2\n*E\n"})
/* loaded from: classes12.dex */
public final class szn<T> {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public T values;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean updateDirty;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public rx9 update;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String name = "";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String type = "";

    /* renamed from: f, reason: from kotlin metadata */
    public int passId = -1;

    @NotNull
    public final szn<T> a() {
        szn<T> sznVar = new szn<>();
        sznVar.name = this.name;
        sznVar.type = this.type;
        sznVar.updateDirty = this.updateDirty;
        sznVar.values = sznVar.b(this.values);
        return sznVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.util.LinkedHashMap, java.util.Map] */
    public final <T> T b(T value) {
        if (TypeIntrinsics.isMutableList(value)) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) value;
            ?? r02 = (T) new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                T next = it.next();
                r02.add(next != null ? b(next) : null);
            }
            return r02;
        }
        if (TypeIntrinsics.isMutableMap(value)) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            Set<Map.Entry> setEntrySet = ((Map) value).entrySet();
            ?? r1 = (T) new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                Object value2 = entry.getValue();
                r1.put(key, value2 != null ? b(value2) : null);
            }
            return r1;
        }
        if (!(value instanceof Object[])) {
            return value;
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) value;
        ArrayList arrayList = new ArrayList(objArr.length);
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            arrayList.add(obj != null ? b(obj) : null);
        }
        return (T) arrayList.toArray(new Object[0]);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getUpdateDirty() {
        return this.updateDirty;
    }

    @Nullable
    public final T f() {
        return this.values;
    }

    public final void g(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void h(int i) {
        this.passId = i;
    }

    public final void i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void j(@Nullable rx9 rx9Var) {
        this.update = rx9Var;
    }

    public final void k(boolean z) {
        this.updateDirty = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(@NotNull Object values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
    }
}
