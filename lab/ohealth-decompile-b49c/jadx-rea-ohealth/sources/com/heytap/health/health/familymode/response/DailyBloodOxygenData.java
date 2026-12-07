package com.heytap.health.health.familymode.response;

import androidx.annotation.Keep;
import com.heytap.health.health.familymode.request.FamilyBloodOxygenWarningRecord;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class DailyBloodOxygenData {
    private List<FamilyBloodOxygenWarningRecord> bloodOxygenWarningRecordList;
    private int maxBloodOxygenSaturation;
    private int minBloodOxygenSaturation;

    public List<FamilyBloodOxygenWarningRecord> getBloodOxygenWarningRecordList() {
        return this.bloodOxygenWarningRecordList;
    }

    public int getMaxBloodOxygenSaturation() {
        return this.maxBloodOxygenSaturation;
    }

    public int getMinBloodOxygenSaturation() {
        return this.minBloodOxygenSaturation;
    }

    public String toString() {
        return "DailyBloodOxygenData{minBloodOxygenSaturation=" + this.minBloodOxygenSaturation + ", maxBloodOxygenSaturation=" + this.maxBloodOxygenSaturation + ", bloodOxygenWarningRecordList=" + this.bloodOxygenWarningRecordList + AbstractJsonLexerKt.END_OBJ;
    }
}
