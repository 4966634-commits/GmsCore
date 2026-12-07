package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.SportEndCalibrationType;
import com.oplus.aiunit.vision.SportEndCalibrationPickerModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0013\b\u0081\b\u0018\u0000 #2\u00020\u0001:\u0001\u0012B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001c\u0010\u0017¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/q8k;", "", "Lcom/oplus/aiunit/vision/t8k;", "spec", "", "", "values", "", "distanceInMiles", "selectedIndex", "<init>", "(Lcom/oplus/aiunit/vision/t8k;Ljava/util/List;ZI)V", "index", "d", "(I)I", "", "unitSuffix", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)[Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/t8k;", "b", "Ljava/util/List;", "c", "Z", "I", "e", "itemCount", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportEndCalibrationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndCalibrationPickerModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,286:1\n1563#2:287\n1634#2,3:288\n37#3:291\n36#3,3:292\n*S KotlinDebug\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndCalibrationPickerModel\n*L\n45#1:287\n45#1:288,3\n58#1:291\n58#1:292,3\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.q8k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportEndCalibrationPickerModel {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportEndCalibrationSpec spec;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> values;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean distanceInMiles;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int selectedIndex;

    /* renamed from: e, reason: from kotlin metadata */
    public final int itemCount;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/q8k$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/t8k;", "spec", "", "distanceInMiles", "Lcom/oplus/aiunit/vision/q8k;", "b", "(Lcom/oplus/aiunit/vision/t8k;Z)Lcom/oplus/aiunit/vision/q8k;", "", "", "c", "(Lcom/oplus/aiunit/vision/t8k;)Ljava/util/List;", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportEndCalibrationPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndCalibrationPickerModel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n360#2,7:287\n1617#2,9:295\n1869#2:304\n1870#2:306\n1626#2:307\n1#3:294\n1#3:305\n*S KotlinDebug\n*F\n+ 1 SportEndCalibrationPolicy.kt\ncom/heytap/sports/cast/realtime/SportEndCalibrationPickerModel$Companion\n*L\n75#1:287,7\n106#1:295,9\n106#1:304\n106#1:306\n106#1:307\n106#1:305\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.q8k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Integer d(int i, SportEndCalibrationSpec sportEndCalibrationSpec, int i2) {
            int i3 = i2 + i;
            if (i3 <= sportEndCalibrationSpec.getMaxValue()) {
                return Integer.valueOf(i3);
            }
            return null;
        }

        @NotNull
        public final SportEndCalibrationPickerModel b(@NotNull SportEndCalibrationSpec spec, boolean distanceInMiles) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            int iCoerceIn = 0;
            boolean z = distanceInMiles && spec.getType() == SportEndCalibrationType.DISTANCE;
            List<Integer> listE = z ? e(spec) : c(spec);
            if (z) {
                int iA = jyj.a.a(spec.getCurrentValue());
                Iterator<Integer> it = listE.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (jyj.a.a(it.next().intValue()) == iA) {
                        break;
                    }
                    i++;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iCoerceIn = numValueOf.intValue();
                }
            } else {
                iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt((spec.getCurrentValue() - ((Number) CollectionsKt.first((List) listE)).intValue()) / RangesKt.coerceAtLeast(spec.getStep(), 1)), (ClosedRange<Integer>) CollectionsKt.getIndices(listE));
            }
            return new SportEndCalibrationPickerModel(spec, listE, z, iCoerceIn);
        }

        public final List<Integer> c(final SportEndCalibrationSpec spec) {
            final int iCoerceAtLeast = RangesKt.coerceAtLeast(spec.getStep(), 1);
            List<Integer> list = SequencesKt.toList(SequencesKt.generateSequence(Integer.valueOf(spec.getMinValue()), (Function1<? super Integer, ? extends Integer>) new Function1() { // from class: com.oplus.aiunit.vision.p8k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportEndCalibrationPickerModel.Companion.d(iCoerceAtLeast, spec, ((Integer) obj).intValue());
                }
            }));
            if (list.isEmpty()) {
                list = CollectionsKt.listOf(Integer.valueOf(spec.getCurrentValue()));
            }
            return list;
        }

        public final List<Integer> e(SportEndCalibrationSpec spec) {
            jyj jyjVar = jyj.a;
            IntRange intRange = new IntRange(jyjVar.a(spec.getMinValue()), jyjVar.a(spec.getMaxValue()));
            List<Integer> arrayList = new ArrayList<>();
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                Integer numD = jyj.a.d(((IntIterator) it).nextInt(), spec.getMinValue(), spec.getMaxValue(), Integer.valueOf(spec.getCurrentValue()));
                if (numD != null) {
                    arrayList.add(numD);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = CollectionsKt.listOf(Integer.valueOf(spec.getCurrentValue()));
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.q8k$b */
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportEndCalibrationType.values().length];
            try {
                iArr[SportEndCalibrationType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportEndCalibrationType.FLOOR_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SportEndCalibrationPickerModel(@NotNull SportEndCalibrationSpec spec, @NotNull List<Integer> values, boolean z, int i) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(values, "values");
        this.spec = spec;
        this.values = values;
        this.distanceInMiles = z;
        this.selectedIndex = i;
        this.itemCount = values.size();
    }

    @NotNull
    public final String[] a(@NotNull String unitSuffix) {
        double dA;
        double d;
        String str;
        Intrinsics.checkNotNullParameter(unitSuffix, "unitSuffix");
        List<Integer> list = this.values;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int i = b.$EnumSwitchMapping$0[this.spec.getType().ordinal()];
            if (i == 1) {
                if (this.distanceInMiles) {
                    dA = jyj.a.a(iIntValue);
                    d = 100.0d;
                } else {
                    dA = iIntValue;
                    d = 1000.0d;
                }
                double d2 = dA / d;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = String.format(Locale.US, "%.2f %s", Arrays.copyOf(new Object[]{Double.valueOf(d2), unitSuffix}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = iIntValue + " " + unitSuffix;
            }
            arrayList.add(str);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: b, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* renamed from: c, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final int d(int index) {
        List<Integer> list = this.values;
        return list.get(RangesKt.coerceIn(index, (ClosedRange<Integer>) CollectionsKt.getIndices(list))).intValue();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportEndCalibrationPickerModel)) {
            return false;
        }
        SportEndCalibrationPickerModel sportEndCalibrationPickerModel = (SportEndCalibrationPickerModel) other;
        return Intrinsics.areEqual(this.spec, sportEndCalibrationPickerModel.spec) && Intrinsics.areEqual(this.values, sportEndCalibrationPickerModel.values) && this.distanceInMiles == sportEndCalibrationPickerModel.distanceInMiles && this.selectedIndex == sportEndCalibrationPickerModel.selectedIndex;
    }

    public int hashCode() {
        return (((((this.spec.hashCode() * 31) + this.values.hashCode()) * 31) + Boolean.hashCode(this.distanceInMiles)) * 31) + Integer.hashCode(this.selectedIndex);
    }

    @NotNull
    public String toString() {
        return "SportEndCalibrationPickerModel(spec=" + this.spec + ", values=" + this.values + ", distanceInMiles=" + this.distanceInMiles + ", selectedIndex=" + this.selectedIndex + ")";
    }
}
