package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010 \n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJD\u0010\u0017\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00062!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\bJ\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\fJ\u0017\u0010\u001d\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\bJ\u0017\u0010\u001e\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010\u001f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001f\u0010\u000fJ\u0017\u0010 \u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010!\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\bJ\u0017\u0010\"\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\fJ\u0017\u0010#\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b#\u0010\u000fJ\u0017\u0010$\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b$\u0010\u000fJ\u0017\u0010%\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010\fJ\u0017\u0010&\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010\fJ\u0017\u0010'\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\fJ\u0017\u0010(\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010\bJ\u0017\u0010)\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010\bJ\u0017\u0010*\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b*\u0010\bJ%\u0010,\u001a\u00020\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b2\u0010\bJ\u0017\u00103\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\n¢\u0006\u0004\b6\u00107J-\u00109\u001a\u0004\u0018\u00010\u00042\u0006\u00108\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b9\u0010:R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/pkg;", "", "<init>", "()V", "", "metaData", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)Z", "runExtra", "", "q", "(Ljava/lang/String;)I", "Lcom/heytap/databaseengine/model/RunExtra;", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/RunExtra;)I", "o", "str", "isMetaData", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "hasDetail", "H", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Z", "D", UserInfo.SEX_FEMALE, "I", "v", "z", CmcdData.OBJECT_TYPE_MANIFEST, "n", CmcdData.STREAM_TYPE_LIVE, "y", "j", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "R", "g", "Q", "K", "M", "C", "runExtraStr", UserInfo.SEX_OTHER, "(Ljava/lang/String;Lcom/heytap/databaseengine/model/RunExtra;)Z", "sportMode", "sportSource", "r", "(II)Ljava/lang/String;", "x", "w", "(Lcom/heytap/databaseengine/model/RunExtra;)Z", "swimType", "u", "(I)I", "isSwim", CmcdData.STREAMING_FORMAT_SS, "(ZLjava/lang/String;Lcom/heytap/databaseengine/model/RunExtra;)Ljava/lang/String;", "", "b", "Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "DISTANCE_BY_TRACK_NUM", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class pkg {

    @NotNull
    public static final pkg a = new pkg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Integer> DISTANCE_BY_TRACK_NUM = CollectionsKt.listOf((Object[]) new Integer[]{400, 407, 415, Integer.valueOf(TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE), 430, 438, 445, 453, 461});
    public static final int c = 8;

    public static final boolean B(RunExtra it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTotalBatting() > 0;
    }

    public static final boolean E(RunExtra it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String skiDetail = it.getSkiDetail();
        return (skiDetail != null && skiDetail.length() > 0) || it.getSkiDuration() > 0;
    }

    public static final boolean G(RunExtra it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String skiDetail = it.getSkiDetail();
        return (skiDetail != null && skiDetail.length() > 0) || it.getSkiDuration() > 0;
    }

    public static final boolean J(RunExtra it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTotalBatting() > 0;
    }

    public static final boolean L(RunExtra it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAvgEllipticalFreq() > 0;
    }

    public static final boolean N(RunExtra it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAvgRowingFreq() > 0;
    }

    public static /* synthetic */ boolean P(pkg pkgVar, String str, RunExtra runExtra, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            runExtra = (RunExtra) GsonUtil.a(str, RunExtra.class);
        }
        return pkgVar.O(str, runExtra);
    }

    public static /* synthetic */ String t(pkg pkgVar, boolean z, String str, RunExtra runExtra, int i, Object obj) {
        if ((i & 4) != 0) {
            runExtra = (RunExtra) GsonUtil.a(str, RunExtra.class);
        }
        return pkgVar.s(z, str, runExtra);
    }

    public final boolean A(String metaData) {
        return H(metaData, true, new Function1() { // from class: com.oplus.aiunit.vision.nkg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pkg.B((RunExtra) obj));
            }
        });
    }

    public final boolean C(@Nullable String runExtra) {
        try {
            RunExtra runExtra2 = (RunExtra) GsonUtil.a(runExtra, RunExtra.class);
            return (runExtra2 != null ? runExtra2.getAvgSpeed() : 0) > 0;
        } catch (Exception unused) {
            f2b.o("RecordHelper", "rope count parse exception");
            return false;
        }
    }

    public final boolean D(@Nullable String metaData) {
        return H(metaData, true, new Function1() { // from class: com.oplus.aiunit.vision.mkg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pkg.E((RunExtra) obj));
            }
        });
    }

    public final boolean F(@Nullable String runExtra) {
        return H(runExtra, false, new Function1() { // from class: com.oplus.aiunit.vision.lkg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pkg.G((RunExtra) obj));
            }
        });
    }

    public final boolean H(String str, boolean isMetaData, Function1<? super RunExtra, Boolean> hasDetail) {
        RunExtra runExtra = null;
        try {
            if (isMetaData) {
                SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(str, SportMetaData.class);
                if (sportMetaData != null) {
                    runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
                }
            } else if (str != null) {
                runExtra = (RunExtra) GsonUtil.a(str, RunExtra.class);
            }
            if (runExtra == null) {
                return false;
            }
            return hasDetail.invoke(runExtra).booleanValue();
        } catch (Exception e) {
            f2b.c("RecordHelper", "hasSportDetail(),ex:" + e.getMessage());
            return false;
        }
    }

    public final boolean I(@Nullable String metaData) {
        return H(metaData, true, new Function1() { // from class: com.oplus.aiunit.vision.okg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pkg.J((RunExtra) obj));
            }
        });
    }

    public final boolean K(@Nullable String runExtra) {
        return H(runExtra, false, new Function1() { // from class: com.oplus.aiunit.vision.jkg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pkg.L((RunExtra) obj));
            }
        });
    }

    public final boolean M(@Nullable String runExtra) {
        return H(runExtra, false, new Function1() { // from class: com.oplus.aiunit.vision.kkg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(pkg.N((RunExtra) obj));
            }
        });
    }

    public final boolean O(@Nullable String runExtraStr, @Nullable RunExtra runExtra) {
        return runExtra != null && runExtra.getSegmentation() == 1;
    }

    public final int Q(@Nullable String runExtra) {
        RunExtra runExtra2 = (RunExtra) GsonUtil.a(runExtra, RunExtra.class);
        if (runExtra2 != null) {
            return runExtra2.getRowingTotalNum();
        }
        return 0;
    }

    public final int R(@Nullable String runExtra) {
        RunExtra runExtra2 = (RunExtra) GsonUtil.a(runExtra, RunExtra.class);
        if (runExtra2 != null) {
            return runExtra2.getForeHandNum() + runExtra2.getBackHandNum();
        }
        return 0;
    }

    public final int g(@Nullable String runExtra) {
        RunExtra runExtra2 = (RunExtra) GsonUtil.a(runExtra, RunExtra.class);
        if (runExtra2 != null) {
            return runExtra2.getEllipticalTotalNum();
        }
        return 0;
    }

    @NotNull
    public final List<Integer> h() {
        return DISTANCE_BY_TRACK_NUM;
    }

    public final int i(@Nullable RunExtra runExtra) {
        return o(runExtra);
    }

    public final int j(@Nullable String runExtra) {
        return q(runExtra);
    }

    public final int k(@Nullable RunExtra runExtra) {
        return p(runExtra);
    }

    public final int l(@Nullable RunExtra runExtra) {
        return o(runExtra);
    }

    public final int m(@Nullable String runExtra) {
        return q(runExtra);
    }

    public final int n(@Nullable RunExtra runExtra) {
        return p(runExtra);
    }

    public final int o(RunExtra runExtra) {
        if (runExtra == null) {
            return 0;
        }
        int backHandTopspin = runExtra.getBackHandTopspin() + runExtra.getBackHandSlice();
        return backHandTopspin > 0 ? backHandTopspin : runExtra.getBackHandNum();
    }

    public final int p(RunExtra runExtra) {
        if (runExtra == null) {
            return 0;
        }
        int foreHandTopspin = runExtra.getForeHandTopspin() + runExtra.getForeHandSlice();
        return foreHandTopspin > 0 ? foreHandTopspin : runExtra.getForeHandNum();
    }

    public final int q(String runExtra) {
        try {
            return ((RunExtra) GsonUtil.a(runExtra, RunExtra.class)).getTotalBatting();
        } catch (Exception e) {
            f2b.h("RecordHelper", e.getMessage(), e);
            return 0;
        }
    }

    @Nullable
    public final String r(int sportMode, int sportSource) {
        String string = ((sportMode != 290 || sportSource > 1) && sportSource != 1) ? sportSource != 2 ? sportSource != 3 ? null : jf8.b().getString(com.heytap.sports.R$string.sports_record_source3) : jf8.b().getString(com.heytap.sports.R$string.sports_record_source2) : jf8.b().getString(com.heytap.sports.R$string.sports_record_source1);
        if (string == null) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = jf8.a().getString(com.heytap.sports.R$string.sports_record_source);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public final String s(boolean isSwim, @Nullable String runExtraStr, @Nullable RunExtra runExtra) {
        if (runExtra == null) {
            return null;
        }
        Resources resources = jf8.a().getResources();
        boolean zL = fwk.L();
        if ((runExtra.getSportsMode() & 1) <= 0) {
            if ((runExtra.getSportsMode() & 4) <= 0) {
                if ((runExtra.getSportsMode() & 8) > 0) {
                    return resources.getString(com.heytap.sports.R$string.sports_submode_interval_training);
                }
                return null;
            }
            if (!zL) {
                double pacerDistance = runExtra.getPacerDistance() / 1000.0d;
                int i = com.heytap.sports.R$plurals.sports_submode_lead_runner_s;
                int i2 = (int) pacerDistance;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(pacerDistance)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return resources.getQuantityString(i, i2, str, Integer.valueOf(runExtra.getPacerPace() / 60), Integer.valueOf(runExtra.getPacerPace() % 60));
            }
            Double dC = fwk.c(Double.valueOf(runExtra.getPacerDistance() / 1000.0d));
            long jD = fwk.D(runExtra.getPacerPace());
            int i3 = com.heytap.sports.R$plurals.sports_submode_lead_runner_s_mile;
            int iDoubleValue = (int) dC.doubleValue();
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{dC}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            long j = 60;
            return resources.getQuantityString(i3, iDoubleValue, str2, Integer.valueOf((int) (jD / j)), Integer.valueOf((int) (jD % j)));
        }
        switch (runExtra.getTargetMode()) {
            case 1:
                if (!isSwim) {
                    if (runExtra.getTargetValue() != 21097) {
                        if (runExtra.getTargetValue() != 42195) {
                            if (!zL) {
                                double targetValue = runExtra.getTargetValue() / 1000.0d;
                                int i4 = com.heytap.sports.R$plurals.sports_submode_distance_target_unit_format_s;
                                int i5 = (int) targetValue;
                                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(targetValue)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                break;
                            } else {
                                Double dC2 = fwk.c(Double.valueOf(runExtra.getTargetValue() / 1000.0d));
                                int i6 = com.heytap.sports.R$plurals.sports_submode_distance_target_unit_format_s_mile;
                                int iDoubleValue2 = (int) dC2.doubleValue();
                                String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{dC2}, 1));
                                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else if (!zL) {
                    break;
                } else {
                    int iJ = fwk.j(runExtra.getTargetValue());
                    break;
                }
            case 2:
                if (runExtra.getTargetValue() < 3600) {
                    break;
                } else {
                    break;
                }
            case 3:
                int targetValue2 = runExtra.getTargetValue();
                break;
            case 4:
                int targetValue3 = runExtra.getTargetValue();
                break;
            case 5:
                int targetValue4 = runExtra.getTargetValue();
                break;
            case 6:
                int targetValue5 = runExtra.getTargetValue();
                break;
        }
        return null;
    }

    public final int u(int swimType) {
        switch (swimType) {
        }
        return com.heytap.sports.R$string.sports_record_swim_stroke_others;
    }

    public final int v(@Nullable String runExtra) {
        try {
            return ((RunExtra) GsonUtil.a(runExtra, RunExtra.class)).getTotalBatting();
        } catch (Exception e) {
            f2b.h("RecordHelper", e.getMessage(), e);
            return 0;
        }
    }

    public final boolean w(@Nullable RunExtra runExtra) {
        return (runExtra != null ? runExtra.getMainSwimType() : 0) > 0;
    }

    public final boolean x(@Nullable String runExtra) {
        return w((RunExtra) GsonUtil.a(runExtra, RunExtra.class));
    }

    public final boolean y(@Nullable String metaData) {
        return A(metaData);
    }

    public final boolean z(@Nullable String metaData) {
        return A(metaData);
    }
}
