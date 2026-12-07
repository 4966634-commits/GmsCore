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
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/wib;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "u", "()I", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaxTribbleCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaxTribbleCard.kt\ncom/heytap/sports/stat/badminton/MaxTribbleCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1563#2:65\n1634#2,3:66\n*S KotlinDebug\n*F\n+ 1 MaxTribbleCard.kt\ncom/heytap/sports/stat/badminton/MaxTribbleCard\n*L\n51#1:65\n51#1:66,3\n*E\n"})
/* loaded from: classes7.dex */
public final class wib extends jdk {
    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_card_max_tribble_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        O(string);
        String strF = xt7.f(com.heytap.sports.R$string.sports_badminton_card_max_tribble);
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
        Iterator<T> it = listV.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((TimeStampedData) it.next()).getY();
        while (it.hasNext()) {
            y = Math.max(y, ((TimeStampedData) it.next()).getY());
        }
        float fCeil = (((float) Math.ceil(y / r8)) * 10) + 10.0f;
        return new float[]{0.0f, (0.0f + fCeil) / 2, fCeil};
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
        return Color.parseColor("#266BF5");
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600005;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public List<TimeStampedData> v() {
        List<Pair<Long, Double>> listB = getStatCardBean().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new TimeStampedData(((Number) pair.getFirst()).longValue(), (float) ((Number) pair.getSecond()).doubleValue()));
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
