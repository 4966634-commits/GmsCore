package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class xwa {
    public static void a(ICommonListener iCommonListener, int i, List<?> list) {
        if (iCommonListener == null) {
            wm4.c("HDB_OIHealthManager", "onResult listener is null!");
            return;
        }
        try {
            iCommonListener.onFailure(i, list);
        } catch (RemoteException e) {
            wm4.b("HDB_OIHealthManager", "RemoteException e = " + e.getMessage() + ", errorCode is: " + i + Consistents.SPLIT_DOS);
        } catch (Exception e2) {
            wm4.b("HDB_OIHealthManager", "Exception e = " + e2.getMessage());
        }
    }

    public static void b(IDataOperateListener iDataOperateListener, int i, List<?> list) {
        if (iDataOperateListener == null) {
            wm4.c("HDB_OIHealthManager", "onResult listener is null!");
            return;
        }
        try {
            iDataOperateListener.onResult(i, list);
        } catch (RemoteException e) {
            wm4.b("HDB_OIHealthManager", "RemoteException e = " + e.getMessage() + ", errorCode is: " + i + Consistents.SPLIT_DOS);
        } catch (Exception e2) {
            wm4.b("HDB_OIHealthManager", "Exception e = " + e2.getMessage());
        }
    }

    public static void c(IDataReadResultListener iDataReadResultListener, List<?> list, int i, int i2) {
        if (iDataReadResultListener == null) {
            wm4.c("HDB_OIHealthManager", "onResult listener is null!");
            return;
        }
        try {
            iDataReadResultListener.onResult(list, i, i2);
        } catch (RemoteException e) {
            wm4.b("HDB_OIHealthManager", "RemoteException e = " + e.getMessage() + ", errorCode is: " + i + Consistents.SPLIT_DOS);
        } catch (Exception e2) {
            wm4.b("HDB_OIHealthManager", "Exception e = " + e2.getMessage());
        }
    }

    public static void d(ICommonListener iCommonListener, int i, List<?> list) {
        if (iCommonListener == null) {
            wm4.c("HDB_OIHealthManager", "onResult listener is null!");
            return;
        }
        try {
            iCommonListener.onSuccess(i, list);
        } catch (RemoteException e) {
            wm4.b("HDB_OIHealthManager", "RemoteException e = " + e.getMessage() + ", errorCode is: " + i + Consistents.SPLIT_DOS);
        } catch (Exception e2) {
            wm4.b("HDB_OIHealthManager", "Exception e = " + e2.getMessage());
        }
    }
}
