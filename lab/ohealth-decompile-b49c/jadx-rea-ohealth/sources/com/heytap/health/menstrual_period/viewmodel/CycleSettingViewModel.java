package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.viewhelper.MenstrualDialogHelper;
import com.heytap.health.menstrual_period.viewmodel.CycleSettingViewModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.r0c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b-\u0010\u0011R!\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010\u0011R!\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b3\u0010\u0011R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0019058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleSettingViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "u", "", "days", "K", "(I)V", "M", "", "time", "L", "(J)V", "Landroidx/lifecycle/MutableLiveData;", "y", "()Landroidx/lifecycle/MutableLiveData;", UserInfo.SEX_FEMALE, "D", "S", "Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;", "B", "()Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;", "P", "", "t", "()Z", "value", "v", "(Ljava/lang/Long;)Z", "Q", UserInfo.SEX_OTHER, "Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "cycleNetRepository", "", "j", "H", "()Ljava/lang/String;", "ssoid", "k", "z", "cycleDefaultDaysLiveData", CmcdData.STREAM_TYPE_LIVE, "G", "periodDefaultDaysLiveData", CmcdData.OBJECT_TYPE_MANIFEST, ExifInterface.LONGITUDE_EAST, "latestDaysLiveData", "Landroidx/compose/runtime/MutableState;", "n", "Landroidx/compose/runtime/MutableState;", "C", "()Landroidx/compose/runtime/MutableState;", "enableState", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ValueType", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleSettingViewModel extends ViewModel {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleNetRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleSettingViewModel.x();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy ssoid = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleSettingViewModel.R();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDefaultDaysLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.il4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleSettingViewModel.w();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy periodDefaultDaysLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleSettingViewModel.N();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy latestDaysLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kl4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleSettingViewModel.I();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> enableState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleSettingViewModel$ValueType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FORGET", "UNSET", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ValueType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ValueType[] $VALUES;
        public static final ValueType FORGET = new ValueType("FORGET", 0, -1);
        public static final ValueType UNSET = new ValueType("UNSET", 1, -2);
        private final int value;

        private static final /* synthetic */ ValueType[] $values() {
            return new ValueType[]{FORGET, UNSET};
        }

        static {
            ValueType[] valueTypeArr$values = $values();
            $VALUES = valueTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(valueTypeArr$values);
        }

        private ValueType(String str, int i, int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries<ValueType> getEntries() {
            return $ENTRIES;
        }

        public static ValueType valueOf(String str) {
            return (ValueType) Enum.valueOf(ValueType.class, str);
        }

        public static ValueType[] values() {
            return (ValueType[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    private final String H() {
        Object value = this.ssoid.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public static final MutableLiveData I() {
        return new MutableLiveData(Long.valueOf(fl4.INSTANCE.i()));
    }

    public static final MutableLiveData N() {
        return new MutableLiveData(Integer.valueOf(fl4.INSTANCE.k()));
    }

    public static final String R() {
        return bm.a().getSsoid();
    }

    public static final MutableLiveData w() {
        return new MutableLiveData(Integer.valueOf(fl4.INSTANCE.h()));
    }

    public static final CycleNetRepository x() {
        return new CycleNetRepository();
    }

    public final CycleNetRepository A() {
        return (CycleNetRepository) this.cycleNetRepository.getValue();
    }

    @NotNull
    public final MenstrualDialogHelper.DialogType B() {
        MenstrualDialogHelper menstrualDialogHelper = new MenstrualDialogHelper();
        Integer value = G().getValue();
        Intrinsics.checkNotNull(value);
        int iIntValue = value.intValue();
        Integer value2 = z().getValue();
        Intrinsics.checkNotNull(value2);
        return menstrualDialogHelper.j(iIntValue, value2.intValue());
    }

    @NotNull
    public final MutableState<Boolean> C() {
        return this.enableState;
    }

    @NotNull
    public final MutableLiveData<Long> D() {
        return E();
    }

    public final MutableLiveData<Long> E() {
        return (MutableLiveData) this.latestDaysLiveData.getValue();
    }

    @NotNull
    public final MutableLiveData<Integer> F() {
        return G();
    }

    public final MutableLiveData<Integer> G() {
        return (MutableLiveData) this.periodDefaultDaysLiveData.getValue();
    }

    public final void K(int days) {
        z().setValue(Integer.valueOf(days));
    }

    public final void L(long time) {
        E().setValue(Long.valueOf(time));
    }

    public final void M(int days) {
        G().setValue(Integer.valueOf(days));
    }

    public final void O() {
        fl4.Companion companion = fl4.INSTANCE;
        if (companion.k() < 0) {
            r0c.o0(5, H());
        }
        if (companion.h() < 0) {
            r0c.Y(28, H());
        }
    }

    public final void P() {
        f2b.o("CycleSettingViewModel", "saveSettingValue,period:" + G().getValue() + ", cycle:" + z().getValue() + "， lastDay:" + E().getValue());
        if (v(G().getValue() != null ? Long.valueOf(r0.intValue()) : null)) {
            Integer value = G().getValue();
            Intrinsics.checkNotNull(value);
            r0c.o0(value.intValue(), H());
        }
        if (v(z().getValue() != null ? Long.valueOf(r0.intValue()) : null)) {
            Integer value2 = z().getValue();
            Intrinsics.checkNotNull(value2);
            r0c.Y(value2.intValue(), H());
        }
        if (v(E().getValue())) {
            Long value3 = E().getValue();
            Intrinsics.checkNotNull(value3);
            r0c.b0(value3.longValue(), H());
        }
        if (t()) {
            r0c.q0(System.currentTimeMillis(), H());
        }
    }

    public final void Q() {
        boolean z;
        f2b.o("CycleSettingViewModel", "setModifiedTime");
        Integer value = G().getValue();
        fl4.Companion companion = fl4.INSTANCE;
        int iK = companion.k();
        boolean z2 = true;
        if (value != null && value.intValue() == iK) {
            z = false;
        } else {
            Integer value2 = G().getValue();
            Intrinsics.checkNotNull(value2);
            r0c.o0(value2.intValue(), H());
            z = true;
        }
        Integer value3 = z().getValue();
        int iH = companion.h();
        if (value3 == null || value3.intValue() != iH) {
            Integer value4 = z().getValue();
            Intrinsics.checkNotNull(value4);
            r0c.Y(value4.intValue(), H());
            z = true;
        }
        Long value5 = E().getValue();
        long jI = companion.i();
        if (value5 != null && value5.longValue() == jI) {
            z2 = z;
        } else {
            Long value6 = E().getValue();
            Intrinsics.checkNotNull(value6);
            r0c.b0(value6.longValue(), H());
        }
        if (z2) {
            f2b.o("CycleSettingViewModel", "setModifiedTime setting has changed:" + System.currentTimeMillis());
            new CycleDeviceApi().g0();
            r0c.q0(System.currentTimeMillis(), H());
        }
    }

    public final void S() {
        f2b.o("CycleSettingViewModel", "uploadAllValues");
        Q();
        O();
        fl4.Companion companion = fl4.INSTANCE;
        companion.d();
        A().p(companion.q());
    }

    public final boolean t() {
        f2b.o("CycleSettingViewModel", "checkIfHasFinishAllMsg period:" + G().getValue() + ",cycle:" + z().getValue() + ", lastDay:" + E().getValue());
        if (!v(G().getValue() != null ? Long.valueOf(r0.intValue()) : null)) {
            return false;
        }
        Integer value = z().getValue();
        return v(value != null ? Long.valueOf((long) value.intValue()) : null) && v(E().getValue());
    }

    public final void u() {
        this.enableState.setValue(Boolean.valueOf(t()));
        f2b.o("CycleSettingViewModel", "checkIfModified:" + this.enableState.getValue());
    }

    public final boolean v(Long value) {
        return value == null || value.longValue() != ((long) ValueType.UNSET.getValue());
    }

    @NotNull
    public final MutableLiveData<Integer> y() {
        return z();
    }

    public final MutableLiveData<Integer> z() {
        return (MutableLiveData) this.cycleDefaultDaysLiveData.getValue();
    }
}
