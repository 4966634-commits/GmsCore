package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.oplus.aiunit.vision.yr6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0013\b\u0001\u0018\u0000 /2\u00020\u0001:\u0002\u0010/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0019\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010 \u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b \u0010!J3\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b#\u0010!J7\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "cutout", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a$b;", "g", "(Landroid/graphics/Bitmap;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a$b;", "Landroid/graphics/Rect;", "j", "(Landroid/graphics/Bitmap;)Landroid/graphics/Rect;", "working", "", "originalW", "originalH", "b", "(Landroid/graphics/Bitmap;II)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a$b;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "", "satisfy", "areaPx", "contourOnWorking", "workingW", "e", "(Ljava/util/Map;Ljava/util/Map;Landroid/graphics/Rect;I)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "row", "", "", "totalPx", "personPx", "d", "(I[[I[[I)I", "col", "c", "workingBounds", "workingH", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Rect;IIII)Landroid/graphics/Rect;", "src", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "f", "n", "k", "(I)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyzePersonBlankLayoutUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyzePersonBlankLayoutUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/AnalyzePersonBlankLayoutUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n1#2:255\n3829#3:256\n4344#3,2:257\n1740#4,3:259\n*S KotlinDebug\n*F\n+ 1 AnalyzePersonBlankLayoutUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/AnalyzePersonBlankLayoutUseCase\n*L\n159#1:256\n159#1:257,2\n185#1:259,3\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final List<TimeSide> b = CollectionsKt.listOf((Object[]) new TimeSide[]{TimeSide.TOP, TimeSide.LEFT, TimeSide.RIGHT, TimeSide.BOTTOM});

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/a$b;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "timeSide", "Landroid/graphics/Rect;", "contourBounds", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;Landroid/graphics/Rect;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.a$b, reason: from toString */
    public static final /* data */ class PersonBlankLayoutResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TimeSide timeSide;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Rect contourBounds;

        public PersonBlankLayoutResult(@NotNull TimeSide timeSide, @Nullable Rect rect) {
            Intrinsics.checkNotNullParameter(timeSide, "timeSide");
            this.timeSide = timeSide;
            this.contourBounds = rect;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Rect getContourBounds() {
            return this.contourBounds;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TimeSide getTimeSide() {
            return this.timeSide;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PersonBlankLayoutResult)) {
                return false;
            }
            PersonBlankLayoutResult personBlankLayoutResult = (PersonBlankLayoutResult) other;
            return this.timeSide == personBlankLayoutResult.timeSide && Intrinsics.areEqual(this.contourBounds, personBlankLayoutResult.contourBounds);
        }

        public int hashCode() {
            int iHashCode = this.timeSide.hashCode() * 31;
            Rect rect = this.contourBounds;
            return iHashCode + (rect == null ? 0 : rect.hashCode());
        }

        @NotNull
        public String toString() {
            return "PersonBlankLayoutResult(timeSide=" + this.timeSide + ", contourBounds=" + this.contourBounds + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 AnalyzePersonBlankLayoutUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/AnalyzePersonBlankLayoutUseCase\n*L\n1#1,328:1\n164#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        public final /* synthetic */ Map i;

        public c(Map map) {
            this.i = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Integer num = (Integer) this.i.get((TimeSide) t2);
            if (num == null) {
                num = num;
            }
            Integer num2 = (Integer) this.i.get((TimeSide) t);
            return ComparisonsKt.compareValues(num, num2 != null ? num2 : 0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 AnalyzePersonBlankLayoutUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/AnalyzePersonBlankLayoutUseCase\n*L\n1#1,328:1\n191#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        public final /* synthetic */ Map i;

        public d(Map map) {
            this.i = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Integer num = (Integer) this.i.get((TimeSide) t2);
            if (num == null) {
                num = num;
            }
            Integer num2 = (Integer) this.i.get((TimeSide) t);
            return ComparisonsKt.compareValues(num, num2 != null ? num2 : 0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 AnalyzePersonBlankLayoutUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/AnalyzePersonBlankLayoutUseCase\n*L\n1#1,328:1\n165#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public e(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            return ComparisonsKt.compareValues(Integer.valueOf(a.b.indexOf((TimeSide) t)), Integer.valueOf(a.b.indexOf((TimeSide) t2)));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 AnalyzePersonBlankLayoutUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/AnalyzePersonBlankLayoutUseCase\n*L\n1#1,328:1\n192#2:329\n*E\n"})
    public static final class f<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public f(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            return ComparisonsKt.compareValues(Integer.valueOf(a.b.indexOf((TimeSide) t)), Integer.valueOf(a.b.indexOf((TimeSide) t2)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PersonBlankLayoutResult b(Bitmap working, int originalW, int originalH) {
        char c2;
        Rect rect;
        int i;
        int width = working.getWidth();
        int height = working.getHeight();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width / 3, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height / 3, 1);
        int[] iArr = new int[width * height];
        working.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = iArr;
        int i2 = 3;
        int[][] iArr3 = new int[3][];
        for (int i3 = 0; i3 < 3; i3++) {
            iArr3[i3] = new int[3];
        }
        int[][] iArr4 = new int[3][];
        for (int i4 = 0; i4 < 3; i4++) {
            iArr4[i4] = new int[3];
        }
        int i5 = -1;
        int i6 = -1;
        int i7 = height;
        int i8 = 0;
        int i9 = width;
        while (true) {
            int i10 = 2;
            if (i8 >= height) {
                break;
            }
            int iCoerceAtMost = RangesKt.coerceAtMost(i8 / iCoerceAtLeast2, 2);
            int i11 = i8 * width;
            int i12 = i6;
            int i13 = i5;
            int i14 = i7;
            int i15 = i9;
            int i16 = 0;
            while (i16 < width) {
                int[] iArr5 = iArr2;
                int iCoerceAtMost2 = RangesKt.coerceAtMost(i16 / iCoerceAtLeast, i10);
                int[] iArr6 = iArr4[iCoerceAtMost];
                iArr6[iCoerceAtMost2] = iArr6[iCoerceAtMost2] + 1;
                if ((iArr5[i11 + i16] >>> 24) > 128) {
                    int[] iArr7 = iArr3[iCoerceAtMost];
                    iArr7[iCoerceAtMost2] = iArr7[iCoerceAtMost2] + 1;
                    if (i16 < i15) {
                        i15 = i16;
                    }
                    if (i8 < i14) {
                        i14 = i8;
                    }
                    if (i16 > i13) {
                        i13 = i16;
                    }
                    if (i8 > i12) {
                        i12 = i8;
                    }
                }
                i16++;
                iArr2 = iArr5;
                i10 = 2;
            }
            i8++;
            i9 = i15;
            i7 = i14;
            i5 = i13;
            i6 = i12;
            i2 = 3;
        }
        int i17 = i2;
        boolean[][] zArr = new boolean[i17][];
        for (int i18 = 0; i18 < i17; i18++) {
            zArr[i18] = new boolean[i17];
        }
        for (int i19 = 0; i19 < i17; i19++) {
            for (int i20 = 0; i20 < i17; i20++) {
                int i21 = iArr4[i19][i20];
                zArr[i19][i20] = (i21 > 0 ? ((float) iArr3[i19][i20]) / ((float) i21) : 0.0f) < 0.05f;
            }
        }
        TimeSide timeSide = TimeSide.TOP;
        Pair pair = TuplesKt.to(timeSide, Integer.valueOf(d(0, iArr4, iArr3)));
        TimeSide timeSide2 = TimeSide.BOTTOM;
        Pair pair2 = TuplesKt.to(timeSide2, Integer.valueOf(d(2, iArr4, iArr3)));
        TimeSide timeSide3 = TimeSide.LEFT;
        Pair pair3 = TuplesKt.to(timeSide3, Integer.valueOf(c(0, iArr4, iArr3)));
        TimeSide timeSide4 = TimeSide.RIGHT;
        Map<TimeSide, Integer> mapMapOf = MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(timeSide4, Integer.valueOf(c(2, iArr4, iArr3))));
        boolean[] zArr2 = zArr[0];
        Pair pair4 = TuplesKt.to(timeSide, Boolean.valueOf(zArr2[0] && zArr2[1] && zArr2[2]));
        boolean[] zArr3 = zArr[2];
        Pair pair5 = TuplesKt.to(timeSide2, Boolean.valueOf(zArr3[0] && zArr3[1] && zArr3[2]));
        boolean z = false;
        if (zArr[0][0] && zArr[1][0]) {
            c2 = 2;
            boolean z2 = zArr[2][0];
            Pair pair6 = TuplesKt.to(timeSide3, Boolean.valueOf(z2));
            if (zArr[0][c2] && zArr[1][c2] && zArr[c2][c2]) {
                z = true;
            }
            Map<TimeSide, Boolean> mapMapOf2 = MapsKt.mapOf(pair4, pair5, pair6, TuplesKt.to(timeSide4, Boolean.valueOf(z)));
            Rect rectH = null;
            rect = (i5 >= i9 || i6 < i7) ? null : new Rect(i9, i7, i5 + 1, i6 + 1);
            TimeSide timeSideE = e(mapMapOf2, mapMapOf, rect, width);
            if (rect == null) {
                i = height;
                rectH = h(rect, width, i, originalW, originalH);
            } else {
                i = height;
            }
            yr6.a.d("smartBlank", "blank timeSide=" + timeSideE + " satisfy=" + mapMapOf2 + " areaPx=" + mapMapOf + " contourWorking=" + rect + " contourOriginal=" + rectH + " working=" + width + "x" + i + " original=" + originalW + "x" + originalH);
            return new PersonBlankLayoutResult(timeSideE, rectH);
        }
        c2 = 2;
        Pair pair62 = TuplesKt.to(timeSide3, Boolean.valueOf(z2));
        if (zArr[0][c2]) {
            z = true;
        }
        Map<TimeSide, Boolean> mapMapOf22 = MapsKt.mapOf(pair4, pair5, pair62, TuplesKt.to(timeSide4, Boolean.valueOf(z)));
        Rect rectH2 = null;
        if (i5 >= i9) {
        }
        TimeSide timeSideE2 = e(mapMapOf22, mapMapOf, rect, width);
        if (rect == null) {
        }
        yr6.a.d("smartBlank", "blank timeSide=" + timeSideE2 + " satisfy=" + mapMapOf22 + " areaPx=" + mapMapOf + " contourWorking=" + rect + " contourOriginal=" + rectH2 + " working=" + width + "x" + i + " original=" + originalW + "x" + originalH);
        return new PersonBlankLayoutResult(timeSideE2, rectH2);
    }

    public final int c(int col, int[][] totalPx, int[][] personPx) {
        int i = 0;
        Iterator<Integer> it = new IntRange(0, 2).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            i += totalPx[iNextInt][col] - personPx[iNextInt][col];
        }
        return i;
    }

    public final int d(int row, int[][] totalPx, int[][] personPx) {
        int i = 0;
        Iterator<Integer> it = new IntRange(0, 2).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            i += totalPx[row][iNextInt] - personPx[row][iNextInt];
        }
        return i;
    }

    public final TimeSide e(Map<TimeSide, Boolean> satisfy, Map<TimeSide, Integer> areaPx, Rect contourOnWorking, int workingW) {
        TimeSide[] timeSideArrValues = TimeSide.values();
        ArrayList arrayList = new ArrayList();
        for (TimeSide timeSide : timeSideArrValues) {
            if (Intrinsics.areEqual(satisfy.get(timeSide), Boolean.TRUE)) {
                arrayList.add(timeSide);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            TimeSide timeSide2 = (TimeSide) CollectionsKt.first(ArraysKt.sortedWith(TimeSide.values(), new e(new c(areaPx))));
            return timeSide2 == TimeSide.BOTTOM ? TimeSide.TOP : timeSide2;
        }
        if (set.size() == 4) {
            return ((contourOnWorking == null || workingW <= 0) ? 0.5f : contourOnWorking.exactCenterX() / ((float) workingW)) < 0.5f ? TimeSide.RIGHT : TimeSide.LEFT;
        }
        Set of = SetsKt.setOf((Object[]) new TimeSide[]{TimeSide.TOP, TimeSide.LEFT, TimeSide.RIGHT});
        if ((of instanceof Collection) && of.isEmpty()) {
            set = SetsKt.setOf((Object[]) new TimeSide[]{TimeSide.TOP, TimeSide.LEFT, TimeSide.RIGHT});
        } else {
            Iterator it = of.iterator();
            while (it.hasNext()) {
                if (!set.contains((TimeSide) it.next())) {
                    break;
                }
            }
            set = SetsKt.setOf((Object[]) new TimeSide[]{TimeSide.TOP, TimeSide.LEFT, TimeSide.RIGHT});
        }
        return (TimeSide) CollectionsKt.first(CollectionsKt.sortedWith(set, new f(new d(areaPx))));
    }

    public final Bitmap f(Bitmap src) {
        Bitmap bitmapCopy;
        Bitmap.Config config = src.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        return (config == config2 || (bitmapCopy = src.copy(config2, false)) == null) ? src : bitmapCopy;
    }

    @NotNull
    public final PersonBlankLayoutResult g(@NotNull Bitmap cutout) {
        Intrinsics.checkNotNullParameter(cutout, "cutout");
        Bitmap bitmapF = f(cutout);
        Bitmap bitmapI = i(bitmapF);
        boolean z = (bitmapI == bitmapF || bitmapI == cutout) ? false : true;
        boolean z2 = bitmapF != cutout;
        try {
            return b(bitmapI, bitmapF.getWidth(), bitmapF.getHeight());
        } finally {
            if (z) {
                bitmapI.recycle();
            }
            if (z2) {
                bitmapF.recycle();
            }
        }
    }

    public final Rect h(Rect workingBounds, int workingW, int workingH, int originalW, int originalH) {
        if (workingW == originalW && workingH == originalH) {
            return new Rect(workingBounds);
        }
        float f2 = originalW / workingW;
        float f3 = originalH / workingH;
        return new Rect(RangesKt.coerceIn((int) (workingBounds.left * f2), 0, originalW), RangesKt.coerceIn((int) (workingBounds.top * f3), 0, originalH), RangesKt.coerceAtLeast(RangesKt.coerceIn((int) (workingBounds.right * f2), 0, originalW), 1), RangesKt.coerceAtLeast(RangesKt.coerceIn((int) (workingBounds.bottom * f3), 0, originalH), 1));
    }

    public final Bitmap i(Bitmap src) {
        int iMax = Math.max(src.getWidth(), src.getHeight());
        if (iMax > 150) {
            float f2 = 90.0f / iMax;
            int iK = k(RangesKt.coerceAtLeast((int) (src.getWidth() * f2), 3));
            int iK2 = k(RangesKt.coerceAtLeast((int) (src.getHeight() * f2), 3));
            if (iK != src.getWidth() || iK2 != src.getHeight()) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(src, iK, iK2, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                return bitmapCreateScaledBitmap;
            }
        }
        return src;
    }

    @Nullable
    public final Rect j(@NotNull Bitmap cutout) throws Throwable {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(cutout, "cutout");
        Bitmap bitmapF = f(cutout);
        Bitmap bitmapI = i(bitmapF);
        boolean z = (bitmapI == bitmapF || bitmapI == cutout) ? false : true;
        boolean z2 = bitmapF != cutout;
        try {
            int width = bitmapI.getWidth();
            int height = bitmapI.getHeight();
            int[] iArr = new int[width * height];
            bitmapI.getPixels(iArr, 0, width, 0, 0, width, height);
            bitmap = bitmapI;
            int i = -1;
            int i2 = -1;
            int i3 = width;
            int i4 = height;
            for (int i5 = 0; i5 < height; i5++) {
                int i6 = i5 * width;
                int i7 = 0;
                while (i7 < width) {
                    try {
                        int[] iArr2 = iArr;
                        if ((iArr[i6 + i7] >>> 24) > 128) {
                            if (i7 < i3) {
                                i3 = i7;
                            }
                            if (i5 < i4) {
                                i4 = i5;
                            }
                            if (i7 > i) {
                                i = i7;
                            }
                            if (i5 > i2) {
                                i2 = i5;
                            }
                        }
                        i7++;
                        iArr = iArr2;
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            bitmap.recycle();
                        }
                        if (z2) {
                            bitmapF.recycle();
                        }
                        throw th;
                    }
                }
            }
            if (i >= i3 && i2 >= i4) {
                Rect rectH = h(new Rect(i3, i4, i + 1, i2 + 1), width, height, bitmapF.getWidth(), bitmapF.getHeight());
                if (z) {
                    bitmap.recycle();
                }
                if (z2) {
                    bitmapF.recycle();
                }
                return rectH;
            }
            if (z) {
                bitmap.recycle();
            }
            if (z2) {
                bitmapF.recycle();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            bitmap = bitmapI;
        }
    }

    public final int k(int n) {
        return RangesKt.coerceAtLeast(n / 3, 1) * 3;
    }
}
