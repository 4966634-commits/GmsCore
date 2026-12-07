package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.util.H5Callback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.customer.feedback.sdk.util.UploadListener;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class q7q {
    public static UploadListener b;
    public static H5Callback c;
    public static String d;
    public Activity a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q7q.this.a.onBackPressed();
        }
    }

    public q7q(Activity activity) {
        this.a = activity;
    }

    public static void a(UploadListener uploadListener) {
        LogUtil.d("HeaderInterface", "setUploadListener");
        b = uploadListener;
    }

    @JavascriptInterface
    public void dismissLoading() {
        if (this.a != null) {
            LogUtil.d("HeaderInterface", "dismissLoading");
            FeedbackActivity feedbackActivity = (FeedbackActivity) this.a;
            if (feedbackActivity.h) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            feedbackActivity.feedbackr.sendMessage(messageObtain);
        }
    }

    @JavascriptInterface
    public void fbLog(String str) {
        LogUtil.d("HeaderInterface", str);
    }

    @JavascriptInterface
    public void finishActivity() {
        LogUtil.d("HeaderInterface", "finishActivity");
        Activity activity = this.a;
        if (activity != null) {
            activity.finish();
        }
    }

    @JavascriptInterface
    public String getH5NightBg() {
        return (z6q.v[0] * 255.0f) + Consistents.CONTACT_DOS + (z6q.v[1] * 255.0f) + Consistents.CONTACT_DOS + (z6q.v[2] * 255.0f);
    }

    @JavascriptInterface
    public String getHeader() throws Resources.NotFoundException {
        Map<String, String> header = HeaderInfoHelper.getHeader(this.a.getApplicationContext());
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : header.keySet()) {
            String str2 = header.get(str);
            if (z) {
                sb.append(str + zzfjs.zzaO + str2);
                z = false;
            } else if (str2 != null) {
                sb.append(SmartXAxisRenderer.STR + str + zzfjs.zzaO + str2);
            } else {
                sb.append(SmartXAxisRenderer.STR + str + zzfjs.zzaO);
            }
        }
        return sb.toString();
    }

    @JavascriptInterface
    public boolean getLogReminder() {
        return z6q.w;
    }

    @JavascriptInterface
    public String getNetType() {
        LogUtil.d("HeaderInterface", "getNetType");
        return HeaderInfoHelper.getNetType(this.a);
    }

    @JavascriptInterface
    public boolean getNightMode() {
        LogUtil.d("HeaderInterface", "getNightMode");
        return ol0.d.o();
    }

    @JavascriptInterface
    public String getThemeColor() {
        int iG = z6q.g();
        int i = (16711680 & iG) >> 16;
        int i2 = (65280 & iG) >> 8;
        int i3 = iG & 255;
        if (iG == -1) {
            return "0";
        }
        return i + Consistents.CONTACT_DOS + i2 + Consistents.CONTACT_DOS + i3;
    }

    @JavascriptInterface
    public String getToken() {
        return z6q.s;
    }

    @JavascriptInterface
    public void goNoticePageDirect(boolean z) {
        ((FeedbackActivity) this.a).c = z;
    }

    @JavascriptInterface
    public void h5Callback(int i, String str, String str2) {
        Activity activity;
        if (i == 1) {
            LogUtil.d("HeaderInterface", "performH5CallbackForOnlineCodeTokenError, code=" + i + ", msg=" + str + ", data=" + str2);
            if (TextUtils.isEmpty(str2) && (activity = this.a) != null) {
                LogUtil.e("FeedbackActivity", "waiteForToken");
                ((FeedbackActivity) activity).d = true;
            }
            H5Callback h5Callback = c;
            if (h5Callback != null) {
                h5Callback.callback(i, str, str2);
                return;
            }
            return;
        }
        if (i == 2 || i == 3) {
            LogUtil.d("HeaderInterface", "performH5Callback, code=" + i + ", msg=" + str + ", data=" + str2);
            H5Callback h5Callback2 = c;
            if (h5Callback2 != null) {
                h5Callback2.callback(i, str, str2);
                return;
            }
            return;
        }
        if (i == 4) {
            LogUtil.d("HeaderInterface", "performH5CallbackForSelfService, code=" + i + ", msg=" + str + ", data=" + str2);
            if (z6q.A) {
                H5Callback h5Callback3 = c;
                if (h5Callback3 != null) {
                    h5Callback3.callback(i, str, str2);
                    return;
                }
                return;
            }
            try {
                toNoticePage((String) new JSONObject(str2).get("link"));
                return;
            } catch (JSONException e) {
                LogUtil.e("HeaderInterface", "performH5CallbackForSelfService", e);
                return;
            }
        }
        if (i != 5) {
            H5Callback h5Callback4 = c;
            if (h5Callback4 != null) {
                h5Callback4.callback(i, str, str2);
                return;
            }
            return;
        }
        LogUtil.d("HeaderInterface", "performH5CallbackForOnlineService, code=" + i + ", msg=" + str + ", data=" + str2);
        if (z6q.B) {
            H5Callback h5Callback5 = c;
            if (h5Callback5 != null) {
                h5Callback5.callback(i, str, str2);
                return;
            }
            return;
        }
        try {
            toNoticePage((String) new JSONObject(str2).get("link"));
        } catch (JSONException e2) {
            LogUtil.e("HeaderInterface", "performH5CallbackForOnlineService", e2);
        }
    }

    @JavascriptInterface
    public void hideInputMethod() {
        LogUtil.d("HeaderInterface", "hideInputMethod");
        InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
        View currentFocus = this.a.getCurrentFocus();
        if (currentFocus == null || inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    @JavascriptInterface
    public boolean isNeedMinusGestureBarHeight() {
        return true;
    }

    @JavascriptInterface
    public void onKeyBackPress() {
        LogUtil.d("HeaderInterface", "onKeyBackPress");
        try {
            this.a.runOnUiThread(new a());
        } catch (Exception e) {
            LogUtil.e("HeaderInterface", "exceptionInfo：" + e);
        }
    }

    @JavascriptInterface
    public void sendLog(String str) throws JSONException {
        Object objM4889constructorimpl;
        boolean z = true;
        String string = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                string = new JSONObject(str).getString("fid");
            } catch (Exception e) {
                LogUtil.e("JsonParser", "exceptionInfo：" + e);
            }
        }
        d = string;
        if (!TextUtils.isEmpty(string)) {
            CustomerLogCallback customerLogCallback = z6q.u;
            if (customerLogCallback != null) {
                LogUtil.d("HeaderInterface", "customerLogCallback.startUploadCustomerLog()");
                customerLogCallback.startUploadCustomerLog();
            } else {
                new Thread(new z7q(new d8q(this.a.getApplicationContext()), d)).start();
            }
        }
        if (b != null) {
            LogUtil.d("HeaderInterface", "sendLog , sUploadListener.onUploaded");
            b.onUploaded(true);
        }
        if (!v7q.b()) {
            LogUtil.d("LogKitUtil", "Not SupportLogKit");
            return;
        }
        if (str == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle = new Bundle();
            bundle.putString("eventName", "collectLitLog");
            String feedbackId = jSONObject.optString("fid");
            Intrinsics.checkNotNullExpressionValue(feedbackId, "feedbackId");
            LogUtil.d("LogKitUtil", Intrinsics.stringPlus("feedbackId: ", Boolean.valueOf(feedbackId.length() > 0)));
            if (feedbackId.length() > 0) {
                bundle.putString("feedbackId", feedbackId);
            }
            String errorType = jSONObject.optString("errorType");
            Intrinsics.checkNotNullExpressionValue(errorType, "errorType");
            LogUtil.d("LogKitUtil", Intrinsics.stringPlus("errorType: ", Boolean.valueOf(errorType.length() > 0)));
            if (errorType.length() > 0) {
                bundle.putString("errorTypeStr", errorType);
            }
            String description = jSONObject.optString("description");
            Intrinsics.checkNotNullExpressionValue(description, "description");
            LogUtil.d("LogKitUtil", Intrinsics.stringPlus("description: ", Boolean.valueOf(description.length() > 0)));
            if (description.length() > 0) {
                bundle.putString("description", description);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("attachmentList");
            if (jSONArrayOptJSONArray != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        arrayList.add(jSONArrayOptJSONArray.optString(i));
                        if (i2 >= length) {
                            break;
                        } else {
                            i = i2;
                        }
                    }
                }
                LogUtil.d("LogKitUtil", Intrinsics.stringPlus("attachments: ", Integer.valueOf(arrayList.size())));
                bundle.putStringArrayList("attachmentList", arrayList);
            }
            String contactInfo = jSONObject.optString("contactInfo");
            Intrinsics.checkNotNullExpressionValue(contactInfo, "contactInfo");
            if (contactInfo.length() <= 0) {
                z = false;
            }
            LogUtil.d("LogKitUtil", Intrinsics.stringPlus("contactInfo: ", Boolean.valueOf(z)));
            if (contactInfo.length() > 0) {
                bundle.putString("contactInfo", contactInfo);
            }
            v7q.a(bundle);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            LogUtil.e("LogKitUtil", Intrinsics.stringPlus("sendLog error:", thM4892exceptionOrNullimpl.getMessage()));
        }
        Result.m4888boximpl(objM4889constructorimpl);
    }

    @JavascriptInterface
    public void setStatusAndNavColor(String str, String str2, String str3, String str4) {
        int color = Color.parseColor(str);
        int color2 = Color.parseColor(str2);
        int color3 = Color.parseColor(str3);
        int color4 = Color.parseColor(str4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(color));
        arrayList.add(Integer.valueOf(color2));
        arrayList.add(Integer.valueOf(color3));
        arrayList.add(Integer.valueOf(color4));
        LogUtil.d("HeaderInterface", "h5 setStatusAndNavColor");
        Activity activity = this.a;
        if (activity == null) {
            LogUtil.e("HeaderInterface", "setStatusAndNavColor mActivity is null");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 116;
        messageObtain.obj = arrayList;
        ((FeedbackActivity) activity).feedbackr.sendMessage(messageObtain);
    }

    @JavascriptInterface
    public void showInputMethod() {
        LogUtil.d("HeaderInterface", "showInputMethod");
        InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.a.getCurrentFocus(), 0);
        }
    }

    @JavascriptInterface
    public void showLoading() {
        if (this.a != null) {
            LogUtil.d("HeaderInterface", "showLoading");
            FeedbackActivity feedbackActivity = (FeedbackActivity) this.a;
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            feedbackActivity.feedbackr.sendMessage(messageObtain);
        }
    }

    @JavascriptInterface
    public void showToast(String str) {
        LogUtil.d("HeaderInterface", " showToast " + str);
        Context context = this.a.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Toast toast = l8q.a;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, 0);
        l8q.a = toastMakeText;
        if (toastMakeText == null) {
            return;
        }
        toastMakeText.show();
    }

    @JavascriptInterface
    public void toNoticePage(String str) {
        LogUtil.d("HeaderInterface", "toNoticePage -> " + str);
        Activity activity = this.a;
        if (activity != null) {
            FeedbackActivity feedbackActivity = (FeedbackActivity) activity;
            if (!TextUtils.isEmpty(str) && (str.startsWith("https") || str.startsWith("http") || str.startsWith("file://"))) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 113;
                messageObtain.obj = str;
                feedbackActivity.feedbackr.sendMessage(messageObtain);
                return;
            }
            try {
                feedbackActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception e) {
                LogUtil.e("HeaderInterface", "toNoticePage :" + e);
            }
        }
    }
}
