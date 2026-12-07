package com.heytap.nearx.taphttp.statitics;

import android.content.SharedPreferences;
import com.oplus.aiunit.vision.o5l;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes8.dex */
final class StatRateHelper$todayKey$2 extends Lambda implements Function0<String> {
    final /* synthetic */ o5l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatRateHelper$todayKey$2(o5l o5lVar) {
        super(0);
        this.this$0 = o5lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final String invoke() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferencesC = this.this$0.c();
        if (sharedPreferencesC != null && (editorEdit = sharedPreferencesC.edit()) != null && (editorRemove = editorEdit.remove(this.this$0.d())) != null) {
            editorRemove.apply();
        }
        return "records_nums_" + new SimpleDateFormat("yyyyMMdd").format(new Date()).toString();
    }
}
