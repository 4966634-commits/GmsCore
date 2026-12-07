package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ni7;", "", "<init>", "()V", "", "percent", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "Lcom/heytap/databaseengine/model/RunExtra;", DBAssessmentRecord.EXTRA, "", "totalTimeMs", "missingValue", "b", "(Lcom/heytap/databaseengine/model/RunExtra;JI)I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatReduceCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatReduceCommon.kt\ncom/heytap/sports/record/details/cards/FatReduceCommon\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
/* loaded from: classes7.dex */
public final class ni7 {

    @NotNull
    public static final ni7 a = new ni7();

    public static /* synthetic */ int c(ni7 ni7Var, RunExtra runExtra, long j, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return ni7Var.b(runExtra, j, i);
    }

    public final int a(int percent) {
        return percent < 50 ? com.heytap.sports.R$string.sports_record_fat_reduce_instruction_level_content1 : percent < 70 ? com.heytap.sports.R$string.sports_record_fat_reduce_instruction_level_content2 : percent < 90 ? com.heytap.sports.R$string.sports_record_fat_reduce_instruction_level_content3 : com.heytap.sports.R$string.sports_record_fat_reduce_instruction_level_content4;
    }

    public final int b(@Nullable RunExtra extra, long totalTimeMs, int missingValue) {
        Integer fatMode;
        if (extra == null) {
            return missingValue;
        }
        Integer fatBurningEfficiency = extra.getFatBurningEfficiency();
        if (fatBurningEfficiency != null) {
            return RangesKt.coerceIn(fatBurningEfficiency.intValue(), 0, 100);
        }
        int bestFatBurningDuration = extra.getBestFatBurningDuration();
        return ((extra.getSupportFatBurning() == 1 || ((fatMode = extra.getFatMode()) != null && fatMode.intValue() == 1)) && bestFatBurningDuration >= 0 && totalTimeMs > 0) ? RangesKt.coerceIn((int) ((bestFatBurningDuration * SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) / totalTimeMs), 0, 100) : missingValue;
    }
}
