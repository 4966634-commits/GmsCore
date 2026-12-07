package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.AccountInfo;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBAccountInfo;
import com.heytap.databaseengineservice.db.table.DBTrackTemp;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.ny4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J1\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00162\b\u0010\t\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/xx8;", "", "<init>", "()V", "", "c", "Lcom/heytap/databaseengine/model/AccountInfo;", "accountInfo", "Lcom/heytap/databaseengine/callback/ICommonListener;", "listener", "Lcom/oplus/aiunit/vision/em;", "accountInfoDao", "Landroid/content/Context;", "mContext", "f", "(Lcom/heytap/databaseengine/model/AccountInfo;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/em;Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengine/model/AccountInfo;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/em;)V", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengine/option/DataInsertOption;", "Lcom/heytap/databaseengine/callback/IDataOperateListener;", "e", "(Lcom/heytap/databaseengine/option/DataInsertOption;Lcom/heytap/databaseengine/callback/IDataOperateListener;)V", "", "ssoid", "d", "(Ljava/lang/String;Lcom/heytap/databaseengine/callback/IDataOperateListener;)V", "Lcom/heytap/databaseengine/callback/IDataReadResultListener;", "j", "(Ljava/lang/String;Lcom/heytap/databaseengine/callback/IDataReadResultListener;)V", "", "b", "Ljava/util/List;", "mBlanketDataReturn", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "singleThread", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class xx8 {

    @NotNull
    public static final xx8 a = new xx8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Object> mBlanketDataReturn = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ExecutorService singleThread = q42.a.b().d("HealthInnerHelper");

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public static final a<T> i = new a<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Long it) {
            Intrinsics.checkNotNullParameter(it, "it");
            q42 q42Var = q42.a;
            if (!q42Var.b().q() && !nl0.f()) {
                q42Var.d().V();
            } else {
                q42Var.d().O(AppDatabase.M(q42Var.b().c()).getOpenHelper().getWritableDatabase());
            }
        }
    }

    public static final void g(Context context) {
        wlf.g(context);
    }

    public static final void h(Context context, AccountInfo accountInfo) {
        ny4.Companion companion = ny4.INSTANCE;
        AppDatabase appDatabaseM = AppDatabase.M(context);
        Intrinsics.checkNotNullExpressionValue(appDatabaseM, "getInstance(...)");
        String ssoid = accountInfo.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        companion.d(appDatabaseM, ssoid);
    }

    public final void c() {
        lki.B(1L, TimeUnit.MINUTES).y(s2m.INSTANCE.a()).k(a.i).v();
    }

    public final void d(@Nullable String ssoid, @Nullable IDataOperateListener listener) {
        wm4.c("HealthInnerHelper", "deleteTrackTemp: enter");
        try {
            if (ssoid != null) {
                xwa.b(listener, z4d.h().c(ssoid) < 1 ? 101003 : 0, mBlanketDataReturn);
            } else {
                wm4.d("HealthInnerHelper", "deleteTrackTemp() param is null!");
                xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
            }
        } catch (Exception e) {
            wm4.b("HealthInnerHelper", "delete track temp e = " + e.getMessage());
            xwa.b(listener, 101003, null);
        }
    }

    public final void e(@Nullable DataInsertOption option, @Nullable IDataOperateListener listener) {
        long jM;
        wm4.c("HealthInnerHelper", "insertTrackTemp");
        try {
            if (option == null) {
                wm4.d("HealthInnerHelper", "insertTrackTemp() param is null!");
                xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            List<SportHealthData> datas = option.getDatas();
            rw4 rw4Var = rw4.a;
            SportHealthData sportHealthData = datas.get(0);
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengine.model.OneTimeSport");
            DBTrackTemp dBTrackTempB = rw4Var.b((OneTimeSport) sportHealthData);
            if (dBTrackTempB == null) {
                return;
            }
            String ssoid = dBTrackTempB.getSsoid();
            z4d z4dVarH = z4d.h();
            List<DBTrackTemp> listK = z4dVarH.k(ssoid);
            List<DBTrackTemp> list = listK;
            if (list == null || list.isEmpty()) {
                jM = z4dVarH.m(dBTrackTempB);
            } else {
                DBTrackTemp dBTrackTemp = listK.get(0);
                Intrinsics.checkNotNull(dBTrackTemp);
                dBTrackTempB.setTrackId(dBTrackTemp.getTrackId());
                jM = z4dVarH.t(dBTrackTempB);
            }
            xwa.b(listener, jM < 1 ? 101001 : 0, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("HealthInnerHelper", "insert track temp e = " + e.getMessage());
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void f(@Nullable final AccountInfo accountInfo, @Nullable ICommonListener listener, @NotNull em accountInfoDao, @NotNull final Context mContext) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(accountInfoDao, "accountInfoDao");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        wm4.c("HealthInnerHelper", "login:");
        try {
            int[] iArr = {0};
            if (accountInfo != null && accountInfo.getLogin() && !TextUtils.isEmpty(accountInfo.getSsoid())) {
                List<DBAccountInfo> listQuery = accountInfoDao.query(true);
                List<DBAccountInfo> list = listQuery;
                if (list != null && !list.isEmpty()) {
                    Iterator<DBAccountInfo> it = listQuery.iterator();
                    while (it.hasNext()) {
                        it.next().setLogin(false);
                    }
                }
                accountInfoDao.b(listQuery);
                DBAccountInfo dBAccountInfoA = rw4.a.a(accountInfo);
                if (dBAccountInfoA == null) {
                    wm4.d("HealthInnerHelper", "login() insert data is wrong!");
                    xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                    return;
                }
                DBAccountInfo dBAccountInfoQuery = accountInfoDao.query(accountInfo.getSsoid());
                if (dBAccountInfoQuery != null) {
                    wm4.c("HealthInnerHelper", "login: update");
                    dBAccountInfoA.setAccountInfoId(dBAccountInfoQuery.getAccountInfoId());
                    jLongValue = accountInfoDao.d(dBAccountInfoA);
                    if (jLongValue != 1) {
                        wm4.d("HealthInnerHelper", "login() fail!");
                        iArr[0] = 100002;
                        xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, mBlanketDataReturn);
                        return;
                    } else {
                        wm4.c("HealthInnerHelper", "login: update count:" + jLongValue + ", status is: " + dBAccountInfoA.getLogin());
                    }
                } else {
                    wm4.c("HealthInnerHelper", "login: insert");
                    Long lC = accountInfoDao.c(dBAccountInfoA);
                    Intrinsics.checkNotNullExpressionValue(lC, "insert(...)");
                    jLongValue = lC.longValue();
                }
                xwa.d(listener, iArr[0], mBlanketDataReturn);
                wm4.c("HealthInnerHelper", "login: count:" + jLongValue);
                ExecutorService executorService = singleThread;
                executorService.execute(new Runnable() { // from class: com.oplus.aiunit.vision.vx8
                    @Override // java.lang.Runnable
                    public final void run() {
                        xx8.g(mContext);
                    }
                });
                qm qmVar = qm.a;
                if (Intrinsics.areEqual(qmVar.a(), accountInfo.getSsoid())) {
                    wm4.a("HealthInnerHelper", "ssoid:" + accountInfo.getSsoid());
                    return;
                }
                wm4.a("HealthInnerHelper", "noAccount:" + qmVar.a() + ", ssoid:" + accountInfo.getSsoid());
                executorService.execute(new Runnable() { // from class: com.oplus.aiunit.vision.wx8
                    @Override // java.lang.Runnable
                    public final void run() {
                        xx8.h(mContext, accountInfo);
                    }
                });
                return;
            }
            wm4.d("HealthInnerHelper", "login() param is wrong!");
            xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("HealthInnerHelper", "login e = " + e.getMessage());
            xwa.a(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void i(@Nullable AccountInfo accountInfo, @Nullable ICommonListener listener, @NotNull em accountInfoDao) {
        Intrinsics.checkNotNullParameter(accountInfoDao, "accountInfoDao");
        wm4.c("HealthInnerHelper", "logout:");
        try {
            int[] iArr = {0};
            if (accountInfo != null && !accountInfo.getLogin()) {
                DBAccountInfo dBAccountInfoA = rw4.a.a(accountInfo);
                if (dBAccountInfoA == null) {
                    wm4.d("HealthInnerHelper", "logout() param is wrong!");
                    xwa.a(listener, 101001, mBlanketDataReturn);
                    return;
                }
                DBAccountInfo dBAccountInfoQuery = accountInfoDao.query(accountInfo.getSsoid());
                if (dBAccountInfoQuery == null || !dBAccountInfoQuery.getLogin()) {
                    wm4.a("HealthInnerHelper", "logout status is log_out!");
                } else {
                    wm4.a("HealthInnerHelper", "logout: update status to login_out!");
                    dBAccountInfoA.setAccountInfoId(dBAccountInfoQuery.getAccountInfoId());
                    long jD = accountInfoDao.d(dBAccountInfoA);
                    if (jD != 1) {
                        wm4.d("HealthInnerHelper", "logout() fail!");
                        iArr[0] = 100002;
                        xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, mBlanketDataReturn);
                        return;
                    } else {
                        wm4.a("HealthInnerHelper", "logout success: update count:" + jD + ", status is: " + dBAccountInfoA.getLogin());
                    }
                }
                xwa.d(listener, iArr[0], mBlanketDataReturn);
                return;
            }
            wm4.d("HealthInnerHelper", "logout() param is wrong!");
            xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("HealthInnerHelper", "logout e = " + e.getMessage());
            xwa.a(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void j(@Nullable String ssoid, @Nullable IDataReadResultListener listener) {
        wm4.c("HealthInnerHelper", "readTrackTemp");
        try {
            if (ssoid == null) {
                wm4.d("HealthInnerHelper", "readTrackTemp() param is null!");
                xwa.c(listener, mBlanketDataReturn, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, 2);
                return;
            }
            List<OneTimeSport> listL = rw4.a.l(z4d.h().k(ssoid));
            List<OneTimeSport> list = listL;
            if (list != null && !list.isEmpty()) {
                wm4.d("HealthInnerHelper", "readTrackTemp list size is " + listL.size());
                wx4.l(1004, listL, listener);
            }
            wm4.a("HealthInnerHelper", "read: read all over ");
            xwa.c(listener, mBlanketDataReturn, 0, 2);
        } catch (Exception e) {
            wm4.b("HealthInnerHelper", "read track temp e = " + e.getMessage());
            xwa.c(listener, mBlanketDataReturn, 101002, 2);
        }
    }

    public final void k(@Nullable DataSyncOption option) {
        wm4.c("HealthInnerHelper", "synCloud!");
        if (option == null) {
            wm4.d("HealthInnerHelper", "synCloud option is null");
            return;
        }
        String ssoid = option.getSsoid();
        if (ssoid == null || ssoid.length() == 0 || Intrinsics.areEqual(qm.a.b(), option.getSsoid())) {
            o2m.i().I(option);
        } else {
            p4m.c().j(option);
        }
    }
}
