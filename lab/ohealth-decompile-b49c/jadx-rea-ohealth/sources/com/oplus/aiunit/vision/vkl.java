package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.stress.bean.StressDayBean;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 \u001d2\u00020\u0001:\u0002+-B}\u00126\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002\u0012<\u0010\u000f\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0013J\u0013\u0010'\u001a\u00020\u0003*\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*RD\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,RJ\u0010\u000f\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010/\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.R\"\u00102\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010.\u001a\u0004\b0\u0010*\"\u0004\b1\u0010\u001aR\u0016\u00104\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00103R\u0016\u00106\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00105R(\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b7\u00109\"\u0004\b:\u0010\u0017¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/vkl;", "", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "startTime", "endTime", "", "requestDataScope", "", "Lcom/heytap/health/stress/bean/StressDayBean;", "dataList", "", "index", "onDataCompleteCallBack", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "c", "(I)V", "", "newDataList", "j", "(Ljava/util/List;)V", "lastDataTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(J)V", "Ljava/time/LocalDate;", "date", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDate;)V", "timestamp", "f", "(J)Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/vkl$b;", "requestType", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/vkl$b;JJ)V", CmcdData.OBJECT_TYPE_MANIFEST, "o", "(Ljava/time/LocalDate;)J", "d", "()J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function2;", "b", "J", "MAX_DATE_TIME", "e", "n", "firstDataTime", "I", "curIndex", "Lcom/oplus/aiunit/vision/vkl$b;", "mRequestType", "g", "Ljava/util/List;", "()Ljava/util/List;", "setMDataList", "mDataList", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDayPaging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDayPaging.kt\ncom/heytap/health/stress/util/StressDayPaging\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1878#2,3:268\n1878#2,3:271\n*S KotlinDebug\n*F\n+ 1 StressDayPaging.kt\ncom/heytap/health/stress/util/StressDayPaging\n*L\n164#1:268,3\n190#1:271,3\n*E\n"})
/* loaded from: classes11.dex */
public final class vkl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<Long, Long, Unit> requestDataScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<List<StressDayBean>, Integer, Unit> onDataCompleteCallBack;

    /* renamed from: c, reason: from kotlin metadata */
    public final long MAX_DATE_TIME;

    /* renamed from: d, reason: from kotlin metadata */
    public long firstDataTime;

    /* renamed from: e, reason: from kotlin metadata */
    public int curIndex;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public b mRequestType;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<StressDayBean> mDataList;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/vkl$b;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "e", "c", "b", "Lcom/oplus/aiunit/vision/vkl$b$a;", "Lcom/oplus/aiunit/vision/vkl$b$b;", "Lcom/oplus/aiunit/vision/vkl$b$c;", "Lcom/oplus/aiunit/vision/vkl$b$d;", "Lcom/oplus/aiunit/vision/vkl$b$e;", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/vkl$b$a;", "Lcom/oplus/aiunit/vision/vkl$b;", "", "lastDataTime", "<init>", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {

            /* renamed from: a, reason: from kotlin metadata */
            public final long lastDataTime;

            public a(long j) {
                super(null);
                this.lastDataTime = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getLastDataTime() {
                return this.lastDataTime;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/vkl$b$b;", "Lcom/oplus/aiunit/vision/vkl$b;", "", "dayStartTime", "<init>", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.vkl$b$b, reason: collision with other inner class name */
        public static final class C0576b extends b {

            /* renamed from: a, reason: from kotlin metadata */
            public final long dayStartTime;

            public C0576b(long j) {
                super(null);
                this.dayStartTime = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getDayStartTime() {
                return this.dayStartTime;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/vkl$b$c;", "Lcom/oplus/aiunit/vision/vkl$b;", "<init>", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/vkl$b$d;", "Lcom/oplus/aiunit/vision/vkl$b;", "<init>", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends b {

            @NotNull
            public static final d a = new d();

            public d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/vkl$b$e;", "Lcom/oplus/aiunit/vision/vkl$b;", "<init>", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX WARN: Multi-variable type inference failed */
    public vkl(@NotNull Function2<? super Long, ? super Long, Unit> requestDataScope, @NotNull Function2<? super List<StressDayBean>, ? super Integer, Unit> onDataCompleteCallBack) {
        Intrinsics.checkNotNullParameter(requestDataScope, "requestDataScope");
        Intrinsics.checkNotNullParameter(onDataCompleteCallBack, "onDataCompleteCallBack");
        this.requestDataScope = requestDataScope;
        this.onDataCompleteCallBack = onDataCompleteCallBack;
        LocalDate localDatePlusDays = LocalDate.now().plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        this.MAX_DATE_TIME = o(localDatePlusDays);
        this.firstDataTime = SlicePageUtil.CHART_DETAILS_START_TIME;
        this.curIndex = -1;
        this.mRequestType = b.d.a;
        this.mDataList = new ArrayList();
    }

    public static final int k(StressDayBean o1, StressDayBean o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Intrinsics.compare(o1.getStartTime(), o2.getStartTime());
    }

    public static final int l(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public final void c(int index) {
        this.curIndex = index;
        m(index);
    }

    public final long d() {
        return LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    /* renamed from: e, reason: from getter */
    public final long getFirstDataTime() {
        return this.firstDataTime;
    }

    @NotNull
    public final LocalDate f(long timestamp) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @NotNull
    public final List<StressDayBean> g() {
        return this.mDataList;
    }

    public final void h(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.mRequestType = new b.C0576b(o(date));
        LocalDate localDateMinusDays = date.minusDays(5L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        long jMax = Math.max(o(localDateMinusDays), this.firstDataTime);
        LocalDate localDatePlusDays = date.plusDays(5L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        p(new b.C0576b(o(date)), jMax, Math.min(o(localDatePlusDays), this.MAX_DATE_TIME) - 1000);
    }

    public final void i(long lastDataTime) {
        this.mRequestType = new b.a(lastDataTime);
        LocalDate localDateF = f(lastDataTime);
        LocalDate localDateMinusDays = localDateF.minusDays(5L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        long jMax = Math.max(o(localDateMinusDays), this.firstDataTime);
        LocalDate localDatePlusDays = localDateF.plusDays(5L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        p(new b.a(lastDataTime), jMax, Math.min(o(localDatePlusDays), this.MAX_DATE_TIME) - 1000);
    }

    public final void j(@NotNull List<? extends StressDayBean> newDataList) {
        Intrinsics.checkNotNullParameter(newDataList, "newDataList");
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.tkl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(vkl.k((StressDayBean) obj, (StressDayBean) obj2));
            }
        };
        CollectionsKt.sortedWith(newDataList, new Comparator() { // from class: com.oplus.aiunit.vision.ukl
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return vkl.l(function2, obj, obj2);
            }
        });
        StressDayBean stressDayBean = (StressDayBean) CollectionsKt.firstOrNull((List) newDataList);
        if (stressDayBean != null) {
            rnl.c("StressDayPaging", "setNewData() type=" + this.mRequestType + " startTime=" + i55.a(stressDayBean.getStartTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        StressDayBean stressDayBean2 = (StressDayBean) CollectionsKt.lastOrNull((List) newDataList);
        if (stressDayBean2 != null) {
            rnl.c("StressDayPaging", "setNewData() type=" + this.mRequestType + " endTime=" + i55.a(stressDayBean2.getChartEndTime(), "yyyy-MM-dd HH:mm:ss"));
        }
        b bVar = this.mRequestType;
        int i = 0;
        if (bVar instanceof b.e) {
            this.mDataList.addAll(0, newDataList);
            this.curIndex = newDataList.size();
        } else if (bVar instanceof b.c) {
            int size = this.mDataList.size();
            this.mDataList.addAll(newDataList);
            this.curIndex = size - 1;
        } else if (bVar instanceof b.C0576b) {
            this.mDataList.clear();
            this.mDataList.addAll(newDataList);
            this.curIndex = this.mDataList.size() / 2;
            b bVar2 = this.mRequestType;
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.heytap.health.stress.util.StressDayPaging.RequestType.JUMP");
            long dayStartTime = ((b.C0576b) bVar2).getDayStartTime();
            for (Object obj : this.mDataList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (dayStartTime == ((StressDayBean) obj).getStartTime()) {
                    rnl.c("StressDayPaging", "setNewData() findJumpIndex=" + this.curIndex + "; time=" + i55.a(dayStartTime, "yyyy-MM-dd HH:mm:ss"));
                    this.curIndex = i;
                }
                i = i2;
            }
        } else if (bVar instanceof b.a) {
            this.mDataList.clear();
            this.mDataList.addAll(newDataList);
            b bVar3 = this.mRequestType;
            Intrinsics.checkNotNull(bVar3, "null cannot be cast to non-null type com.heytap.health.stress.util.StressDayPaging.RequestType.DEFAULT");
            long lastDataTime = ((b.a) bVar3).getLastDataTime();
            this.curIndex = this.mDataList.isEmpty() ? 0 : this.mDataList.size() - 1;
            LocalDate localDateF = f(lastDataTime);
            rnl.c("StressDayPaging", "setNewData() loadDefault=" + this.curIndex + "; lastDateTime=" + localDateF);
            for (Object obj2 : this.mDataList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                StressDayBean stressDayBean3 = (StressDayBean) obj2;
                if (f(stressDayBean3.getStartTime()).isEqual(localDateF)) {
                    rnl.c("StressDayPaging", "setNewData() loadDefault=" + this.curIndex + "; equal stressDateTime=" + stressDayBean3.getStartTime());
                    this.curIndex = i;
                }
                i = i3;
            }
        }
        rnl.c("StressDayPaging", "setNewData() type=" + this.mRequestType + " newSize=" + newDataList.size() + "; dataSize=" + this.mDataList.size() + "; selectIndex=" + this.curIndex + ";");
        this.onDataCompleteCallBack.invoke(this.mDataList, Integer.valueOf(this.curIndex));
        this.mRequestType = b.d.a;
    }

    public final void m(int index) {
        rnl.c("StressDayPaging", "onIndexChange() type=" + this.mRequestType + "; index=" + index + ";");
        if (this.mRequestType instanceof b.d) {
            StressDayBean stressDayBean = (StressDayBean) CollectionsKt.firstOrNull((List) this.mDataList);
            Long lValueOf = stressDayBean != null ? Long.valueOf(stressDayBean.getStartTime()) : null;
            StressDayBean stressDayBean2 = (StressDayBean) CollectionsKt.lastOrNull((List) this.mDataList);
            Long lValueOf2 = stressDayBean2 != null ? Long.valueOf(stressDayBean2.getChartEndTime() - 1000) : null;
            if (index == 0 && lValueOf != null) {
                if (lValueOf.longValue() <= this.firstDataTime) {
                    rnl.c("StressDayPaging", "onIndexChange() pre scroll to start!!");
                    return;
                }
                b.e eVar = b.e.a;
                this.mRequestType = eVar;
                LocalDate localDateMinusDays = f(lValueOf.longValue()).minusDays(10L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                p(eVar, Math.max(o(localDateMinusDays), this.firstDataTime), lValueOf.longValue() - 1000);
                return;
            }
            if (index != this.mDataList.size() - 1 || lValueOf2 == null) {
                return;
            }
            if (lValueOf2.longValue() >= d()) {
                rnl.c("StressDayPaging", "onIndexChange() next scroll to end!! ");
                return;
            }
            b.c cVar = b.c.a;
            this.mRequestType = cVar;
            LocalDate localDatePlusDays = f(lValueOf2.longValue()).plusDays(10L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            long jMin = Math.min(o(localDatePlusDays), this.MAX_DATE_TIME);
            LocalDate localDatePlusDays2 = f(lValueOf2.longValue()).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
            p(cVar, o(localDatePlusDays2), jMin - 1000);
        }
    }

    public final void n(long j) {
        this.firstDataTime = j;
    }

    public final long o(LocalDate localDate) {
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final void p(b requestType, long startTime, long endTime) {
        this.mRequestType = requestType;
        rnl.c("StressDayPaging", "startRequestData() main thread=" + Thread.currentThread());
        this.requestDataScope.invoke(Long.valueOf(startTime), Long.valueOf(endTime));
    }
}
