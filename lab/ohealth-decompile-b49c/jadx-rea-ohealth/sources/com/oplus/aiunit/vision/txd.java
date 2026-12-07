package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/txd;", "Lcom/oplus/aiunit/vision/jdk;", "<init>", "()V", "", "Q", "()I", "u", "", "Lcom/oplus/aiunit/vision/lpk;", "list", "", "K", "(Ljava/util/List;)V", "Landroid/content/Context;", "context", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "P", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverHandCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverHandCard.kt\ncom/heytap/sports/stat/badminton/OverHandCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n774#2:127\n865#2,2:128\n1869#2,2:130\n1056#2:132\n1869#2,2:133\n1869#2,2:135\n1563#2:137\n1634#2,3:138\n*S KotlinDebug\n*F\n+ 1 OverHandCard.kt\ncom/heytap/sports/stat/badminton/OverHandCard\n*L\n31#1:127\n31#1:128,2\n38#1:130,2\n41#1:132\n41#1:133,2\n57#1:135,2\n94#1:137\n94#1:138,3\n*E\n"})
/* loaded from: classes7.dex */
public final class txd extends jdk {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OverHandCard.kt\ncom/heytap/sports/stat/badminton/OverHandCard\n*L\n1#1,328:1\n41#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public String B(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(com.heytap.sports.R$string.sports_badminton_card_ratio_unit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        O(string);
        String strF = xt7.f(com.heytap.sports.R$string.sports_badminton_card_over_hand_ratio);
        Intrinsics.checkNotNullExpressionValue(strF, "findString(...)");
        return strF;
    }

    @Override // com.oplus.aiunit.vision.jdk
    @NotNull
    public float[] C() {
        return new float[]{0.0f, 50.0f, 100.0f};
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean D() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public boolean E() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public void K(@NotNull List<SportStatCardBean> list) {
        List<Pair<Long, Double>> listB;
        Object next;
        List<Pair<Long, Double>> listB2;
        Object next2;
        Intrinsics.checkNotNullParameter(list, "list");
        super.K(list);
        List<SportStatCardBean> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            SportStatCardBean sportStatCardBean = (SportStatCardBean) obj;
            if (sportStatCardBean.getCardType() == 600008 || sportStatCardBean.getCardType() == 600009) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        if (size == 1) {
            listB = ((SportStatCardBean) arrayList.get(0)).b();
        } else if (size != 2) {
            listB = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            Map mutableMap = MapsKt.toMutableMap(MapsKt.toMap(((SportStatCardBean) arrayList.get(0)).b()));
            Iterator<T> it = ((SportStatCardBean) arrayList.get(1)).b().iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                mutableMap.put(pair.getFirst(), Double.valueOf(((Number) mutableMap.getOrDefault(pair.getFirst(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE))).doubleValue() + ((Number) pair.getSecond()).doubleValue()));
            }
            for (Pair pair2 : CollectionsKt.sortedWith(MapsKt.toList(mutableMap), new a())) {
                arrayList2.add(TuplesKt.to(pair2.getFirst(), pair2.getSecond()));
            }
            listB = arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((SportStatCardBean) next).getCardType() == 600006) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SportStatCardBean sportStatCardBean2 = (SportStatCardBean) next;
        if (sportStatCardBean2 != null && (listB2 = sportStatCardBean2.b()) != null) {
            Iterator<T> it3 = listB.iterator();
            while (it3.hasNext()) {
                Pair pair3 = (Pair) it3.next();
                Iterator<T> it4 = listB2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next2 = it4.next();
                        if (((Number) ((Pair) next2).getFirst()).longValue() == ((Number) pair3.getFirst()).longValue()) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                Pair pair4 = (Pair) next2;
                if (pair4 != null) {
                    arrayList3.add(TuplesKt.to(pair3.getFirst(), Double.valueOf((((Number) pair4.getSecond()).doubleValue() / RangesKt.coerceAtLeast(((Number) pair3.getSecond()).doubleValue(), 1.0d)) * 100)));
                } else {
                    arrayList3.add(TuplesKt.to(pair3.getFirst(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)));
                }
            }
        }
        N(new SportStatCardBean(Q(), u(), 0L, arrayList3, Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, null, 96, null));
        if (arrayList3.size() > 7) {
            getStatCardBean().h(arrayList3.subList(arrayList3.size() - 7, arrayList3.size()));
        }
    }

    @Override // com.oplus.aiunit.vision.jdk
    public void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        pqc.a().a("moduleid", 1).a("position1", 1).a("sport_card_name", context.getString(com.heytap.sports.R$string.sports_index_tab_badminton)).b();
        Intent intent = new Intent(context, (Class<?>) RecordDetailsInstructionActivity.class);
        intent.putExtra("type", "badminton_over_hand_ratio");
        context.startActivity(intent);
    }

    public int Q() {
        return 31;
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Color.parseColor("#1ECDCD");
    }

    @Override // com.oplus.aiunit.vision.jdk
    public int u() {
        return 600006;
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
        String string = new BigDecimal(String.valueOf(entry.getY())).setScale(1, RoundingMode.DOWN).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
