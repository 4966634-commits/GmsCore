package com.customer.feedback.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.util.H5Callback;
import com.customer.feedback.sdk.util.LogUtil;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.band.cities.CityBean;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.c7q;
import com.oplus.aiunit.vision.d8q;
import com.oplus.aiunit.vision.h7q;
import com.oplus.aiunit.vision.i8q;
import com.oplus.aiunit.vision.k7q;
import com.oplus.aiunit.vision.k8q;
import com.oplus.aiunit.vision.p7q;
import com.oplus.aiunit.vision.q7q;
import com.oplus.aiunit.vision.t7q;
import com.oplus.aiunit.vision.xy6;
import com.oplus.aiunit.vision.z6q;
import com.platform.account.webview.constant.Constants;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u0000 ,2\u00020\u0001:\n,-./012345B\u0011\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010+J\u001a\u0010\u0006\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\f\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ$\u0010\u000e\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\"\u0010\u0012\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J,\u0010\u0012\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010#\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010$\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010%\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010&\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004R\u001b\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)¨\u00066"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper;", "", "Landroid/app/Activity;", "activity", "", "code", "openFeedbackWithCode", "openFeedback", "Landroid/content/Context;", "context", "Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "uploadListener", "openFeedBackUpLog", "productCode", "openFeedBackUpLogWithCode", "", "redirect", "upgrade_product_code", "openFeedbackRedirect", "page", "", "type", "setCommonOrientationType", "getCommonOrientationType", "()Ljava/lang/Integer;", "setLargeScreenOrientation", "getLargeScreenOrientation", "Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;", "listener", "setNetworkStatusListener", "Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;", "setImageAccessAgreeStatusListener", "log", "", "fbLogD", "fbLogI", "fbLogW", "fbLogE", "fbLogV", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "Companion", "CustomerLogCallback", "DataCallBack", "ENV", "FBuiMode", "FbAreaCode", "ImageAccessAgreeStatusListener", "NetworkStatusListener", "UploadListener", "WebViewManager", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes9.dex */
public final class FeedbackHelper {
    public static final int CODE_ONLINE_SERVICE = 5;
    public static final int CODE_READ_MESSAGE = 3;
    public static final int CODE_SELF_SERVICE = 4;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int ONLINE_CODE_CHANNELID_ERROR = 2;
    public static final int ONLINE_CODE_SUCCESS = 0;
    public static final int ONLINE_CODE_TOKEN_ERROR = 1;

    @NotNull
    private static final String TAG = "FeedbackHelper";

    @Nullable
    private static FeedbackHelper instance;

    @Nullable
    private final Context context;

    @Nullable
    private z6q feedbackApi;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b]\u0010^J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\b\u0010\n\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000eH\u0007J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0006H\u0007J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0007J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0006H\u0007J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0007J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0007J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000eH\u0007J\u0010\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000bH\u0007J\u0010\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000bH\u0007J\u0010\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000bH\u0007J\u0012\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0007J\b\u0010*\u001a\u00020\u0006H\u0007J\u0012\u0010-\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010+H\u0007J\u0012\u0010/\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010.H\u0007J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0006H\u0007J\u0010\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\u000eH\u0007J\u0010\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\u000eH\u0007J\u0010\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u000eH\u0007J\u0010\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\u000eH\u0007J \u0010>\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:H\u0007J\u0010\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u000eH\u0007J\u0010\u0010A\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u000eH\u0007J\u0012\u0010D\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010BH\u0007J\u0010\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u0006H\u0007J\u0010\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u0006H\u0007J\u0010\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u000bH\u0007J\"\u0010M\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010KH\u0007J\u0012\u0010N\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\b\u0010O\u001a\u00020\u000bH\u0007J\u0010\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u000eH\u0007R\u0016\u0010R\u001a\u00020\u000b8\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u000b8\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u0010SR\u0016\u0010U\u001a\u00020\u000b8\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010V\u001a\u00020\u000b8\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010SR\u0016\u0010W\u001a\u00020\u000b8\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u0010SR\u0016\u0010X\u001a\u00020\u000b8\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u0010SR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082T¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$Companion;", "", "Landroid/content/Context;", "context", "Lcom/customer/feedback/sdk/FeedbackHelper;", "getInstance", "", "id", "", "setId", "getId", "", "uiMode", "setUiMode", "", "isNetworkUserAgree", "setNetworkUserAgree", "isImageAccessUserAgree", "setUserPrivacyBehaviorAgree", "clearPrivacyBehaviorAgree", "forceCheck", "setCheckPrivacyBehaviorAgreeInExp", "setUserAccountID", "userAccountName", "setUserAccountName", "appVersion", "setAppVersion", "appName", "setAppName", "resId", "setAppNameResId", CityBean.FLAG, "setAppFlag", "debugging", "setLogDebugging", "color", "setThemeColor", "setDarkThemeColor", AcOpenGetTokenExecutor.COUNTRY_KEY, "setDataSavedCountry", zzfjs.zzad, "setAccountToken", "getFeedbackVersion", "Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "listener", "setUploadListener", "Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;", "setCustomerLogCallback", "path", "setCustomerLogPathAndUpload", NotificationCompat.CATEGORY_REMINDER, "setLogReminder", XmlReader.VALUE_ENABLE, "setThirdWebDomStorageEnabled", "needJump", "setIsNeedJumpCenterPage", "needCollect", "setIPCollection", "", "red", "green", "blue", "setDarkBackgroundColor", "intercept", "setInterceptSelfService", "setInterceptOnlineService", "Lcom/customer/feedback/sdk/util/H5Callback;", "callback", "setH5Callback", Constants.KEY_WEB_URL, "setTestUrl", "cVersion", "setCVersion", "env", "setEnv", "Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;", "Ljava/lang/Integer;", "getUnreadCount", "setCredentialProtectedStorageContext", "getDarkBackgroundColor", "isSupport", "setSupportLogKit", "CODE_ONLINE_SERVICE", "I", "CODE_READ_MESSAGE", "CODE_SELF_SERVICE", "ONLINE_CODE_CHANNELID_ERROR", "ONLINE_CODE_SUCCESS", "ONLINE_CODE_TOKEN_ERROR", "TAG", "Ljava/lang/String;", "instance", "Lcom/customer/feedback/sdk/FeedbackHelper;", "<init>", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: getUnreadCount$lambda-4$lambda-3, reason: not valid java name */
        public static final void m4789getUnreadCount$lambda4$lambda3(DataCallBack dataCallBack, boolean z, String str, Integer num) {
            if (dataCallBack == null) {
                return;
            }
            dataCallBack.onResult(z, str, Integer.valueOf(num == null ? 0 : num.intValue()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: setCustomerLogCallback$lambda-1, reason: not valid java name */
        public static final void m4790setCustomerLogCallback$lambda1(CustomerLogCallback customerLogCallback) {
            if (customerLogCallback == null) {
                return;
            }
            customerLogCallback.startUploadCustomerLog();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: setH5Callback$lambda-2, reason: not valid java name */
        public static final void m4791setH5Callback$lambda2(H5Callback h5Callback, int i, String str, String str2) {
            if (h5Callback == null) {
                return;
            }
            h5Callback.callback(i, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: setUploadListener$lambda-0, reason: not valid java name */
        public static final void m4792setUploadListener$lambda0(UploadListener uploadListener, boolean z) {
            if (uploadListener == null) {
                return;
            }
            uploadListener.onUploaded(z);
        }

        @JvmStatic
        public final void clearPrivacyBehaviorAgree(@Nullable Context context) {
            SharedPreferences.Editor editorEdit;
            SharedPreferences.Editor editorRemove;
            Context context2 = z6q.f;
            if (context == null) {
                return;
            }
            LogUtil.d(FeedbackHelper.TAG, "clearPrivacyBehaviorAgree: " + context.getPackageName());
            SharedPreferences sharedPreferencesA = i8q.a(context);
            if (sharedPreferencesA == null || (editorEdit = sharedPreferencesA.edit()) == null || (editorRemove = editorEdit.remove("key_privacy_behavior_agree")) == null) {
                return;
            }
            editorRemove.apply();
        }

        @JvmStatic
        @ColorInt
        public final int getDarkBackgroundColor() {
            return z6q.e();
        }

        @JvmStatic
        @NotNull
        public final String getFeedbackVersion() {
            Context context = z6q.f;
            Intrinsics.checkNotNullExpressionValue("14.0.6", "getFeedbackVersion()");
            return "14.0.6";
        }

        @JvmStatic
        @NotNull
        public final String getId() {
            String str = z6q.r;
            Intrinsics.checkNotNullExpressionValue(str, "getId()");
            return str;
        }

        @JvmStatic
        @Nullable
        public final synchronized FeedbackHelper getInstance(@Nullable Context context) {
            if (FeedbackHelper.instance == null) {
                return new FeedbackHelper(context);
            }
            return FeedbackHelper.instance;
        }

        @JvmStatic
        public final void getUnreadCount(@Nullable Context context, @Nullable final DataCallBack<Integer> callback) {
            Unit unit;
            if (context == null) {
                unit = null;
            } else {
                z6q.b bVar = new z6q.b() { // from class: com.oplus.aiunit.vision.gk7
                    @Override // com.oplus.aiunit.vision.z6q.b
                    public final void onResult(boolean z, String str, Object obj) {
                        FeedbackHelper.Companion.m4789getUnreadCount$lambda4$lambda3(callback, z, str, (Integer) obj);
                    }
                };
                Context context2 = z6q.f;
                k8q.a.execute(new p7q(context, bVar));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                LogUtil.e(FeedbackHelper.TAG, "[getUnreadCount] context must not be null");
            }
        }

        @JvmStatic
        public final void setAccountToken(@Nullable String token) {
            z6q.s = token;
            z6q.e eVar = z6q.E;
            if (eVar != null) {
                FeedbackActivity.feedbackg feedbackgVar = (FeedbackActivity.feedbackg) eVar;
                if (FeedbackActivity.this.d) {
                    if (!TextUtils.isEmpty(token)) {
                        LogUtil.i("FeedbackActivity", "onTokenChanged goAhead");
                        FeedbackActivity.this.feedbacka.evaluateJavascript("javascript:goAhead()", null);
                        FeedbackActivity.this.d = false;
                        return;
                    }
                    LogUtil.w("FeedbackActivity", "direct -> " + FeedbackActivity.this.c);
                    FeedbackActivity feedbackActivity = FeedbackActivity.this;
                    if (feedbackActivity.c) {
                        feedbackActivity.finish();
                    }
                }
            }
        }

        @JvmStatic
        public final void setAppFlag(@NotNull String flag) {
            Intrinsics.checkNotNullParameter(flag, "flag");
            z6q.q = flag;
        }

        @JvmStatic
        public final void setAppName(@NotNull String appName) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            z6q.C = appName;
        }

        @JvmStatic
        public final void setAppNameResId(int resId) {
            z6q.p = resId;
        }

        @JvmStatic
        public final void setAppVersion(@NotNull String appVersion) {
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            z6q.l = appVersion;
        }

        @JvmStatic
        public final void setCVersion(@NotNull String cVersion) {
            Intrinsics.checkNotNullParameter(cVersion, "cVersion");
            Context context = z6q.f;
            t7q.a = cVersion;
        }

        @JvmStatic
        public final void setCheckPrivacyBehaviorAgreeInExp(boolean forceCheck) {
            z6q.o = forceCheck;
        }

        @JvmStatic
        public final void setCredentialProtectedStorageContext(@Nullable Context context) {
            z6q.t = context;
        }

        @JvmStatic
        public final void setCustomerLogCallback(@Nullable final CustomerLogCallback listener) {
            z6q.u = new com.customer.feedback.sdk.log.CustomerLogCallback() { // from class: com.oplus.aiunit.vision.ek7
                @Override // com.customer.feedback.sdk.log.CustomerLogCallback
                public final void startUploadCustomerLog() {
                    FeedbackHelper.Companion.m4790setCustomerLogCallback$lambda1(listener);
                }
            };
        }

        @JvmStatic
        public final void setCustomerLogPathAndUpload(@NotNull String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            Context context = z6q.f;
            if (path == null || path.equals("")) {
                return;
            }
            new Thread(new k7q(path, new d8q(z6q.f))).start();
        }

        @JvmStatic
        public final void setDarkBackgroundColor(float red, float green, float blue) {
            float[] fArr = z6q.v;
            fArr[0] = red;
            fArr[1] = green;
            fArr[2] = blue;
        }

        @JvmStatic
        public final void setDarkThemeColor(int color) {
            z6q.z = color;
        }

        @JvmStatic
        public final void setDataSavedCountry(int country) {
            Context context = z6q.f;
            xy6.d(country);
            String str = c7q.a;
            c7q.a = xy6.a();
            c7q.b = xy6.b();
        }

        @JvmStatic
        public final void setEnv(int env) {
            xy6.c(env);
            Context context = z6q.f;
            String str = c7q.a;
            c7q.a = xy6.a();
            c7q.b = xy6.b();
        }

        @JvmStatic
        public final void setH5Callback(@Nullable final H5Callback callback) {
            H5Callback h5Callback = new H5Callback() { // from class: com.oplus.aiunit.vision.hk7
                @Override // com.customer.feedback.sdk.util.H5Callback
                public final void callback(int i, String str, String str2) {
                    FeedbackHelper.Companion.m4791setH5Callback$lambda2(callback, i, str, str2);
                }
            };
            Context context = z6q.f;
            q7q.c = h5Callback;
        }

        @JvmStatic
        public final void setIPCollection(boolean needCollect) {
            Context context = z6q.f;
        }

        @JvmStatic
        public final void setId(@Nullable String id) {
            z6q.r = id;
        }

        @JvmStatic
        public final void setInterceptOnlineService(boolean intercept) {
            z6q.B = intercept;
        }

        @JvmStatic
        public final void setInterceptSelfService(boolean intercept) {
            z6q.A = intercept;
        }

        @JvmStatic
        @Deprecated
        public final void setIsNeedJumpCenterPage(boolean needJump) {
            Context context = z6q.f;
        }

        @JvmStatic
        public final void setLogDebugging(boolean debugging) {
            LogUtil.setIsDebugMode(debugging);
        }

        @JvmStatic
        public final void setLogReminder(boolean reminder) {
            z6q.w = reminder;
        }

        @JvmStatic
        public final void setNetworkUserAgree(boolean isNetworkUserAgree) {
            z6q.m = isNetworkUserAgree;
        }

        @JvmStatic
        public final void setSupportLogKit(boolean isSupport) {
            Context context = z6q.f;
            LogUtil.d(FeedbackHelper.TAG, "setSupportLogKit = " + isSupport);
            z6q.D = isSupport;
        }

        @JvmStatic
        public final void setTestUrl(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Context context = z6q.f;
        }

        @JvmStatic
        public final void setThemeColor(int color) {
            z6q.y = color;
        }

        @JvmStatic
        public final void setThirdWebDomStorageEnabled(boolean enable) {
            z6q.x = enable;
        }

        @JvmStatic
        public final void setUiMode(int uiMode) {
            z6q.j = uiMode;
        }

        @JvmStatic
        public final void setUploadListener(@Nullable final UploadListener listener) {
            com.customer.feedback.sdk.util.UploadListener uploadListener = new com.customer.feedback.sdk.util.UploadListener() { // from class: com.oplus.aiunit.vision.fk7
                @Override // com.customer.feedback.sdk.util.UploadListener
                public final void onUploaded(boolean z) {
                    FeedbackHelper.Companion.m4792setUploadListener$lambda0(listener, z);
                }
            };
            Context context = z6q.f;
            q7q.a(uploadListener);
        }

        @JvmStatic
        public final void setUserAccountID(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            z6q.i = id;
        }

        @JvmStatic
        public final void setUserAccountName(@NotNull String userAccountName) {
            Intrinsics.checkNotNullParameter(userAccountName, "userAccountName");
            z6q.h = userAccountName;
        }

        @JvmStatic
        public final void setUserPrivacyBehaviorAgree(boolean isNetworkUserAgree, boolean isImageAccessUserAgree) {
            z6q.m = isNetworkUserAgree;
            z6q.n = isImageAccessUserAgree;
        }

        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;", "", "", "startUploadCustomerLog", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public interface CustomerLogCallback {
        void startUploadCustomerLog();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "success", "", NotificationCompat.CATEGORY_MESSAGE, "t", "", "onResult", "(ZLjava/lang/String;Ljava/lang/Object;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public interface DataCallBack<T> {
        void onResult(boolean success, @Nullable String msg, T t);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$ENV;", "", "", "DEV", "I", "RELEASE", "TEST", "<init>", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public static final class ENV {
        public static final int DEV = 2;

        @NotNull
        public static final ENV INSTANCE = new ENV();
        public static final int RELEASE = 0;
        public static final int TEST = 1;

        private ENV() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$FBuiMode;", "", "", "DARK", "I", "AUTO", "LIGHT", "<init>", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public static final class FBuiMode {
        public static final int AUTO = 2;
        public static final int DARK = 0;

        @NotNull
        public static final FBuiMode INSTANCE = new FBuiMode();
        public static final int LIGHT = 1;

        private FBuiMode() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$FbAreaCode;", "", "", "IN", "I", "FR", "VN", "SG", "CN", "<init>", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public static final class FbAreaCode {
        public static final int CN = 0;
        public static final int FR = 4;
        public static final int IN = 1;

        @NotNull
        public static final FbAreaCode INSTANCE = new FbAreaCode();
        public static final int SG = 3;
        public static final int VN = 2;

        private FbAreaCode() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;", "", "", "isUserAgree", "", "returnImageAccessAgreeStatus", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public interface ImageAccessAgreeStatusListener {
        void returnImageAccessAgreeStatus(boolean isUserAgree);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;", "", "", "isNetworkUserAgree", "", "returnNetworkStatus", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public interface NetworkStatusListener {
        void returnNetworkStatus(boolean isNetworkUserAgree);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "", "", "checked", "", "onUploaded", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public interface UploadListener {
        void onUploaded(boolean checked);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0017¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$WebViewManager;", "", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "", "setProxyClass", "<init>", "()V", "Feedback_sdkRelease"}, k = 1, mv = {1, 5, 1})
    public static final class WebViewManager {

        @NotNull
        public static final WebViewManager INSTANCE = new WebViewManager();

        private WebViewManager() {
        }

        @JvmStatic
        public static <T> void setProxyClass(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            FeedbackThirdWebManager.getInstance().setTargetClass(clazz);
        }
    }

    public FeedbackHelper(@Nullable Context context) {
        this.context = context;
        this.feedbackApi = z6q.f(context);
    }

    @JvmStatic
    public static final void clearPrivacyBehaviorAgree(@Nullable Context context) {
        INSTANCE.clearPrivacyBehaviorAgree(context);
    }

    @JvmStatic
    @ColorInt
    public static final int getDarkBackgroundColor() {
        return INSTANCE.getDarkBackgroundColor();
    }

    @JvmStatic
    @NotNull
    public static final String getFeedbackVersion() {
        return INSTANCE.getFeedbackVersion();
    }

    @JvmStatic
    @NotNull
    public static final String getId() {
        return INSTANCE.getId();
    }

    @JvmStatic
    @Nullable
    public static final synchronized FeedbackHelper getInstance(@Nullable Context context) {
        return INSTANCE.getInstance(context);
    }

    @JvmStatic
    public static final void getUnreadCount(@Nullable Context context, @Nullable DataCallBack<Integer> dataCallBack) {
        INSTANCE.getUnreadCount(context, dataCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: openFeedBackUpLog$lambda-5$lambda-4, reason: not valid java name */
    public static final void m4785openFeedBackUpLog$lambda5$lambda4(UploadListener uploadListener, boolean z) {
        if (uploadListener == null) {
            return;
        }
        uploadListener.onUploaded(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: openFeedBackUpLogWithCode$lambda-8$lambda-7, reason: not valid java name */
    public static final void m4786openFeedBackUpLogWithCode$lambda8$lambda7(UploadListener uploadListener, boolean z) {
        if (uploadListener == null) {
            return;
        }
        uploadListener.onUploaded(z);
    }

    @JvmStatic
    public static final void setAccountToken(@Nullable String str) {
        INSTANCE.setAccountToken(str);
    }

    @JvmStatic
    public static final void setAppFlag(@NotNull String str) {
        INSTANCE.setAppFlag(str);
    }

    @JvmStatic
    public static final void setAppName(@NotNull String str) {
        INSTANCE.setAppName(str);
    }

    @JvmStatic
    public static final void setAppNameResId(int i) {
        INSTANCE.setAppNameResId(i);
    }

    @JvmStatic
    public static final void setAppVersion(@NotNull String str) {
        INSTANCE.setAppVersion(str);
    }

    @JvmStatic
    public static final void setCVersion(@NotNull String str) {
        INSTANCE.setCVersion(str);
    }

    @JvmStatic
    public static final void setCheckPrivacyBehaviorAgreeInExp(boolean z) {
        INSTANCE.setCheckPrivacyBehaviorAgreeInExp(z);
    }

    @JvmStatic
    public static final void setCredentialProtectedStorageContext(@Nullable Context context) {
        INSTANCE.setCredentialProtectedStorageContext(context);
    }

    @JvmStatic
    public static final void setCustomerLogCallback(@Nullable CustomerLogCallback customerLogCallback) {
        INSTANCE.setCustomerLogCallback(customerLogCallback);
    }

    @JvmStatic
    public static final void setCustomerLogPathAndUpload(@NotNull String str) {
        INSTANCE.setCustomerLogPathAndUpload(str);
    }

    @JvmStatic
    public static final void setDarkBackgroundColor(float f, float f2, float f3) {
        INSTANCE.setDarkBackgroundColor(f, f2, f3);
    }

    @JvmStatic
    public static final void setDarkThemeColor(int i) {
        INSTANCE.setDarkThemeColor(i);
    }

    @JvmStatic
    public static final void setDataSavedCountry(int i) {
        INSTANCE.setDataSavedCountry(i);
    }

    @JvmStatic
    public static final void setEnv(int i) {
        INSTANCE.setEnv(i);
    }

    @JvmStatic
    public static final void setH5Callback(@Nullable H5Callback h5Callback) {
        INSTANCE.setH5Callback(h5Callback);
    }

    @JvmStatic
    public static final void setIPCollection(boolean z) {
        INSTANCE.setIPCollection(z);
    }

    @JvmStatic
    public static final void setId(@Nullable String str) {
        INSTANCE.setId(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setImageAccessAgreeStatusListener$lambda-15, reason: not valid java name */
    public static final void m4787setImageAccessAgreeStatusListener$lambda15(ImageAccessAgreeStatusListener imageAccessAgreeStatusListener, boolean z) {
        if (imageAccessAgreeStatusListener == null) {
            return;
        }
        imageAccessAgreeStatusListener.returnImageAccessAgreeStatus(z);
    }

    @JvmStatic
    public static final void setInterceptOnlineService(boolean z) {
        INSTANCE.setInterceptOnlineService(z);
    }

    @JvmStatic
    public static final void setInterceptSelfService(boolean z) {
        INSTANCE.setInterceptSelfService(z);
    }

    @JvmStatic
    @Deprecated
    public static final void setIsNeedJumpCenterPage(boolean z) {
        INSTANCE.setIsNeedJumpCenterPage(z);
    }

    @JvmStatic
    public static final void setLogDebugging(boolean z) {
        INSTANCE.setLogDebugging(z);
    }

    @JvmStatic
    public static final void setLogReminder(boolean z) {
        INSTANCE.setLogReminder(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setNetworkStatusListener$lambda-14, reason: not valid java name */
    public static final void m4788setNetworkStatusListener$lambda14(NetworkStatusListener networkStatusListener, boolean z) {
        if (networkStatusListener == null) {
            return;
        }
        networkStatusListener.returnNetworkStatus(z);
    }

    @JvmStatic
    public static final void setNetworkUserAgree(boolean z) {
        INSTANCE.setNetworkUserAgree(z);
    }

    @JvmStatic
    public static final void setSupportLogKit(boolean z) {
        INSTANCE.setSupportLogKit(z);
    }

    @JvmStatic
    public static final void setTestUrl(@NotNull String str) {
        INSTANCE.setTestUrl(str);
    }

    @JvmStatic
    public static final void setThemeColor(int i) {
        INSTANCE.setThemeColor(i);
    }

    @JvmStatic
    public static final void setThirdWebDomStorageEnabled(boolean z) {
        INSTANCE.setThirdWebDomStorageEnabled(z);
    }

    @JvmStatic
    public static final void setUiMode(int i) {
        INSTANCE.setUiMode(i);
    }

    @JvmStatic
    public static final void setUploadListener(@Nullable UploadListener uploadListener) {
        INSTANCE.setUploadListener(uploadListener);
    }

    @JvmStatic
    public static final void setUserAccountID(@NotNull String str) {
        INSTANCE.setUserAccountID(str);
    }

    @JvmStatic
    public static final void setUserAccountName(@NotNull String str) {
        INSTANCE.setUserAccountName(str);
    }

    @JvmStatic
    public static final void setUserPrivacyBehaviorAgree(boolean z, boolean z2) {
        INSTANCE.setUserPrivacyBehaviorAgree(z, z2);
    }

    public final void fbLogD(@Nullable String log) throws InterruptedException {
        h7q.b(log, null, false, 3);
    }

    public final void fbLogE(@Nullable String log) throws InterruptedException {
        h7q.b(log, null, false, 6);
    }

    public final void fbLogI(@Nullable String log) throws InterruptedException {
        h7q.b(log, null, false, 4);
    }

    public final void fbLogV(@Nullable String log) throws InterruptedException {
        h7q.b(log, null, false, 2);
    }

    public final void fbLogW(@Nullable String log) throws InterruptedException {
        h7q.b(log, null, false, 5);
    }

    @Nullable
    public final Integer getCommonOrientationType() {
        z6q z6qVar = this.feedbackApi;
        if (z6qVar == null) {
            return null;
        }
        return Integer.valueOf(z6qVar.d);
    }

    @Nullable
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final Integer getLargeScreenOrientation() {
        z6q z6qVar = this.feedbackApi;
        if (z6qVar == null) {
            return null;
        }
        return Integer.valueOf(z6qVar.e);
    }

    @NotNull
    public final FeedbackHelper openFeedBackUpLog(@Nullable Context context, @Nullable final UploadListener uploadListener) {
        Unit unit = null;
        if (context != null && this.feedbackApi != null) {
            com.customer.feedback.sdk.util.UploadListener uploadListener2 = new com.customer.feedback.sdk.util.UploadListener() { // from class: com.oplus.aiunit.vision.bk7
                @Override // com.customer.feedback.sdk.util.UploadListener
                public final void onUploaded(boolean z) {
                    FeedbackHelper.m4785openFeedBackUpLog$lambda5$lambda4(uploadListener, z);
                }
            };
            z6q.c(context, false, null);
            q7q.a(uploadListener2);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedBackUpLog] context must not be null");
        }
        return this;
    }

    @NotNull
    public final FeedbackHelper openFeedBackUpLogWithCode(@Nullable Context context, @Nullable String productCode, @Nullable final UploadListener uploadListener) {
        Unit unit;
        if (context == null || this.feedbackApi == null) {
            unit = null;
        } else {
            com.customer.feedback.sdk.util.UploadListener uploadListener2 = new com.customer.feedback.sdk.util.UploadListener() { // from class: com.oplus.aiunit.vision.ck7
                @Override // com.customer.feedback.sdk.util.UploadListener
                public final void onUploaded(boolean z) {
                    FeedbackHelper.m4786openFeedBackUpLogWithCode$lambda8$lambda7(uploadListener, z);
                }
            };
            z6q.c(context, false, productCode);
            q7q.a(uploadListener2);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedBackUpLogWithCode] context must not be null");
        }
        return this;
    }

    @NotNull
    public final FeedbackHelper openFeedback(@Nullable Activity activity) {
        Unit unit = null;
        if (activity != null && this.feedbackApi != null) {
            z6q.c(activity, false, null);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedback] activity must not be null");
        }
        return this;
    }

    @NotNull
    public final FeedbackHelper openFeedbackRedirect(@Nullable Activity activity, boolean redirect, @Nullable String upgrade_product_code) {
        Unit unit;
        if (activity == null || this.feedbackApi == null) {
            unit = null;
        } else {
            String str = c7q.a;
            z6q.d(activity, false, redirect, upgrade_product_code, "/feedback?homeNull=true", 100, false);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedbackRedirect] context must not be null");
        }
        return this;
    }

    @NotNull
    public final FeedbackHelper openFeedbackWithCode(@Nullable Activity activity, @Nullable String code) {
        Unit unit;
        if (activity == null || this.feedbackApi == null) {
            unit = null;
        } else {
            z6q.c(activity, false, code);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedbackWithCode] activity must not be null");
        }
        return this;
    }

    @NotNull
    public final FeedbackHelper setCommonOrientationType(int type) {
        z6q z6qVar = this.feedbackApi;
        if (z6qVar == null) {
            return this;
        }
        z6qVar.d = type;
        return this;
    }

    @NotNull
    public final FeedbackHelper setImageAccessAgreeStatusListener(@Nullable final ImageAccessAgreeStatusListener listener) {
        z6q z6qVar = this.feedbackApi;
        if (z6qVar == null) {
            return this;
        }
        z6qVar.c = new SoftReference<>(new z6q.c() { // from class: com.oplus.aiunit.vision.ak7
            @Override // com.oplus.aiunit.vision.z6q.c
            public final void a(boolean z) {
                FeedbackHelper.m4787setImageAccessAgreeStatusListener$lambda15(listener, z);
            }
        });
        return this;
    }

    @NotNull
    public final FeedbackHelper setLargeScreenOrientation(int type) {
        z6q z6qVar = this.feedbackApi;
        if (z6qVar == null) {
            return this;
        }
        z6qVar.e = type;
        return this;
    }

    @NotNull
    public final FeedbackHelper setNetworkStatusListener(@Nullable final NetworkStatusListener listener) {
        z6q z6qVar = this.feedbackApi;
        if (z6qVar == null) {
            return this;
        }
        z6qVar.b = new SoftReference<>(new z6q.d() { // from class: com.oplus.aiunit.vision.dk7
            @Override // com.oplus.aiunit.vision.z6q.d
            public final void returnNetworkStatus(boolean z) {
                FeedbackHelper.m4788setNetworkStatusListener$lambda14(listener, z);
            }
        });
        return this;
    }

    @NotNull
    public final FeedbackHelper openFeedbackRedirect(@Nullable Activity activity, boolean redirect, @Nullable String upgrade_product_code, @Nullable String page) {
        Unit unit;
        if (activity == null || this.feedbackApi == null) {
            unit = null;
        } else {
            z6q.d(activity, false, redirect, upgrade_product_code, page, 100, false);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedbackRedirect] context must not be null");
        }
        return this;
    }
}
