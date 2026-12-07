package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.EndDetailReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroid/content/Intent;", "Lcom/oplus/aiunit/vision/nx6;", "rejection", "b", "(Landroid/content/Intent;Lcom/oplus/aiunit/vision/nx6;)Landroid/content/Intent;", "d", "(Landroid/content/Intent;)Lcom/oplus/aiunit/vision/nx6;", "", "typeKey", "valueKey", "Lcom/oplus/aiunit/vision/lx6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/lx6;", "endTintMessage", "genericMessage", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "incoming", "e", "(Lcom/oplus/aiunit/vision/nx6;Lcom/oplus/aiunit/vision/nx6;)Lcom/oplus/aiunit/vision/nx6;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEndRejectionIntentCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EndRejectionIntentCodec.kt\ncom/heytap/sports/cast/util/EndRejectionIntentCodecKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes7.dex */
public final class ox6 {
    public static final EndConditionData a(Intent intent, String str, String str2) {
        if (intent.hasExtra(str) && intent.hasExtra(str2)) {
            return new EndConditionData(intent.getIntExtra(str, 0), intent.getIntExtra(str2, 0));
        }
        return null;
    }

    @NotNull
    public static final Intent b(@NotNull Intent intent, @NotNull EndRejection rejection) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(rejection, "rejection");
        intent.putExtra("extra_end_reason_code", rejection.getReasonCode());
        intent.putExtra("extra_end_tint_message", rejection.getEndTintMessage());
        EndConditionData currentData = rejection.getCurrentData();
        if (currentData != null) {
            intent.putExtra("extra_end_current_data_type", currentData.getDataType());
            intent.putExtra("extra_end_current_data_value", currentData.getValue());
        }
        EndConditionData minSaveData = rejection.getMinSaveData();
        if (minSaveData != null) {
            intent.putExtra("extra_end_min_data_type", minSaveData.getDataType());
            intent.putExtra("extra_end_min_data_value", minSaveData.getValue());
        }
        return intent;
    }

    @NotNull
    public static final String c(@NotNull String endTintMessage, @NotNull String genericMessage) {
        Intrinsics.checkNotNullParameter(endTintMessage, "endTintMessage");
        Intrinsics.checkNotNullParameter(genericMessage, "genericMessage");
        if (StringsKt.isBlank(endTintMessage)) {
            endTintMessage = null;
        }
        return endTintMessage == null ? genericMessage : endTintMessage;
    }

    @Nullable
    public static final EndRejection d(@NotNull Intent intent) {
        int intExtra;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (!intent.hasExtra("extra_end_reason_code") || (intExtra = intent.getIntExtra("extra_end_reason_code", 0)) == 0) {
            return null;
        }
        EndDetailReason endDetailReasonA = EndDetailReason.INSTANCE.a(Integer.valueOf(intExtra));
        EndConditionData endConditionDataA = a(intent, "extra_end_current_data_type", "extra_end_current_data_value");
        EndConditionData endConditionDataA2 = a(intent, "extra_end_min_data_type", "extra_end_min_data_value");
        String stringExtra = intent.getStringExtra("extra_end_tint_message");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return new EndRejection(intExtra, endDetailReasonA, stringExtra, endConditionDataA, endConditionDataA2);
    }

    @NotNull
    public static final EndRejection e(@NotNull EndRejection endRejection, @NotNull EndRejection incoming) {
        Intrinsics.checkNotNullParameter(endRejection, "<this>");
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        return (!StringsKt.isBlank(endRejection.getEndTintMessage()) || StringsKt.isBlank(incoming.getEndTintMessage())) ? endRejection : EndRejection.b(endRejection, 0, null, incoming.getEndTintMessage(), null, null, 27, null);
    }
}
