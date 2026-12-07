package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sports.record.list.helper.DataHelper;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/fkk;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "Lcom/oplus/aiunit/vision/dkk;", "c", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Lcom/oplus/aiunit/vision/dkk;", "", "e", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;)Z", "omitDuration", "", "b", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;Z)Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordEndSummaryFormatter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordEndSummaryFormatter.kt\ncom/heytap/sports/record/list/helper/SportRecordEndSummaryFormatter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes7.dex */
public final class fkk {

    @NotNull
    public static final fkk a = new fkk();

    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    public static final Unit d(Ref.ObjectRef objectRef, Object valueStr, double d, String formatStr) {
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        ?? r1 = String.format(formatStr, Arrays.copyOf(new Object[]{valueStr.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(...)");
        objectRef.element = r1;
        return Unit.INSTANCE;
    }

    @NotNull
    public final String b(@NotNull TrackMetadataStat record, boolean omitDuration) throws Resources.NotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(record, "record");
        long totalTime = record.getTotalTime();
        long j = 3600000;
        long j2 = totalTime / j;
        long j3 = 60000;
        long j4 = (totalTime % j) / j3;
        long j5 = totalTime % j3;
        long j6 = 1000;
        long j7 = j5 / j6;
        if (j2 > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(Locale.getDefault(), "%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j7)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j7)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String strB = null;
        if (bfk.j(record.getSportMode())) {
            int iH = fwk.H(record.getRunExtra(), record.getAvgPace(), record.getTotalTime());
            if (iH > 0) {
                strB = syk.a(iH);
            }
        } else if (bfk.i(record.getSportMode()) && record.getAvgPace() > 0) {
            strB = syk.b(record.getAvgPace());
        }
        int iE = fwk.e((int) (record.getTotalCalories() / j6));
        String str2 = iE + " " + cwk.INSTANCE.b(iE);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!omitDuration) {
            listCreateListBuilder.add(str);
        }
        if (strB != null) {
            listCreateListBuilder.add(strB);
        }
        listCreateListBuilder.add(str2);
        return CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), " · ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final SportRecordEndSummary c(@NotNull Context context, @NotNull TrackMetadataStat record) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        DataHelper dataHelper = DataHelper.a;
        String first = dataHelper.g(context, record).getFirst();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        dataHelper.j(context, false, record, new Function3() { // from class: com.oplus.aiunit.vision.ekk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return fkk.d(objectRef, obj, ((Double) obj2).doubleValue(), (String) obj3);
            }
        });
        boolean zE = e(record);
        return new SportRecordEndSummary(first, (String) objectRef.element, b(record, zE), zE);
    }

    public final boolean e(@NotNull TrackMetadataStat record) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(record, "record");
        int sportMode = record.getSportMode();
        String runExtra = record.getRunExtra();
        if (sportMode != 5 && sportMode != 7) {
            if (sportMode == 231) {
                return true;
            }
            if (sportMode != 234) {
                if (sportMode != 610) {
                    if (sportMode == 705) {
                        return !pkg.a.F(runExtra);
                    }
                    if (sportMode != 809) {
                        if (sportMode == 908) {
                            try {
                                if (runExtra == null) {
                                    runExtra = "{}";
                                }
                                iOptInt = new JSONObject(runExtra).optInt(DataCollection.COUNT, 0);
                            } catch (Exception e) {
                                f2b.v("SportRecordEndSummaryFmt", "isPrimaryDuration ropeSkipping parse runExtra failed: " + e.getMessage());
                                iOptInt = 0;
                            }
                            return iOptInt <= 0;
                        }
                        if (sportMode == 612) {
                            return pkg.a.m(runExtra) <= 0;
                        }
                        if (sportMode == 613) {
                            return pkg.a.j(runExtra) <= 0;
                        }
                        switch (sportMode) {
                            case 31:
                                return pkg.a.R(runExtra) <= 0;
                            case 32:
                                pkg pkgVar = pkg.a;
                                return !pkgVar.K(runExtra) || pkgVar.g(runExtra) <= 0;
                            case 33:
                                pkg pkgVar2 = pkg.a;
                                return !pkgVar2.M(runExtra) || pkgVar2.Q(runExtra) <= 0;
                            default:
                                switch (sportMode) {
                                    case SAILBOAT_VALUE:
                                    case MOTORBOAT_VALUE:
                                    case CANOE_AND_KAYAK_VALUE:
                                    case DRIFTING_VALUE:
                                    case ROWING_VALUE:
                                        return record.getTotalDistance() <= 0;
                                    default:
                                        return !bfk.o.contains(Integer.valueOf(sportMode)) || bfk.p.contains(Integer.valueOf(sportMode));
                                }
                        }
                    }
                } else if (pkg.a.v(runExtra) <= 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
