package com.heytap.databaseengineservice;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import com.heytap.databaseengine.IHealthManager;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.AccountInfo;
import com.heytap.databaseengine.model.SpaceInfo;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.oplus.aiunit.vision.b0h;
import com.oplus.aiunit.vision.bw5;
import com.oplus.aiunit.vision.em;
import com.oplus.aiunit.vision.g6o;
import com.oplus.aiunit.vision.guj;
import com.oplus.aiunit.vision.kj5;
import com.oplus.aiunit.vision.nuj;
import com.oplus.aiunit.vision.p6o;
import com.oplus.aiunit.vision.pv5;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.s7o;
import com.oplus.aiunit.vision.u5o;
import com.oplus.aiunit.vision.u6o;
import com.oplus.aiunit.vision.ve7;
import com.oplus.aiunit.vision.wlf;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xx8;
import com.oplus.aiunit.vision.z3e;
import com.oplus.aiunit.vision.z4d;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes8.dex */
public class OIHealthManager extends IHealthManager.Stub {
    private static final String TAG = "OIHealthMan";
    private final em mAccountInfoDao;
    private final Context mContext;
    private final AppDatabase mDB;
    private final bw5 mDeviceInfoDao;
    private final z4d mOIHealthManagerHelper;
    private final ExecutorService mReadThread;
    private final ExecutorService mSingleThread;
    private final guj mSpaceDao;
    private final u5o mUserBoundDeviceDao;
    private final g6o mUserGoalInfoDao;
    private final u6o mUserInfoDao;
    private final s7o mUserPreferenceDao;

    public OIHealthManager() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context contextC = q42.common.c();
        this.mContext = contextC;
        AppDatabase appDatabaseM = AppDatabase.M(contextC);
        this.mDB = appDatabaseM;
        ExecutorService executorServiceD = q42.common.d(TAG);
        this.mSingleThread = executorServiceD;
        this.mReadThread = q42.common.r(TAG);
        this.mDeviceInfoDao = appDatabaseM.D();
        this.mUserInfoDao = appDatabaseM.h1();
        this.mAccountInfoDao = appDatabaseM.j();
        this.mUserGoalInfoDao = appDatabaseM.g1();
        this.mUserPreferenceDao = appDatabaseM.i1();
        this.mUserBoundDeviceDao = appDatabaseM.f1();
        this.mSpaceDao = appDatabaseM.N0();
        this.mOIHealthManagerHelper = z4d.h();
        executorServiceD.execute(new Runnable() { // from class: com.oplus.aiunit.vision.u4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$new$0();
            }
        });
        xx8.a.c();
        wm4.c(TAG, "init end, cost(ms):" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearFriendData$26(String str, int i) {
        ve7.a.a(str, i, this.mDB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteSpaceInfo$22(IDataOperateListener iDataOperateListener) {
        nuj.a.a(iDataOperateListener, this.mSpaceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteUserBoundDevice$19(String str, String str2, IDataOperateListener iDataOperateListener) {
        pv5.a.a(str, str2, iDataOperateListener, this.mUserBoundDeviceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteUserDbData$31(String str, ICommonListener iCommonListener) {
        kj5.a(this.mDB, str, iCommonListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMaxModifiedTimestamp$25(String str, long j, long j2, int i, IDataOperateListener iDataOperateListener) {
        ve7.a.k(str, j, j2, i, iDataOperateListener, this.mDB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserBoundDevices$18(String str, ICommonListener iCommonListener) {
        pv5.a.b(str, iCommonListener, this.mUserBoundDeviceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserPreference$13(String str, String str2, ICommonListener iCommonListener) {
        p6o.a.a(str, str2, iCommonListener, this.mUserPreferenceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserPreferenceNew$14(String str, String str2, String str3, boolean z, ICommonListener iCommonListener) {
        p6o.a.b(str, str2, str3, z, iCommonListener, this.mUserPreferenceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertOrUpdateSpaceInfo$24(String str, String str2, List list, IDataOperateListener iDataOperateListener) {
        nuj.a.b(str, str2, list, iDataOperateListener, this.mSpaceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertSpaceInfo$21(List list, IDataOperateListener iDataOperateListener) {
        nuj.a.c(list, iDataOperateListener, this.mSpaceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertUserGoalInfo$10(List list, IDataOperateListener iDataOperateListener) {
        p6o.a.e(list, iDataOperateListener, this.mUserGoalInfoDao, this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertUserInfo$5(UserInfo userInfo, IDataOperateListener iDataOperateListener) {
        p6o.a.f(userInfo, iDataOperateListener, this.mUserInfoDao, this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$login$7(AccountInfo accountInfo, ICommonListener iCommonListener) {
        xx8.a.f(accountInfo, iCommonListener, this.mAccountInfoDao, this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logout$8(AccountInfo accountInfo, ICommonListener iCommonListener) {
        xx8.a.i(accountInfo, iCommonListener, this.mAccountInfoDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        wlf.g(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$querySpaceByPageCode$23(String str, String str2, ICommonListener iCommonListener) {
        nuj.a.d(str, str2, iCommonListener, this.mSpaceDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reSetUserDataSyncStatus$30(String str, ICommonListener iCommonListener) {
        b0h.a(this.mDB, str, iCommonListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readDBDataToFile$28(String str, List list, ICommonListener iCommonListener) {
        DataMovingUtil.c(this.mDB, str, list, iCommonListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readDeviceInfo$1(List list, ICommonListener iCommonListener) {
        pv5.a.c(list, iCommonListener, this.mDeviceInfoDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readUserGoalInfo$11(String str, int i, ICommonListener iCommonListener) {
        p6o.a.i(str, i, iCommonListener, this.mUserGoalInfoDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readUserInfo$6(String str, ICommonListener iCommonListener) {
        p6o.a.j(str, iCommonListener, this.mUserInfoDao);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveDataToDBFromFile$29(String str, String str2, ICommonListener iCommonListener) {
        DataMovingUtil.d(this.mDB, str, str2, iCommonListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserPreference$12(UserPreference userPreference, boolean z, IDataOperateListener iDataOperateListener) {
        p6o.a.m(userPreference, z, iDataOperateListener, this.mUserPreferenceDao, this.mContext);
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void clearFriendData(final String str, final int i) {
        wm4.c(TAG, "clearFriendData: enter db is " + this.mDB);
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.j4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$clearFriendData$26(str, i);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void deleteSpaceInfo(final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.m4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$deleteSpaceInfo$22(iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void deleteSportHealthData(final DataDeleteOption dataDeleteOption, final IDataOperateListener iDataOperateListener) {
        wm4.c(TAG, "deleteSportHealthData: enter db is " + this.mDB);
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.y3d
            @Override // java.lang.Runnable
            public final void run() {
                hy4.a.b(dataDeleteOption, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void deleteTrackTemp(final String str, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.c4d
            @Override // java.lang.Runnable
            public final void run() {
                xx8.a.d(str, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void deleteUserBoundDevice(final String str, final String str2, final IDataOperateListener iDataOperateListener) {
        wm4.c(TAG, "deleteUserBoundDevice: enter db is " + this.mDB);
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.s3d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$deleteUserBoundDevice$19(str, str2, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void deleteUserDbData(final String str, final ICommonListener iCommonListener) {
        wm4.c(TAG, "deleteUserDbData!");
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.q4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$deleteUserDbData$31(str, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void getMaxModifiedTimestamp(final String str, final long j, final long j2, final int i, final IDataOperateListener iDataOperateListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.t3d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$getMaxModifiedTimestamp$25(str, j, j2, i, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void getUserBoundDevices(final String str, final ICommonListener iCommonListener) {
        wm4.c(TAG, "getUserBoundDevices: enter db is " + this.mDB);
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.u3d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$getUserBoundDevices$18(str, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void getUserPreference(final String str, final String str2, final ICommonListener iCommonListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.t4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$getUserPreference$13(str, str2, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void getUserPreferenceNew(final String str, final String str2, final String str3, final boolean z, final ICommonListener iCommonListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.a4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$getUserPreferenceNew$14(str, str2, str3, z, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertFitData(final DataInsertOption dataInsertOption, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.w3d
            @Override // java.lang.Runnable
            public final void run() {
                hy4.a.c(dataInsertOption, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertOrUpdateSpaceInfo(final String str, final String str2, final List<SpaceInfo> list, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.e4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$insertOrUpdateSpaceInfo$24(str, str2, list, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertSpaceInfo(final List<SpaceInfo> list, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.r4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$insertSpaceInfo$21(list, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertSportHealthData(final DataInsertOption dataInsertOption, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.i4d
            @Override // java.lang.Runnable
            public final void run() {
                hy4.a.d(dataInsertOption, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertTrackTemp(final DataInsertOption dataInsertOption, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.z3d
            @Override // java.lang.Runnable
            public final void run() {
                xx8.a.e(dataInsertOption, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertUserGoalInfo(final List<UserGoalInfo> list, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.n4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$insertUserGoalInfo$10(list, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void insertUserInfo(final UserInfo userInfo, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.v3d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$insertUserInfo$5(userInfo, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void login(final AccountInfo accountInfo, final ICommonListener iCommonListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.q3d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$login$7(accountInfo, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void logout(final AccountInfo accountInfo, final ICommonListener iCommonListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.b4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$logout$8(accountInfo, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void onDeviceConnectChanged(int i) {
        this.mOIHealthManagerHelper.o(i);
    }

    @Override // com.heytap.databaseengine.IHealthManager.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (!q42.common.c().getPackageName().equals(z3e.INSTANCE.c(q42.common.c(), Binder.getCallingUid()))) {
            wm4.b(TAG, "permission check fail");
            parcel2.writeException(new Exception("permission check fail"));
            return true;
        }
        try {
            return super.onTransact(i, parcel, parcel2, i2);
        } catch (RemoteException e) {
            wm4.a(TAG, "Unexpected remote exception:" + e);
            return true;
        }
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void querySpaceByPageCode(final String str, final String str2, final ICommonListener iCommonListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.o4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$querySpaceByPageCode$23(str, str2, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void reSetUserDataSyncStatus(final String str, final ICommonListener iCommonListener) {
        wm4.c(TAG, "saveDataToDBFromFile!");
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.d4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$reSetUserDataSyncStatus$30(str, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void readDBDataToFile(final String str, final List<String> list, final ICommonListener iCommonListener) {
        wm4.c(TAG, "readDBDataToFile!");
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.f4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$readDBDataToFile$28(str, list, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void readDeviceInfo(final List<String> list, final ICommonListener iCommonListener) {
        wm4.c(TAG, "getDeviceInfo: enter db is " + this.mDB);
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.k4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$readDeviceInfo$1(list, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void readSportHealthData(final DataReadOptionV2 dataReadOptionV2, final IDataReadResultListener iDataReadResultListener) {
        wm4.c(TAG, "readSportHealthData: call pid is " + Binder.getCallingPid() + " table is:" + dataReadOptionV2.getDataTable());
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.r3d
            @Override // java.lang.Runnable
            public final void run() {
                hy4.a.e(dataReadOptionV2, iDataReadResultListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void readTrackTemp(final String str, final IDataReadResultListener iDataReadResultListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.l4d
            @Override // java.lang.Runnable
            public final void run() {
                xx8.a.j(str, iDataReadResultListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void readUserGoalInfo(final String str, final int i, final ICommonListener iCommonListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.v4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$readUserGoalInfo$11(str, i, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void readUserInfo(final String str, final ICommonListener iCommonListener) {
        this.mReadThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.g4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$readUserInfo$6(str, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void saveDataToDBFromFile(final String str, final String str2, final ICommonListener iCommonListener) {
        wm4.c(TAG, "saveDataToDBFromFile!");
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.x3d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$saveDataToDBFromFile$29(str, str2, iCommonListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void setUserPreference(final UserPreference userPreference, final boolean z, final IDataOperateListener iDataOperateListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.s4d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$setUserPreference$12(userPreference, z, iDataOperateListener);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void synCloud(final DataSyncOption dataSyncOption, ICommonListener iCommonListener) {
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.p4d
            @Override // java.lang.Runnable
            public final void run() {
                xx8.a.k(dataSyncOption);
            }
        });
    }

    @Override // com.heytap.databaseengine.IHealthManager
    public void syncFriendData(final String str, final long j, long j2, final int i) {
        wm4.c(TAG, "syncFriendData: enter db is " + this.mDB);
        this.mSingleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.h4d
            @Override // java.lang.Runnable
            public final void run() {
                ve7.a.l(str, j, i);
            }
        });
    }
}
