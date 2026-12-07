package com.heytap.mspsdk.proxy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.heytap.msp.IMspCoreBinder;
import com.heytap.msp.IResult;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.client.BaseActivityClient;
import com.opos.process.bridge.client.BaseProviderClient;
import com.opos.process.bridge.client.BaseServiceClient;
import com.opos.process.bridge.provider.BridgeExecuteException;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class PreConnectCoreInterceptor implements com.heytap.mspsdk.interceptor.b<e, Object> {
    public final a a;

    public PreConnectCoreInterceptor(a aVar) {
        this.a = aVar;
    }

    public static /* synthetic */ void b(PreConnectCoreInterceptor preConnectCoreInterceptor, e eVar) {
        preConnectCoreInterceptor.getClass();
        try {
            eVar.c("startActReal");
            preConnectCoreInterceptor.h(eVar);
        } catch (Exception e) {
            eVar.c("startActivityEpt");
            MspLog.e("PreConnectCoreInterceptor", e);
            Collection<CountDownLatch> collectionValues = preConnectCoreInterceptor.a.a().values();
            if (!collectionValues.isEmpty()) {
                for (CountDownLatch countDownLatch : collectionValues) {
                    if (countDownLatch.getCount() > 0) {
                        countDownLatch.countDown();
                    }
                }
            }
            MspLog.iIgnore("PreConnectCoreInterceptor", "start Activity error latch countDown()");
        }
    }

    @Override // com.heytap.mspsdk.interceptor.b
    public Object a(com.heytap.mspsdk.interceptor.a<e, Object> aVar) throws Exception {
        e eVarRequest = aVar.request();
        eVarRequest.c("PreConnect");
        Object obj = eVarRequest.a;
        if (obj instanceof BaseActivityClient) {
            eVarRequest.c("PreActivityStart");
            return aVar.a(eVarRequest);
        }
        if (obj instanceof BaseProviderClient) {
            try {
                eVarRequest.c("PreProviderStart");
                return aVar.a(eVarRequest);
            } catch (Exception e) {
                if (e instanceof MspProxyException) {
                    Exception exc = (Exception) e.getCause();
                    if (exc instanceof BridgeExecuteException) {
                        BridgeExecuteException bridgeExecuteException = (BridgeExecuteException) exc;
                        if (bridgeExecuteException.getCode() == 101001 || bridgeExecuteException.getCode() == 101010) {
                            this.i(eVarRequest);
                            eVarRequest.c("PreProviderRetry");
                            return aVar.a(eVarRequest);
                        }
                    }
                }
                throw e;
            }
        }
        if (!(obj instanceof BaseServiceClient)) {
            return aVar.a(eVarRequest);
        }
        eVarRequest.c("BindServiceStart");
        try {
            return aVar.a(eVarRequest);
        } catch (Exception e2) {
            if (e2 instanceof MspProxyException) {
                Exception exc2 = (Exception) e2.getCause();
                if (exc2 instanceof BridgeExecuteException) {
                    BridgeExecuteException bridgeExecuteException2 = (BridgeExecuteException) exc2;
                    MspLog.e("PreConnectCoreInterceptor", "bind service code: " + bridgeExecuteException2.getCode());
                    if (bridgeExecuteException2.getCode() == 101004 || bridgeExecuteException2.getCode() == 101005) {
                        this.i(eVarRequest);
                        return aVar.a(eVarRequest);
                    }
                }
            }
            throw e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Bundle d(T t, com.heytap.mspsdk.event.a aVar) {
        aVar.b();
        Bundle bundle = new Bundle();
        if (t instanceof BaseProviderClient) {
            try {
                String authority = ((BaseProviderClient) t).getAuthority();
                bundle.putString("target_authority", authority);
                MspLog.iIgnore("PreConnectCoreInterceptor", "target_authority, " + authority);
            } catch (BridgeExecuteException e) {
                MspLog.e("PreConnectCoreInterceptor", e);
            }
        } else if (t instanceof BaseServiceClient) {
            try {
                Intent serviceIntent = ((BaseServiceClient) t).getServiceIntent();
                bundle.putParcelable("target_service_intent", serviceIntent);
                MspLog.iIgnore("PreConnectCoreInterceptor", "target_service_intent, " + serviceIntent.toUri(0));
            } catch (BridgeExecuteException e2) {
                MspLog.e("PreConnectCoreInterceptor", e2);
            }
        }
        aVar.f();
        return bundle;
    }

    public final ResultReceiver e(final e eVar) {
        return f(new ResultReceiver(null) { // from class: com.heytap.mspsdk.proxy.PreConnectCoreInterceptor.2
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle) {
                super.onReceiveResult(i, bundle);
                eVar.c("startActBack");
                MspLog.iIgnore("PreConnectCoreInterceptor", "MspResultReceiver onReceiveResult " + i + ", thread name " + Thread.currentThread().getName());
                if (i == 1000) {
                    synchronized (PreConnectCoreInterceptor.this.a.g()) {
                        try {
                            IMspCoreBinder iMspCoreBinderAsInterface = IMspCoreBinder.Stub.asInterface(bundle.getBinder(Constants.KEY_MSP_CORE_BINDER));
                            if (iMspCoreBinderAsInterface != null) {
                                MspLog.iIgnore("PreConnectCoreInterceptor", "MspResultReceiver onReceiveResult takes core binder");
                                com.heytap.mspsdk.core.f.d().i(iMspCoreBinderAsInterface);
                            }
                            Collection<CountDownLatch> collectionValues = PreConnectCoreInterceptor.this.a.a().values();
                            MspLog.iIgnore("PreConnectCoreInterceptor", "MspResultReceiver onReceiveResult latches size " + collectionValues.size());
                            if (!collectionValues.isEmpty() && collectionValues.size() > 0) {
                                Iterator<CountDownLatch> it = collectionValues.iterator();
                                while (it.hasNext()) {
                                    it.next().countDown();
                                    MspLog.iIgnore("PreConnectCoreInterceptor", "MspResultReceiver onReceiveResult latches countDown()");
                                }
                            }
                        } finally {
                        }
                    }
                }
                eVar.c("startActBackEnd");
            }
        });
    }

    public final ResultReceiver f(ResultReceiver resultReceiver) {
        Parcel parcelObtain = Parcel.obtain();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return resultReceiver2;
    }

    public final void g(final e eVar) throws InterruptedException {
        eVar.e.i();
        boolean z = true;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.a.g()) {
            try {
                if (this.a.a().values().size() > 0) {
                    z = false;
                }
                this.a.a().put(Long.valueOf(Thread.currentThread().getId()), countDownLatch);
                if (z) {
                    com.heytap.mspsdk.executor.e.d().execute(new Runnable() { // from class: com.heytap.mspsdk.proxy.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            PreConnectCoreInterceptor.b(this.i, eVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MspLog.iIgnore("PreConnectCoreInterceptor", "InnerInvocationHandler method [" + eVar.b + "], await connect begin");
        eVar.c("startActivityWait");
        countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        eVar.c("startActivityWaitEnd");
        this.a.a().clear();
        MspLog.iIgnore("PreConnectCoreInterceptor", "InnerInvocationHandler method [" + eVar.b + "], await connect end, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public final void h(e eVar) {
        Object obj = eVar.a;
        Intent intent = new Intent(Constants.APP_MSP_CORE_ACTIVITY_ACTION);
        intent.setPackage("com.heytap.htms");
        intent.putExtra(Constants.KEY_MSP_RESULT_RECEIVER, e(eVar));
        long jNanoTime = System.nanoTime();
        MspLog.d("PreConnectCoreInterceptor", "startTargetCp startTargetCPTime = " + jNanoTime + "   TimeMills = " + System.currentTimeMillis());
        if (eVar.a().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE) != null) {
            eVar.a().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE).putLong(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
        }
        intent.putExtra(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
        if (obj instanceof BaseProviderClient) {
            try {
                String authority = ((BaseProviderClient) obj).getAuthority();
                intent.putExtra("target_authority", authority);
                MspLog.iIgnore("PreConnectCoreInterceptor", "target_authority, " + authority);
            } catch (BridgeExecuteException e) {
                MspLog.e("PreConnectCoreInterceptor", e);
            }
        } else if (obj instanceof BaseServiceClient) {
            try {
                Intent serviceIntent = ((BaseServiceClient) obj).getServiceIntent();
                intent.putExtra("target_service_intent", serviceIntent);
                MspLog.iIgnore("PreConnectCoreInterceptor", "target_service_intent, " + serviceIntent.toUri(0));
            } catch (BridgeExecuteException e2) {
                MspLog.e("PreConnectCoreInterceptor", e2);
            }
        }
        Activity activityA = com.heytap.mspsdk.common.a.c().a();
        if (activityA == null) {
            intent.addFlags(276824064);
            com.heytap.mspsdk.core.f.d().b().startActivity(intent);
        } else {
            if (!(obj instanceof BaseActivityClient)) {
                intent.addFlags(276824064);
            }
            activityA.startActivity(intent);
        }
    }

    public final void i(e eVar) {
        eVar.c("startCore");
        eVar.e.g();
        boolean zG = com.heytap.mspsdk.core.f.d().g(null);
        eVar.c("checkBinderEnd");
        eVar.e.d();
        if (zG) {
            Bundle bundleD = d(eVar.a, eVar.e);
            try {
                eVar.c("startTarget");
                j(eVar, bundleD);
                eVar.c("startTargetEnd");
                return;
            } catch (RemoteException | InterruptedException e) {
                eVar.c("startTargetEx");
                MspLog.e("PreConnectCoreInterceptor", e);
                return;
            }
        }
        MspLog.iIgnore("PreConnectCoreInterceptor", "InnerInvocationHandler method [" + eVar.b + "], IPC disabled");
        try {
            eVar.e.i();
            eVar.c("startActivity");
            g(eVar);
            eVar.c("startActivityEnd");
            eVar.e.e();
        } catch (InterruptedException e2) {
            MspLog.e(e2);
        }
    }

    public void j(final e eVar, Bundle bundle) throws InterruptedException, RemoteException {
        eVar.e.c();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.a.g()) {
            try {
                if (this.a.a().values().size() <= 0) {
                    IMspCoreBinder iMspCoreBinderC = com.heytap.mspsdk.core.f.d().c();
                    long jNanoTime = System.nanoTime();
                    MspLog.d("PreConnectCoreInterceptor", "startTargetCp startTargetCPTime = " + jNanoTime + "   TimeMills = " + System.currentTimeMillis());
                    if (eVar.a().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE) != null) {
                        eVar.a().getBundle(Constants.BUNDLE_KEY_MSP_SDK_COMMON_BUNDLE).putLong(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
                    }
                    bundle.putLong(Constants.BUNDLE_KEY_MSP_SDK_START_TARGET_TIME_POINT, jNanoTime);
                    iMspCoreBinderC.call("start_target_cp", bundle, new IResult.Stub() { // from class: com.heytap.mspsdk.proxy.PreConnectCoreInterceptor.1
                        @Override // com.heytap.msp.IResult
                        public void onResult(int i) throws RemoteException {
                            eVar.c("startTargetBack");
                            if (countDownLatch.getCount() > 0) {
                                countDownLatch.countDown();
                                MspLog.iIgnore("PreConnectCoreInterceptor", "onResult latch countDown()");
                            }
                            Collection<CountDownLatch> collectionValues = PreConnectCoreInterceptor.this.a.a().values();
                            MspLog.iIgnore("PreConnectCoreInterceptor", "onResult latches size " + collectionValues.size());
                            if (collectionValues.isEmpty() || collectionValues.size() <= 0) {
                                return;
                            }
                            for (CountDownLatch countDownLatch2 : collectionValues) {
                                if (countDownLatch2.getCount() > 0) {
                                    countDownLatch2.countDown();
                                    MspLog.iIgnore("PreConnectCoreInterceptor", "onResult latches countDown()");
                                }
                            }
                        }
                    });
                }
                if (countDownLatch.getCount() > 0) {
                    this.a.a().put(Long.valueOf(Thread.currentThread().getId()), countDownLatch);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MspLog.iIgnore("PreConnectCoreInterceptor", "InnerInvocationHandler start target cp, method [" + eVar.b + "], await connect begin");
        eVar.c("TargetWait");
        countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        eVar.c("TargetWaitEnd");
        this.a.a().clear();
        MspLog.iIgnore("PreConnectCoreInterceptor", "InnerInvocationHandler start target cp, method [" + eVar.b + "], await connect end, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        eVar.e.o();
    }
}
