package com.heytap.health.sleep.day.card;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.viewmodel.SleepCardStyleViewModel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u001a\u0010$\u001a\u00020 8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/sleep/day/card/h;", "Lcom/heytap/health/sleep/day/card/b;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel$SleepCardStyle;", "cardStyleVisible", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel$SleepCardStyle;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "cardStyle", "B", "(Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel$SleepCardStyle;)V", "w", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "C", "()Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "setFragment", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;)V", "x", "Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel$SleepCardStyle;", "", "y", "Z", "getCardDefaultVisible", "()Z", "D", "(Z)V", "cardDefaultVisible", "z", "curSelectCardStyle", "Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel;", "Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel;", "getSleepCardStyleViewModel", "()Lcom/heytap/health/sleep/day/viewmodel/SleepCardStyleViewModel;", "sleepCardStyleViewModel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class h extends b {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final SleepCardStyleViewModel sleepCardStyleViewModel;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public SleepHistoryDayFragment fragment;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final SleepCardStyleViewModel.SleepCardStyle cardStyleVisible;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean cardDefaultVisible;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public SleepCardStyleViewModel.SleepCardStyle curSelectCardStyle;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public h(@NotNull SleepHistoryDayFragment fragment, @NotNull SleepCardStyleViewModel.SleepCardStyle cardStyleVisible) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(cardStyleVisible, "cardStyleVisible");
        this.fragment = fragment;
        this.cardStyleVisible = cardStyleVisible;
        this.cardDefaultVisible = true;
        this.curSelectCardStyle = SleepCardStyleViewModel.SleepCardStyle.SLEEP_ANALYSIS;
        SleepCardStyleViewModel sleepCardStyleViewModel = (SleepCardStyleViewModel) new ViewModelProvider(this.fragment).get(SleepCardStyleViewModel.class);
        this.sleepCardStyleViewModel = sleepCardStyleViewModel;
        sleepCardStyleViewModel.o().observe(this.fragment.getViewLifecycleOwner(), new a(new Function1() { // from class: com.oplus.aiunit.vision.lfj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.sleep.day.card.h.z(this.i, (SleepCardStyleViewModel.SleepCardStyle) obj);
            }
        }));
    }

    public static final Unit z(h hVar, SleepCardStyleViewModel.SleepCardStyle sleepCardStyle) {
        Intrinsics.checkNotNull(sleepCardStyle);
        hVar.B(sleepCardStyle);
        return Unit.INSTANCE;
    }

    public final void A() {
        SleepCardStyleViewModel.SleepCardStyle sleepCardStyle = this.cardStyleVisible;
        l((sleepCardStyle == this.curSelectCardStyle || sleepCardStyle == SleepCardStyleViewModel.SleepCardStyle.NONE) ? this.cardDefaultVisible : false);
    }

    public final void B(SleepCardStyleViewModel.SleepCardStyle cardStyle) {
        this.curSelectCardStyle = cardStyle;
        SleepCardStyleViewModel.SleepCardStyle sleepCardStyle = this.cardStyleVisible;
        l((sleepCardStyle == cardStyle || sleepCardStyle == SleepCardStyleViewModel.SleepCardStyle.NONE) ? this.cardDefaultVisible : false);
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final SleepHistoryDayFragment getFragment() {
        return this.fragment;
    }

    public final void D(boolean z) {
        this.cardDefaultVisible = z;
    }
}
