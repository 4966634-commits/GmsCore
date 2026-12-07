package com.heytap.health.sleep.day.viewmodel;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.cfj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/a;", "", "<init>", "()V", "", "startTime", "endTime", "Lcom/heytap/health/sleep/day/viewmodel/a$a;", "listener", "", "d", "(JJLcom/heytap/health/sleep/day/viewmodel/a$a;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/g0j;", "b", "Lcom/oplus/aiunit/vision/g0j;", "sleepDayDataRepository", "Lcom/oplus/aiunit/vision/cfj;", "c", "Lcom/oplus/aiunit/vision/cfj;", "sleepStatRepository", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "mScope", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepDataExportViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDataExportViewModel.kt\ncom/heytap/health/sleep/day/viewmodel/SleepDataExportViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,152:1\n46#2,4:153\n*S KotlinDebug\n*F\n+ 1 SleepDataExportViewModel.kt\ncom/heytap/health/sleep/day/viewmodel/SleepDataExportViewModel\n*L\n128#1:153,4\n*E\n"})
/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SleepDataExportViewModel";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public g0j sleepDayDataRepository = new g0j();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final cfj sleepStatRepository = new cfj();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("query-lastSleep-data").plus(Dispatchers.getIO()));

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/a$a;", "", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "dataList", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.day.viewmodel.a$a, reason: collision with other inner class name */
    public interface InterfaceC0386a {
        void a(@NotNull List<? extends SleepDayBean> dataList);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T1, T2, T3, R> implements h98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.h98
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<SleepDayBean> a(UserInfo userInfo, List<? extends SleepDayBean> sleepDayBeanList, List<? extends SleepDataStat> sleepDataStatList) {
            int years;
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intrinsics.checkNotNullParameter(sleepDayBeanList, "sleepDayBeanList");
            Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
            if (TextUtils.isEmpty(userInfo.getBirthday())) {
                years = 28;
            } else {
                f2b.c(a.this.TAG, "fetchUserInfo result:" + userInfo.getBirthday());
                years = LocalDateTime.ofInstant(Instant.ofEpochMilli(i55.h(userInfo.getBirthday(), "yyyy-MM-dd")), ZoneId.systemDefault()).toLocalDate().until((ChronoLocalDate) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate()).getYears();
            }
            return a.this.sleepDayDataRepository.k0().h(years, sleepDayBeanList, new ArrayList(), sleepDataStatList, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ InterfaceC0386a j;

        public c(InterfaceC0386a interfaceC0386a) {
            this.j = interfaceC0386a;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends SleepDayBean> sleepDayBeans) {
            Intrinsics.checkNotNullParameter(sleepDayBeans, "sleepDayBeans");
            f2b.o(a.this.TAG, "getSleepDayList result:" + sleepDayBeans.size());
            this.j.a(sleepDayBeans);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ InterfaceC0386a j;

        public d(InterfaceC0386a interfaceC0386a) {
            this.j = interfaceC0386a;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.c(a.this.TAG, "getSleepDayList exception:" + throwable.getMessage());
            this.j.a(new ArrayList());
        }
    }

    @SuppressLint({"CheckResult"})
    public final void d(long startTime, long endTime, @NotNull InterfaceC0386a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        long epochMilli = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).plusDays(1L).toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        f2b.o(this.TAG, "getSleepDayList: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", startTime)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", endTime)) + ",start: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",end: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
        ocd.X0(this.sleepDayDataRepository.g0(), this.sleepDayDataRepository.d0(startTime, endTime, 0, false), this.sleepDayDataRepository.e0(4, epochMilli, epochMilli2), new b()).D0(pz8.a()).b(new c(listener), new d(listener));
    }
}
