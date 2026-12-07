package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.Gson;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$RefreshTokenNetScene;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes11.dex */
public class qd extends t9 {
    public static volatile AtomicInteger f = new AtomicInteger(-1);
    public static volatile AtomicInteger g = new AtomicInteger(0);
    public static final ReentrantLock h;
    public static final Condition i;
    public static volatile AtomicInteger j;
    public final Context d;
    public final MediaType c = MediaType.parse("application/json; charset=UTF-8");
    public Gson e = new Gson();

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        i = reentrantLock.newCondition();
        j = new AtomicInteger(0);
    }

    public qd(Context context) {
        this.d = context;
    }

    private void e(Request request) {
        try {
            lm.f("convert", Thread.currentThread() + "Request before lock reqUrl:" + request.url());
            h.lock();
            lm.f("convert", Thread.currentThread() + "Request locked, convertStatus:" + f.get() + ", reqUrl:" + request.url());
            g.incrementAndGet();
            while (f.get() == 0) {
                lm.f("convert", Thread.currentThread() + "Request goto wait, convertStatus:" + f.get() + ", block num:" + g.get() + ", reqUrl:" + request.url());
                i.await(20L, TimeUnit.SECONDS);
            }
        } catch (Exception e) {
            lm.c("convert", "block error:" + e.getMessage());
        } finally {
            lm.f("convert", Thread.currentThread() + "Request goto unlock reqUrl:" + request.url());
            h.unlock();
        }
    }

    private void i(int i2) {
        try {
            try {
                lm.f("convert", Thread.currentThread() + "to wakeup Request before get lock");
                ReentrantLock reentrantLock = h;
                reentrantLock.lock();
                f.set(i2);
                lm.f("convert", Thread.currentThread() + "wakeup Request locked to signal all, convertStatus:" + f.get());
                i.signalAll();
                g.set(0);
                lm.f("convert", Thread.currentThread() + "wakeup Request goto unlock, block num:" + g);
                reentrantLock.unlock();
            } catch (Exception e) {
                lm.c("convert", "wakeup error:" + e.getMessage());
                lm.f("convert", Thread.currentThread() + "wakeup Request goto unlock, block num:" + g);
                h.unlock();
            }
        } catch (Throwable th) {
            lm.f("convert", Thread.currentThread() + "wakeup Request goto unlock, block num:" + g);
            h.unlock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.t9
    public Response a(Request request, Object obj, int i2) {
        return new Response.Builder().body(ResponseBody.create(this.c, this.e.toJson(obj))).request(request).protocol(Protocol.HTTP_1_1).code(i2).message("").build();
    }

    public final Response f(Request request, int i2) {
        return a(request, AcSdkNetResponse.createError(i2, "convertInterceptor convert fail", ""), 200);
    }

    public final Response g(Request request) {
        return a(request, AcSdkNetResponse.createSuccess("convert trigger success"), 200);
    }

    public final boolean h(Request request) {
        if (((s9) xa.a(request, s9.class)) == null) {
            return false;
        }
        lm.l("convert", "convert trigger annotation");
        return true;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            lm.f("convert", "ignore intercept! reqUrl:" + request.url());
            return chain.proceed(request);
        }
        if (c(request, "convert")) {
            lm.f("convert", "not intercept! because replace token header");
            return chain.proceed(request);
        }
        pb pbVar = (pb) xa.a(request, pb.class);
        ob obVar = (ob) xa.a(request, ob.class);
        sb sbVar = (sb) xa.a(request, sb.class);
        if (pbVar == null && obVar == null && sbVar == null) {
            lm.f("convert", "not need level Token,skip interceptor continue request! reqUrl:" + request.url());
            return chain.proceed(request);
        }
        if (-1 == f.get()) {
            boolean zNeedConvert = AcOpenStorageHelper.getInstance(this.d).needConvert();
            lm.f("convert", "isTokenConvertSuccess get：" + zNeedConvert + " reqUrl:" + request.url());
            f.compareAndSet(-1, zNeedConvert ? -1 : 1);
        }
        if (1 == f.get()) {
            lm.f("convert", "TokenConvertSuccess request now! reqUrl:" + request.url());
            return chain.proceed(request);
        }
        boolean z = false;
        if (!f.compareAndSet(-1, 0)) {
            e(request);
            lm.f("convert", Thread.currentThread() + " other request, after await, wait size:" + g.get() + ", convertToken resultCode:" + f.get() + " reqUrl:" + request.url());
            if (1 == f.get()) {
                if (!h(request)) {
                    return chain.proceed(request);
                }
                lm.f("convert", "convert trigger request return local success, reqUrl:" + request.url());
                return g(request);
            }
            int i2 = j.get();
            lm.f("convert", Thread.currentThread() + "other Req return local error Resp:" + i2 + " reqUrl:" + request.url());
            return f(request, i2);
        }
        lm.f("convert", Thread.currentThread() + ", isConvertTokenRequesting:" + f.get() + " reqUrl:" + request.url());
        AcSdkNetResponse<AcOpenAccountToken, Object> acSdkNetResponseU = ld.q().u(this.d, b(request), AcOpenTraceConstant$RefreshTokenNetScene.CONVERT.scene);
        if (acSdkNetResponseU != null && acSdkNetResponseU.isSuccess()) {
            z = true;
        }
        int code = acSdkNetResponseU != null ? acSdkNetResponseU.getCode() : ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode();
        lm.f("convert", Thread.currentThread() + " convert refreshNet code=" + code + " isSuccess=" + z + " reqUrl:" + request.url());
        int i3 = z ? 1 : -1;
        j.set(code);
        i(i3);
        if (1 != f.get()) {
            lm.f("convert", Thread.currentThread() + "Current Req return local error Resp:" + code + " reqUrl:" + request.url());
            return f(request, code);
        }
        if (h(request)) {
            lm.f("convert", "convert trigger request return local success, reqUrl:" + request.url());
            return g(request);
        }
        lm.f("convert", Thread.currentThread() + "Current Req goto proceed ConvertToken resultCode:" + code + " reqUrl:" + request.url());
        return chain.proceed(request);
    }
}
