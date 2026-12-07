package com.heytap.databaseengine.api;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.heytap.databaseengine.IBinderPool;
import com.heytap.databaseengine.IHealthManager;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.api.a;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.AccountInfo;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SpaceInfo;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.health.international.BuildConfig;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bkk;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.km8;
import com.oplus.aiunit.vision.m2q;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wx4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@Keep
/* loaded from: classes8.dex */
public class SportHealthDataAPI implements ISportHealthDataAPI {
    private static final String TAG = "SportHealthDataAPI";
    private volatile com.heytap.databaseengine.api.a<IHealthManager> mApiHolder;
    private static final AtomicInteger threadNumber = new AtomicInteger(1);
    private static final fqh QUERY_BINDER_SCHEDULER = mqh.b(Executors.newFixedThreadPool(8, new ThreadFactory() { // from class: com.oplus.aiunit.vision.vak
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return SportHealthDataAPI.O(runnable);
        }
    }));
    private static final IHealthManager DEFAULT_HEALTH_MANAGER = new IHealthManager.Default();

    public static class a {
        public static final SportHealthDataAPI a = new SportHealthDataAPI();
    }

    public static /* synthetic */ IHealthManager C(IBinder iBinder) {
        try {
            IHealthManager iHealthManagerAsInterface = IHealthManager.Stub.asInterface(IBinderPool.Stub.asInterface(iBinder).queryBinder("IHealthManager"));
            km8.e(TAG, "convert: iHealthManager = " + iHealthManagerAsInterface);
            return iHealthManagerAsInterface;
        } catch (RemoteException unused) {
            km8.e(TAG, "convert: endTime = " + System.currentTimeMillis());
            return null;
        }
    }

    public static /* synthetic */ Thread O(Runnable runnable) {
        return new Thread(runnable, "query_binder@" + threadNumber.getAndIncrement());
    }

    private ocd<IHealthManager> commFun() {
        return commFun("");
    }

    private Intent createExplicitIntent(Context context, Intent intent) {
        if (context == null) {
            km8.i(TAG, "createExplicitIntent: ctx is null");
            return null;
        }
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && listQueryIntentServices.size() == 1) {
            return intent;
        }
        km8.i(TAG, "createExplicitIntent: resolveInfo is null or size is not 1");
        return null;
    }

    private boolean defaultBindCallback(IHealthManager iHealthManager, add<CommonBackBean> addVar) {
        if (!(iHealthManager instanceof IHealthManager.Default)) {
            return false;
        }
        km8.i(TAG, "bind fail, object is default:" + iHealthManager);
        unBindServiceAfterEmitter(addVar, new CommonBackBean(100015, new ArrayList()));
        return true;
    }

    public static ISportHealthDataAPI getInstance() {
        return a.a;
    }

    private synchronized void initApiHolder() {
        Intent intent = new Intent("com.heytap.health.dataservice");
        intent.setPackage(BuildConfig.APPLICATION_ID);
        intent.putExtra("type", "IHealthManager");
        if (createExplicitIntent(m2q.a(), intent) == null) {
            km8.i(TAG, "bindService: explicitIntent is null!");
            return;
        }
        try {
            this.mApiHolder = new com.heytap.databaseengine.api.a<>("SportHealthDataApi", m2q.a(), intent, 4, 1000, new a.e() { // from class: com.oplus.aiunit.vision.wbk
                @Override // com.heytap.databaseengine.api.a.e
                public final Object a(IBinder iBinder) {
                    return SportHealthDataAPI.C(iBinder);
                }
            }, null);
            this.mApiHolder.w(30000);
            QUERY_BINDER_SCHEDULER.createWorker().schedule(new Runnable() { // from class: com.oplus.aiunit.vision.xbk
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.lambda$initApiHolder$2();
                }
            });
        } catch (Exception e) {
            km8.e(TAG, "initApiHolder e:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearFriendData$51(IHealthManager iHealthManager, String str, int i, add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.clearFriendData(str, i);
            unBindServiceAfterEmitter(addVar, new CommonBackBean(0, null));
        } catch (Exception e) {
            km8.b(TAG, "clearFriendData exception ,message : " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$clearFriendData$52(final String str, final int i, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ybk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$clearFriendData$51(iHealthManager, str, i, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ IHealthManager lambda$commFun$57(String str, String str2, Integer num) throws Throwable {
        km8.e(TAG, str + ": startTime = " + System.currentTimeMillis() + " table is " + str2);
        if (this.mApiHolder == null) {
            km8.e(TAG, "commFun mApi is null");
            initApiHolder();
        }
        IHealthManager iHealthManager = this.mApiHolder != null ? (IHealthManager) this.mApiHolder.t() : null;
        km8.e(TAG, str + ": end = " + System.currentTimeMillis() + " table is " + str2);
        if (iHealthManager != null) {
            return iHealthManager;
        }
        km8.e(TAG, "bind service fail");
        return DEFAULT_HEALTH_MANAGER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteSportHealthData$7(IHealthManager iHealthManager, DataDeleteOption dataDeleteOption, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.deleteSportHealthData(dataDeleteOption, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.3
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "deleteSportHealthData endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "deleteSportHealthData e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, "delete data fail" + dataDeleteOption.toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$deleteSportHealthData$8(final DataDeleteOption dataDeleteOption, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.zak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$deleteSportHealthData$7(iHealthManager, dataDeleteOption, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteTrackTemp$33(IHealthManager iHealthManager, String str, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.deleteTrackTemp(str, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.15
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "deleteTrackTemp e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, "deleteTrackTemp fail "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$deleteTrackTemp$34(final String str, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$deleteTrackTemp$33(iHealthManager, str, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteUserBoundDevice$39(IHealthManager iHealthManager, String str, String str2, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.deleteUserBoundDevice(str, str2, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.18
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "deleteUserBoundDevice endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "deleteUserBoundDevice e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, "delete data fail" + str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$deleteUserBoundDevice$40(final String str, final String str2, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$deleteUserBoundDevice$39(iHealthManager, str, str2, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteUserDbData$55(IHealthManager iHealthManager, String str, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.deleteUserDbData(str, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.23
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "deleteUserDbData onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "deleteUserDbData onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "deleteUserDbData() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$deleteUserDbData$56(final String str, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$deleteUserDbData$55(iHealthManager, str, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceInfo$3(IHealthManager iHealthManager, List list, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.readDeviceInfo(list, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.1
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list2) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list2));
                    km8.e(SportHealthDataAPI.TAG, "getDeviceInfo onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list2) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list2));
                    km8.e(SportHealthDataAPI.TAG, "getDeviceInfo onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getDeviceInfo() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getDeviceInfo$4(final List list, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.rbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getDeviceInfo$3(iHealthManager, list, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMaxModifiedTimestamp$49(IHealthManager iHealthManager, String str, long j, long j2, int i, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.getMaxModifiedTimestamp(str, j, j2, i, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.22
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i2, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(0, list));
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getMaxModifiedTimestamp exception, message : " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, "getMaxModifiedTimestamp fail"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getMaxModifiedTimestamp$50(final String str, final long j, final long j2, final int i, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.gck
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getMaxModifiedTimestamp$49(iHealthManager, str, j, j2, i, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserBoundDevices$37(IHealthManager iHealthManager, String str, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.getUserBoundDevices(str, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.17
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserBoundDevices onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserBoundDevices onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getUserBoundDevices() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getUserBoundDevices$38(final String str, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.jbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getUserBoundDevices$37(iHealthManager, str, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserGoalInfo$23(IHealthManager iHealthManager, String str, int i, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.readUserGoalInfo(str, i, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.10
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i2, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i2, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserGoalInfo onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i2, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i2, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserGoalInfo onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getUserGoalInfo() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getUserGoalInfo$24(final String str, final int i, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ack
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getUserGoalInfo$23(iHealthManager, str, i, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserInfo$13(IHealthManager iHealthManager, String str, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.readUserInfo(str, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.6
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserInfo onFailure: errCoode = " + i);
                    km8.e(SportHealthDataAPI.TAG, "getUserInfo onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserInfo onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getUserInfo() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getUserInfo$14(final String str, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.nbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getUserInfo$13(iHealthManager, str, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserPreference$27(IHealthManager iHealthManager, String str, String str2, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.getUserPreference(str, str2, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.12
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserPreference onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserPreference onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getUserPreference() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getUserPreference$28(final String str, final String str2, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.qak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getUserPreference$27(iHealthManager, str, str2, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUserPreferenceNew$29(IHealthManager iHealthManager, String str, String str2, String str3, boolean z, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.getUserPreferenceNew(str, str2, str3, z, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.13
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserPreferenceNew onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "getUserPreferenceNew onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "getUserPreferenceNew() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$getUserPreferenceNew$30(final String str, final String str2, final String str3, final boolean z, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$getUserPreferenceNew$29(iHealthManager, str, str2, str3, z, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initApiHolder$2() {
        km8.a(TAG, "getApiSync: schedule start");
        this.mApiHolder.t();
        km8.a(TAG, "getApiSync: schedule end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertFitData$41(IHealthManager iHealthManager, DataInsertOption dataInsertOption, add addVar) throws Throwable {
        SportHealthDataAPI sportHealthDataAPI;
        final add addVar2;
        if (defaultBindCallback(iHealthManager, addVar)) {
            return;
        }
        final int[] iArr = {0};
        final Object[] objArr = {Boolean.TRUE};
        try {
            List<DataInsertOption> listH = wx4.h(dataInsertOption);
            km8.e(TAG, "insertFitData: table = " + dataInsertOption.getDataTable() + "count:" + listH.size());
            final int[] iArr2 = {listH.size()};
            Iterator<DataInsertOption> it = listH.iterator();
            while (it.hasNext()) {
                sportHealthDataAPI = this;
                final DataInsertOption dataInsertOption2 = dataInsertOption;
                addVar2 = addVar;
                try {
                    iHealthManager.insertFitData(it.next(), new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.19
                        @Override // com.heytap.databaseengine.callback.IDataOperateListener
                        public void onResult(int i, List list) {
                            if (i != 0) {
                                iArr[0] = i;
                            } else {
                                SportHealthDataAPI.this.notifyMedalRecord(dataInsertOption2);
                            }
                            objArr[0] = list;
                            int[] iArr3 = iArr2;
                            int i2 = iArr3[0] - 1;
                            iArr3[0] = i2;
                            if (i2 == 0) {
                                SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(iArr[0], list));
                                km8.e(SportHealthDataAPI.TAG, "insertFitData: endTime = " + System.currentTimeMillis());
                            }
                        }
                    });
                    this = sportHealthDataAPI;
                    dataInsertOption = dataInsertOption2;
                    addVar = addVar2;
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    km8.b(TAG, "insertFitData() e = " + exc.getMessage());
                    iArr[0] = 100005;
                    String message = exc.getMessage();
                    objArr[0] = message;
                    sportHealthDataAPI.unBindServiceAfterEmitter(addVar2, new CommonBackBean(iArr[0], message));
                    return;
                }
            }
        } catch (Exception e2) {
            e = e2;
            sportHealthDataAPI = this;
            addVar2 = addVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$insertFitData$42(final DataInsertOption dataInsertOption, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.sbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$insertFitData$41(iHealthManager, dataInsertOption, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertSportHealthData$5(IHealthManager iHealthManager, DataInsertOption dataInsertOption, add addVar) throws Throwable {
        SportHealthDataAPI sportHealthDataAPI;
        final add addVar2;
        final int[] iArr = {0};
        final Object[] objArr = {Boolean.TRUE};
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            List<DataInsertOption> listH = wx4.h(dataInsertOption);
            km8.e(TAG, "insertSportHealthData: table = " + dataInsertOption.getDataTable() + ", count:" + listH.size());
            final int[] iArr2 = {listH.size()};
            Iterator<DataInsertOption> it = listH.iterator();
            while (it.hasNext()) {
                sportHealthDataAPI = this;
                final DataInsertOption dataInsertOption2 = dataInsertOption;
                addVar2 = addVar;
                try {
                    iHealthManager.insertSportHealthData(it.next(), new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.2
                        @Override // com.heytap.databaseengine.callback.IDataOperateListener
                        public void onResult(int i, List list) {
                            if (i != 0) {
                                iArr[0] = i;
                            }
                            int[] iArr3 = iArr2;
                            int i2 = iArr3[0] - 1;
                            iArr3[0] = i2;
                            if (i2 == 0) {
                                SportHealthDataAPI.this.notifyMedalRecord(dataInsertOption2);
                                SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(iArr[0], objArr[0]));
                                km8.e(SportHealthDataAPI.TAG, "insertSportHealthData: endTime = " + System.currentTimeMillis());
                            }
                        }
                    });
                    this = sportHealthDataAPI;
                    dataInsertOption = dataInsertOption2;
                    addVar = addVar2;
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    km8.b(TAG, "insertSportHealthData() e = " + exc.getMessage());
                    iArr[0] = 100005;
                    String message = exc.getMessage();
                    objArr[0] = message;
                    sportHealthDataAPI.unBindServiceAfterEmitter(addVar2, new CommonBackBean(iArr[0], message));
                    return;
                }
            }
        } catch (Exception e2) {
            e = e2;
            sportHealthDataAPI = this;
            addVar2 = addVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$insertSportHealthData$6(final DataInsertOption dataInsertOption, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.sak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$insertSportHealthData$5(iHealthManager, dataInsertOption, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertTrackTemp$31(IHealthManager iHealthManager, DataInsertOption dataInsertOption, add addVar) throws Throwable {
        SportHealthDataAPI sportHealthDataAPI;
        final add addVar2;
        if (defaultBindCallback(iHealthManager, addVar)) {
            return;
        }
        final int[] iArr = {0};
        final Object[] objArr = {Boolean.TRUE};
        try {
            List<DataInsertOption> listH = wx4.h(dataInsertOption);
            km8.e(TAG, "insertTrackTemp: table = " + dataInsertOption.getDataTable() + "count:" + listH.size());
            final int[] iArr2 = {listH.size()};
            Iterator<DataInsertOption> it = listH.iterator();
            while (it.hasNext()) {
                sportHealthDataAPI = this;
                addVar2 = addVar;
                try {
                    iHealthManager.insertTrackTemp(it.next(), new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.14
                        @Override // com.heytap.databaseengine.callback.IDataOperateListener
                        public void onResult(int i, List list) {
                            if (i != 0) {
                                iArr[0] = i;
                            }
                            int[] iArr3 = iArr2;
                            int i2 = iArr3[0] - 1;
                            iArr3[0] = i2;
                            if (i2 == 0) {
                                SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(iArr[0], objArr[0]));
                                km8.e(SportHealthDataAPI.TAG, "insertTrackTemp: endTime = " + System.currentTimeMillis());
                            }
                        }
                    });
                    this = sportHealthDataAPI;
                    addVar = addVar2;
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    km8.b(TAG, "insertTrackTemp() e = " + exc.getMessage());
                    iArr[0] = 100005;
                    String message = exc.getMessage();
                    objArr[0] = message;
                    sportHealthDataAPI.unBindServiceAfterEmitter(addVar2, new CommonBackBean(iArr[0], message));
                    return;
                }
            }
        } catch (Exception e2) {
            e = e2;
            sportHealthDataAPI = this;
            addVar2 = addVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$insertTrackTemp$32(final DataInsertOption dataInsertOption, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.tbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$insertTrackTemp$31(iHealthManager, dataInsertOption, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$login$15(IHealthManager iHealthManager, AccountInfo accountInfo, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.login(accountInfo, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.7
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "login onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "login onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "login() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$login$16(final AccountInfo accountInfo, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.gbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$login$15(iHealthManager, accountInfo, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logout$17(IHealthManager iHealthManager, AccountInfo accountInfo, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.logout(accountInfo, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.8
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "logout onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "logout onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "logout() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$logout$18(final AccountInfo accountInfo, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.oak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$logout$17(iHealthManager, accountInfo, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDeviceConnectChanged$43(IHealthManager iHealthManager, int i, add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.onDeviceConnectChanged(i);
            unBindServiceAfterEmitter(addVar, new CommonBackBean(0, null));
        } catch (Exception e) {
            km8.b(TAG, "onDeviceConnectChanged exception ,message : " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$onDeviceConnectChanged$44(final int i, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$onDeviceConnectChanged$43(iHealthManager, i, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$querySpaceByPageCode$45(IHealthManager iHealthManager, String str, String str2, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.querySpaceByPageCode(str, str2, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.20
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "querySpaceByPageCode onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "querySpaceByPageCode onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "querySpaceByPageCode exception, message : " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$querySpaceByPageCode$46(final String str, final String str2, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ibk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$querySpaceByPageCode$45(iHealthManager, str, str2, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reSetUserDataSyncStatus$62(IHealthManager iHealthManager, String str, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.reSetUserDataSyncStatus(str, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.26
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "saveDBToDataFromFile onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "saveDBToDataFromFile onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "saveDBToDataFromFile() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$reSetUserDataSyncStatus$63(final String str, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ebk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$reSetUserDataSyncStatus$62(iHealthManager, str, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readDBDataToFile$58(IHealthManager iHealthManager, String str, List list, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.readDBDataToFile(str, list, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.24
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list2) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list2));
                    km8.e(SportHealthDataAPI.TAG, "readDBDataToFile onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list2) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list2));
                    km8.e(SportHealthDataAPI.TAG, "readDBDataToFile onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "readDBDataToFile() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$readDBDataToFile$59(final String str, final List list, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$readDBDataToFile$58(iHealthManager, str, list, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$readSportHealthData$10(final DataReadOption dataReadOption, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hck
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$readSportHealthData$9(iHealthManager, dataReadOption, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readSportHealthData$9(IHealthManager iHealthManager, DataReadOption dataReadOption, add addVar) throws Throwable {
        SportHealthDataAPI sportHealthDataAPI;
        final add addVar2;
        Exception exc;
        DataReadOptionV2 dataReadOptionV2CopyDataToReadOptionV2;
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            final SparseArray sparseArray = new SparseArray();
            final ArrayList arrayList = new ArrayList();
            final int dataTable = dataReadOption.getDataTable();
            km8.e(TAG, "read table: " + dataTable);
            if (dataReadOption instanceof DataReadOptionV2) {
                try {
                    dataReadOptionV2CopyDataToReadOptionV2 = (DataReadOptionV2) dataReadOption;
                } catch (Exception e) {
                    exc = e;
                    sportHealthDataAPI = this;
                    addVar2 = addVar;
                    km8.b(TAG, "readSportHealthData() e = " + exc.getMessage());
                    sportHealthDataAPI.unBindServiceAfterEmitter(addVar2, new CommonBackBean(100005, null, 0));
                }
            } else {
                dataReadOptionV2CopyDataToReadOptionV2 = dataReadOption.copyDataToReadOptionV2();
            }
            sportHealthDataAPI = this;
            addVar2 = addVar;
            try {
                iHealthManager.readSportHealthData(dataReadOptionV2CopyDataToReadOptionV2, new IDataReadResultListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.4
                    @Override // com.heytap.databaseengine.callback.IDataReadResultListener
                    public void onResult(List list, int i, int i2) {
                        if (!wx4.m(list, i, i2, arrayList, sparseArray)) {
                            km8.e(SportHealthDataAPI.TAG, "packDivideReadData READ_PART_OVER table:" + dataTable + " errorCode:" + i);
                            return;
                        }
                        if (sparseArray.size() > 0) {
                            km8.e(SportHealthDataAPI.TAG, "readSportHealthData table: " + dataTable + " allData.get size: " + ((List) sparseArray.get(dataTable)).size());
                            if (dataTable == 1004) {
                                for (int i3 = 0; i3 < ((List) sparseArray.get(dataTable)).size(); i3++) {
                                    String data = ((OneTimeSport) ((List) sparseArray.get(dataTable)).get(i3)).getData();
                                    if (data != null && !data.isEmpty() && !data.contains(":")) {
                                        bkk bkkVar = bkk.a;
                                        ((OneTimeSport) ((List) sparseArray.get(dataTable)).get(i3)).getData();
                                        throw null;
                                    }
                                }
                            }
                            SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(0, sparseArray.get(dataTable), i2));
                        } else {
                            km8.e(SportHealthDataAPI.TAG, "allData is empty table:" + dataTable + " errorCode:" + i);
                            SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(101005, null, i2));
                        }
                        km8.e(SportHealthDataAPI.TAG, "readSportHealthData: endTime = " + System.currentTimeMillis());
                    }
                });
            } catch (Exception e2) {
                e = e2;
                exc = e;
                km8.b(TAG, "readSportHealthData() e = " + exc.getMessage());
                sportHealthDataAPI.unBindServiceAfterEmitter(addVar2, new CommonBackBean(100005, null, 0));
            }
        } catch (Exception e3) {
            e = e3;
            sportHealthDataAPI = this;
            addVar2 = addVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readTrackTemp$35(IHealthManager iHealthManager, String str, add addVar) throws Throwable {
        SportHealthDataAPI sportHealthDataAPI;
        final add addVar2;
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            final SparseArray sparseArray = new SparseArray();
            final ArrayList arrayList = new ArrayList();
            final int i = 1004;
            sportHealthDataAPI = this;
            addVar2 = addVar;
            try {
                iHealthManager.readTrackTemp(str, new IDataReadResultListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.16
                    @Override // com.heytap.databaseengine.callback.IDataReadResultListener
                    public void onResult(List list, int i2, int i3) {
                        if (wx4.m(list, i2, i3, arrayList, sparseArray)) {
                            if (sparseArray.size() <= 0) {
                                SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(i2, null, i3));
                                return;
                            }
                            km8.a(SportHealthDataAPI.TAG, "readSportHealthData  table: 1004 allData.get size: " + ((List) sparseArray.get(i)).size());
                            SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar2, new CommonBackBean(i2, sparseArray.get(i), i3));
                        }
                    }
                });
            } catch (Exception e) {
                e = e;
                km8.b(TAG, "deleteTrackTemp e = " + e.getMessage());
                sportHealthDataAPI.unBindServiceAfterEmitter(addVar2, new CommonBackBean(100005, "deleteTrackTemp fail "));
            }
        } catch (Exception e2) {
            e = e2;
            sportHealthDataAPI = this;
            addVar2 = addVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$readTrackTemp$36(final String str, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.lbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$readTrackTemp$35(iHealthManager, str, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveDBToDataFromFile$60(IHealthManager iHealthManager, String str, String str2, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.saveDataToDBFromFile(str, str2, new ICommonListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.25
                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onFailure(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "saveDBToDataFromFile onFailure: endTime = " + System.currentTimeMillis());
                }

                @Override // com.heytap.databaseengine.callback.ICommonListener
                public void onSuccess(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "saveDBToDataFromFile onSuccess: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "saveDBToDataFromFile() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$saveDBToDataFromFile$61(final String str, final String str2, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.mbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$saveDBToDataFromFile$60(iHealthManager, str, str2, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserGoalInfo$21(IHealthManager iHealthManager, List list, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.insertUserGoalInfo(list, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.9
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list2) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list2));
                    km8.e(SportHealthDataAPI.TAG, "setUserGoalInfo: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "setUserGoalInfo() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$setUserGoalInfo$22(final List list, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.tak
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$setUserGoalInfo$21(iHealthManager, list, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserInfo$11(IHealthManager iHealthManager, UserInfo userInfo, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.insertUserInfo(userInfo, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.5
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "setUserInfo: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "setUserInfo() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$setUserInfo$12(final UserInfo userInfo, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$setUserInfo$11(iHealthManager, userInfo, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserPreference$25(IHealthManager iHealthManager, UserPreference userPreference, boolean z, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.setUserPreference(userPreference, z, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.11
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list));
                    km8.e(SportHealthDataAPI.TAG, "setUserPreference: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "setUserPreference() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$setUserPreference$26(final UserPreference userPreference, final boolean z, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kck
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$setUserPreference$25(iHealthManager, userPreference, z, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$synCloud$19(IHealthManager iHealthManager, DataSyncOption dataSyncOption, add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.synCloud(dataSyncOption, null);
            unBindServiceAfterEmitter(addVar, new CommonBackBean(0, ""));
        } catch (Exception e) {
            km8.b(TAG, "synCloud() e = " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$synCloud$20(final DataSyncOption dataSyncOption, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cck
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$synCloud$19(iHealthManager, dataSyncOption, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncFriendData$53(IHealthManager iHealthManager, String str, long j, long j2, int i, add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.syncFriendData(str, j, j2, i);
            unBindServiceAfterEmitter(addVar, new CommonBackBean(0, null));
        } catch (Exception e) {
            km8.b(TAG, "syncFriendData exception ,message : " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$syncFriendData$54(final String str, final long j, final long j2, final int i, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.qbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$syncFriendData$53(iHealthManager, str, j, j2, i, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSpaceInfo$47(IHealthManager iHealthManager, String str, String str2, List list, final add addVar) throws Throwable {
        try {
            if (defaultBindCallback(iHealthManager, addVar)) {
                return;
            }
            iHealthManager.insertOrUpdateSpaceInfo(str, str2, list, new IDataOperateListener.Stub() { // from class: com.heytap.databaseengine.api.SportHealthDataAPI.21
                @Override // com.heytap.databaseengine.callback.IDataOperateListener
                public void onResult(int i, List list2) {
                    SportHealthDataAPI.this.unBindServiceAfterEmitter(addVar, new CommonBackBean(i, list2));
                    km8.e(SportHealthDataAPI.TAG, "updateSpaceInfo: endTime = " + System.currentTimeMillis());
                }
            });
        } catch (Exception e) {
            km8.b(TAG, "updateSpaceInfo exception, message : " + e.getMessage());
            unBindServiceAfterEmitter(addVar, new CommonBackBean(100005, e.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd lambda$updateSpaceInfo$48(final String str, final String str2, final List list, final IHealthManager iHealthManager) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cbk
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.lambda$updateSpaceInfo$47(iHealthManager, str, str2, list, addVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMedalRecord(DataInsertOption dataInsertOption) {
        if (dataInsertOption.getDataTable() == 1001 || dataInsertOption.getDataTable() == 1004) {
            km8.a(TAG, "insertSportHealthData() tell medal > " + dataInsertOption.getDataTable());
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = m2q.a().getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://" + m2q.a().getPackageName() + ".SportRecordProvider"));
                try {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("record", dataInsertOption);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.call("", "", bundle);
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                } finally {
                }
            } catch (Throwable th) {
                km8.b(TAG, "e:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unBindServiceAfterEmitter(add<CommonBackBean> addVar, CommonBackBean commonBackBean) {
        km8.e(TAG, "errorCode:" + commonBackBean.getErrorCode());
        addVar.onNext(commonBackBean);
        addVar.onComplete();
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public void clearFriendData(final String str, final int i) {
        commFun("clearFriendData").N(new g98() { // from class: com.oplus.aiunit.vision.cak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$clearFriendData$52(str, i, (IHealthManager) obj);
            }
        }).c();
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> deleteSportHealthData(final DataDeleteOption dataDeleteOption) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.vbk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$deleteSportHealthData$8(dataDeleteOption, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> deleteTrackTemp(final String str) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.dck
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$deleteTrackTemp$34(str, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> deleteUserBoundDevice(final String str, final String str2) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.obk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$deleteUserBoundDevice$40(str, str2, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> deleteUserDbData(final String str) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.abk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$deleteUserDbData$56(str, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> getDeviceInfo(final List<String> list) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.gak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getDeviceInfo$4(list, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> getMaxModifiedTimestamp(final String str, final long j, final long j2, final int i) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.xak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getMaxModifiedTimestamp$50(str, j, j2, i, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> getUserBoundDevices(final String str) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.jak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getUserBoundDevices$38(str, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> getUserGoalInfo(final String str, final int i) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.uak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getUserGoalInfo$24(str, i, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> getUserInfo(final String str) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.jck
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getUserInfo$14(str, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> getUserPreference(final String str, final String str2) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.bck
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getUserPreference$28(str, str2, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd getUserPreferenceNew(final String str, final String str2, final String str3, final boolean z) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.eck
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$getUserPreferenceNew$30(str, str2, str3, z, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> insertFitData(final DataInsertOption dataInsertOption) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.eak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$insertFitData$42(dataInsertOption, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> insertSportHealthData(final DataInsertOption dataInsertOption) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.hak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$insertSportHealthData$6(dataInsertOption, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> insertTrackTemp(final DataInsertOption dataInsertOption) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.fak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$insertTrackTemp$32(dataInsertOption, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> login(final AccountInfo accountInfo) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.pak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$login$16(accountInfo, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> logout(final AccountInfo accountInfo) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.pbk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$logout$18(accountInfo, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public void onDeviceConnectChanged(final int i) {
        commFun().N(new g98() { // from class: com.oplus.aiunit.vision.ick
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$onDeviceConnectChanged$44(i, (IHealthManager) obj);
            }
        }).c();
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> querySpaceByPageCode(final String str, final String str2) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.rak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$querySpaceByPageCode$46(str, str2, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> reSetUserDataSyncStatus(final String str) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.nak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$reSetUserDataSyncStatus$63(str, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> readDBDataToFile(final String str, final List<String> list) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.fbk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$readDBDataToFile$59(str, list, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> readSportHealthData(final DataReadOption dataReadOption) {
        km8.e(TAG, "readSportHealthData table: " + dataReadOption.getDataTable());
        return commFun(String.valueOf(dataReadOption.getDataTable())).N(new g98() { // from class: com.oplus.aiunit.vision.dak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$readSportHealthData$10(dataReadOption, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> readTrackTemp(final String str) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.fck
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$readTrackTemp$36(str, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> saveDBToDataFromFile(final String str, final String str2) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.z9k
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$saveDBToDataFromFile$61(str, str2, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> setUserGoalInfo(final List<UserGoalInfo> list) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.iak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$setUserGoalInfo$22(list, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> setUserInfo(final UserInfo userInfo) {
        km8.f(TAG, "setUserInfo :" + userInfo + ",caller:" + km8.c());
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.ubk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$setUserInfo$12(userInfo, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> setUserPreference(UserPreference userPreference) {
        return setUserPreference(userPreference, false);
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> synCloud(final DataSyncOption dataSyncOption) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.aak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$synCloud$20(dataSyncOption, (IHealthManager) obj);
            }
        });
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public void syncFriendData(final String str, final long j, final long j2, final int i) {
        commFun().N(new g98() { // from class: com.oplus.aiunit.vision.lak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$syncFriendData$54(str, j, j2, i, (IHealthManager) obj);
            }
        }).c();
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> updateSpaceInfo(final String str, final String str2, final List<SpaceInfo> list) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.yak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$updateSpaceInfo$48(str, str2, list, (IHealthManager) obj);
            }
        });
    }

    private SportHealthDataAPI() {
        km8.g(true);
        initApiHolder();
    }

    private ocd<IHealthManager> commFun(final String str) {
        km8.e(TAG, "commFun table is " + str);
        final String methodName = Thread.currentThread().getStackTrace().length > 3 ? Thread.currentThread().getStackTrace()[3].getMethodName() : "default";
        return ocd.d0(1).D0(QUERY_BINDER_SCHEDULER).e0(new g98() { // from class: com.oplus.aiunit.vision.mak
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$commFun$57(methodName, str, (Integer) obj);
            }
        }).k0();
    }

    @Override // com.heytap.databaseengine.api.ISportHealthDataAPI
    public ocd<CommonBackBean> setUserPreference(final UserPreference userPreference, final boolean z) {
        return commFun().N(new g98() { // from class: com.oplus.aiunit.vision.zbk
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$setUserPreference$26(userPreference, z, (IHealthManager) obj);
            }
        });
    }
}
