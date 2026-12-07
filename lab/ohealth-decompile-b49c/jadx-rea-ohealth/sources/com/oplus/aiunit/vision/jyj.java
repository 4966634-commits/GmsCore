package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/jyj;", "", "<init>", "()V", "", "distanceMeters", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "hundredths", "minMeters", "maxMeters", "preferredMeters", "d", "(IIILjava/lang/Integer;)Ljava/lang/Integer;", "", "f", "(I)Ljava/util/List;", "", "c", "(II)Z", "", "kmToMile", "b", "(ID)I", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportEndCalibrationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportCalibrationMileConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,286:1\n774#2:287\n865#2,2:288\n774#2:290\n865#2,2:291\n*S KotlinDebug\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportCalibrationMileConverter\n*L\n139#1:287\n139#1:288,2\n147#1:290\n147#1:291,2\n*E\n"})
/* loaded from: classes7.dex */
public final class jyj {

    @NotNull
    public static final jyj a = new jyj();

    public final int a(int distanceMeters) {
        return (int) Math.round(fwk.q(Double.valueOf(distanceMeters / 1000.0d)).doubleValue() * 100.0d);
    }

    public final int b(int distanceMeters, double kmToMile) {
        return (int) Math.floor((kmToMile * distanceMeters) / 10.0d);
    }

    public final boolean c(int distanceMeters, int hundredths) {
        return b(distanceMeters, 0.621371192d) == hundredths && e(distanceMeters, 0.621371192d) == hundredths && b(distanceMeters, 0.621371192237334d) == hundredths && e(distanceMeters, 0.621371192237334d) == hundredths;
    }

    @Nullable
    public final Integer d(int hundredths, int minMeters, int maxMeters, @Nullable Integer preferredMeters) {
        List<Integer> listF = f(hundredths);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            int iIntValue = ((Number) obj).intValue();
            if (minMeters <= iIntValue && iIntValue <= maxMeters) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (preferredMeters == null || !arrayList.contains(preferredMeters)) ? (Integer) arrayList.get(arrayList.size() / 2) : preferredMeters;
    }

    public final int e(int distanceMeters, double kmToMile) {
        return (int) Math.round((kmToMile * distanceMeters) / 10.0d);
    }

    public final List<Integer> f(int hundredths) {
        int i = (int) (((hundredths / 100.0d) / 0.621371192d) * 1000);
        IntRange intRange = new IntRange(i - 5, i + 30);
        ArrayList arrayList = new ArrayList();
        for (Integer num : intRange) {
            int iIntValue = num.intValue();
            if (iIntValue > 0 && a.c(iIntValue, hundredths)) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }
}
