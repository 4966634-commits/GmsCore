package com.oplus.aiunit.vision;

import android.media.MediaCodecInfo;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0013\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0013\u001a\u0004\u0018\u00010\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u0004\u0018\u00010\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ba7;", "", "<init>", "()V", "", "mime", "", "Landroid/media/MediaCodecInfo$CodecProfileLevel;", "profileLevels", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "fps", "", "outputSdr", "preferBaseline", "Lcom/oplus/aiunit/vision/ba7$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;[Landroid/media/MediaCodecInfo$CodecProfileLevel;IIIZZ)Lcom/oplus/aiunit/vision/ba7$b;", "b", "([Landroid/media/MediaCodecInfo$CodecProfileLevel;IIIZ)Lcom/oplus/aiunit/vision/ba7$b;", "c", "([Landroid/media/MediaCodecInfo$CodecProfileLevel;Z)Lcom/oplus/aiunit/vision/ba7$b;", "", "Ljava/util/List;", "AVC_HIGH_FIRST", "AVC_BASELINE_FIRST", "", "Lcom/oplus/aiunit/vision/ba7$a;", "d", "Ljava/util/Map;", "AVC_LEVEL_LIMITS", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportEncoderProfileLevel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportEncoderProfileLevel.kt\ncom/heytap/health/video/internal/export/ExportEncoderProfileLevel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n11546#2,9:140\n13472#2:149\n13473#2:151\n11555#2:152\n11546#2,9:181\n13472#2:190\n13473#2:192\n11555#2:193\n1#3:150\n1#3:163\n1#3:191\n1617#4,9:153\n1869#4:162\n1870#4:164\n1626#4:165\n1056#4:166\n1969#4,14:167\n*S KotlinDebug\n*F\n+ 1 ExportEncoderProfileLevel.kt\ncom/heytap/health/video/internal/export/ExportEncoderProfileLevel\n*L\n49#1:140,9\n49#1:149\n49#1:151\n49#1:152\n88#1:181,9\n88#1:190\n88#1:192\n88#1:193\n49#1:150\n54#1:163\n88#1:191\n54#1:153,9\n54#1:162\n54#1:164\n54#1:165\n62#1:166\n66#1:167,14\n*E\n"})
/* loaded from: classes10.dex */
public final class ba7 {

    @NotNull
    public static final ba7 a = new ba7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> AVC_HIGH_FIRST = CollectionsKt.listOf((Object[]) new Integer[]{8, 524288, 2, 65536, 1});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> AVC_BASELINE_FIRST = CollectionsKt.listOf((Object[]) new Integer[]{65536, 1, 8, 524288, 2});

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<Integer, AvcLevelLimit> AVC_LEVEL_LIMITS = MapsKt.mapOf(TuplesKt.to(1, new AvcLevelLimit(99, 1485)), TuplesKt.to(2, new AvcLevelLimit(99, 1485)), TuplesKt.to(4, new AvcLevelLimit(396, 3000)), TuplesKt.to(8, new AvcLevelLimit(396, 6000)), TuplesKt.to(16, new AvcLevelLimit(396, 11880)), TuplesKt.to(32, new AvcLevelLimit(396, 11880)), TuplesKt.to(64, new AvcLevelLimit(792, 19800)), TuplesKt.to(128, new AvcLevelLimit(1620, 20250)), TuplesKt.to(256, new AvcLevelLimit(1620, 40500)), TuplesKt.to(512, new AvcLevelLimit(3600, 108000)), TuplesKt.to(1024, new AvcLevelLimit(5120, 216000)), TuplesKt.to(2048, new AvcLevelLimit(8192, 245760)), TuplesKt.to(4096, new AvcLevelLimit(8192, 245760)), TuplesKt.to(8192, new AvcLevelLimit(8704, 522240)), TuplesKt.to(16384, new AvcLevelLimit(22080, 589824)), TuplesKt.to(32768, new AvcLevelLimit(36864, 983040)), TuplesKt.to(65536, new AvcLevelLimit(36864, 2073600)), TuplesKt.to(131072, new AvcLevelLimit(139264, 4177920)), TuplesKt.to(262144, new AvcLevelLimit(139264, 8355840)), TuplesKt.to(524288, new AvcLevelLimit(139264, 16711680)));

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/ba7$a;", "", "", "maxFs", "maxMbps", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ba7$a, reason: from toString */
    public static final /* data */ class AvcLevelLimit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int maxFs;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int maxMbps;

        public AvcLevelLimit(int i, int i2) {
            this.maxFs = i;
            this.maxMbps = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getMaxFs() {
            return this.maxFs;
        }

        /* renamed from: b, reason: from getter */
        public final int getMaxMbps() {
            return this.maxMbps;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AvcLevelLimit)) {
                return false;
            }
            AvcLevelLimit avcLevelLimit = (AvcLevelLimit) other;
            return this.maxFs == avcLevelLimit.maxFs && this.maxMbps == avcLevelLimit.maxMbps;
        }

        public int hashCode() {
            return (Integer.hashCode(this.maxFs) * 31) + Integer.hashCode(this.maxMbps);
        }

        @NotNull
        public String toString() {
            return "AvcLevelLimit(maxFs=" + this.maxFs + ", maxMbps=" + this.maxMbps + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/ba7$b;", "", "", "profile", DBPhysicalMentalAchievement.LEVEL, "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ba7$b, reason: from toString */
    public static final /* data */ class Selection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int profile;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int level;

        public Selection(int i, int i2) {
            this.profile = i;
            this.level = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        /* renamed from: b, reason: from getter */
        public final int getProfile() {
            return this.profile;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Selection)) {
                return false;
            }
            Selection selection = (Selection) other;
            return this.profile == selection.profile && this.level == selection.level;
        }

        public int hashCode() {
            return (Integer.hashCode(this.profile) * 31) + Integer.hashCode(this.level);
        }

        @NotNull
        public String toString() {
            return "Selection(profile=" + this.profile + ", level=" + this.level + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ExportEncoderProfileLevel.kt\ncom/heytap/health/video/internal/export/ExportEncoderProfileLevel\n*L\n1#1,328:1\n62#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Pair) t).getSecond(), (Integer) ((Pair) t2).getSecond());
        }
    }

    @Nullable
    public final Selection a(@NotNull String mime, @Nullable MediaCodecInfo.CodecProfileLevel[] profileLevels, int width, int height, int fps, boolean outputSdr, boolean preferBaseline) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        if (profileLevels != null && profileLevels.length != 0) {
            if (StringsKt.equals(mime, MimeTypes.VIDEO_H264, true)) {
                return b(profileLevels, width, height, fps, preferBaseline);
            }
            if (StringsKt.equals(mime, MimeTypes.VIDEO_H265, true)) {
                return c(profileLevels, outputSdr);
            }
        }
        return null;
    }

    public final Selection b(MediaCodecInfo.CodecProfileLevel[] profileLevels, int width, int height, int fps, boolean preferBaseline) {
        int i = ((width + 15) / 16) * ((height + 15) / 16);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(fps, 1) * i;
        Iterator<Integer> it = (preferBaseline ? AVC_BASELINE_FIRST : AVC_HIGH_FIRST).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : profileLevels) {
                Integer numValueOf = codecProfileLevel.profile == iIntValue ? Integer.valueOf(codecProfileLevel.level) : null;
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            if (!listDistinct.isEmpty()) {
                List list = listDistinct;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    AvcLevelLimit avcLevelLimit = AVC_LEVEL_LIMITS.get(Integer.valueOf(iIntValue2));
                    Pair pair = avcLevelLimit == null ? TuplesKt.to(Integer.valueOf(iIntValue2), Integer.MAX_VALUE) : (i > avcLevelLimit.getMaxFs() || iCoerceAtLeast > avcLevelLimit.getMaxMbps()) ? null : TuplesKt.to(Integer.valueOf(iIntValue2), Integer.valueOf(avcLevelLimit.getMaxMbps()));
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(arrayList2, new c());
                if (!listSortedWith.isEmpty()) {
                    return new Selection(iIntValue, ((Number) ((Pair) CollectionsKt.first(listSortedWith)).getFirst()).intValue());
                }
                Iterator it3 = list.iterator();
                if (!it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object next = it3.next();
                if (it3.hasNext()) {
                    AvcLevelLimit avcLevelLimit2 = AVC_LEVEL_LIMITS.get(Integer.valueOf(((Number) next).intValue()));
                    int maxMbps = avcLevelLimit2 != null ? avcLevelLimit2.getMaxMbps() : -1;
                    do {
                        Object next2 = it3.next();
                        AvcLevelLimit avcLevelLimit3 = AVC_LEVEL_LIMITS.get(Integer.valueOf(((Number) next2).intValue()));
                        int maxMbps2 = avcLevelLimit3 != null ? avcLevelLimit3.getMaxMbps() : -1;
                        if (maxMbps < maxMbps2) {
                            next = next2;
                            maxMbps = maxMbps2;
                        }
                    } while (it3.hasNext());
                }
                return new Selection(iIntValue, ((Number) next).intValue());
            }
        }
        return null;
    }

    public final Selection c(MediaCodecInfo.CodecProfileLevel[] profileLevels, boolean outputSdr) {
        Iterator it = (outputSdr ? CollectionsKt.listOf((Object[]) new Integer[]{1, 4}) : CollectionsKt.listOf((Object[]) new Integer[]{2, 1})).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : profileLevels) {
                Integer numValueOf = codecProfileLevel.profile == iIntValue ? Integer.valueOf(codecProfileLevel.level) : null;
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
            }
            if (!arrayList.isEmpty()) {
                return new Selection(iIntValue, ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList)).intValue());
            }
        }
        return null;
    }
}
