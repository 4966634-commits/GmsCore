package com.heytap.sports.record.helper;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.sport.ISportRecordItemHelper;
import com.heytap.sports.record.helper.SportRecordItemHelper;
import com.heytap.sports.record.list.helper.DataHelper;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/sports/ISportRecordItemHelper")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/record/helper/SportRecordItemHelper;", "Lcom/heytap/health/sport/ISportRecordItemHelper;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/SportRecord;", "record", "Lkotlin/Function2;", "", "", "result", "b2", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/SportRecord;Lkotlin/jvm/functions/Function2;)V", "init", "(Landroid/content/Context;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportRecordItemHelper implements ISportRecordItemHelper {
    public static final Unit J2(Function2 function2, Object valueStr, double d, String formatStr) {
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        String strValueOf = String.valueOf(valueStr);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(formatStr, Arrays.copyOf(new Object[]{valueStr}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        function2.invoke(strValueOf, StringsKt.replace$default(str, String.valueOf(valueStr), "", false, 4, (Object) null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.sport.ISportRecordItemHelper
    public void b2(@NotNull Context context, @NotNull SportRecord record, @NotNull final Function2<? super String, ? super String, Unit> result) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(result, "result");
        TrackMetadataStat trackMetadataStat = new TrackMetadataStat();
        trackMetadataStat.setSportMode(record.getTrackType());
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(record.getMetaData(), SportMetaData.class);
        if (sportMetaData != null) {
            trackMetadataStat.setRunExtra(sportMetaData.getRunExtra());
            trackMetadataStat.setTotalDistance(sportMetaData.getTotalDistance());
            trackMetadataStat.setTotalTime(sportMetaData.getTotalTime());
        }
        DataHelper.a.j(context, false, trackMetadataStat, new Function3() { // from class: com.oplus.aiunit.vision.qlk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportRecordItemHelper.J2(result, obj, ((Double) obj2).doubleValue(), (String) obj3);
            }
        });
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }
}
