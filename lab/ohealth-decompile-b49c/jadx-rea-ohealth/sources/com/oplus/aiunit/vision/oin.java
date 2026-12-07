package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.palette.graphics.Palette;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/oin;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "maxCount", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;I)Ljava/util/List;", "c", "b", "(I)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nToneUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToneUtils.kt\ncom/heytap/health/watch/watchface/utils/ToneUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1068#2:39\n1563#2:40\n1634#2,3:41\n1669#2,8:44\n*S KotlinDebug\n*F\n+ 1 ToneUtils.kt\ncom/heytap/health/watch/watchface/utils/ToneUtils\n*L\n18#1:39\n19#1:40\n19#1:41,3\n31#1:44,8\n*E\n"})
/* loaded from: classes2.dex */
public final class oin {

    @NotNull
    public static final oin a = new oin();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 ToneUtils.kt\ncom/heytap/health/watch/watchface/utils/ToneUtils\n*L\n1#1,328:1\n18#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((Palette.Swatch) t2).getPopulation()), Integer.valueOf(((Palette.Swatch) t).getPopulation()));
        }
    }

    @JvmStatic
    @NotNull
    public static final List<Integer> a(@NotNull Bitmap bitmap, int maxCount) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(new Palette.Builder(bitmap).maximumColorCount(RangesKt.coerceAtLeast(maxCount, 4)).clearFilters().generate());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        Palette palette = (Palette) objM4889constructorimpl;
        if (palette == null) {
            return CollectionsKt.emptyList();
        }
        List<Palette.Swatch> swatches = palette.getSwatches();
        Intrinsics.checkNotNullExpressionValue(swatches, "getSwatches(...)");
        List listSortedWith = CollectionsKt.sortedWith(swatches, new a());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Palette.Swatch) it.next()).getRgb()));
        }
        Palette.Swatch vibrantSwatch = palette.getVibrantSwatch();
        Integer numValueOf = vibrantSwatch != null ? Integer.valueOf(vibrantSwatch.getRgb()) : null;
        Palette.Swatch mutedSwatch = palette.getMutedSwatch();
        Integer numValueOf2 = mutedSwatch != null ? Integer.valueOf(mutedSwatch.getRgb()) : null;
        Palette.Swatch darkVibrantSwatch = palette.getDarkVibrantSwatch();
        Integer numValueOf3 = darkVibrantSwatch != null ? Integer.valueOf(darkVibrantSwatch.getRgb()) : null;
        Palette.Swatch lightVibrantSwatch = palette.getLightVibrantSwatch();
        Integer numValueOf4 = lightVibrantSwatch != null ? Integer.valueOf(lightVibrantSwatch.getRgb()) : null;
        Palette.Swatch darkMutedSwatch = palette.getDarkMutedSwatch();
        Integer numValueOf5 = darkMutedSwatch != null ? Integer.valueOf(darkMutedSwatch.getRgb()) : null;
        Palette.Swatch lightMutedSwatch = palette.getLightMutedSwatch();
        List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.listOfNotNull((Object[]) new Integer[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, lightMutedSwatch != null ? Integer.valueOf(lightMutedSwatch.getRgb()) : null}));
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(Integer.valueOf(b(((Number) obj).intValue())))) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.take(arrayList2, maxCount);
    }

    @JvmStatic
    public static final int b(int c) {
        return c | ViewCompat.MEASURED_STATE_MASK;
    }
}
