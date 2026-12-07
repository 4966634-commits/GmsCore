package com.heytap.health.sport;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.SportRecord;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/sport/ISportRecordItemHelper;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/SportRecord;", "record", "Lkotlin/Function2;", "", "", "result", "b2", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/SportRecord;Lkotlin/jvm/functions/Function2;)V", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface ISportRecordItemHelper extends IProvider {
    void b2(@NotNull Context context, @NotNull SportRecord record, @NotNull Function2<? super String, ? super String, Unit> result);
}
