package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.gymstrengthtraining.DBStrengthTrainingAction;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\u001e\u001f !\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u00120\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/j02;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/chl;", "dao", "", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", DBWristTemperatureStat.ACTIONS, "", "o", "(Lcom/oplus/aiunit/vision/chl;Ljava/util/List;)V", "current", "Lcom/oplus/aiunit/vision/j02$a;", "baseline", "Lcom/oplus/aiunit/vision/j02$d;", "C", "(Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;Lcom/oplus/aiunit/vision/j02$a;)Lcom/oplus/aiunit/vision/j02$d;", "Lkotlin/Pair;", "entries", "x", "(Ljava/util/List;)V", "history", "n", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/j02$a;", "", "", "b", "Ljava/util/Set;", "WEIGHT_BREAKTHROUGH_ALLOWED_TYPES", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "c", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBreakthroughCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BreakthroughCalculator.kt\ncom/heytap/databaseengineservice/store/business/gymstrengthtraining/BreakthroughCalculator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n1869#2:293\n1870#2:308\n1869#2,2:309\n774#2:311\n865#2,2:312\n1869#2,2:314\n774#2:316\n865#2,2:317\n774#2:319\n865#2,2:320\n774#2:322\n865#2,2:323\n774#2:325\n865#2,2:326\n1999#2,14:328\n382#3,7:294\n382#3,7:301\n1#4:342\n*S KotlinDebug\n*F\n+ 1 BreakthroughCalculator.kt\ncom/heytap/databaseengineservice/store/business/gymstrengthtraining/BreakthroughCalculator\n*L\n108#1:293\n108#1:308\n139#1:309,2\n180#1:311\n180#1:312,2\n183#1:314,2\n185#1:316\n185#1:317,2\n189#1:319\n189#1:320,2\n193#1:322\n193#1:323,2\n197#1:325\n197#1:326,2\n198#1:328,14\n119#1:294,7\n127#1:301,7\n*E\n"})
/* loaded from: classes8.dex */
public final class j02 {

    @NotNull
    public static final j02 a = new j02();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<Integer> WEIGHT_BREAKTHROUGH_ALLOWED_TYPES = SetsKt.setOf((Object[]) new Integer[]{3, 4, 5});

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/j02$a;", "", "", "maxCount", "maxDuration", "", "maxWeight", "", "hasHistory", "<init>", "(IIDZ)V", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", Constants.EXTRA_INTENT_ACTION, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;)Lcom/oplus/aiunit/vision/j02$a;", "b", "(IIDZ)Lcom/oplus/aiunit/vision/j02$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "I", "d", "e", "c", "D", "f", "()D", "Z", "()Z", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.j02$a, reason: from toString */
    public static final /* data */ class Baseline {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int maxCount;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int maxDuration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final double maxWeight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean hasHistory;

        public Baseline(int i, int i2, double d, boolean z) {
            this.maxCount = i;
            this.maxDuration = i2;
            this.maxWeight = d;
            this.hasHistory = z;
        }

        @NotNull
        public final Baseline a(@NotNull DBStrengthTrainingAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return b(Math.max(this.maxCount, action.getValue()), Math.max(this.maxDuration, action.getDuration()), j02.WEIGHT_BREAKTHROUGH_ALLOWED_TYPES.contains(Integer.valueOf(action.getWeightType())) ? Math.max(this.maxWeight, action.getWeightValue()) : this.maxWeight, true);
        }

        @NotNull
        public final Baseline b(int maxCount, int maxDuration, double maxWeight, boolean hasHistory) {
            return new Baseline(maxCount, maxDuration, maxWeight, hasHistory);
        }

        /* renamed from: c, reason: from getter */
        public final boolean getHasHistory() {
            return this.hasHistory;
        }

        /* renamed from: d, reason: from getter */
        public final int getMaxCount() {
            return this.maxCount;
        }

        /* renamed from: e, reason: from getter */
        public final int getMaxDuration() {
            return this.maxDuration;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Baseline)) {
                return false;
            }
            Baseline baseline = (Baseline) other;
            return this.maxCount == baseline.maxCount && this.maxDuration == baseline.maxDuration && Double.compare(this.maxWeight, baseline.maxWeight) == 0 && this.hasHistory == baseline.hasHistory;
        }

        /* renamed from: f, reason: from getter */
        public final double getMaxWeight() {
            return this.maxWeight;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.maxCount) * 31) + Integer.hashCode(this.maxDuration)) * 31) + Double.hashCode(this.maxWeight)) * 31) + Boolean.hashCode(this.hasHistory);
        }

        @NotNull
        public String toString() {
            return "Baseline(maxCount=" + this.maxCount + ", maxDuration=" + this.maxDuration + ", maxWeight=" + this.maxWeight + ", hasHistory=" + this.hasHistory + ")";
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R&\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b0\u001a0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/j02$b;", "", "<init>", "()V", "", "time", "", "Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;", "history", "", "d", "(JLjava/util/List;)V", Constants.EXTRA_INTENT_ACTION, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/db/table/gymstrengthtraining/DBStrengthTrainingAction;)V", "b", "Ljava/lang/Long;", "currentTime", "Lcom/oplus/aiunit/vision/j02$a;", "Lcom/oplus/aiunit/vision/j02$a;", "runningBaseline", "", "c", "Ljava/util/List;", "()Ljava/util/List;", "earlierHistory", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/j02$d;", "sameTimeEntries", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBreakthroughCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BreakthroughCalculator.kt\ncom/heytap/databaseengineservice/store/business/gymstrengthtraining/BreakthroughCalculator$BatchHistoryState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n1563#2:293\n1634#2,3:294\n*S KotlinDebug\n*F\n+ 1 BreakthroughCalculator.kt\ncom/heytap/databaseengineservice/store/business/gymstrengthtraining/BreakthroughCalculator$BatchHistoryState\n*L\n287#1:293\n287#1:294,3\n*E\n"})
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public Long currentTime;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public Baseline runningBaseline;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<DBStrengthTrainingAction> earlierHistory = new ArrayList();

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<Pair<DBStrengthTrainingAction, BreakthroughFlags>> sameTimeEntries = new ArrayList();

        public final void a(@NotNull DBStrengthTrainingAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            Baseline baseline = this.runningBaseline;
            if (baseline == null) {
                return;
            }
            this.sameTimeEntries.add(TuplesKt.to(action, j02.a.C(action, baseline)));
            this.runningBaseline = baseline.a(action);
        }

        public final void b() {
            j02.a.x(this.sameTimeEntries);
            List<DBStrengthTrainingAction> list = this.earlierHistory;
            List<Pair<DBStrengthTrainingAction, BreakthroughFlags>> list2 = this.sameTimeEntries;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((DBStrengthTrainingAction) ((Pair) it.next()).getFirst());
            }
            list.addAll(arrayList);
            this.sameTimeEntries.clear();
        }

        @NotNull
        public final List<DBStrengthTrainingAction> c() {
            return this.earlierHistory;
        }

        public final void d(long time, @NotNull List<DBStrengthTrainingAction> history) {
            Intrinsics.checkNotNullParameter(history, "history");
            Long l = this.currentTime;
            if (l == null) {
                this.currentTime = Long.valueOf(time);
                this.runningBaseline = j02.a.n(history);
            } else {
                if (l != null && time == l.longValue()) {
                    return;
                }
                b();
                this.currentTime = Long.valueOf(time);
                this.runningBaseline = j02.a.n(history);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/j02$c;", "", "", "ssoid", "", "actionId", "valueUnitType", "weightType", "<init>", "(Ljava/lang/String;III)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getSsoid", "b", "I", "getActionId", "c", "getValueUnitType", "d", "getWeightType", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.j02$c, reason: from toString */
    public static final /* data */ class BatchKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ssoid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int actionId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int valueUnitType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int weightType;

        public BatchKey(@NotNull String ssoid, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            this.ssoid = ssoid;
            this.actionId = i;
            this.valueUnitType = i2;
            this.weightType = i3;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BatchKey)) {
                return false;
            }
            BatchKey batchKey = (BatchKey) other;
            return Intrinsics.areEqual(this.ssoid, batchKey.ssoid) && this.actionId == batchKey.actionId && this.valueUnitType == batchKey.valueUnitType && this.weightType == batchKey.weightType;
        }

        public int hashCode() {
            return (((((this.ssoid.hashCode() * 31) + Integer.hashCode(this.actionId)) * 31) + Integer.hashCode(this.valueUnitType)) * 31) + Integer.hashCode(this.weightType);
        }

        @NotNull
        public String toString() {
            return "BatchKey(ssoid=" + this.ssoid + ", actionId=" + this.actionId + ", valueUnitType=" + this.valueUnitType + ", weightType=" + this.weightType + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/j02$d;", "", "", "weightPR", "countPR", "durationPR", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "d", "()Z", "b", "c", "getDurationPR", "hasAnyPR", "durationOnly", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.j02$d, reason: from toString */
    public static final /* data */ class BreakthroughFlags {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean weightPR;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean countPR;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean durationPR;

        public BreakthroughFlags() {
            this(false, false, false, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getCountPR() {
            return this.countPR;
        }

        public final boolean b() {
            return (!this.durationPR || this.weightPR || this.countPR) ? false : true;
        }

        public final boolean c() {
            return this.weightPR || this.countPR || this.durationPR;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getWeightPR() {
            return this.weightPR;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BreakthroughFlags)) {
                return false;
            }
            BreakthroughFlags breakthroughFlags = (BreakthroughFlags) other;
            return this.weightPR == breakthroughFlags.weightPR && this.countPR == breakthroughFlags.countPR && this.durationPR == breakthroughFlags.durationPR;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.weightPR) * 31) + Boolean.hashCode(this.countPR)) * 31) + Boolean.hashCode(this.durationPR);
        }

        @NotNull
        public String toString() {
            return "BreakthroughFlags(weightPR=" + this.weightPR + ", countPR=" + this.countPR + ", durationPR=" + this.durationPR + ")";
        }

        public BreakthroughFlags(boolean z, boolean z2, boolean z3) {
            this.weightPR = z;
            this.countPR = z2;
            this.durationPR = z3;
        }

        public /* synthetic */ BreakthroughFlags(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/j02$e;", "", "", "ssoid", "", "actionId", "", "beforeTime", "valueUnitType", "weightType", "<init>", "(Ljava/lang/String;IJII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "I", "J", "()J", "d", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.j02$e, reason: from toString */
    public static final /* data */ class HistoryKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ssoid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int actionId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long beforeTime;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int valueUnitType;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int weightType;

        public HistoryKey(@NotNull String ssoid, int i, long j, int i2, int i3) {
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            this.ssoid = ssoid;
            this.actionId = i;
            this.beforeTime = j;
            this.valueUnitType = i2;
            this.weightType = i3;
        }

        /* renamed from: a, reason: from getter */
        public final int getActionId() {
            return this.actionId;
        }

        /* renamed from: b, reason: from getter */
        public final long getBeforeTime() {
            return this.beforeTime;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSsoid() {
            return this.ssoid;
        }

        /* renamed from: d, reason: from getter */
        public final int getValueUnitType() {
            return this.valueUnitType;
        }

        /* renamed from: e, reason: from getter */
        public final int getWeightType() {
            return this.weightType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryKey)) {
                return false;
            }
            HistoryKey historyKey = (HistoryKey) other;
            return Intrinsics.areEqual(this.ssoid, historyKey.ssoid) && this.actionId == historyKey.actionId && this.beforeTime == historyKey.beforeTime && this.valueUnitType == historyKey.valueUnitType && this.weightType == historyKey.weightType;
        }

        public int hashCode() {
            return (((((((this.ssoid.hashCode() * 31) + Integer.hashCode(this.actionId)) * 31) + Long.hashCode(this.beforeTime)) * 31) + Integer.hashCode(this.valueUnitType)) * 31) + Integer.hashCode(this.weightType);
        }

        @NotNull
        public String toString() {
            return "HistoryKey(ssoid=" + this.ssoid + ", actionId=" + this.actionId + ", beforeTime=" + this.beforeTime + ", valueUnitType=" + this.valueUnitType + ", weightType=" + this.weightType + ")";
        }
    }

    public static final Comparable A(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(((DBStrengthTrainingAction) it.getFirst()).getValue());
    }

    public static final Comparable B(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Double.valueOf(((DBStrengthTrainingAction) it.getFirst()).getWeightValue());
    }

    public static final Comparable p(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getWorkoutStartTime());
    }

    public static final Comparable q(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSsoid();
    }

    public static final Comparable r(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getActionId());
    }

    public static final Comparable s(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getValueUnitType());
    }

    public static final Comparable t(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getWeightType());
    }

    public static final Comparable u(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getWorkoutType());
    }

    public static final Comparable v(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getActionIndex());
    }

    public static final Comparable w(DBStrengthTrainingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getSetIndex());
    }

    public static final Comparable y(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Double.valueOf(((DBStrengthTrainingAction) it.getFirst()).getWeightValue());
    }

    public static final Comparable z(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(((DBStrengthTrainingAction) it.getFirst()).getValue());
    }

    @NotNull
    public final BreakthroughFlags C(@NotNull DBStrengthTrainingAction current, @NotNull Baseline baseline) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        if (!baseline.getHasHistory()) {
            return new BreakthroughFlags(false, false, false, 7, null);
        }
        boolean z = false;
        boolean z2 = current.getValue() > baseline.getMaxCount();
        boolean z3 = current.getDuration() > baseline.getMaxDuration();
        if (WEIGHT_BREAKTHROUGH_ALLOWED_TYPES.contains(Integer.valueOf(current.getWeightType())) && current.getWeightValue() > baseline.getMaxWeight()) {
            z = true;
        }
        return new BreakthroughFlags(z, z2, z3);
    }

    @NotNull
    public final Baseline n(@NotNull List<DBStrengthTrainingAction> history) {
        int i;
        int i2;
        double weightValue;
        Intrinsics.checkNotNullParameter(history, "history");
        if (history.isEmpty()) {
            return new Baseline(Integer.MIN_VALUE, Integer.MIN_VALUE, Double.NEGATIVE_INFINITY, false);
        }
        boolean zContains = WEIGHT_BREAKTHROUGH_ALLOWED_TYPES.contains(Integer.valueOf(((DBStrengthTrainingAction) CollectionsKt.first((List) history)).getWeightType()));
        List<DBStrengthTrainingAction> list = history;
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int value = ((DBStrengthTrainingAction) it.next()).getValue();
        loop0: while (true) {
            i = value;
            while (it.hasNext()) {
                value = ((DBStrengthTrainingAction) it.next()).getValue();
                if (i < value) {
                    break;
                }
            }
        }
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int duration = ((DBStrengthTrainingAction) it2.next()).getDuration();
        loop2: while (true) {
            i2 = duration;
            while (it2.hasNext()) {
                duration = ((DBStrengthTrainingAction) it2.next()).getDuration();
                if (i2 < duration) {
                    break;
                }
            }
        }
        if (zContains) {
            Iterator<T> it3 = list.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            weightValue = ((DBStrengthTrainingAction) it3.next()).getWeightValue();
            while (it3.hasNext()) {
                weightValue = Math.max(weightValue, ((DBStrengthTrainingAction) it3.next()).getWeightValue());
            }
        } else {
            weightValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        return new Baseline(i, i2, weightValue, true);
    }

    public final void o(@NotNull chl dao, @NotNull List<DBStrengthTrainingAction> actions) {
        b bVar;
        int i = 1;
        chl dao2 = dao;
        Intrinsics.checkNotNullParameter(dao2, "dao");
        Intrinsics.checkNotNullParameter(actions, "actions");
        if (actions.isEmpty()) {
            return;
        }
        List<DBStrengthTrainingAction> listSortedWith = CollectionsKt.sortedWith(actions, ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.xz1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.p((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.a02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.q((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.b02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.r((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.c02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.s((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.d02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.t((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.e02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.u((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.f02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.v((DBStrengthTrainingAction) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.g02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j02.w((DBStrengthTrainingAction) obj);
            }
        }));
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (DBStrengthTrainingAction dBStrengthTrainingAction : listSortedWith) {
            if (dBStrengthTrainingAction.getDisplay() != i) {
                dBStrengthTrainingAction.setBreakthroughType(0);
            } else {
                BatchKey batchKey = new BatchKey(dBStrengthTrainingAction.getSsoid(), dBStrengthTrainingAction.getActionId(), dBStrengthTrainingAction.getValueUnitType(), dBStrengthTrainingAction.getWeightType());
                Object bVar2 = map2.get(batchKey);
                if (bVar2 == null) {
                    bVar2 = new b();
                    map2.put(batchKey, bVar2);
                }
                b bVar3 = (b) bVar2;
                HistoryKey historyKey = new HistoryKey(dBStrengthTrainingAction.getSsoid(), dBStrengthTrainingAction.getActionId(), dBStrengthTrainingAction.getWorkoutStartTime(), dBStrengthTrainingAction.getValueUnitType(), dBStrengthTrainingAction.getWeightType());
                Object objH = map.get(historyKey);
                if (objH == null) {
                    bVar = bVar3;
                    objH = chl.h(dao2, historyKey.getSsoid(), historyKey.getActionId(), historyKey.getBeforeTime(), historyKey.getValueUnitType(), historyKey.getWeightType(), 0, 32, null);
                    map.put(historyKey, objH);
                } else {
                    bVar = bVar3;
                }
                long workoutStartTime = dBStrengthTrainingAction.getWorkoutStartTime();
                List<DBStrengthTrainingAction> listPlus = CollectionsKt.plus((Collection) objH, (Iterable) bVar.c());
                b bVar4 = bVar;
                bVar4.d(workoutStartTime, listPlus);
                bVar4.a(dBStrengthTrainingAction);
            }
            dao2 = dao;
            i = 1;
        }
        Collection collectionValues = map2.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
    }

    public final void x(@NotNull List<Pair<DBStrengthTrainingAction, BreakthroughFlags>> entries) {
        Object obj;
        DBStrengthTrainingAction dBStrengthTrainingAction;
        DBStrengthTrainingAction dBStrengthTrainingAction2;
        DBStrengthTrainingAction dBStrengthTrainingAction3;
        Intrinsics.checkNotNullParameter(entries, "entries");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : entries) {
            if (((DBStrengthTrainingAction) ((Pair) obj2).getFirst()).getDisplay() == 1) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((DBStrengthTrainingAction) ((Pair) it.next()).getFirst()).setBreakthroughType(0);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (((BreakthroughFlags) ((Pair) obj3).getSecond()).c()) {
                arrayList2.add(obj3);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : arrayList2) {
            if (((BreakthroughFlags) ((Pair) obj4).getSecond()).getWeightPR()) {
                arrayList3.add(obj4);
            }
        }
        Pair pair = (Pair) CollectionsKt.maxWithOrNull(arrayList3, ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.h02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return j02.y((Pair) obj5);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.i02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return j02.z((Pair) obj5);
            }
        }));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : arrayList2) {
            if (((BreakthroughFlags) ((Pair) obj5).getSecond()).getCountPR()) {
                arrayList4.add(obj5);
            }
        }
        Pair pair2 = (Pair) CollectionsKt.maxWithOrNull(arrayList4, ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.yz1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj6) {
                return j02.A((Pair) obj6);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.zz1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj6) {
                return j02.B((Pair) obj6);
            }
        }));
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : arrayList2) {
            if (((BreakthroughFlags) ((Pair) obj6).getSecond()).b()) {
                arrayList5.add(obj6);
            }
        }
        Iterator it2 = arrayList5.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                int duration = ((DBStrengthTrainingAction) ((Pair) next).getFirst()).getDuration();
                do {
                    Object next2 = it2.next();
                    int duration2 = ((DBStrengthTrainingAction) ((Pair) next2).getFirst()).getDuration();
                    if (duration < duration2) {
                        next = next2;
                        duration = duration2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Pair pair3 = (Pair) obj;
        if (pair == null || pair2 == null || pair.getFirst() != pair2.getFirst()) {
            if (pair != null && (dBStrengthTrainingAction2 = (DBStrengthTrainingAction) pair.getFirst()) != null) {
                dBStrengthTrainingAction2.setBreakthroughType(3);
            }
            if (pair2 != null && (dBStrengthTrainingAction = (DBStrengthTrainingAction) pair2.getFirst()) != null) {
                dBStrengthTrainingAction.setBreakthroughType(1);
            }
        } else {
            ((DBStrengthTrainingAction) pair.getFirst()).setBreakthroughType(5);
        }
        if (pair3 == null || (dBStrengthTrainingAction3 = (DBStrengthTrainingAction) pair3.getFirst()) == null) {
            return;
        }
        dBStrengthTrainingAction3.setBreakthroughType(2);
    }
}
