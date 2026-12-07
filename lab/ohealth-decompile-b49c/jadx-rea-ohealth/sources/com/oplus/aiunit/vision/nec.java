package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.es5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u00012\u00020\u0002JB\u0010\f\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0011¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nec;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/pwc;", "", "Lcom/oplus/aiunit/vision/uec;", "", "isAddDivider", "Lkotlin/Function1;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "S3", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;)V", "N3", "()Ljava/util/List;", "H1", "()Z", "m0", "e", "C1", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreSettingItemAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreSettingItemAbility.kt\ncom/heytap/health/settings/watch/moresettings/ability/MoreSettingItemAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,209:1\n38#2,5:210\n31#2,5:215\n31#2,5:220\n38#2,5:225\n38#2,5:230\n31#2,5:235\n*S KotlinDebug\n*F\n+ 1 MoreSettingItemAbility.kt\ncom/heytap/health/settings/watch/moresettings/ability/MoreSettingItemAbility\n*L\n22#1:210,5\n161#1:215,5\n168#1:220,5\n175#1:225,5\n182#1:230,5\n191#1:235,5\n*E\n"})
/* loaded from: classes11.dex */
public interface nec extends em0, pwc {
    static Unit C4(Context context, nec necVar, uv5 uv5Var, List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        if (xim.y() && (!nf8.b(context) || nf8.c(context))) {
            applyItemGroup.add(28);
        }
        applyItemGroup.add(5);
        if (necVar.m0()) {
            applyItemGroup.add(49);
        }
        if (!uv5Var.N7() || !uv5Var.C8(es5.BaseDevice.a.b.c)) {
            applyItemGroup.add(30);
        } else if (!ml0.s()) {
            applyItemGroup.add(37);
        }
        applyItemGroup.add(32);
        if (necVar.C0() > 0 && Build.VERSION.SDK_INT >= 36) {
            applyItemGroup.add(44);
        }
        UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
        if (da3.a(deviceInfo != null ? deviceInfo.getMac() : null).W3()) {
            applyItemGroup.add(48);
        }
        if (necVar.e()) {
            applyItemGroup.add(47);
        }
        if (necVar.C1()) {
            applyItemGroup.add(37);
        }
        return Unit.INSTANCE;
    }

    static Unit G0(List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        applyItemGroup.add(12);
        return Unit.INSTANCE;
    }

    static Unit G5(uv5 uv5Var, List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        applyItemGroup.add(8);
        if (uv5Var.M8()) {
            applyItemGroup.add(43);
        }
        applyItemGroup.add(9);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void H(nec necVar, List list, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyItemGroup");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        necVar.S3(list, z, function1);
    }

    static Unit N1(Context context, uv5 uv5Var, List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        if (xim.y() && (!nf8.b(context) || nf8.c(context))) {
            applyItemGroup.add(28);
        }
        if (uv5Var.f9(46)) {
            applyItemGroup.add(5);
        }
        return Unit.INSTANCE;
    }

    static Unit S1(List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        applyItemGroup.add(0);
        return Unit.INSTANCE;
    }

    static Unit S4(Context context, nec necVar, uv5 uv5Var, List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        if (xim.y() && (!nf8.b(context) || nf8.c(context))) {
            applyItemGroup.add(28);
        }
        if (necVar.H1()) {
            applyItemGroup.add(42);
        }
        applyItemGroup.add(32);
        if (necVar.C0() > 0 && Build.VERSION.SDK_INT >= 36) {
            applyItemGroup.add(44);
        }
        UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
        if (da3.a(deviceInfo != null ? deviceInfo.getMac() : null).W3()) {
            applyItemGroup.add(48);
        }
        applyItemGroup.add(38);
        applyItemGroup.add(41);
        applyItemGroup.add(35);
        applyItemGroup.add(39);
        applyItemGroup.add(40);
        return Unit.INSTANCE;
    }

    static Unit X(Context context, List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        if (!ml0.p() || xim.u(context)) {
            applyItemGroup.add(33);
        }
        applyItemGroup.add(37);
        return Unit.INSTANCE;
    }

    static Unit f2(List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        applyItemGroup.add(15);
        return Unit.INSTANCE;
    }

    static Unit n2(List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        applyItemGroup.add(46);
        return Unit.INSTANCE;
    }

    static Unit s0(List applyItemGroup) {
        Intrinsics.checkNotNullParameter(applyItemGroup, "$this$applyItemGroup");
        applyItemGroup.add(30);
        applyItemGroup.add(32);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean C1() {
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean H1() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.P7() && deviceModel.C8(es5.BaseDevice.b.C0528d.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default List<MoresettingBean> N3() {
        final nec necVar;
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        final uv5 uv5Var = (uv5) this;
        ArrayList arrayList = new ArrayList();
        final Context contextA = jf8.a();
        if (xim.C() || xim.E()) {
            necVar = this;
        } else {
            necVar = this;
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.dec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.G0((List) obj);
                }
            }, 1, null);
        }
        if (uv5Var.F7()) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.eec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.s0((List) obj);
                }
            }, 1, null);
        } else if (uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.f.c)) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.fec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.C4(contextA, necVar, uv5Var, (List) obj);
                }
            }, 1, null);
        } else if (uv5Var.S5()) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.gec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.S4(contextA, necVar, uv5Var, (List) obj);
                }
            }, 1, null);
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.hec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.X(contextA, (List) obj);
                }
            }, 1, null);
        } else if (uv5Var.R7()) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.iec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.N1(contextA, uv5Var, (List) obj);
                }
            }, 1, null);
        } else if (uv5Var.J7() || uv5Var.getRealMe()) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.jec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.f2((List) obj);
                }
            }, 1, null);
        }
        if (arrayList.isEmpty()) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.kec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.S1((List) obj);
                }
            }, 1, null);
        } else if (!((MoresettingBean) arrayList.get(0)).a().isEmpty()) {
            ((MoresettingBean) arrayList.get(0)).a().add(0, 0);
        }
        necVar.S3(arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.lec
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return nec.G5(uv5Var, (List) obj);
            }
        });
        if (ml0.n()) {
            H(necVar, arrayList, false, new Function1() { // from class: com.oplus.aiunit.vision.mec
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nec.n2((List) obj);
                }
            }, 1, null);
        }
        return arrayList;
    }

    default void S3(List<MoresettingBean> list, boolean z, Function1<? super List<Integer>, Unit> function1) {
        ArrayList arrayList = new ArrayList();
        function1.invoke(arrayList);
        list.add(new MoresettingBean(z, arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.pwc
    default boolean e() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.e8() && uv5Var.f9(FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE)) || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean m0() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
