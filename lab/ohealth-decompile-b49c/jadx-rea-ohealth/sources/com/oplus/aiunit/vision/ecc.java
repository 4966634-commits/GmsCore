package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/ecc;", "", "<init>", "()V", "", "angle1", "angle2", "", "d", "(II)Z", "j", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "procedure", "angle", "c", "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;I)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;I)I", "", "timestamp", "", "k", "(J)Ljava/lang/String;", "f", "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;)I", "e", "", "g", "(II)F", "Ljava/util/Date;", "time", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Date;)Z", CmcdData.STREAMING_FORMAT_HLS, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ecc {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Procedure.values().length];
            try {
                iArr[Procedure.ROTATE_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Procedure.ROTATE_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Procedure.LEFT_FLEXION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Procedure.RIGHT_FLEXION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Procedure.FORWARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Procedure.BACKWARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean a(@NotNull Procedure procedure, int angle) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        return b(procedure, angle) == 2;
    }

    public final int b(@NotNull Procedure procedure, int angle) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        switch (b.$EnumSwitchMapping$0[procedure.ordinal()]) {
            case 1:
            case 2:
                if (angle < 60) {
                    return 0;
                }
                return angle > 80 ? 2 : 1;
            case 3:
            case 4:
                if (angle < 30) {
                    return 0;
                }
                return angle > 45 ? 2 : 1;
            case 5:
                if (angle < 40) {
                    return 0;
                }
                return angle > 55 ? 2 : 1;
            case 6:
                if (angle < 70) {
                    return 0;
                }
                return angle > 85 ? 2 : 1;
            default:
                return -1;
        }
    }

    public final boolean c(@NotNull Procedure procedure, int angle) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        return b(procedure, angle) == 0;
    }

    public final boolean d(int angle1, int angle2) {
        return g(angle1, angle2) <= 10.0f;
    }

    public final int e(@NotNull Procedure procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        switch (b.$EnumSwitchMapping$0[procedure.ordinal()]) {
            case 1:
            case 2:
                return 80;
            case 3:
            case 4:
                return 45;
            case 5:
                return 55;
            case 6:
                return 85;
            default:
                return 0;
        }
    }

    public final int f(@NotNull Procedure procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        switch (b.$EnumSwitchMapping$0[procedure.ordinal()]) {
            case 1:
            case 2:
                return 60;
            case 3:
            case 4:
                return 30;
            case 5:
                return 40;
            case 6:
                return 70;
            default:
                return 0;
        }
    }

    public final float g(int angle1, int angle2) {
        float fAbs = Math.abs(angle1 - angle2);
        return Math.max(fAbs / angle1, fAbs / angle2) * 100;
    }

    public final boolean h(Date time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
        return simpleDateFormat.format(time).equals(simpleDateFormat.format(new Date()));
    }

    public final boolean i(Date time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        return simpleDateFormat.format(time).equals(simpleDateFormat.format(new Date()));
    }

    public final boolean j(int angle1, int angle2) {
        return g(angle1, angle2) <= 15.0f;
    }

    @NotNull
    public final String k(long timestamp) {
        Date date = new Date(timestamp);
        if (i(date)) {
            String strD = op9.d(timestamp, "HHmm");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        String strD2 = h(date) ? op9.d(timestamp, "MMMddHHmm") : op9.d(timestamp, "yyyyMMMddHHmm");
        Intrinsics.checkNotNull(strD2);
        return strD2;
    }
}
