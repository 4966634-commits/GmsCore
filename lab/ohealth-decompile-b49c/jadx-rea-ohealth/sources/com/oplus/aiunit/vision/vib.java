package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/vib;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "u", "()I", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaxSwingSpeedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaxSwingSpeedCard.kt\ncom/heytap/sports/stat/badminton/MaxSwingSpeedCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1563#2:80\n1634#2,3:81\n*S KotlinDebug\n*F\n+ 1 MaxSwingSpeedCard.kt\ncom/heytap/sports/stat/badminton/MaxSwingSpeedCard\n*L\n65#1:80\n65#1:81,3\n*E\n"})
/* loaded from: classes7.dex */
public final class vib extends jdk {
    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(fwk.L() ? com.heytap.sports.R$string.sports_badminton_card_max_swing_speed_unit_british : com.heytap.sports.R$string.sports_badminton_card_max_swing_speed_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        O(string);
        String strF = xt7.f(com.heytap.sports.R$string.sports_badminton_max_swing);
        Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
        return strF;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public float[] C() {
        List<TimeStampedData> listV = v();
        if (listV.isEmpty()) {
            return new float[]{0.0f, 100.0f, 200.0f};
        }
        List<TimeStampedData> list = listV;
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((TimeStampedData) it.next()).getY();
        while (it.hasNext()) {
            y = Math.min(y, ((TimeStampedData) it.next()).getY());
        }
        float f = 10;
        float f2 = ((int) (y / f)) * 10.0f;
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float y2 = ((TimeStampedData) it2.next()).getY();
        while (it2.hasNext()) {
            y2 = Math.max(y2, ((TimeStampedData) it2.next()).getY());
        }
        float fCeil = ((float) Math.ceil(y2 / f)) * f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f2 - 10.0f, 0.0f);
        float f3 = fCeil + 10.0f;
        if (fCoerceAtLeast == f3) {
            fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast - 10.0f, 0.0f);
            f3 += 10.0f;
        }
        return new float[]{fCoerceAtLeast, (fCoerceAtLeast + f3) / 2, f3};
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean D() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean E() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Color.parseColor("#86D81E");
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600002;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public List<TimeStampedData> v() {
        List<Pair<Long, Double>> listB = getStatCardBean().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new TimeStampedData(((Number) pair.getFirst()).longValue(), (float) fwk.m(((Number) pair.getSecond()).doubleValue())));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String w(@NotNull Context context, @NotNull Entry entry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        String string = new BigDecimal(String.valueOf(entry.getY())).setScale(0, RoundingMode.DOWN).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
