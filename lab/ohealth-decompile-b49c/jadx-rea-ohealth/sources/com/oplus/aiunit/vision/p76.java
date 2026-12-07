package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/p76;", "", "<init>", "()V", "Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;", "abilityEnum", "", "o", "(Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;)Z", "", TtmlNode.TAG_P, "(Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;)I", "", IDeviceEvent.FLAG_MAC, "r", "(Ljava/lang/String;Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;)Z", "Lcom/oplus/aiunit/vision/jk3;", "deviceInfo", "q", "(Lcom/oplus/aiunit/vision/jk3;Lcom/heytap/health/healthbase/ability/base/DevicesAbilityEnum;)Z", "Lcom/oplus/aiunit/vision/uv5;", "G", "(Lcom/oplus/aiunit/vision/uv5;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDevicesAbilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevicesAbilityUtils.kt\ncom/heytap/health/healthbase/ability/utils/DevicesAbilityUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n1761#2,3:183\n*S KotlinDebug\n*F\n+ 1 DevicesAbilityUtils.kt\ncom/heytap/health/healthbase/ability/utils/DevicesAbilityUtils\n*L\n63#1:183,3\n*E\n"})
/* loaded from: classes10.dex */
public final class p76 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DevicesAbilityEnum.values().length];
            try {
                iArr[DevicesAbilityEnum.HEART_RATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DevicesAbilityEnum.SLEEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DevicesAbilityEnum.INTERVAL_SPO2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DevicesAbilityEnum.SPO2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DevicesAbilityEnum.SNORE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DevicesAbilityEnum.REM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DevicesAbilityEnum.SPO2_WARNING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DevicesAbilityEnum.SLEEP_BREATH_RATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DevicesAbilityEnum.SLEEP_HEART_RATE_RANGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DevicesAbilityEnum.SLEEP_DATUM_HEART_RATE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DevicesAbilityEnum.SLEEP_DATA_CALIBRATION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DevicesAbilityEnum.BLOOD_SUGAR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DevicesAbilityEnum.WRIST_TEMPERATURE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[DevicesAbilityEnum.APNEA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean A(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.a.C0525a.c);
    }

    public static final boolean B(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.a.C0525a.c);
    }

    public static final boolean C(p76 p76Var, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return (applyInfo.j8() || applyInfo.I7() || applyInfo.f8() || applyInfo.u8() || applyInfo.n8() || applyInfo.d8() || applyInfo.b8()) && !p76Var.G(applyInfo);
    }

    public static final boolean D(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.a.f.c);
    }

    public static final boolean E(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.b.c.c);
    }

    public static final boolean F(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.b.c.c) || applyInfo.e8();
    }

    public static final boolean s(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.b.c.c) || applyInfo.e8();
    }

    public static final boolean t(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.a.f.c);
    }

    public static final boolean u(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.b.C0528d.c);
    }

    public static final boolean v(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return false;
    }

    public static final boolean w(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return !(!applyInfo.C8(es5.BaseDevice.b.C0528d.c) || applyInfo.c8() || applyInfo.getWatchStar() || applyInfo.b8()) || applyInfo.e8();
    }

    public static final boolean x(p76 p76Var, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return p76Var.G(applyInfo);
    }

    public static final boolean y(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.a.C0525a.c);
    }

    public static final boolean z(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.C8(es5.BaseDevice.a.C0525a.c);
    }

    public final boolean G(uv5 deviceInfo) {
        return deviceInfo.n8() ? deviceInfo.f9(240) : deviceInfo.C8(es5.BaseDevice.b.e.c);
    }

    public final boolean o(@NotNull DevicesAbilityEnum abilityEnum) {
        Intrinsics.checkNotNullParameter(abilityEnum, "abilityEnum");
        String strI = ly8.i();
        if (strI != null) {
            return r(strI, abilityEnum);
        }
        return false;
    }

    public final int p(@NotNull DevicesAbilityEnum abilityEnum) {
        Intrinsics.checkNotNullParameter(abilityEnum, "abilityEnum");
        String strL = ly8.l();
        if (strL == null) {
            return -1;
        }
        return r(strL, abilityEnum) ? 1 : 0;
    }

    public final boolean q(jk3 deviceInfo, DevicesAbilityEnum abilityEnum) {
        boolean zBooleanValue;
        switch (b.$EnumSwitchMapping$0[abilityEnum.ordinal()]) {
            case 1:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.b76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.y((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 2:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.k76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.z((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 3:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.l76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.A((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 4:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.m76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.B((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 5:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.n76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.C(this.i, (uv5) obj));
                    }
                })).booleanValue();
                break;
            case 6:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.o76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.D((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 7:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.c76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.E((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 8:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.d76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.F((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 9:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.e76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.s((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 10:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.f76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.t((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 11:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.g76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.u((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 12:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.h76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.v((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 13:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.i76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.w((uv5) obj));
                    }
                })).booleanValue();
                break;
            case 14:
                zBooleanValue = ((Boolean) deviceInfo.a(new Function1() { // from class: com.oplus.aiunit.vision.j76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(p76.x(this.i, (uv5) obj));
                    }
                })).booleanValue();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        f2b.o("DevicesAbilityUtils", "isSupportAbility:" + abilityEnum + ", isSupport:" + zBooleanValue);
        return zBooleanValue;
    }

    public final boolean r(@NotNull String mac, @NotNull DevicesAbilityEnum abilityEnum) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(abilityEnum, "abilityEnum");
        return q(ur5.d(mac), abilityEnum);
    }
}
