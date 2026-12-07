package com.heytap.health.video.internal.export.gl;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00100\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample;", "", "<init>", "()V", "", "srcWidth", "srcHeight", "outWidth", "outHeight", "", "Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$a;", "c", "(IIII)Ljava/util/List;", "value", "b", "(I)I", "Lkotlin/Pair;", "sizes", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "Kind", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportCascadedBoxDownsample.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportCascadedBoxDownsample.kt\ncom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1563#2:77\n1634#2,3:78\n*S KotlinDebug\n*F\n+ 1 ExportCascadedBoxDownsample.kt\ncom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample\n*L\n72#1:77\n72#1:78,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ExportCascadedBoxDownsample {

    @NotNull
    public static final ExportCascadedBoxDownsample a = new ExportCascadedBoxDownsample();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "BOX_HALF", "BICUBIC", "BILINEAR", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Kind {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Kind[] $VALUES;
        public static final Kind BOX_HALF = new Kind("BOX_HALF", 0);
        public static final Kind BICUBIC = new Kind("BICUBIC", 1);
        public static final Kind BILINEAR = new Kind("BILINEAR", 2);

        private static final /* synthetic */ Kind[] $values() {
            return new Kind[]{BOX_HALF, BICUBIC, BILINEAR};
        }

        static {
            Kind[] kindArr$values = $values();
            $VALUES = kindArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(kindArr$values);
        }

        private Kind(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$a;", "", "", "destWidth", "destHeight", "Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$Kind;", "kind", "<init>", "(IILcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$Kind;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$Kind;", "()Lcom/heytap/health/video/internal/export/gl/ExportCascadedBoxDownsample$Kind;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.gl.ExportCascadedBoxDownsample$a, reason: from toString */
    public static final /* data */ class Pass {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int destWidth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int destHeight;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Kind kind;

        public Pass(int i, int i2, @NotNull Kind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.destWidth = i;
            this.destHeight = i2;
            this.kind = kind;
        }

        /* renamed from: a, reason: from getter */
        public final int getDestHeight() {
            return this.destHeight;
        }

        /* renamed from: b, reason: from getter */
        public final int getDestWidth() {
            return this.destWidth;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pass)) {
                return false;
            }
            Pass pass = (Pass) other;
            return this.destWidth == pass.destWidth && this.destHeight == pass.destHeight && this.kind == pass.kind;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.destWidth) * 31) + Integer.hashCode(this.destHeight)) * 31) + this.kind.hashCode();
        }

        @NotNull
        public String toString() {
            return "Pass(destWidth=" + this.destWidth + ", destHeight=" + this.destHeight + ", kind=" + this.kind + ")";
        }
    }

    public final List<Pass> a(List<Pair<Integer, Integer>> sizes) {
        List<Pair<Integer, Integer>> list = sizes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new Pass(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue(), Kind.BOX_HALF));
        }
        return arrayList;
    }

    public final int b(int value) {
        return RangesKt.coerceAtLeast(value / 2, 1);
    }

    @NotNull
    public final List<Pass> c(int srcWidth, int srcHeight, int outWidth, int outHeight) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(srcWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(srcHeight, 1);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(outWidth, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(outHeight, 1);
        if (iCoerceAtLeast == iCoerceAtLeast3 && iCoerceAtLeast2 == iCoerceAtLeast4) {
            return CollectionsKt.emptyList();
        }
        if (iCoerceAtLeast < iCoerceAtLeast3 || iCoerceAtLeast2 < iCoerceAtLeast4) {
            return CollectionsKt.listOf(new Pass(iCoerceAtLeast3, iCoerceAtLeast4, Kind.BILINEAR));
        }
        ArrayList arrayList = new ArrayList(4);
        while (iCoerceAtLeast >= iCoerceAtLeast3 * 2 && iCoerceAtLeast2 >= iCoerceAtLeast4 * 2) {
            iCoerceAtLeast = b(iCoerceAtLeast);
            iCoerceAtLeast2 = b(iCoerceAtLeast2);
            if (iCoerceAtLeast < iCoerceAtLeast3 || iCoerceAtLeast2 < iCoerceAtLeast4) {
                break;
            }
            if (iCoerceAtLeast == iCoerceAtLeast3 && iCoerceAtLeast2 == iCoerceAtLeast4) {
                return CollectionsKt.plus((Collection<? extends Pass>) a(arrayList), new Pass(iCoerceAtLeast3, iCoerceAtLeast4, Kind.BOX_HALF));
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtLeast2)));
        }
        return CollectionsKt.plus((Collection<? extends Pass>) a(arrayList), new Pass(iCoerceAtLeast3, iCoerceAtLeast4, Kind.BICUBIC));
    }
}
