package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/din;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "", "timestamp", "callback", "", "b", "(ILjava/lang/Object;)Z", "", "d", "(I)Ljava/util/List;", "Lkotlin/Function1;", "predicate", "", "c", "(ILkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "", "", "Ljava/util/Map;", "callbacks", "", "Ljava/util/Set;", "processing", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimestampRequestRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimestampRequestRegistry.kt\ncom/heytap/sports/recommend/impl/TimestampRequestRegistry\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,33:1\n382#2,7:34\n*S KotlinDebug\n*F\n+ 1 TimestampRequestRegistry.kt\ncom/heytap/sports/recommend/impl/TimestampRequestRegistry\n*L\n9#1:34,7\n*E\n"})
/* loaded from: classes7.dex */
public final class din<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, List<T>> callbacks = new LinkedHashMap();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Set<Integer> processing = new LinkedHashSet();

    @NotNull
    public final synchronized List<T> a() {
        List<T> listFlatten;
        listFlatten = CollectionsKt.flatten(this.callbacks.values());
        this.callbacks.clear();
        this.processing.clear();
        return listFlatten;
    }

    public final synchronized boolean b(int timestamp, T callback) {
        try {
            Map<Integer, List<T>> map = this.callbacks;
            Integer numValueOf = Integer.valueOf(timestamp);
            List<T> arrayList = map.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(numValueOf, arrayList);
            }
            arrayList.add(callback);
        } catch (Throwable th) {
            throw th;
        }
        return this.processing.add(Integer.valueOf(timestamp));
    }

    public final synchronized void c(int timestamp, @NotNull Function1<? super T, Boolean> predicate) {
        try {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            List<T> list = this.callbacks.get(Integer.valueOf(timestamp));
            if (list != null) {
                CollectionsKt.removeAll((List) list, (Function1) predicate);
            }
            List<T> list2 = this.callbacks.get(Integer.valueOf(timestamp));
            if (list2 == null || list2.isEmpty()) {
                this.callbacks.remove(Integer.valueOf(timestamp));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final synchronized List<T> d(int timestamp) {
        List<T> listRemove;
        this.processing.remove(Integer.valueOf(timestamp));
        listRemove = this.callbacks.remove(Integer.valueOf(timestamp));
        if (listRemove == null) {
            listRemove = CollectionsKt.emptyList();
        }
        return listRemove;
    }
}
