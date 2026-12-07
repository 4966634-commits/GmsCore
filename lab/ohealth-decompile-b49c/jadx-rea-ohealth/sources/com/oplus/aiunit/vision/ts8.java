package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ts8;", "", "<init>", "()V", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "options", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "Ljava/util/List;", "getDEFAULT_END_VALUES", "()Ljava/util/List;", "DEFAULT_END_VALUES", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthBindingEndValuesResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthBindingEndValuesResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/HealthBindingEndValuesResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,18:1\n1761#2,3:19\n1563#2:22\n1634#2,3:23\n*S KotlinDebug\n*F\n+ 1 HealthBindingEndValuesResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/HealthBindingEndValuesResolver\n*L\n14#1:19,3\n15#1:22\n15#1:23,3\n*E\n"})
/* loaded from: classes2.dex */
public final class ts8 {

    @NotNull
    public static final ts8 a = new ts8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> DEFAULT_END_VALUES = CollectionsKt.listOf((Object[]) new Integer[]{25, 50, 75, 100});
    public static final int c = 8;

    @Nullable
    public final List<Integer> a(@NotNull List<DataSourceOption> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (options.isEmpty()) {
            return null;
        }
        List<DataSourceOption> list = options;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((DataSourceOption) it.next()).getValue() == null) {
                    return DEFAULT_END_VALUES;
                }
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Integer value = ((DataSourceOption) it2.next()).getValue();
            Intrinsics.checkNotNull(value);
            value.intValue();
            arrayList.add(value);
        }
        return arrayList;
    }
}
