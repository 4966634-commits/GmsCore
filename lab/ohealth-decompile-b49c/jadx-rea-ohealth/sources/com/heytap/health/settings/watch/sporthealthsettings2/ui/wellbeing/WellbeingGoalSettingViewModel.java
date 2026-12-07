package com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.GoalSettingViewModel;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.y12;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0013\u001a\u00020\u00122\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0017\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0018\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001a\u0010\u0016J\u0018\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001c\u0010\u0016J8\u0010#\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0012\u0006\u0012\u0004\u0018\u00010!0\u001eH\u0096@¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u000eR\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100¨\u00068"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/GoalSettingViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "hour", "minute", "", "L0", "(II)V", "minutes", "S0", "(I)V", "", "group", "type", "", "O0", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P0", "Q0", "exerciseTimeGoal", "N0", "caloriesGoal", "K0", "resultCode", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "", "data", "B0", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T0", "()V", "y", "I", "R0", "()I", "setChangedCount", "changedCount", "z", "Ljava/util/List;", "getSportGroup", "()Ljava/util/List;", "sportGroup", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getSleepGroup", "sleepGroup", "B", "getStressGroup", "stressGroup", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingViewModel extends GoalSettingViewModel {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> sleepGroup;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> stressGroup;

    /* renamed from: y, reason: from kotlin metadata */
    public int changedCount;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> sportGroup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WellbeingGoalSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.sportGroup = CollectionsKt.listOf((Object[]) new Integer[]{4, 5, 6});
        this.sleepGroup = CollectionsKt.listOf((Object[]) new Integer[]{2, 3});
        this.stressGroup = CollectionsKt.listOf((Object[]) new Integer[]{8, 9});
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @Nullable
    public Object B0(@Nullable Integer num, @NotNull Function1<? super Continuation<? super DeviceSettings>, ? extends Object> function1, @NotNull Continuation<? super Boolean> continuation) {
        this.changedCount++;
        return super.B0(num, function1, continuation);
    }

    @Nullable
    public final Object K0(int i, @NotNull Continuation<? super Boolean> continuation) {
        return l0(new WellbeingGoalSettingViewModel$changeCaloriesGoal$2(this, i, null), continuation);
    }

    public final void L0(int hour, int minute) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new WellbeingGoalSettingViewModel$changeEarlySleepTime$1(this, hour, minute, null), 3, null);
    }

    @Nullable
    public final Object M0(int i, @NotNull Continuation<? super Boolean> continuation) {
        return O0(this.sportGroup, i, continuation);
    }

    @Nullable
    public final Object N0(int i, @NotNull Continuation<? super Boolean> continuation) {
        return l0(new WellbeingGoalSettingViewModel$changeExerciseTimeGoal$2(this, i, null), continuation);
    }

    @Nullable
    public final Object O0(@NotNull List<Integer> list, int i, @NotNull Continuation<? super Boolean> continuation) {
        return l0(new WellbeingGoalSettingViewModel$changeSelectedOption$2(this, list, i, null), continuation);
    }

    @Nullable
    public final Object P0(int i, @NotNull Continuation<? super Boolean> continuation) {
        return O0(this.sleepGroup, i, continuation);
    }

    @Nullable
    public final Object Q0(int i, @NotNull Continuation<? super Boolean> continuation) {
        return O0(this.stressGroup, i, continuation);
    }

    /* renamed from: R0, reason: from getter */
    public final int getChangedCount() {
        return this.changedCount;
    }

    public final void S0(int minutes) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new WellbeingGoalSettingViewModel$saveSunshineMinutes$1(this, minutes, null), 3, null);
    }

    public final void T0() {
        Context contextA = jf8.a();
        Intent intent = new Intent("com.heytap.health.action_data_refresh");
        intent.setPackage(contextA.getPackageName());
        intent.putExtra("refresh_type", 27);
        y12.b(contextA, intent);
    }
}
