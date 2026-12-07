package com.heytap.health.operation.ecg.datasource;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fr6;
import com.oplus.aiunit.vision.jq6;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.rq6;
import com.oplus.aiunit.vision.u1;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J#\u0010\u0019\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/operation/ecg/datasource/RegionRepository;", "", "<init>", "()V", "Lcom/heytap/health/operation/ecg/datasource/RegionRepository$RegionType;", "regionType", "Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;", "g", "(Lcom/heytap/health/operation/ecg/datasource/RegionRepository$RegionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lcom/heytap/health/operation/ecg/datasource/RegionRepository$RegionType;)Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;", "", "", "b", "(Lcom/heytap/health/operation/ecg/datasource/RegionRepository$RegionType;)[Ljava/lang/String;", "whiteRegion", "", "f", "(Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;Lcom/heytap/health/operation/ecg/datasource/RegionRepository$RegionType;)V", "", "e", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "oriRegion", "newRegion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;Lcom/heytap/health/operation/ecg/datasource/WhiteRegion;)Z", "RegionType", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionRepository.kt\ncom/heytap/health/operation/ecg/datasource/RegionRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
/* loaded from: classes10.dex */
public final class RegionRepository {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/operation/ecg/datasource/RegionRepository$RegionType;", "", "<init>", "(Ljava/lang/String;I)V", "WHITE_LIST", "NO_ACTIVATE_LIST", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RegionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RegionType[] $VALUES;
        public static final RegionType WHITE_LIST = new RegionType("WHITE_LIST", 0);
        public static final RegionType NO_ACTIVATE_LIST = new RegionType("NO_ACTIVATE_LIST", 1);

        private static final /* synthetic */ RegionType[] $values() {
            return new RegionType[]{WHITE_LIST, NO_ACTIVATE_LIST};
        }

        static {
            RegionType[] regionTypeArr$values = $values();
            $VALUES = regionTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(regionTypeArr$values);
        }

        private RegionType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<RegionType> getEntries() {
            return $ENTRIES;
        }

        public static RegionType valueOf(String str) {
            return (RegionType) Enum.valueOf(RegionType.class, str);
        }

        public static RegionType[] values() {
            return (RegionType[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionType.values().length];
            try {
                iArr[RegionType.WHITE_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionType.NO_ACTIVATE_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ WhiteRegion d(RegionRepository regionRepository, RegionType regionType, int i, Object obj) {
        if ((i & 1) != 0) {
            regionType = RegionType.WHITE_LIST;
        }
        return regionRepository.c(regionType);
    }

    public static /* synthetic */ Object h(RegionRepository regionRepository, RegionType regionType, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            regionType = RegionType.WHITE_LIST;
        }
        return regionRepository.g(regionType, continuation);
    }

    public final boolean a(WhiteRegion oriRegion, WhiteRegion newRegion) {
        return oriRegion == null || newRegion == null || !Arrays.equals((String[]) ArraysKt.sortedArray(oriRegion.getRegionList()), (String[]) ArraysKt.sortedArray(newRegion.getRegionList()));
    }

    public final String[] b(RegionType regionType) {
        int i = b.$EnumSwitchMapping$0[regionType.ordinal()];
        return null;
    }

    @Nullable
    public final WhiteRegion c(@NotNull RegionType regionType) {
        Intrinsics.checkNotNullParameter(regionType, "regionType");
        f2b.o("EcgRegionRepository", "getWhiteRegionFromSp:" + regionType + " isRtosEcg =" + e());
        String strJ = regionType == RegionType.WHITE_LIST ? e() ? fr6.j() : fr6.d() : e() ? fr6.g() : fr6.a();
        if (strJ == null || strJ.length() == 0) {
            f2b.o("EcgRegionRepository", "isCountryInWhiteList regionSp == null");
            return null;
        }
        try {
            return (WhiteRegion) new Gson().fromJson(strJ, WhiteRegion.class);
        } catch (Exception e) {
            f2b.g("EcgRegionRepository", "getWhiteRegionFromSp transfer error:" + e.getMessage());
            return null;
        }
    }

    public final boolean e() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        return userDeviceInfoH != null && rq6.b(userDeviceInfoH.getModel()).d();
    }

    public final void f(WhiteRegion whiteRegion, RegionType regionType) {
        f2b.o("EcgRegionRepository", "onObtainRegionList:" + regionType);
        int i = b.$EnumSwitchMapping$0[regionType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (whiteRegion != null) {
                if (e()) {
                    fr6.q(new Gson().toJson(whiteRegion));
                    return;
                } else {
                    fr6.m(new Gson().toJson(whiteRegion));
                    return;
                }
            }
            return;
        }
        WhiteRegion whiteRegionD = d(this, null, 1, null);
        boolean zA = a(whiteRegionD, whiteRegion);
        f2b.o("EcgRegionRepository", "queryEcgWhiteRegionList region changed:" + zA);
        if (zA && whiteRegion != null) {
            f2b.o("EcgRegionRepository", "queryEcgWhiteRegionList ori:" + whiteRegionD);
            i();
        }
        if (whiteRegion != null) {
            if (e()) {
                fr6.s(new Gson().toJson(whiteRegion));
            } else {
                fr6.o(new Gson().toJson(whiteRegion));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull RegionType regionType, @NotNull Continuation<? super WhiteRegion> continuation) {
        RegionRepository$queryEcgRegionList$1 regionRepository$queryEcgRegionList$1;
        if (continuation instanceof RegionRepository$queryEcgRegionList$1) {
            regionRepository$queryEcgRegionList$1 = (RegionRepository$queryEcgRegionList$1) continuation;
            int i = regionRepository$queryEcgRegionList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                regionRepository$queryEcgRegionList$1.label = i - Integer.MIN_VALUE;
            } else {
                regionRepository$queryEcgRegionList$1 = new RegionRepository$queryEcgRegionList$1(this, continuation);
            }
        }
        Object objA = regionRepository$queryEcgRegionList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = regionRepository$queryEcgRegionList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            boolean zE = e();
            f2b.o("EcgRegionRepository", "queryEcgWhiteRegionList:" + regionType + " isRtosEcg = " + zE);
            HashMap map = new HashMap();
            map.put("switchType", Boxing.boxInt(regionType == RegionType.WHITE_LIST ? zE ? 97 : 69 : zE ? 98 : 71));
            jq6 jq6Var = (jq6) k3h.b(jq6.class);
            regionRepository$queryEcgRegionList$1.L$0 = regionType;
            regionRepository$queryEcgRegionList$1.L$1 = SpillingKt.nullOutSpilledVariable(map);
            regionRepository$queryEcgRegionList$1.Z$0 = zE;
            regionRepository$queryEcgRegionList$1.label = 1;
            objA = jq6Var.a(map, regionRepository$queryEcgRegionList$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            regionType = (RegionType) regionRepository$queryEcgRegionList$1.L$0;
            ResultKt.throwOnFailure(objA);
        }
        BaseResponse baseResponse = (BaseResponse) objA;
        if (baseResponse.isSuccess()) {
            if (baseResponse.getBody() == null) {
                f2b.o("EcgRegionRepository", " response = " + baseResponse);
                f(null, regionType);
                return null;
            }
            Object body = baseResponse.getBody();
            Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.heytap.health.operation.ecg.datasource.SwitchGlobalResult");
            SwitchGlobalResult switchGlobalResult = (SwitchGlobalResult) body;
            f2b.o("EcgRegionRepository", "queryEcgWhiteRegionList praiseConfig:" + switchGlobalResult + ", regionType:" + regionType);
            if (switchGlobalResult.getConfig() != null) {
                try {
                    Object objFromJson = new Gson().fromJson(switchGlobalResult.getConfig(), (Class<Object>) WhiteRegion.class);
                    Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.heytap.health.operation.ecg.datasource.WhiteRegion");
                    WhiteRegion whiteRegion = (WhiteRegion) objFromJson;
                    f2b.o("EcgRegionRepository", "queryEcgWhiteRegionList transfer success：" + whiteRegion);
                    f(whiteRegion, regionType);
                    return whiteRegion;
                } catch (JsonSyntaxException e) {
                    f2b.g("EcgRegionRepository", "queryEcgWhiteRegionList json parse error:" + e);
                }
            }
        }
        f2b.g("EcgRegionRepository", "queryEcgWhiteRegionList response error:" + baseResponse.getErrorCode() + ",body:" + baseResponse.getBody() + ",msg:" + baseResponse.getMessage() + ",regionType:" + regionType);
        String[] strArrB = b(regionType);
        if (strArrB != null) {
            return new WhiteRegion(strArrB);
        }
        return null;
    }

    public final void i() {
        f2b.o("EcgRegionRepository", "syncEcgActivateStatus");
        Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
        ((IDeviceSettingService) objNavigation).y2();
    }
}
