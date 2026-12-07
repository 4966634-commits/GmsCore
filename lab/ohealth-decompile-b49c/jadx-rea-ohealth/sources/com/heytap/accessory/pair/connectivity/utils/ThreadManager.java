package com.heytap.accessory.pair.connectivity.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.heytap.accessory.pair.logging.PairLog;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.aiunit.vision.iw8;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes8.dex */
public class ThreadManager {
    private static final String TAG = "ThreadManager";
    public static final String TYPE_DAEMON = "daemon";
    private static ThreadManager sThreadManager;
    private ExecutorService mExecutor;
    private Map<String, HandlerThread> mThreadMap = new HashMap();
    private Map<String, Handler> mHandlerMap = new HashMap();

    private String composePrefixThreadNameForConnection(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (i == 1) {
            sb.append(XmlReader.TRANSPORT_BLE);
        } else if (i == 2) {
            sb.append(XmlReader.TRANSPORT_BT);
        } else if (i != 4) {
            sb.append("UnknownConnectType");
        } else {
            sb.append("WIFI");
        }
        sb.append("-");
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        return sb.toString();
    }

    public static synchronized ThreadManager getInstance() {
        try {
            if (sThreadManager == null) {
                sThreadManager = new ThreadManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sThreadManager;
    }

    private synchronized HandlerThread getThread(String str) {
        if (!isValidatedName(str)) {
            return null;
        }
        HandlerThread handlerThread = this.mThreadMap.get(str);
        if (handlerThread == null) {
            handlerThread = new HandlerThread(str);
            handlerThread.start();
            this.mThreadMap.put(str, handlerThread);
        }
        return handlerThread;
    }

    private boolean isValidatedName(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    public synchronized ExecutorService getExecutor() {
        try {
            if (this.mExecutor == null) {
                this.mExecutor = iw8.a(TAG);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mExecutor;
    }

    public synchronized Handler getHandler(String str) {
        try {
            if (!isValidatedName(str)) {
                return null;
            }
            Handler handler = this.mHandlerMap.get(str);
            if (handler == null) {
                Looper looper = getLooper(str);
                if (looper != null) {
                    handler = new Handler(looper);
                    this.mHandlerMap.put(str, handler);
                } else {
                    PairLog.e(TAG, "getHandler: loop is null " + str);
                }
            }
            return handler;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Looper getLooper(String str) {
        HandlerThread thread;
        thread = getThread(str);
        return thread != null ? thread.getLooper() : null;
    }

    public synchronized String getThreadNameForConnection(int i, String str, String str2, int i2) {
        int i3;
        try {
            String strComposePrefixThreadNameForConnection = composePrefixThreadNameForConnection(i, str, str2);
            if (!isValidatedName(strComposePrefixThreadNameForConnection)) {
                return null;
            }
            int i4 = -1;
            for (String str3 : this.mThreadMap.keySet()) {
                if (str3.contains(strComposePrefixThreadNameForConnection)) {
                    String[] strArrSplit = str3.split("-");
                    if (strArrSplit.length == 5 && (i3 = Integer.parseInt(strArrSplit[3])) > i4) {
                        i4 = i3;
                    }
                }
            }
            String str4 = strComposePrefixThreadNameForConnection + "-" + (i4 + 1) + "-" + i2;
            PairLog.d(TAG, "getThreadNameForConnection: " + str4);
            return str4;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean post(String str, Runnable runnable, long j) {
        try {
            if (isValidatedName(str) && runnable != null) {
                Handler handler = getHandler(str);
                return handler != null ? j > 0 ? handler.postDelayed(runnable, j) : handler.post(runnable) : false;
            }
            return false;
        } finally {
        }
    }

    public synchronized boolean quitThread(String str) {
        boolean zQuitSafely = false;
        if (!isValidatedName(str)) {
            return false;
        }
        HandlerThread thread = getThread(str);
        if (thread != null) {
            zQuitSafely = thread.quitSafely();
            this.mThreadMap.remove(str);
            this.mHandlerMap.remove(str);
        }
        return zQuitSafely;
    }
}
