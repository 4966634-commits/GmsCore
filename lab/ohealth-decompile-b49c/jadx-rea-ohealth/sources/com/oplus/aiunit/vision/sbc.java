package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/sbc;", "", "<init>", "()V", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "procedure", "Landroid/content/Context;", "context", "", "b", "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;Landroid/content/Context;)Ljava/lang/String;", "", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILandroid/content/Context;)Ljava/lang/String;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class sbc {

    @NotNull
    public static final sbc a = new sbc();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Procedure.values().length];
            try {
                iArr[Procedure.PREPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Procedure.ROTATE_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Procedure.ROTATE_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Procedure.FORWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Procedure.BACKWARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Procedure.LEFT_FLEXION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Procedure.RIGHT_FLEXION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Procedure.END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final String a(int status, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (status == 1) {
            String string = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_evaluate_status_init);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (status == 2) {
            String string2 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_evaluate_status_evaluating);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (status != 3) {
            return "";
        }
        String string3 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_evaluate_status_failure);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @NotNull
    public final String b(@NotNull Procedure procedure, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (a.$EnumSwitchMapping$0[procedure.ordinal()]) {
            case 1:
                String string = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_prepare);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_rotate_left);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_rotate_right);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_forward);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_backward);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_left_flexion);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_action_right_flexion);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case 8:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
