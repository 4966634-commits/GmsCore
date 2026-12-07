package com.heytap.health.watchpair.ability;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.Params;
import com.heytap.health.deviceota.R$string;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$raw;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.oversea.ui.SetSyncActivity;
import com.heytap.health.watchpair.setting.wearos.sync.WearosSyncActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.c7e;
import com.oplus.aiunit.vision.em0;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.fm0;
import com.oplus.aiunit.vision.hkb;
import com.oplus.aiunit.vision.j3b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lua;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchpair/ability/OobeAbility;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "b", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface OobeAbility {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR7\u0010\u0010\u001a\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watchpair/ability/OobeAbility$Companion;", "", "<init>", "()V", "Lcom/heytap/health/devicemanager/deviceability/DeviceModel;", "deviceModel", "", "e", "(Lcom/heytap/health/devicemanager/deviceability/DeviceModel;)Z", "", "Lkotlin/Function1;", "Ljava/lang/Class;", "b", "Lkotlin/Lazy;", "d", "()Ljava/util/Map;", "deviceSyncClass", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Lazy<Map<Function1<DeviceModel, Boolean>, Class<?>>> deviceSyncClass = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.djd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OobeAbility.Companion.c();
            }
        });

        public static final Map c() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(OobeAbility$Companion$deviceSyncClass$2$1$1.INSTANCE, WearosSyncActivity.class);
            linkedHashMap.put(new OobeAbility$Companion$deviceSyncClass$2$1$2(a), SetSyncActivity.class);
            return linkedHashMap;
        }

        @NotNull
        public final Map<Function1<DeviceModel, Boolean>, Class<?>> d() {
            return deviceSyncClass.getValue();
        }

        public final boolean e(DeviceModel deviceModel) {
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchpair/ability/OobeAbility$a;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/heytap/health/watchpair/ability/OobeAbility$b;", "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "z1", "I5", "", "w0", "()Ljava/lang/String;", "F0", "y0", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOobeAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeAbility.kt\ncom/heytap/health/watchpair/ability/OobeAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,720:1\n38#2,5:721\n38#2,5:726\n38#2,5:731\n38#2,5:736\n38#2,5:741\n38#2,5:746\n*S KotlinDebug\n*F\n+ 1 OobeAbility.kt\ncom/heytap/health/watchpair/ability/OobeAbility$Info\n*L\n574#1:721,5\n589#1:726,5\n598#1:731,5\n626#1:736,5\n657#1:741,5\n711#1:746,5\n*E\n"})
    public interface a extends em0, b {
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String F0() {
            if (this instanceof uv5) {
                uv5 uv5Var = (uv5) this;
                return "file:///android_asset/local_statement/watch_privacy_policy/" + (uv5Var.u8() ? uv5Var.t8() ? uv5Var.f9(200) ? "local_oversea_policy_eu_en_wuyi_wearos6.html" : uv5Var.f9(110) ? "local_oversea_policy_eu_en_wuyi_ota2.html" : uv5Var.f9(85) ? "local_oversea_policy_eu_en_wuyi_ota1.html" : "local_oversea_policy_eu_en_wuyi.html" : uv5Var.c8() ? uv5Var.f9(200) ? "local_oversea_policy_eu_en_bagel_wearos6.html" : "local_oversea_policy_eu_en_bagel.html" : uv5Var.f9(200) ? "local_oversea_policy_eu_en_emei_wearos6.html" : uv5Var.f9(110) ? "local_oversea_policy_eu_en_emei_ota2.html" : uv5Var.f9(85) ? "local_oversea_policy_eu_en_emei_ota1.html" : "local_oversea_policy_eu_en_emei.html" : uv5Var.o8() ? uv5Var.n8() ? "local_oversea_policy_eu_en_starriver.html" : "local_oversea_policy_eu_en_chilie.html" : (uv5Var.K7() || uv5Var.J7()) ? "local_privacy_policy_ap_en_op.html" : nl0.b(jf8.a()) == RegionUtils.AccountRegion.EU ? "local_oversea_policy_eu_en.html" : "local_oversea_policy_en.html");
            }
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean I5() {
            RegionUtils.AccountRegion accountRegionB;
            if (!(this instanceof uv5)) {
                throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
            }
            uv5 uv5Var = (uv5) this;
            if (!uv5Var.a0()) {
                return false;
            }
            if (uv5Var.u8()) {
                return (uv5Var.c8() || uv5Var.f9(85)) ? false : true;
            }
            if (uv5Var.S5()) {
                return false;
            }
            return uv5Var.R7() || (accountRegionB = nl0.b(jf8.a())) == RegionUtils.AccountRegion.SG || accountRegionB == RegionUtils.AccountRegion.IN;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean h() {
            if (!(this instanceof uv5)) {
                throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
            }
            uv5 uv5Var = (uv5) this;
            if (!uv5Var.P7() || !uv5Var.C8(es5.BaseDevice.b.c.c)) {
                return false;
            }
            if (uv5Var.u8() || uv5Var.c8()) {
                return uv5Var.f9(110);
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String w0() {
            if (!(this instanceof uv5)) {
                throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
            }
            uv5 uv5Var = (uv5) this;
            boolean z = nl0.b(jf8.a()) == RegionUtils.AccountRegion.EU;
            if (uv5Var.J7() || uv5Var.K7()) {
                return "file:///android_asset/local_statement_en/local_user_agreement_ap_en_op.html";
            }
            if (uv5Var.F7()) {
                return "file:///android_asset/local_statement_en/local_oversea_agreement_band.html";
            }
            return "file:///android_asset/local_statement/watch_user_agreenment/" + ((uv5Var.t8() || uv5Var.n8()) ? uv5Var.f9(200) ? "local_oversea_agreement_en_wuyi_wearos6.html" : "local_oversea_agreement_en_wuyi.html" : (uv5Var.h8() || uv5Var.d8()) ? "local_oversea_agreement_en_emei.html" : z ? "local_oversea_agreement_eu_en.html" : "local_oversea_agreement_en.html");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String y0() {
            if (this instanceof uv5) {
                uv5 uv5Var = (uv5) this;
                String string = (uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.b.c)) ? jf8.a().getString(R$string.device_ota_auto_install_tip2) : "";
                Intrinsics.checkNotNullExpressionValue(string, "applyInfo(...)");
                return string;
            }
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean z1() {
            if (this instanceof uv5) {
                uv5 uv5Var = (uv5) this;
                return (uv5Var.e8() && uv5Var.f9(FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE)) || uv5Var.D8(es5.BaseDevice.a.c.c);
            }
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\"H\u0016¢\u0006\u0004\b(\u0010$J\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\"2\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0011J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\u0011J+\u00100\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u001cJ\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u001cJ\u000f\u00104\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u001cJ\u001f\u00107\u001a\u0012\u0012\u0004\u0012\u00020\u001f05j\b\u0012\u0004\u0012\u00020\u001f`6H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001fH\u0016¢\u0006\u0004\b9\u0010!J\u000f\u0010:\u001a\u00020\u001fH\u0016¢\u0006\u0004\b:\u0010!J\u000f\u0010;\u001a\u00020\u001fH\u0016¢\u0006\u0004\b;\u0010!¨\u0006<À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchpair/ability/OobeAbility$b;", "Lcom/oplus/aiunit/vision/fm0;", "", "r6", "()I", "Ljava/lang/Class;", "", "A4", "()Ljava/lang/Class;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "", "callUpdateId", "o5", "(Lcom/heytap/health/watchpair/view/WatchView;Z)Z", "", "m4", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "C3", "k3", "M1", "(Lcom/heytap/health/watchpair/view/WatchView;)Z", "I2", "M3", "Lcom/heytap/health/devicemanager/processor/bean/Params;", "X2", "()Lcom/heytap/health/devicemanager/processor/bean/Params;", "h6", "()Z", "v3", "i1", "", "o4", "()Ljava/lang/String;", "", "K5", "()[Ljava/lang/Integer;", "", "R3", "()Ljava/util/List;", "C5", "wearosNotify", "r5", "(Z)[Ljava/lang/Integer;", Node.I_TAG, "n0", "imageUrl", "setBlackFace", "O5", "(Lcom/heytap/health/watchpair/view/WatchView;Ljava/lang/String;Z)V", "t4", "I1", "E3", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "o2", "()Ljava/util/ArrayList;", "Q2", "i3", "U5", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOobeAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeAbility.kt\ncom/heytap/health/watchpair/ability/OobeAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,720:1\n31#2,5:721\n31#2,5:726\n31#2,5:731\n31#2,5:736\n31#2,5:741\n31#2,5:746\n31#2,5:751\n31#2,5:756\n31#2,5:761\n31#2,5:766\n31#2,5:771\n31#2,5:776\n31#2,5:781\n31#2,5:786\n31#2,5:791\n31#2,5:796\n31#2,5:801\n31#2,5:806\n31#2,5:811\n31#2,5:816\n31#2,5:821\n31#2,5:826\n31#2,5:831\n31#2,5:836\n31#2,5:841\n31#2,5:846\n31#2,5:851\n31#2,5:856\n31#2,5:861\n*S KotlinDebug\n*F\n+ 1 OobeAbility.kt\ncom/heytap/health/watchpair/ability/OobeAbility$Model\n*L\n70#1:721,5\n87#1:726,5\n100#1:731,5\n112#1:736,5\n120#1:741,5\n135#1:746,5\n189#1:751,5\n244#1:756,5\n300#1:761,5\n311#1:766,5\n336#1:771,5\n344#1:776,5\n355#1:781,5\n363#1:786,5\n371#1:791,5\n381#1:796,5\n405#1:801,5\n418#1:806,5\n435#1:811,5\n456#1:816,5\n474#1:821,5\n495#1:826,5\n510#1:831,5\n514#1:836,5\n518#1:841,5\n522#1:846,5\n531#1:851,5\n543#1:856,5\n555#1:861,5\n*E\n"})
    public interface b extends fm0 {
        static /* synthetic */ boolean c4(b bVar, WatchView watchView, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkDefaultIdIsNull");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return bVar.o5(watchView, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default Class<? extends Object> A4() {
            Class<? extends Object> cls;
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            Iterator<Map.Entry<Function1<DeviceModel, Boolean>, Class<?>>> it = OobeAbility.INSTANCE.d().entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    cls = null;
                    break;
                }
                Map.Entry<Function1<DeviceModel, Boolean>, Class<?>> next = it.next();
                if (next.getKey().invoke(deviceModel).booleanValue()) {
                    cls = (Class) next.getValue();
                    break;
                }
            }
            return cls == null ? SetSyncActivity.class : cls;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void C3(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (c4(this, watchView, false, 2, null)) {
                return;
            }
            if (deviceModel.i8()) {
                watchView.y(new c7e(R$raw.flyer_pair_pin, true, "pin"));
                watchView.H();
            } else if (deviceModel.S5() || deviceModel.D8(es5.BaseDevice.a.b.c)) {
                watchView.y(new c7e(R$raw.wuyiemei_pair_pin, true, "pin"));
                watchView.H();
            } else if (deviceModel.M()) {
                watchView.getFaceView().setImageResource(R$drawable.oobe_iwatch_pin);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default Integer[] C5() {
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            Integer[] numArr = new Integer[2];
            if (v3()) {
                numArr[0] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_notify_title_second);
                numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_notify_tip_second_v1);
                return numArr;
            }
            numArr[0] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_notify_title);
            numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_notify_tip);
            return numArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean E3() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c);
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean I1() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).P7() || E3();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean I2(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (!c4(this, watchView, false, 2, null)) {
                if (deviceModel.P7()) {
                    int i = deviceModel.R7() ? R$raw.w1_oobe_pair_success : deviceModel.S5() ? R$raw.wuyiemei_pair_success : 0;
                    if (i != 0) {
                        watchView.y(new c7e(i, false, "success"));
                        watchView.H();
                        return true;
                    }
                } else {
                    if (deviceModel.j8()) {
                        watchView.getFaceView().setImageResource(R$drawable.oobe_pair_band2_pairing);
                        return false;
                    }
                    if (deviceModel.I7()) {
                        watchView.getFaceView().setImageResource(R$drawable.oobe_pair_heisenberg_pairing);
                        return false;
                    }
                    if (deviceModel.i8()) {
                        watchView.y(new c7e(R$raw.flyer_pair_ing, false, "success"));
                        watchView.H();
                        return true;
                    }
                    if (deviceModel.D8(es5.BaseDevice.a.b.c)) {
                        watchView.y(new c7e(R$raw.wuyiemei_pair_success, false, "success"));
                        watchView.H();
                        return true;
                    }
                    if (deviceModel.J7()) {
                        watchView.y(new c7e(R$raw.rs_pair_success, false, "success"));
                        watchView.H();
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default Integer[] K5() {
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            Integer[] numArr = new Integer[2];
            if (v3()) {
                numArr[0] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_title_second);
                numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_tip_second);
                return numArr;
            }
            if (deviceModel.P7()) {
                numArr[0] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_title_watch);
            } else {
                numArr[0] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_title);
            }
            if (deviceModel.P7()) {
                numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_tip);
                return numArr;
            }
            if (deviceModel.D8(es5.BaseDevice.a.b.c)) {
                numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_tip_columbus);
                return numArr;
            }
            numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_permission_tip_band);
            return numArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean M1(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (!c4(this, watchView, false, 2, null)) {
                if (deviceModel.P7()) {
                    int i = deviceModel.R7() ? R$raw.w1_oobe_pair_fail : deviceModel.S5() ? R$raw.wuyiemei_pair_fail : 0;
                    if (i != 0) {
                        watchView.y(new c7e(i, false, "fail"));
                        watchView.H();
                        return true;
                    }
                } else {
                    if (deviceModel.j8()) {
                        watchView.getFaceView().setImageResource(R$drawable.oobe_pair_band2_pairing);
                        return false;
                    }
                    if (deviceModel.I7()) {
                        watchView.getFaceView().setImageResource(R$drawable.oobe_pair_heisenberg_pairing);
                        return false;
                    }
                    if (deviceModel.D8(es5.BaseDevice.a.b.c)) {
                        watchView.y(new c7e(R$raw.wuyiemei_pair_fail, false, "fail"));
                        watchView.H();
                        return true;
                    }
                    if (deviceModel.J7()) {
                        watchView.y(new c7e(R$raw.rs_pair_fail, false, "fail"));
                        watchView.H();
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void M3(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (c4(this, watchView, false, 2, null)) {
                return;
            }
            if (deviceModel.S5()) {
                watchView.getFaceView().setImageResource(R$drawable.wuyiemei_hand);
            } else {
                watchView.D();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void O5(@NotNull WatchView watchView, @Nullable String imageUrl, boolean setBlackFace) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            watchView.getShellView().setImageResource(r6());
            if (setBlackFace) {
                watchView.D();
            }
            if (o5(watchView, false)) {
                return;
            }
            m3a.j(watchView.getContext(), imageUrl, watchView.getShellView(), null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String Q2() {
            if (this instanceof DeviceModel) {
                return "operation-and-risk-tips/index.html?brand=" + (((DeviceModel) this).f1() ? "oppo" : "oneplus");
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void R1(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (c4(this, watchView, false, 2, null)) {
                return;
            }
            if (deviceModel.S5() || deviceModel.D8(es5.BaseDevice.a.b.c)) {
                watchView.y(new c7e(R$raw.wuyiemei_sync_ing, true, "applySyncing"));
                watchView.H();
            } else if (deviceModel.J7()) {
                watchView.B();
                watchView.D();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default List<String> R3() {
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.READ_PHONE_STATE");
            arrayList.add("android.permission.READ_CALL_LOG");
            arrayList.add("android.permission.READ_CONTACTS");
            if (!deviceModel.G7() && !deviceModel.S5()) {
                arrayList.add("android.permission.CALL_PHONE");
                arrayList.add("android.permission.SEND_SMS");
            }
            arrayList.add("android.permission.ANSWER_PHONE_CALLS");
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String U5() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return "file:///android_asset/local_statement/open_license/" + (deviceModel.i8() ? "flyer_open_license.txt" : deviceModel.e8() ? "columbus_open_license.txt" : "");
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default Params X2() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return deviceModel.i8() ? new Params(130.0f, 150.0f, 25.0f) : (deviceModel.S5() || deviceModel.e8()) ? new Params(133.0f, 133.0f, 0.0f, 4, null) : deviceModel.F7() ? new Params(50.7f, 118.0f, 0.0f, 4, null) : deviceModel.R7() ? new Params(135.0f, 161.0f, 0.0f, 4, null) : deviceModel.I7() ? new Params(85.333f, 134.0f, 0.0f, 4, null) : deviceModel.j8() ? new Params(94.0f, 152.77777f, 0.0f, 4, null) : deviceModel.M7() ? new Params(152.0f, 152.0f, 0.0f, 4, null) : deviceModel.getWatch4() ? new Params(126.67f, 166.0f, 0.0f, 4, null) : deviceModel.M() ? new Params(108.0f, 144.0f, 0.0f, 4, null) : new Params(133.0f, 133.0f, 0.0f, 4, null);
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean h6() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c) && !v3();
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean i1() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                if (deviceModel.S5()) {
                    return true;
                }
                return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c);
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String i3() {
            if (this instanceof DeviceModel) {
                return "file:///android_asset/local_statement/open_source/" + (((DeviceModel) this).I7() ? "local_oversea_heisenberg_open_source.txt" : "local_oversea_ban2_open_source_eu.txt");
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void k3(@NotNull WatchView watchView) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (c4(this, watchView, false, 2, null)) {
                return;
            }
            if (deviceModel.P7()) {
                if (deviceModel.R7()) {
                    i = R$raw.w1_oobe_pair_start;
                    i2 = R$raw.w1_oobe_pair_paring;
                } else if (deviceModel.S5()) {
                    i = R$raw.wuyiemei_pair_start;
                    i2 = R$raw.wuyiemei_pair_ing;
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (i != 0) {
                    watchView.y(new c7e(i, false, TtmlNode.START));
                    watchView.y(new c7e(i2, true, "pairing"));
                    watchView.H();
                    return;
                }
                return;
            }
            if (deviceModel.j8()) {
                watchView.getFaceView().setImageResource(R$drawable.oobe_pair_band2_pairing);
                return;
            }
            if (deviceModel.I7()) {
                watchView.getFaceView().setImageResource(R$drawable.oobe_pair_heisenberg_pairing);
                return;
            }
            if (deviceModel.i8()) {
                watchView.y(new c7e(R$raw.flyer_pair_ing, true, "pairing"));
                watchView.H();
            } else if (deviceModel.D8(es5.BaseDevice.a.b.c)) {
                watchView.y(new c7e(R$raw.wuyiemei_pair_start, false, TtmlNode.START));
                watchView.y(new c7e(R$raw.wuyiemei_pair_ing, true, "pairing"));
                watchView.H();
            } else if (deviceModel.J7()) {
                watchView.y(new c7e(R$raw.rs_pair_start, true, TtmlNode.START));
                watchView.H();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void m4(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (this instanceof DeviceModel) {
                if (c4(this, watchView, false, 2, null)) {
                    return;
                }
                watchView.B();
                watchView.D();
                return;
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default void n0(@NotNull WatchView watchView) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            if (c4(this, watchView, false, 2, null)) {
                return;
            }
            if (deviceModel.Q7()) {
                watchView.getFaceView().setImageResource(R$drawable.device_pair_rx_default_face);
                return;
            }
            if (deviceModel.I7()) {
                watchView.getFaceView().setImageResource(R$drawable.device_pair_hsb_default_face);
                return;
            }
            if (deviceModel.j8()) {
                watchView.getFaceView().setImageResource(R$drawable.device_pair_wf_default_face);
                return;
            }
            if (deviceModel.e8()) {
                watchView.getFaceView().setImageResource(R$drawable.device_pair_columbus_oobe_user_select);
            } else if (deviceModel.i8()) {
                watchView.getFaceView().setImageResource(R$drawable.device_pair_flyer_oobe_user_select);
            } else {
                watchView.B();
                watchView.D();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default ArrayList<String> o2() {
            if (this instanceof DeviceModel) {
                ArrayList<String> arrayList = new ArrayList<>();
                if (E3()) {
                    arrayList.add("android.permission.READ_CALENDAR");
                    arrayList.add("android.permission.WRITE_CALENDAR");
                }
                return arrayList;
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default String o4() {
            if (this instanceof DeviceModel) {
                return ((DeviceModel) this).u8() ? "file:///android_asset/local_statement/watch_experience_plan/local_overseas_plan_wuyiemei.html" : "";
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean o5(@NotNull WatchView watchView, boolean callUpdateId) {
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            String strG = DeviceIdManager.a.g(watchView.getDeviceMac(), watchView.getDeviceModel());
            if (strG == null || strG.length() == 0) {
                return true;
            }
            if (!callUpdateId) {
                return false;
            }
            watchView.I();
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        default Integer[] r5(boolean wearosNotify) {
            int i;
            if (!(this instanceof DeviceModel)) {
                throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
            }
            DeviceModel deviceModel = (DeviceModel) this;
            Integer[] numArr = new Integer[2];
            if (wearosNotify) {
                numArr[0] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_wearos_notify_title);
                numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_wearos_notify_tip);
                return numArr;
            }
            hkb hkbVarO7 = deviceModel.o7();
            if (Intrinsics.areEqual(hkbVarO7, lua.a)) {
                i = com.heytap.health.watchpair.R$string.oobe_wearosdevice_oplus_notify_title;
            } else {
                if (!Intrinsics.areEqual(hkbVarO7, j3b.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                i = com.heytap.health.watchpair.R$string.oobe_wearosdevice_oplus_notify_title_long;
            }
            numArr[0] = Integer.valueOf(i);
            numArr[1] = Integer.valueOf(com.heytap.health.watchpair.R$string.oobe_wearosdevice_oplus_notify_tip);
            return numArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default int r6() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                boolean zO = ml0.o(jf8.a());
                return deviceModel.F7() ? zO ? R$drawable.pocket_1band_night : R$drawable.pocket_1band : deviceModel.G7() ? zO ? R$drawable.pocket_band_night : R$drawable.pocket_band : deviceModel.M7() ? zO ? R$drawable.pocket_round_night : R$drawable.pocket_round : zO ? R$drawable.pocket_watch_night : R$drawable.pocket_watch;
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        /* JADX WARN: Multi-variable type inference failed */
        default boolean t4() {
            if (this instanceof DeviceModel) {
                DeviceModel deviceModel = (DeviceModel) this;
                return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c);
            }
            throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
        }

        default boolean v3() {
            return Intrinsics.areEqual(lo4.managerApi.m(), tq5.c.C0566c.d);
        }
    }
}
