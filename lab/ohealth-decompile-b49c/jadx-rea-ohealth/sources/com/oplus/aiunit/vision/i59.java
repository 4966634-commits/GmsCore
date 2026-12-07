package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0002\u001f!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010*\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010'\u001a\u0004\b$\u0010(\"\u0004\b)\u0010\u0010R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/i59;", "", "", "mStartTime", "mEndTime", "Lcom/oplus/aiunit/vision/ct8;", "mListener", "<init>", "(JJLcom/oplus/aiunit/vision/ct8;)V", "defaultStartTime", "", "g", "(J)V", "", "index", "c", "(I)V", "", "Lcom/oplus/aiunit/vision/r49;", "newDataList", "j", "(Ljava/util/List;)Ljava/util/List;", "startTime", "f", "(J)I", "timestamp", "e", "(J)J", "position", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "Lcom/oplus/aiunit/vision/ct8;", "", "d", "Ljava/util/List;", "mDataList", "I", "()I", "setCurIndex", "curIndex", "Lcom/oplus/aiunit/vision/i59$b;", "Lcom/oplus/aiunit/vision/i59$b;", "mRequestType", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateDayViewpagePaging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateDayViewpagePaging.kt\ncom/heytap/health/heartrate/ui/HeartRateDayViewpagePaging\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n1878#2,3:205\n1878#2,3:208\n1878#2,3:211\n*S KotlinDebug\n*F\n+ 1 HeartRateDayViewpagePaging.kt\ncom/heytap/health/heartrate/ui/HeartRateDayViewpagePaging\n*L\n135#1:205,3\n148#1:208,3\n167#1:211,3\n*E\n"})
/* loaded from: classes10.dex */
public final class i59 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long mStartTime;

    /* renamed from: b, reason: from kotlin metadata */
    public final long mEndTime;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ct8 mListener;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<r49> mDataList;

    /* renamed from: e, reason: from kotlin metadata */
    public int curIndex;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public b mRequestType;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/i59$b;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "e", "c", "b", "Lcom/oplus/aiunit/vision/i59$b$a;", "Lcom/oplus/aiunit/vision/i59$b$b;", "Lcom/oplus/aiunit/vision/i59$b$c;", "Lcom/oplus/aiunit/vision/i59$b$d;", "Lcom/oplus/aiunit/vision/i59$b$e;", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/i59$b$a;", "Lcom/oplus/aiunit/vision/i59$b;", "", "dayStartTime", "<init>", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {

            /* renamed from: a, reason: from kotlin metadata */
            public final long dayStartTime;

            public a(long j) {
                super(null);
                this.dayStartTime = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getDayStartTime() {
                return this.dayStartTime;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/i59$b$b;", "Lcom/oplus/aiunit/vision/i59$b;", "", "dayStartTime", "<init>", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.i59$b$b, reason: collision with other inner class name */
        public static final class C0531b extends b {

            /* renamed from: a, reason: from kotlin metadata */
            public final long dayStartTime;

            public C0531b(long j) {
                super(null);
                this.dayStartTime = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getDayStartTime() {
                return this.dayStartTime;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/i59$b$c;", "Lcom/oplus/aiunit/vision/i59$b;", "<init>", "()V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/i59$b$d;", "Lcom/oplus/aiunit/vision/i59$b;", "<init>", "()V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends b {

            @NotNull
            public static final d a = new d();

            public d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/i59$b$e;", "Lcom/oplus/aiunit/vision/i59$b;", "<init>", "()V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends b {

            @NotNull
            public static final e a = new e();

            public e() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public i59(long j, long j2, @NotNull ct8 mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mStartTime = j;
        this.mEndTime = j2;
        this.mListener = mListener;
        this.mDataList = new ArrayList();
        this.curIndex = -1;
        this.mRequestType = b.d.a;
    }

    public static final int k(r49 o1, r49 o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Intrinsics.compare(o1.h(), o2.h());
    }

    public static final int l(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final void c(int index) {
        this.curIndex = index;
        h(index);
    }

    /* renamed from: d, reason: from getter */
    public final int getCurIndex() {
        return this.curIndex;
    }

    public final long e(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final int f(long startTime) {
        int i = 0;
        int i2 = -1;
        for (Object obj : this.mDataList) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (startTime == e(((r49) obj).h())) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 == -1) {
            this.mRequestType = new b.C0531b(startTime);
            i(startTime);
        }
        return i2;
    }

    public final void g(long defaultStartTime) {
        if (Intrinsics.areEqual(this.mRequestType, b.d.a)) {
            this.mRequestType = new b.a(defaultStartTime);
            i(defaultStartTime);
        }
    }

    public final void h(int position) {
        if (this.mRequestType instanceof b.d) {
            r49 r49Var = (r49) CollectionsKt.firstOrNull((List) this.mDataList);
            r49 r49Var2 = (r49) CollectionsKt.lastOrNull((List) this.mDataList);
            if (position == 0 && r49Var != null) {
                long jE = e(r49Var.h());
                if (jE <= this.mStartTime) {
                    return;
                }
                this.mRequestType = b.e.a;
                this.mListener.a(Math.max(LocalDateTime.ofInstant(Instant.ofEpochMilli(jE), ZoneId.systemDefault()).toLocalDate().minusDays(2L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), this.mStartTime), jE - 1000);
                return;
            }
            if (position != this.mDataList.size() - 1 || r49Var2 == null) {
                return;
            }
            LocalDate localDatePlusDays = LocalDateTime.ofInstant(Instant.ofEpochMilli(r49Var2.h()), ZoneId.systemDefault()).toLocalDate().plusDays(1L);
            long j = 1000;
            if (localDatePlusDays.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - j >= this.mEndTime) {
                return;
            }
            this.mRequestType = b.c.a;
            this.mListener.a(localDatePlusDays.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), Math.min(localDatePlusDays.plusDays(2L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - j, this.mEndTime));
        }
    }

    public final void i(long startTime) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault).toLocalDate();
        long jMax = Math.max(localDate.minusDays(1L).atStartOfDay(zoneIdSystemDefault).toInstant().toEpochMilli(), this.mStartTime);
        long jMin = Math.min(localDate.plusDays(2L).atStartOfDay(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000, this.mEndTime);
        this.mListener.a(jMax, jMin);
        sm8.a("HeartRateDayViewpagePaging", "startRequest: " + h55.i(startTime) + ", startTime: " + h55.i(jMax) + ", endTime: " + h55.i(jMin));
    }

    @NotNull
    public final List<r49> j(@NotNull List<? extends r49> newDataList) {
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.g59
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(i59.k((r49) obj, (r49) obj2));
            }
        };
        CollectionsKt.sortedWith(newDataList, new Comparator() { // from class: com.oplus.aiunit.vision.h59
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return i59.l(function2, obj, obj2);
            }
        });
        b bVar = this.mRequestType;
        int i = 0;
        if (bVar instanceof b.e) {
            this.mDataList.addAll(0, newDataList);
            while (this.mDataList.size() > 30) {
                this.mDataList.remove(r0.size() - 1);
            }
            this.curIndex = Math.min(newDataList.size(), this.mDataList.size() - 1);
        } else if (bVar instanceof b.c) {
            int size = this.mDataList.size();
            this.mDataList.addAll(newDataList);
            int i2 = 0;
            while (this.mDataList.size() > 30) {
                i2++;
                this.mDataList.remove(0);
            }
            this.curIndex = (size - 1) - i2;
        } else if (bVar instanceof b.C0531b) {
            this.mDataList.clear();
            this.mDataList.addAll(newDataList);
            this.curIndex = this.mDataList.size() / 2;
            b bVar2 = this.mRequestType;
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.heytap.health.heartrate.ui.HeartRateDayViewpagePaging.RequestType.JUMP");
            long dayStartTime = ((b.C0531b) bVar2).getDayStartTime();
            for (Object obj : this.mDataList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (dayStartTime == e(((r49) obj).h())) {
                    this.curIndex = i;
                }
                i = i3;
            }
        } else if (bVar instanceof b.a) {
            this.mDataList.clear();
            this.mDataList.addAll(newDataList);
            b bVar3 = this.mRequestType;
            Intrinsics.checkNotNull(bVar3, "null cannot be cast to non-null type com.heytap.health.heartrate.ui.HeartRateDayViewpagePaging.RequestType.DEFAULT");
            long dayStartTime2 = ((b.a) bVar3).getDayStartTime();
            this.curIndex = this.mDataList.isEmpty() ? 0 : this.mDataList.size() - 1;
            for (Object obj2 : this.mDataList) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (dayStartTime2 == e(((r49) obj2).h())) {
                    this.curIndex = i;
                }
                i = i4;
            }
        }
        sm8.a("HeartRateDayViewpagePaging", "updateData, size: " + this.mDataList.size() + ", index: " + this.curIndex);
        this.mRequestType = b.d.a;
        return this.mDataList;
    }
}
