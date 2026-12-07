package com.oplus.weatherservicesdk.service;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.oplus.weatherservicesdk.DebugLog;
import com.oplus.weatherservicesdk.Utils.ThreadPoolManager;
import com.oplus.weatherservicesdk.model.WeatherResponse;
import com.oplus.weatherservicesdk.service.WeatherServiceManager;
import com.oppo.servicesdk.ICommonService;
import com.oppo.servicesdk.WeatherRequest;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WeatherBaseDataTask implements WeatherServiceManager.IWeatherServiceManagerCallback {
    private static final String AIDL_IS_DISCONNECTED = "aidl is disconnected";
    private static final String DATA = "data";
    private static final String ERROR_CODE = "errorCode";
    private static final String ERROR_MESSAGE = "errorMessage";
    private static final String OTHER_ERROR_MESSAGE = "other error message";
    private static final String REQUEST_ID = "mRequestID";
    private static final String TAG = "WeatherBaseDataTask";
    private BaseCallBack mCallBack;
    private volatile boolean mCancelAll;
    private volatile String mCanceledRequestId;
    private Class mClazz;
    private Context mContext;
    private final Gson mGson;
    private WeatherRequest mRequest;
    private final WeatherServiceManager mServiceManager;
    private Type mType;

    public WeatherBaseDataTask(@NonNull Class cls, @NonNull Context context, com.oplus.servicesdk.WeatherRequest weatherRequest, BaseCallBack baseCallBack) {
        this.mRequest = null;
        this.mContext = null;
        this.mCallBack = null;
        this.mClazz = null;
        this.mType = null;
        this.mCancelAll = false;
        this.mCanceledRequestId = null;
        this.mServiceManager = new WeatherServiceManager();
        this.mGson = new Gson();
        this.mContext = context;
        this.mRequest = weatherRequest.toAidlInfo();
        this.mCallBack = baseCallBack;
        this.mClazz = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBackOnFailed(String str) {
        BaseCallBack baseCallBack = this.mCallBack;
        if (baseCallBack != null) {
            baseCallBack.onFail(str);
        }
        unRegisterConnectCallback();
    }

    private void callOnSuccess(Object obj) {
        BaseCallBack baseCallBack = this.mCallBack;
        if (baseCallBack != null) {
            baseCallBack.onSuccess(obj);
        }
        unRegisterConnectCallback();
    }

    private void executeRequest() {
        ThreadPoolManager.getInstance().getIOPoolExecutor().execute(new Runnable() { // from class: com.oplus.weatherservicesdk.service.WeatherBaseDataTask.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DebugLog.i(WeatherBaseDataTask.TAG, "executeRequest " + WeatherBaseDataTask.this.getMethodName());
                    WeatherBaseDataTask.this.doRequestFromWeatherService();
                } catch (RemoteException e) {
                    DebugLog.e(WeatherBaseDataTask.TAG, "executeRequest RemoteException ", e);
                    WeatherBaseDataTask.this.callBackOnFailed(e.getMessage());
                } catch (Exception e2) {
                    DebugLog.e(WeatherBaseDataTask.TAG, "executeRequest Exception ", e2);
                    WeatherBaseDataTask.this.callBackOnFailed(e2.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getMethodName() {
        WeatherRequest weatherRequest = this.mRequest;
        if (weatherRequest != null) {
            return weatherRequest.getCallMethodName();
        }
        return null;
    }

    private boolean interceptForFakeCancel() {
        if (this.mCancelAll) {
            DebugLog.w(TAG, " doRequestFromWeatherService " + this.mRequest.getCallMethodName() + " cancel all ");
            this.mCancelAll = false;
            return true;
        }
        if (this.mRequest == null || !TextUtils.equals(this.mCanceledRequestId, this.mRequest.getRequestID())) {
            return false;
        }
        this.mCanceledRequestId = null;
        DebugLog.w(TAG, " doRequestFromWeatherService " + this.mRequest.getCallMethodName() + " canceled id= " + this.mCanceledRequestId);
        return true;
    }

    public void cancel(String str) {
        this.mCanceledRequestId = str;
        this.mCancelAll = false;
    }

    public void cancelAll() {
        this.mCanceledRequestId = null;
        this.mCancelAll = true;
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [JsonResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v25, types: [JsonResult, java.lang.Object] */
    public void doRequestFromWeatherService() throws RemoteException {
        ICommonService weatherService = this.mServiceManager.getWeatherService();
        if (weatherService == null) {
            callBackOnFailed(AIDL_IS_DISCONNECTED);
            DebugLog.w(TAG, AIDL_IS_DISCONNECTED);
            return;
        }
        if (interceptForFakeCancel()) {
            return;
        }
        String strExecute = weatherService.execute(this.mRequest);
        StringBuilder sb = new StringBuilder();
        sb.append("after doRequestFromWeatherService ");
        sb.append(getMethodName());
        sb.append(" result ");
        sb.append(strExecute != null);
        DebugLog.i(TAG, sb.toString());
        if (strExecute == null) {
            if (interceptForFakeCancel()) {
                return;
            }
            callBackOnFailed(OTHER_ERROR_MESSAGE);
            return;
        }
        WeatherResponse weatherResponse = new WeatherResponse();
        try {
            JSONObject jSONObject = new JSONObject(strExecute);
            weatherResponse.errorCode = jSONObject.optInt("errorCode");
            weatherResponse.mRequestID = jSONObject.optString(REQUEST_ID);
            weatherResponse.errorMessage = jSONObject.optString(ERROR_MESSAGE);
            String strOptString = jSONObject.optString("data");
            if (!TextUtils.isEmpty(strOptString)) {
                Class cls = this.mClazz;
                if (cls != null) {
                    weatherResponse.data = this.mGson.fromJson(strOptString, cls);
                } else {
                    Type type = this.mType;
                    if (type != null) {
                        weatherResponse.data = this.mGson.fromJson(strOptString, type);
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" doRequestFromWeatherService ");
                sb2.append(this.mRequest.getCallMethodName());
                sb2.append(" response data ");
                sb2.append(weatherResponse.data != 0);
                DebugLog.i(TAG, sb2.toString());
            }
            if (interceptForFakeCancel()) {
                return;
            }
            if (this.mCallBack == null) {
                if (interceptForFakeCancel()) {
                    return;
                }
                callBackOnFailed(OTHER_ERROR_MESSAGE);
            } else if (weatherResponse.errorCode == 0) {
                callOnSuccess(weatherResponse.data);
            } else {
                callBackOnFailed(weatherResponse.errorMessage);
            }
        } catch (JSONException e) {
            DebugLog.e(TAG, " JSONException ", e);
            if (interceptForFakeCancel()) {
                return;
            }
            callBackOnFailed(e.getMessage());
        } catch (Exception e2) {
            DebugLog.e(TAG, " Exception ", e2);
            if (interceptForFakeCancel()) {
                return;
            }
            callBackOnFailed(e2.getMessage());
        }
    }

    @Nullable
    public String getCurrentRestId() {
        WeatherRequest weatherRequest = this.mRequest;
        if (weatherRequest != null) {
            return weatherRequest.getRequestID();
        }
        return null;
    }

    @Override // com.oplus.weatherservicesdk.service.WeatherServiceManager.IWeatherServiceManagerCallback
    public void onServiceConnected() {
        executeRequest();
    }

    @Override // com.oplus.weatherservicesdk.service.WeatherServiceManager.IWeatherServiceManagerCallback
    public void onServiceDisconnected() {
        DebugLog.i(TAG, "onServiceDisconnected");
    }

    public void startServiceRequest() {
        if (this.mServiceManager.isStartService()) {
            DebugLog.i(TAG, "Service is started, do request now.");
            executeRequest();
        } else {
            DebugLog.i(TAG, "Service has not started, bind update Service.");
            this.mServiceManager.registerCallback(this);
            this.mServiceManager.bindUpdateService(this.mContext);
        }
    }

    public void unRegisterConnectCallback() {
        this.mServiceManager.unregisterCallback(this);
        this.mServiceManager.unBindUpdateService(this.mContext);
    }

    public void startServiceRequest(@NonNull Context context) {
        this.mContext = context;
        startServiceRequest();
    }

    public void startServiceRequest(@NonNull Context context, String str) {
        this.mContext = context;
        WeatherRequest weatherRequest = this.mRequest;
        if (weatherRequest != null) {
            weatherRequest.setRequestID(str);
        }
        startServiceRequest();
    }

    public void startServiceRequest(String str) {
        WeatherRequest weatherRequest = this.mRequest;
        if (weatherRequest != null) {
            weatherRequest.setRequestID(str);
        }
        startServiceRequest();
    }

    public WeatherBaseDataTask(@NonNull Type type, @NonNull Context context, com.oplus.servicesdk.WeatherRequest weatherRequest, BaseCallBack baseCallBack) {
        this.mRequest = null;
        this.mContext = null;
        this.mCallBack = null;
        this.mClazz = null;
        this.mType = null;
        this.mCancelAll = false;
        this.mCanceledRequestId = null;
        this.mServiceManager = new WeatherServiceManager();
        this.mGson = new Gson();
        this.mContext = context;
        this.mRequest = weatherRequest.toAidlInfo();
        this.mCallBack = baseCallBack;
        this.mType = type;
    }
}
