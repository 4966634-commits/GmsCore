package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0007J+\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\t*\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/oib;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "(II)I", "Lcom/oplus/aiunit/vision/jz9;", ExifInterface.GPS_DIRECTION_TRUE, "", "weightArr", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/jz9;", "Ljava/util/Random;", "Ljava/util/Random;", "sRandom", "", UserInfo.SEX_FEMALE, "DEG_TO_RAD", "c", "RAD_TO_DEG", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class oib {
    public static final oib d = new oib();

    /* renamed from: a, reason: from kotlin metadata */
    public static final Random sRandom = new Random();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float DEG_TO_RAD = 0.017453292f;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float RAD_TO_DEG = 57.295784f;

    public final int a(int a, int b) {
        return a > b ? a : b;
    }

    @Nullable
    public final <T extends jz9> T b(@Nullable List<? extends T> weightArr) {
        if (weightArr == null || weightArr.isEmpty()) {
            return null;
        }
        int size = weightArr.size();
        int[][] iArr = new int[size][];
        for (int i = 0; i < size; i++) {
            iArr[i] = new int[2];
        }
        int iA = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iA += a(0, weightArr.get(i2).weight());
            int[] iArr2 = iArr[i2];
            iArr2[0] = i2;
            iArr2[1] = iA;
        }
        int iNextInt = new Random().nextInt(iA + 1);
        for (int i3 = 0; i3 < size; i3++) {
            int[] iArr3 = iArr[i3];
            if (iNextInt <= iArr3[1]) {
                return weightArr.get(iArr3[0]);
            }
        }
        return weightArr.get(0);
    }
}
