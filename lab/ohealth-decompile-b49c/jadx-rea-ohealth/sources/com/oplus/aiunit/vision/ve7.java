package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0017¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/ve7;", "", "<init>", "()V", "", "ssoid", "", "startTime", "endTime", "", "tableType", "Lcom/heytap/databaseengine/callback/IDataOperateListener;", "listener", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "db", "", "k", "(Ljava/lang/String;JJILcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/heytap/databaseengineservice/db/AppDatabase;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ILcom/heytap/databaseengineservice/db/AppDatabase;)V", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JI)V", "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "j", "e", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "d", CmcdData.STREAMING_FORMAT_HLS, "c", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ve7 {

    @NotNull
    public static final ve7 a = new ve7();

    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@Nullable String ssoid, int tableType, @NotNull AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        if (ssoid == null || ssoid.length() == 0) {
            wm4.d("FamilyHealthHelper", "clearFriendData param is wrong!");
            return;
        }
        if (tableType == -1) {
            c(db, ssoid);
            h(db, ssoid);
            d(db, ssoid);
            f(db, ssoid);
            i(db, ssoid);
            g(db, ssoid);
            e(db, ssoid);
            j(db, ssoid);
            b(db, ssoid);
            return;
        }
        if (tableType != 1030 && tableType != 1046 && tableType != 1052) {
            if (tableType == 1001 || tableType == 1002) {
                h(db, ssoid);
                return;
            }
            if (tableType == 1004 || tableType == 1005) {
                e(db, ssoid);
                return;
            }
            if (tableType != 1014 && tableType != 1015) {
                if (tableType != 1042 && tableType != 1043) {
                    if (tableType == 1063 || tableType == 1064) {
                        j(db, ssoid);
                        return;
                    }
                    switch (tableType) {
                        case 1008:
                        case 1009:
                            d(db, ssoid);
                            break;
                        case 1010:
                        case 1011:
                            break;
                        case 1012:
                            c(db, ssoid);
                            break;
                        default:
                            switch (tableType) {
                                case 1017:
                                case 1018:
                                    i(db, ssoid);
                                    break;
                                case 1019:
                                    break;
                                default:
                                    switch (tableType) {
                                        case 1048:
                                        case 1049:
                                            break;
                                        case 1050:
                                            break;
                                        default:
                                            switch (tableType) {
                                                case 1058:
                                                case 1059:
                                                case 1060:
                                                    b(db, ssoid);
                                                    break;
                                            }
                                    }
                            }
                    }
                    return;
                }
            }
            g(db, ssoid);
            return;
        }
        f(db, ssoid);
    }

    public final void b(AppDatabase db, String ssoid) {
        db.r().g(ssoid);
        db.s().g(ssoid);
        db.t().g(ssoid);
    }

    public final void c(AppDatabase db, String ssoid) {
        db.G().p(ssoid);
    }

    public final void d(AppDatabase db, String ssoid) {
        db.Y().g(ssoid);
        db.Z().g(ssoid);
        db.b0().g(ssoid);
    }

    public final void e(AppDatabase db, String ssoid) {
    }

    public final void f(AppDatabase db, String ssoid) {
        db.x0().g(ssoid);
        db.F0().g(ssoid);
        db.C0().g(ssoid);
        db.A0().g(ssoid);
        db.u().g(ssoid);
        db.i0().g(ssoid);
        db.I0().g(ssoid);
        db.E().g(ssoid);
        db.F().g(ssoid);
    }

    public final void g(AppDatabase db, String ssoid) {
        db.n().g(ssoid);
        db.o().g(ssoid);
        db.O0().g(ssoid);
    }

    public final void h(AppDatabase db, String ssoid) {
        db.P0().g(ssoid);
        db.Q0().g(ssoid);
    }

    public final void i(AppDatabase db, String ssoid) {
        db.U0().g(ssoid);
        db.V0().g(ssoid);
    }

    public final void j(AppDatabase db, String ssoid) {
        db.m1().g(ssoid);
        db.n1().g(ssoid);
    }

    public final void k(@Nullable String ssoid, long startTime, long endTime, int tableType, @Nullable IDataOperateListener listener, @NotNull AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        if (ssoid == null || ssoid.length() == 0) {
            wm4.d("FamilyHealthHelper", "getMaxModifiedTimestamp param is wrong!");
            xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, null);
        } else {
            long jH = tableType != 1009 ? tableType != 1015 ? tableType != 1018 ? tableType != 1059 ? tableType != 1064 ? tableType != 1011 ? tableType != 1012 ? 0L : db.G().h(ssoid, startTime, endTime) : db.F0().c(ssoid) : db.n1().c(ssoid) : db.s().c(ssoid) : db.V0().c(ssoid) : db.o().c(ssoid) : db.Z().c(ssoid);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(jH));
            xwa.b(listener, 0, arrayList);
        }
    }

    public final void l(@Nullable String ssoid, long startTime, int tableType) {
        if (ssoid == null || ssoid.length() == 0) {
            wm4.d("FamilyHealthHelper", "syncFriendData param is wrong!");
        }
    }
}
