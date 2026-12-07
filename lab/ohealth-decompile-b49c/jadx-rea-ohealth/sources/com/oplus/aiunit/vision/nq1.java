package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ny0;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001$B}\u00126\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002\u0012<\u0010\u000f\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u0013RG\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'RM\u0010\u000f\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010.\u001a\u00020*8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b,\u0010-R\u001a\u00102\u001a\u00020\u00038\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b0\u00101R\u001a\u00106\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b4\u00105R\"\u00109\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00103\u001a\u0004\b7\u00105\"\u0004\b8\u0010\u0013R\u0016\u0010<\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010/¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/nq1;", "", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "startTime", "endTime", "", "requestDataScope", "", "Lcom/oplus/aiunit/vision/dp1;", "dataList", "", "index", "onDataCompleteCallBack", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "c", "(I)V", "", "newDataList", "f", "(Ljava/util/List;)V", "lastDataTime", "e", "(J)V", "Ljava/time/LocalDate;", "date", "d", "(Ljava/time/LocalDate;)V", "Lcom/oplus/aiunit/vision/nq1$a;", "requestType", "j", "(Lcom/oplus/aiunit/vision/nq1$a;JJ)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function2;", "getRequestDataScope", "()Lkotlin/jvm/functions/Function2;", "b", "getOnDataCompleteCallBack", "", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "J", "getONECE_REQUEST_COUNT", "()J", "ONECE_REQUEST_COUNT", "I", "getMAX_SIZE", "()I", "MAX_SIZE", "getCurIndex", "setCurIndex", "curIndex", "g", "Lcom/oplus/aiunit/vision/nq1$a;", "mRequestType", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", "mDataList", "MAX_DATE_TIME", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenDayPagerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenDayPagerHelper.kt\ncom/heytap/health/bloodoxygen/util/BloodOxygenDayPagerHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,226:1\n1878#2,3:227\n1878#2,3:230\n*S KotlinDebug\n*F\n+ 1 BloodOxygenDayPagerHelper.kt\ncom/heytap/health/bloodoxygen/util/BloodOxygenDayPagerHelper\n*L\n155#1:227,3\n171#1:230,3\n*E\n"})
/* loaded from: classes8.dex */
public final class nq1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<Long, Long, Unit> requestDataScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<List<dp1>, Integer, Unit> onDataCompleteCallBack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: d, reason: from kotlin metadata */
    public final long ONECE_REQUEST_COUNT;

    /* renamed from: e, reason: from kotlin metadata */
    public final int MAX_SIZE;

    /* renamed from: f, reason: from kotlin metadata */
    public int curIndex;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public a mRequestType;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<dp1> mDataList;

    /* renamed from: i, reason: from kotlin metadata */
    public final long MAX_DATE_TIME;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/nq1$a;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "e", "c", "b", "Lcom/oplus/aiunit/vision/nq1$a$a;", "Lcom/oplus/aiunit/vision/nq1$a$b;", "Lcom/oplus/aiunit/vision/nq1$a$c;", "Lcom/oplus/aiunit/vision/nq1$a$d;", "Lcom/oplus/aiunit/vision/nq1$a$e;", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/nq1$a$a;", "Lcom/oplus/aiunit/vision/nq1$a;", "", "lastDataTime", "<init>", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.nq1$a$a, reason: collision with other inner class name */
        public static final class C0545a extends a {

            /* renamed from: a, reason: from kotlin metadata */
            public final long lastDataTime;

            public C0545a(long j) {
                super(null);
                this.lastDataTime = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getLastDataTime() {
                return this.lastDataTime;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/nq1$a$b;", "Lcom/oplus/aiunit/vision/nq1$a;", "", "dayStartTime", "<init>", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {

            /* renamed from: a, reason: from kotlin metadata */
            public final long dayStartTime;

            public b(long j) {
                super(null);
                this.dayStartTime = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getDayStartTime() {
                return this.dayStartTime;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/nq1$a$c;", "Lcom/oplus/aiunit/vision/nq1$a;", "<init>", "()V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/nq1$a$d;", "Lcom/oplus/aiunit/vision/nq1$a;", "<init>", "()V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends a {

            @NotNull
            public static final d a = new d();

            public d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/nq1$a$e;", "Lcom/oplus/aiunit/vision/nq1$a;", "<init>", "()V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends a {

            @NotNull
            public static final e a = new e();

            public e() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nq1(@NotNull Function2<? super Long, ? super Long, Unit> requestDataScope, @NotNull Function2<? super List<dp1>, ? super Integer, Unit> onDataCompleteCallBack) {
        Intrinsics.checkNotNullParameter(requestDataScope, "requestDataScope");
        Intrinsics.checkNotNullParameter(onDataCompleteCallBack, "onDataCompleteCallBack");
        this.requestDataScope = requestDataScope;
        this.onDataCompleteCallBack = onDataCompleteCallBack;
        this.TAG = "BloodOxygenDayPagerHelper";
        this.ONECE_REQUEST_COUNT = 5L;
        this.MAX_SIZE = 30;
        this.curIndex = -1;
        this.mRequestType = a.d.a;
        this.mDataList = new ArrayList();
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDatePlusDays = companion.a().plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        this.MAX_DATE_TIME = companion.g(localDatePlusDays);
    }

    public static final int g(dp1 o1, dp1 o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Intrinsics.compare(o1.d(), o2.d());
    }

    public static final int h(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final void c(int index) {
        this.curIndex = index;
        i(index);
    }

    public final void d(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ny0.Companion companion = ny0.INSTANCE;
        this.mRequestType = new a.b(companion.g(date));
        long j = 2;
        LocalDate localDateMinusDays = date.minusDays(this.ONECE_REQUEST_COUNT / j);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        long jMax = Math.max(companion.g(localDateMinusDays), companion.d());
        LocalDate localDatePlusDays = date.plusDays(this.ONECE_REQUEST_COUNT / j);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        j(new a.b(companion.g(date)), jMax, Math.min(companion.g(localDatePlusDays), this.MAX_DATE_TIME) - 1000);
    }

    public final void e(long lastDataTime) {
        if (Intrinsics.areEqual(this.mRequestType, a.d.a)) {
            this.mRequestType = new a.C0545a(lastDataTime);
            ny0.Companion companion = ny0.INSTANCE;
            LocalDate localDateE = companion.e(lastDataTime);
            long j = 2;
            LocalDate localDateMinusDays = localDateE.minusDays(this.ONECE_REQUEST_COUNT / j);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jMax = Math.max(companion.g(localDateMinusDays), companion.d());
            LocalDate localDatePlusDays = localDateE.plusDays(this.ONECE_REQUEST_COUNT / j);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            j(new a.C0545a(lastDataTime), jMax, Math.min(companion.g(localDatePlusDays), this.MAX_DATE_TIME) - 1000);
        }
    }

    public final void f(@NotNull List<? extends dp1> newDataList) {
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.lq1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(nq1.g((dp1) obj, (dp1) obj2));
            }
        };
        CollectionsKt.sortedWith(newDataList, new Comparator() { // from class: com.oplus.aiunit.vision.mq1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nq1.h(function2, obj, obj2);
            }
        });
        dp1 dp1Var = (dp1) CollectionsKt.firstOrNull((List) newDataList);
        if (dp1Var != null) {
            oy0.c(this.TAG, "setNewData() type=" + this.mRequestType + " startTime=" + i55.a(dp1Var.b(), "yyyy-MM-dd HH:mm:ss"));
        }
        dp1 dp1Var2 = (dp1) CollectionsKt.lastOrNull((List) newDataList);
        if (dp1Var2 != null) {
            oy0.c(this.TAG, "setNewData() type=" + this.mRequestType + " endTime=" + i55.a(dp1Var2.getChartEndTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        a aVar = this.mRequestType;
        int i = 0;
        if (aVar instanceof a.e) {
            this.mDataList.addAll(0, newDataList);
            while (this.mDataList.size() > this.MAX_SIZE) {
                this.mDataList.remove(r0.size() - 1);
            }
            this.curIndex = Math.min(newDataList.size(), this.mDataList.size() - 1);
        } else if (aVar instanceof a.c) {
            int size = this.mDataList.size();
            this.mDataList.addAll(newDataList);
            int i2 = 0;
            while (this.mDataList.size() > this.MAX_SIZE) {
                i2++;
                this.mDataList.remove(0);
            }
            this.curIndex = (size - 1) - i2;
        } else if (aVar instanceof a.b) {
            this.mDataList.clear();
            this.mDataList.addAll(newDataList);
            this.curIndex = this.mDataList.size() / 2;
            a aVar2 = this.mRequestType;
            Intrinsics.checkNotNull(aVar2, "null cannot be cast to non-null type com.heytap.health.bloodoxygen.util.BloodOxygenDayPagerHelper.RequestType.JUMP");
            long dayStartTime = ((a.b) aVar2).getDayStartTime();
            for (Object obj : this.mDataList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (dayStartTime == ((dp1) obj).d()) {
                    oy0.c(this.TAG, "setNewData() findJumpIndex=" + this.curIndex + "; time=" + i55.a(dayStartTime, "yyyy-MM-dd HH:mm:ss"));
                    this.curIndex = i;
                }
                i = i3;
            }
        } else if (aVar instanceof a.C0545a) {
            this.mDataList.clear();
            this.mDataList.addAll(newDataList);
            a aVar3 = this.mRequestType;
            Intrinsics.checkNotNull(aVar3, "null cannot be cast to non-null type com.heytap.health.bloodoxygen.util.BloodOxygenDayPagerHelper.RequestType.DEFAULT");
            long lastDataTime = ((a.C0545a) aVar3).getLastDataTime();
            this.curIndex = this.mDataList.isEmpty() ? 0 : this.mDataList.size() - 1;
            for (Object obj2 : this.mDataList) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                dp1 dp1Var3 = (dp1) obj2;
                long jD = dp1Var3.d();
                if (lastDataTime <= dp1Var3.c() && jD <= lastDataTime) {
                    oy0.c(this.TAG, "setNewData() loadDefault=" + this.curIndex + "; lastDateTime=" + i55.a(lastDataTime, "yyyy-MM-dd HH:mm:ss"));
                    this.curIndex = i;
                }
                i = i4;
            }
        }
        oy0.c(this.TAG, "setNewData() type=" + this.mRequestType + " newSize=" + newDataList.size() + "; dataSize=" + this.mDataList.size() + "; selectIndex=" + this.curIndex + ";");
        this.onDataCompleteCallBack.invoke(this.mDataList, Integer.valueOf(this.curIndex));
        this.mRequestType = a.d.a;
    }

    public final void i(int index) {
        oy0.c(this.TAG, "onIndexChange() type=" + this.mRequestType + "; index=" + index + ";");
        if (this.mRequestType instanceof a.d) {
            dp1 dp1Var = (dp1) CollectionsKt.firstOrNull((List) this.mDataList);
            Long lValueOf = dp1Var != null ? Long.valueOf(dp1Var.d()) : null;
            dp1 dp1Var2 = (dp1) CollectionsKt.lastOrNull((List) this.mDataList);
            Long lValueOf2 = dp1Var2 != null ? Long.valueOf(dp1Var2.c() - 1000) : null;
            if (index == 0 && lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                ny0.Companion companion = ny0.INSTANCE;
                if (jLongValue <= companion.d()) {
                    oy0.c(this.TAG, "onIndexChange() pre scroll to start!!");
                    return;
                }
                a.e eVar = a.e.a;
                this.mRequestType = eVar;
                LocalDate localDateMinusDays = companion.e(lValueOf.longValue()).minusDays(this.ONECE_REQUEST_COUNT);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                j(eVar, Math.max(companion.g(localDateMinusDays), companion.d()), lValueOf.longValue() - 1000);
                return;
            }
            if (index != this.mDataList.size() - 1 || lValueOf2 == null) {
                return;
            }
            long jLongValue2 = lValueOf2.longValue();
            ny0.Companion companion2 = ny0.INSTANCE;
            if (jLongValue2 >= companion2.b()) {
                oy0.c(this.TAG, "onIndexChange() next scroll to end!! ");
                return;
            }
            a.c cVar = a.c.a;
            this.mRequestType = cVar;
            LocalDate localDatePlusDays = companion2.e(lValueOf2.longValue()).plusDays(this.ONECE_REQUEST_COUNT);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            j(cVar, lValueOf2.longValue(), Math.min(companion2.g(localDatePlusDays), this.MAX_DATE_TIME) - 1000);
        }
    }

    public final void j(a requestType, long startTime, long endTime) {
        this.mRequestType = requestType;
        oy0.c(this.TAG, "startRequestData() main thread=" + Thread.currentThread());
        this.requestDataScope.invoke(Long.valueOf(startTime), Long.valueOf(endTime));
    }
}
