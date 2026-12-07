package com.oplus.accountsdk.open.core.interceptor;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$RefreshTokenNetScene;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.aiunit.vision.ld;
import com.oplus.aiunit.vision.t9;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class AcOpenCoreTokenExpiredInterceptor extends t9 {
    public static volatile AtomicInteger d = new AtomicInteger(-1);
    public static volatile AtomicInteger e = new AtomicInteger(0);
    public static final ReentrantLock f;
    public static final Condition g;
    public final Context c;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f = reentrantLock;
        g = reentrantLock.newCondition();
    }

    public AcOpenCoreTokenExpiredInterceptor(Context context) {
        this.c = context;
    }

    private void e(Request request) {
        try {
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "request before lock reqUrl:" + request.url());
            f.lock();
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "request locked, refreshStatus:" + d.get() + ", reqUrl:" + request.url());
            e.incrementAndGet();
            while (d.get() == 0) {
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "request goto wait, refreshStatus:" + d.get() + ", block num:" + e.get() + ", reqUrl:" + request.url());
                g.await(20L, TimeUnit.SECONDS);
            }
        } catch (Exception e2) {
            AcLogUtil.e("Net.IC.expired", "block error:" + e2.getMessage());
        } finally {
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "block Request goto unlock reqUrl:" + request.url());
            f.unlock();
        }
    }

    private void i(int i) {
        try {
            try {
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "wakeup Request before lock");
                ReentrantLock reentrantLock = f;
                reentrantLock.lock();
                d.set(i);
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "wakeup Request locked to signal all, refreshStatus:" + d.get());
                g.signalAll();
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "wakeup Request goto unlock, block num:" + e);
                reentrantLock.unlock();
            } catch (Exception e2) {
                AcLogUtil.e("Net.IC.expired", "wakeup error:" + e2.getMessage());
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "wakeup Request goto unlock, block num:" + e);
                f.unlock();
            }
        } catch (Throwable th) {
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "wakeup Request goto unlock, block num:" + e);
            f.unlock();
            throw th;
        }
    }

    public final Response f(Request request, AcSdkNetResponse<Object, Object> acSdkNetResponse) {
        return a(request, new AcSdkNetResponse(acSdkNetResponse.getCode(), acSdkNetResponse.getError(), acSdkNetResponse.getData(), ""), 200);
    }

    public final boolean g(AcSdkNetResponse<Object, Object> acSdkNetResponse) {
        if (acSdkNetResponse == null) {
            return false;
        }
        int code = acSdkNetResponse.getCode();
        return ResponseEnum.CODE_ACCESS_TOKEN_EXPIRED.getCode() == code || ResponseEnum.CODE_ID_TOKEN_EXPIRED.getCode() == code || 3040 == code || 3041 == code;
    }

    public final void h() {
        try {
            try {
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "reset refresh status before lock");
                ReentrantLock reentrantLock = f;
                reentrantLock.lock();
                if (1 == d.get()) {
                    d.set(-1);
                    AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "reset refresh status from success to failed status:" + d.get());
                }
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "reset refresh status get lock success, status:" + d.get());
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "reset refresh status goto unlock, block num:" + e);
                reentrantLock.unlock();
            } catch (Exception e2) {
                AcLogUtil.e("Net.IC.expired", "reset refresh error:" + e2.getMessage());
                AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "reset refresh status goto unlock, block num:" + e);
                f.unlock();
            }
        } catch (Throwable th) {
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "reset refresh status goto unlock, block num:" + e);
            f.unlock();
            throw th;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            AcLogUtil.i("Net.IC.expired", "ignore intercept! reqUrl:" + request.url());
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        if (!responseProceed.isSuccessful()) {
            AcLogUtil.i("Net.IC.expired", "ignore http error, code: " + responseProceed.code() + " reqUrl:" + request.url());
            return responseProceed;
        }
        AcSdkNetResponse<Object, Object> acSdkNetResponseD = d(responseProceed, new TypeToken<AcSdkNetResponse<Object, Object>>() { // from class: com.oplus.accountsdk.open.core.interceptor.AcOpenCoreTokenExpiredInterceptor.1
        }.getType());
        boolean zG = g(acSdkNetResponseD);
        AcLogUtil.i("Net.IC.expired", "isTokenExpired:" + zG + " reqUrl:" + request.url());
        if (!zG) {
            AcLogUtil.i("Net.IC.expired", "Token not Expired return response reqUrl:" + request.url());
            return responseProceed;
        }
        boolean z = false;
        if (!d.compareAndSet(-1, 0)) {
            e(request);
            int iDecrementAndGet = e.decrementAndGet();
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + " other request, after await, wait size:" + e.get() + ", isRefreshTokenSuccess resultCode:" + d.get() + " reqUrl:" + request.url());
            if (1 != d.get()) {
                return f(request, acSdkNetResponseD);
            }
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + ", token refresh success, other request retry new request reqUrl:" + request.url());
            if (iDecrementAndGet == 0) {
                h();
            }
            return chain.proceed(request.newBuilder().build());
        }
        AcLogUtil.i("Net.IC.expired", Thread.currentThread() + ", isRefreshTokenRequesting:" + d.get() + " reqUrl:" + request.url());
        AcSdkNetResponse<AcOpenAccountToken, Object> acSdkNetResponseU = ld.q().u(this.c, b(request), AcOpenTraceConstant$RefreshTokenNetScene.EXPIRED.scene);
        if (acSdkNetResponseU != null && acSdkNetResponseU.isSuccess()) {
            z = true;
        }
        AcLogUtil.i("Net.IC.expired", Thread.currentThread() + " token refresh refreshNet code=" + (acSdkNetResponseU != null ? acSdkNetResponseU.getCode() : ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode()) + " isSuccess=" + z + " reqUrl:" + request.url());
        int i = z ? 1 : -1;
        i(i);
        if (1 != i) {
            AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "token refresh fail, current request return response reqUrl:" + request.url());
            return f(request, acSdkNetResponseD);
        }
        int i2 = e.get();
        AcLogUtil.i("Net.IC.expired", Thread.currentThread() + "token refresh success, current request retry new request, and blockNum:" + i2 + " reqUrl:" + request.url());
        if (i2 == 0) {
            h();
        }
        return chain.proceed(request.newBuilder().build());
    }
}
