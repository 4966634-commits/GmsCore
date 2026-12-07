package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.Transformations;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestViewModel;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.SleepHabit;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xt7;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\t028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/t3j;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "P0", "()Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "", "editMode", "", "W0", "(Z)V", "restItem", "selected", "U0", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;Z)V", "N0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z0", "()V", "sleepRest", "L0", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O0", "T0", "()Lcom/oplus/aiunit/vision/t3j;", "", "hour", "minute", "R0", "(II)I", "intDay", "", "S0", "(I)Ljava/lang/String;", "", "restCountMoreThan5Days", "Y0", "(Ljava/util/List;)Ljava/lang/String;", "M0", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;)Z", "Landroidx/lifecycle/MutableLiveData;", "y", "Landroidx/lifecycle/MutableLiveData;", "_addRest", "Landroidx/lifecycle/LiveData;", "z", "Landroidx/lifecycle/LiveData;", "Q0", "()Landroidx/lifecycle/LiveData;", "sleepRestAddLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAllRestViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAllRestViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n774#2:180\n865#2,2:181\n1563#2:183\n1634#2,3:184\n1869#2,2:187\n1563#2:189\n1634#2,2:190\n1636#2:193\n1563#2:194\n1634#2,3:195\n1740#2,3:198\n1563#2:201\n1634#2,3:202\n1#3:192\n*S KotlinDebug\n*F\n+ 1 SleepAllRestViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestViewModel\n*L\n70#1:180\n70#1:181,2\n70#1:183\n70#1:184,3\n130#1:187,2\n55#1:189\n55#1:190,2\n55#1:193\n85#1:194\n85#1:195,3\n91#1:198,3\n92#1:201\n92#1:202,3\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepAllRestViewModel extends SHSettingBaseViewModel<SleepHabit> {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SleepSettingBean.SleepRest> _addRest;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final LiveData<SleepSettingBean.SleepRest> sleepRestAddLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepAllRestViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        MutableLiveData<SleepSettingBean.SleepRest> mutableLiveData = new MutableLiveData<>();
        this._addRest = mutableLiveData;
        this.sleepRestAddLiveData = Transformations.distinctUntilChanged(mutableLiveData);
    }

    public static final SleepHabit V0(boolean z, SleepSettingBean.SleepRest sleepRest, SleepHabit update) {
        Object next;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        List<SleepSettingBean.SleepRest> listD = update.d();
        Iterator<T> it = listD.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SleepSettingBean.SleepRest) next).getCreateTime() == sleepRest.getCreateTime()) {
                break;
            }
        }
        SleepSettingBean.SleepRest sleepRest2 = (SleepSettingBean.SleepRest) next;
        Intrinsics.checkNotNull(sleepRest2);
        sleepRest2.isSelected = z;
        Unit unit = Unit.INSTANCE;
        return SleepHabit.b(update, false, listD, 1, null);
    }

    public static final SleepHabit X0(boolean z, SleepHabit update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        if (z) {
            return SleepHabit.b(update, true, null, 2, null);
        }
        List<SleepSettingBean.SleepRest> listD = update.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
        for (SleepSettingBean.SleepRest sleepRest : listD) {
            sleepRest.isSelected = false;
            arrayList.add(sleepRest);
        }
        return update.a(false, arrayList);
    }

    public static final SleepHabit a1(SleepHabit update) {
        boolean z;
        Intrinsics.checkNotNullParameter(update, "$this$update");
        List<SleepSettingBean.SleepRest> listD = update.d();
        if ((listD instanceof Collection) && listD.isEmpty()) {
            z = true;
        } else {
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                if (!((SleepSettingBean.SleepRest) it.next()).isSelected) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        List<SleepSettingBean.SleepRest> listD2 = update.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD2, 10));
        for (SleepSettingBean.SleepRest sleepRest : listD2) {
            sleepRest.isSelected = !z;
            arrayList.add(sleepRest);
        }
        return SleepHabit.b(update, false, arrayList, 1, null);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super SleepHabit> continuation) {
        return T0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L0(@NotNull SleepSettingBean.SleepRest sleepRest, @NotNull Continuation<? super Boolean> continuation) {
        SleepAllRestViewModel$addSleepRest$1 sleepAllRestViewModel$addSleepRest$1;
        SleepSettingBean.SleepRest sleepRest2;
        SleepAllRestViewModel sleepAllRestViewModel;
        if (continuation instanceof SleepAllRestViewModel$addSleepRest$1) {
            sleepAllRestViewModel$addSleepRest$1 = (SleepAllRestViewModel$addSleepRest$1) continuation;
            int i = sleepAllRestViewModel$addSleepRest$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepAllRestViewModel$addSleepRest$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepAllRestViewModel$addSleepRest$1 = new SleepAllRestViewModel$addSleepRest$1(this, continuation);
            }
        }
        Object objA = sleepAllRestViewModel$addSleepRest$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepAllRestViewModel$addSleepRest$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!M0(sleepRest)) {
                return Boxing.boxBoolean(false);
            }
            LiveData<Integer> liveDataP = q0().P(sleepRest, 1);
            Intrinsics.checkNotNullExpressionValue(liveDataP, "changeSleepRest(...)");
            sleepAllRestViewModel$addSleepRest$1.L$0 = sleepRest;
            sleepAllRestViewModel$addSleepRest$1.L$1 = this;
            sleepAllRestViewModel$addSleepRest$1.label = 1;
            objA = ExpandKt.a(liveDataP, sleepAllRestViewModel$addSleepRest$1);
            if (objA != coroutine_suspended) {
                sleepRest2 = sleepRest;
                sleepAllRestViewModel = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        sleepAllRestViewModel = (SleepAllRestViewModel) sleepAllRestViewModel$addSleepRest$1.L$1;
        sleepRest2 = (SleepSettingBean.SleepRest) sleepAllRestViewModel$addSleepRest$1.L$0;
        ResultKt.throwOnFailure(objA);
        SleepAllRestViewModel$addSleepRest$2 sleepAllRestViewModel$addSleepRest$2 = new SleepAllRestViewModel$addSleepRest$2(this, sleepRest2, null);
        sleepAllRestViewModel$addSleepRest$1.L$0 = SpillingKt.nullOutSpilledVariable(sleepRest2);
        sleepAllRestViewModel$addSleepRest$1.L$1 = null;
        sleepAllRestViewModel$addSleepRest$1.label = 2;
        Object objB0 = sleepAllRestViewModel.B0((Integer) objA, sleepAllRestViewModel$addSleepRest$2, sleepAllRestViewModel$addSleepRest$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    public final boolean M0(SleepSettingBean.SleepRest sleepRest) {
        int iF = pcj.f();
        List<Integer> listQ = q0().Q(sleepRest, iF);
        Intrinsics.checkNotNull(listQ);
        if (listQ.isEmpty()) {
            return true;
        }
        CollectionsKt.sort(listQ);
        String strY0 = Y0(listQ);
        if (iF == 1) {
            xt7.m(w0h.m(R$string.device_settings_rest_more_than_one, strY0));
            return false;
        }
        if (iF != 2) {
            xt7.m(w0h.m(R$string.device_settings_rest_more_than_five, strY0));
            return false;
        }
        xt7.m(w0h.m(R$string.settings_rest_more_than_two, strY0));
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
    
        if (r2.B0((java.lang.Integer) r8, r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N0(@NotNull Continuation<? super Unit> continuation) {
        SleepAllRestViewModel$deleteSelectedRest$1 sleepAllRestViewModel$deleteSelectedRest$1;
        List<Long> list;
        SleepAllRestViewModel sleepAllRestViewModel;
        if (continuation instanceof SleepAllRestViewModel$deleteSelectedRest$1) {
            sleepAllRestViewModel$deleteSelectedRest$1 = (SleepAllRestViewModel$deleteSelectedRest$1) continuation;
            int i = sleepAllRestViewModel$deleteSelectedRest$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepAllRestViewModel$deleteSelectedRest$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepAllRestViewModel$deleteSelectedRest$1 = new SleepAllRestViewModel$deleteSelectedRest$1(this, continuation);
            }
        }
        Object obj = sleepAllRestViewModel$deleteSelectedRest$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepAllRestViewModel$deleteSelectedRest$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<SleepSettingBean.SleepRest> listD = X().d();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listD) {
                if (((SleepSettingBean.SleepRest) obj2).isSelected) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boxing.boxLong(((SleepSettingBean.SleepRest) it.next()).getCreateTime()));
            }
            LiveData<Integer> liveDataS = q0().S(arrayList2);
            Intrinsics.checkNotNullExpressionValue(liveDataS, "deleteSelectedRest(...)");
            sleepAllRestViewModel$deleteSelectedRest$1.L$0 = SpillingKt.nullOutSpilledVariable(arrayList2);
            sleepAllRestViewModel$deleteSelectedRest$1.L$1 = this;
            sleepAllRestViewModel$deleteSelectedRest$1.label = 1;
            Object objA = ExpandKt.a(liveDataS, sleepAllRestViewModel$deleteSelectedRest$1);
            if (objA != coroutine_suspended) {
                list = arrayList2;
                obj = objA;
                sleepAllRestViewModel = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        sleepAllRestViewModel = (SleepAllRestViewModel) sleepAllRestViewModel$deleteSelectedRest$1.L$1;
        list = (List) sleepAllRestViewModel$deleteSelectedRest$1.L$0;
        ResultKt.throwOnFailure(obj);
        SleepAllRestViewModel$deleteSelectedRest$2 sleepAllRestViewModel$deleteSelectedRest$2 = new SleepAllRestViewModel$deleteSelectedRest$2(this, null);
        sleepAllRestViewModel$deleteSelectedRest$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
        sleepAllRestViewModel$deleteSelectedRest$1.L$1 = null;
        sleepAllRestViewModel$deleteSelectedRest$1.label = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O0(@NotNull SleepSettingBean.SleepRest sleepRest, @NotNull Continuation<? super Boolean> continuation) {
        SleepAllRestViewModel$editSleepRest$1 sleepAllRestViewModel$editSleepRest$1;
        SleepSettingBean.SleepRest sleepRest2;
        SleepAllRestViewModel sleepAllRestViewModel;
        if (continuation instanceof SleepAllRestViewModel$editSleepRest$1) {
            sleepAllRestViewModel$editSleepRest$1 = (SleepAllRestViewModel$editSleepRest$1) continuation;
            int i = sleepAllRestViewModel$editSleepRest$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepAllRestViewModel$editSleepRest$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepAllRestViewModel$editSleepRest$1 = new SleepAllRestViewModel$editSleepRest$1(this, continuation);
            }
        }
        Object objA = sleepAllRestViewModel$editSleepRest$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepAllRestViewModel$editSleepRest$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!M0(sleepRest)) {
                return Boxing.boxBoolean(false);
            }
            LiveData<Integer> liveDataP = q0().P(sleepRest, 2);
            Intrinsics.checkNotNullExpressionValue(liveDataP, "changeSleepRest(...)");
            sleepAllRestViewModel$editSleepRest$1.L$0 = SpillingKt.nullOutSpilledVariable(sleepRest);
            sleepAllRestViewModel$editSleepRest$1.L$1 = this;
            sleepAllRestViewModel$editSleepRest$1.label = 1;
            objA = ExpandKt.a(liveDataP, sleepAllRestViewModel$editSleepRest$1);
            if (objA != coroutine_suspended) {
                sleepRest2 = sleepRest;
                sleepAllRestViewModel = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        sleepAllRestViewModel = (SleepAllRestViewModel) sleepAllRestViewModel$editSleepRest$1.L$1;
        sleepRest2 = (SleepSettingBean.SleepRest) sleepAllRestViewModel$editSleepRest$1.L$0;
        ResultKt.throwOnFailure(objA);
        SleepAllRestViewModel$editSleepRest$2 sleepAllRestViewModel$editSleepRest$2 = new SleepAllRestViewModel$editSleepRest$2(this, null);
        sleepAllRestViewModel$editSleepRest$1.L$0 = SpillingKt.nullOutSpilledVariable(sleepRest2);
        sleepAllRestViewModel$editSleepRest$1.L$1 = null;
        sleepAllRestViewModel$editSleepRest$1.label = 2;
        Object objB0 = sleepAllRestViewModel.B0((Integer) objA, sleepAllRestViewModel$editSleepRest$2, sleepAllRestViewModel$editSleepRest$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    @NotNull
    public final SleepSettingBean.SleepRest P0() {
        SleepSettingBean.SleepRest sleepRest = new SleepSettingBean.SleepRest();
        sleepRest.setName(w0h.k(R$string.settings_habits_index, q0().U().f().size() + 1));
        sleepRest.setWakeUpTime(R0(7, 0));
        sleepRest.setBedTime(R0(23, 0));
        sleepRest.setUserDefinedDate(31);
        return sleepRest;
    }

    @NotNull
    public final LiveData<SleepSettingBean.SleepRest> Q0() {
        return this.sleepRestAddLiveData;
    }

    public final int R0(int hour, int minute) {
        return pcj.i(hour, minute);
    }

    public final String S0(int intDay) {
        switch (intDay) {
            case 1:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_monday);
            case 2:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_tuesday);
            case 3:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_wednesday);
            case 4:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_thursday);
            case 5:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_friday);
            case 6:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_saturday);
            case 7:
                return w0h.j(com.heytap.health.base.R$string.lib_base_date_sunday);
            default:
                return "";
        }
    }

    public final SleepHabit T0() {
        List<SleepSettingBean.SleepRest> listF = q0().U().f();
        if (listF.isEmpty()) {
            f2b.o(getTAG(), "load sleepHabit -> sleepRests is empty");
            O(R$drawable.settings_empty_rest_icon, R$string.device_settings_empty_rest_tips);
        }
        f2b.o(getTAG(), "load sleepHabit -> sleepRests:" + listF.size() + " ->" + listF + " ");
        Intrinsics.checkNotNull(listF);
        return new SleepHabit(false, listF);
    }

    public final void U0(@NotNull final SleepSettingBean.SleepRest restItem, final boolean selected) {
        Intrinsics.checkNotNullParameter(restItem, "restItem");
        Z(new Function1() { // from class: com.oplus.aiunit.vision.uti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestViewModel.V0(selected, restItem, (SleepHabit) obj);
            }
        });
    }

    public final void W0(final boolean editMode) {
        Z(new Function1() { // from class: com.oplus.aiunit.vision.tti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestViewModel.X0(editMode, (SleepHabit) obj);
            }
        });
    }

    public final String Y0(List<Integer> restCountMoreThan5Days) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = restCountMoreThan5Days.iterator();
        while (it.hasNext()) {
            sb.append(S0(((Number) it.next()).intValue()) + " ");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void Z0() {
        Z(new Function1() { // from class: com.oplus.aiunit.vision.sti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAllRestViewModel.a1((SleepHabit) obj);
            }
        });
    }
}
