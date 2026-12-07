package com.heytap.health.menstrual.inter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.data.MenstrualCyclePredictiveBean;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.PhaseDaysResult;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H¦@¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH&¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u0013H&¢\u0006\u0004\b#\u0010\u0017J \u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H¦@¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00132\u0006\u0010-\u001a\u00020*H&¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0013H&¢\u0006\u0004\b4\u0010\u0017J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u000bH&¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0004H&¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0013H&¢\u0006\u0004\b;\u0010\u0017J\u000f\u0010<\u001a\u00020\u000bH&¢\u0006\u0004\b<\u0010\rJ\u000f\u0010=\u001a\u00020$H&¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000bH&¢\u0006\u0004\b?\u0010\rJ\u0019\u0010B\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010@H&¢\u0006\u0004\bB\u0010C¨\u0006DÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/menstrual/inter/MenstrualService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/xh4;", "", "z2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", ExifInterface.LONGITUDE_WEST, "S", "()I", "", "N1", "()Z", "Landroid/content/Context;", "context", "Landroid/content/BroadcastReceiver;", "O2", "(Landroid/content/Context;)Landroid/content/BroadcastReceiver;", "", "e1", "(Landroid/content/Context;)V", "T1", "()V", "a3", "Landroidx/lifecycle/MutableLiveData;", "b4", "()Landroidx/lifecycle/MutableLiveData;", "Ljava/time/LocalDate;", "date", "cycleList", "", "Z2", "(Ljava/time/LocalDate;Ljava/util/List;)Ljava/lang/String;", UserInfo.SEX_FEMALE, "i1", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/see;", "G0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/menstrual/data/CycleSetting;", "U1", "()Lcom/heytap/health/menstrual/data/CycleSetting;", "cycleSetting", "s2", "(Lcom/heytap/health/menstrual/data/CycleSetting;)V", "Lcom/heytap/health/menstrual/data/MenstrualCyclePredictiveBean;", "listData", "m1", "(Lcom/heytap/health/menstrual/data/MenstrualCyclePredictiveBean;)V", "i0", "noOvulation", "U3", "(Z)V", "predictDays", "G2", "(I)V", "t0", "l2", "r", "()J", "g", "Landroid/os/Bundle;", "bundle", "w", "(Landroid/os/Bundle;)V", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface MenstrualService extends IProvider {
    boolean F();

    @Nullable
    Object G0(long j, long j2, @NotNull Continuation<? super PhaseDaysResult> continuation);

    void G2(int predictDays);

    boolean N1();

    @Nullable
    BroadcastReceiver O2(@Nullable Context context);

    int S();

    void T1();

    @NotNull
    CycleSetting U1();

    void U3(boolean noOvulation);

    @Nullable
    Object W(@NotNull Continuation<? super List<Cycle>> continuation);

    @NotNull
    String Z2(@NotNull LocalDate date, @NotNull List<Cycle> cycleList);

    void a3();

    @NotNull
    MutableLiveData<Pair<Integer, Integer>> b4();

    void e1(@Nullable Context context);

    boolean g();

    void i0();

    void i1();

    boolean l2();

    void m1(@NotNull MenstrualCyclePredictiveBean listData);

    long r();

    void s2(@NotNull CycleSetting cycleSetting);

    void t0();

    void w(@Nullable Bundle bundle);

    @Nullable
    Object z2(@NotNull Continuation<? super Pair<Cycle, Integer>> continuation);
}
