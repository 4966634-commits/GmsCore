package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/util/RegionCalcUtil;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bmp", "", "alphaThreshold", "Landroid/graphics/Region;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;I)Landroid/graphics/Region;", "OverlapCoverState", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RegionCalcUtil {

    @NotNull
    public static final RegionCalcUtil a = new RegionCalcUtil();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/util/RegionCalcUtil$OverlapCoverState;", "", "<init>", "(Ljava/lang/String;I)V", "NO_INTERSECT", "VALID", "EXCEEDS_LIMIT", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OverlapCoverState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OverlapCoverState[] $VALUES;
        public static final OverlapCoverState NO_INTERSECT = new OverlapCoverState("NO_INTERSECT", 0);
        public static final OverlapCoverState VALID = new OverlapCoverState("VALID", 1);
        public static final OverlapCoverState EXCEEDS_LIMIT = new OverlapCoverState("EXCEEDS_LIMIT", 2);

        private static final /* synthetic */ OverlapCoverState[] $values() {
            return new OverlapCoverState[]{NO_INTERSECT, VALID, EXCEEDS_LIMIT};
        }

        static {
            OverlapCoverState[] overlapCoverStateArr$values = $values();
            $VALUES = overlapCoverStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(overlapCoverStateArr$values);
        }

        private OverlapCoverState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<OverlapCoverState> getEntries() {
            return $ENTRIES;
        }

        public static OverlapCoverState valueOf(String str) {
            return (OverlapCoverState) Enum.valueOf(OverlapCoverState.class, str);
        }

        public static OverlapCoverState[] values() {
            return (OverlapCoverState[]) $VALUES.clone();
        }
    }

    @NotNull
    public final Region a(@NotNull Bitmap bmp, int alphaThreshold) {
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        int width = bmp.getWidth();
        int height = bmp.getHeight();
        int[] iArr = new int[width];
        Region region = new Region();
        region.setEmpty();
        int i = 0;
        while (i < height) {
            Bitmap bitmap = bmp;
            bitmap.getPixels(iArr, 0, width, 0, i, width, 1);
            int i2 = -1;
            for (int i3 = 0; i3 < width; i3++) {
                if (((iArr[i3] >>> 24) & 255) > alphaThreshold) {
                    if (i2 < 0) {
                        i2 = i3;
                    }
                } else if (i2 >= 0) {
                    region.op(new Rect(i2, i, i3, i + 1), Region.Op.UNION);
                    i2 = -1;
                }
            }
            if (i2 >= 0) {
                region.op(new Rect(i2, i, width, i + 1), Region.Op.UNION);
            }
            i++;
            bmp = bitmap;
        }
        return region;
    }
}
