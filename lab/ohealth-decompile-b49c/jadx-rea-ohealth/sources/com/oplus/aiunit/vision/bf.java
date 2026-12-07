package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.web.fragment.AcOpenWebViewFragment;
import com.platform.account.webview.fragment.BaseWebViewFragment;
import java.io.IOException;

/* loaded from: classes11.dex */
public class bf extends BaseWebViewFragment.a {
    public AcOpenWebViewFragment e;
    public PermissionRequest f;
    public WebView g;
    public ValueCallback<Uri> h;
    public String i;
    public ValueCallback<Uri[]> j;
    public WebChromeClient.FileChooserParams k;
    public ActivityResultLauncher l;
    public ActivityResultLauncher m;
    public String n;
    public boolean o;
    public boolean p;
    public ActivityResultLauncher<Intent> q;
    public ActivityResultLauncher<Intent> r;

    public class a implements ActivityResultCallback<ActivityResult> {
        public final /* synthetic */ AcOpenWebViewFragment a;

        public a(AcOpenWebViewFragment acOpenWebViewFragment) {
            this.a = acOpenWebViewFragment;
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            lm.f("H5FaceVerifyWebChromeClient", "receiver camera take image, activityResultCode = " + (activityResult != null ? activityResult.getResultCode() : 0));
            if (activityResult == null || activityResult.getResultCode() != -1) {
                bf.this.U();
            } else {
                bf.this.R(ti.e(this.a.getContext()), true);
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(bf.this.e.requireActivity(), bf.this.n)) {
                bf.this.l.launch(bf.this.n);
            } else {
                ad.a(bf.this.e.requireActivity());
                bf.this.T();
            }
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ad.a(bf.this.e.requireActivity());
            th.a().g();
            bf.this.W();
        }
    }

    public bf(@NonNull final AcOpenWebViewFragment acOpenWebViewFragment) {
        super(acOpenWebViewFragment);
        this.n = "android.permission.CAMERA";
        this.o = true;
        this.e = acOpenWebViewFragment;
        this.l = acOpenWebViewFragment.registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.ye
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                bf.I(this.a, acOpenWebViewFragment, (Boolean) obj);
            }
        });
        this.m = this.e.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.ze
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                bf.G(this.a, (ActivityResult) obj);
            }
        });
        this.q = acOpenWebViewFragment.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new a(acOpenWebViewFragment));
        this.r = acOpenWebViewFragment.registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.af
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                bf.H(this.a, acOpenWebViewFragment, (ActivityResult) obj);
            }
        });
    }

    public static /* synthetic */ void G(bf bfVar, ActivityResult activityResult) {
        if (bfVar.Q(bfVar.n) != 0) {
            bfVar.W();
            return;
        }
        PermissionRequest permissionRequest = bfVar.f;
        if (permissionRequest != null && permissionRequest.getOrigin() != null) {
            PermissionRequest permissionRequest2 = bfVar.f;
            permissionRequest2.grant(permissionRequest2.getResources());
            bfVar.f.getOrigin();
        }
        bfVar.b0(Boolean.TRUE);
    }

    public static /* synthetic */ void H(bf bfVar, AcOpenWebViewFragment acOpenWebViewFragment, ActivityResult activityResult) {
        bfVar.getClass();
        lm.f("H5FaceVerifyWebChromeClient", "receiver select image, activityResultCode = " + (activityResult != null ? activityResult.getResultCode() : 0));
        if (activityResult == null || activityResult.getResultCode() != -1) {
            bfVar.U();
            return;
        }
        Uri uriE = ti.e(acOpenWebViewFragment.getContext());
        Intent data = activityResult.getData();
        if (data == null || data.getData() == null) {
            bfVar.V(uriE);
            return;
        }
        Uri data2 = data.getData();
        String path = data2.getPath();
        lm.f("H5FaceVerifyWebChromeClient", "result path = " + path + "\n defTempFile = " + uriE.getPath());
        if (path.equals(uriE.getPath())) {
            bfVar.V(data2);
            return;
        }
        try {
            ti.a(acOpenWebViewFragment.getContext(), data2, ti.d(acOpenWebViewFragment.getContext()));
            bfVar.R(uriE, true);
        } catch (IOException e) {
            lm.c("H5FaceVerifyWebChromeClient", "copyUriToFile error = " + e.getMessage());
            bfVar.U();
        }
    }

    public static /* synthetic */ void I(bf bfVar, AcOpenWebViewFragment acOpenWebViewFragment, Boolean bool) {
        bfVar.getClass();
        if (!bool.booleanValue()) {
            bfVar.a0();
            return;
        }
        ad.a(acOpenWebViewFragment.requireActivity());
        bfVar.b0(Boolean.TRUE);
        if (bfVar.o) {
            bfVar.Y();
        } else {
            bfVar.S(bfVar.p);
        }
    }

    public int Q(String str) {
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(this.e.requireActivity(), str);
        lm.b("H5FaceVerifyWebChromeClient", "checkSdkPermission >=23 $permissionResult permission=$permission");
        return iCheckSelfPermission;
    }

    public final void R(Uri uri, boolean z) {
        try {
            this.r.launch(ti.c(this.g.getContext(), uri, z));
        } catch (Exception e) {
            lm.c("H5FaceVerifyWebChromeClient", "cropPhoto error " + e.getLocalizedMessage());
            U();
        }
    }

    public boolean S(boolean z) {
        lm.b("H5FaceVerifyWebChromeClient", "enterOldFaceVerify");
        return z ? th.a().f(this.h, this.i, this.e.requireActivity()) : th.a().e(this.g, this.j, this.e.requireActivity(), this.k);
    }

    public final void T() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", this.e.requireActivity().getApplicationContext().getPackageName(), null));
        if (this.e.requireActivity().getPackageManager().resolveActivity(intent, 0) != null) {
            this.m.launch(intent);
        } else {
            W();
        }
    }

    public final void U() {
        lm.f("H5FaceVerifyWebChromeClient", "notifyChooseFileFail = " + this.j);
        ValueCallback<Uri[]> valueCallback = this.j;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    public final void V(Uri uri) {
        lm.f("H5FaceVerifyWebChromeClient", "notifyChooseFileResult = " + uri);
        Uri[] uriArr = {uri};
        ValueCallback<Uri[]> valueCallback = this.j;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
    }

    public final void W() {
        PermissionRequest permissionRequest = this.f;
        if (permissionRequest != null && permissionRequest.getOrigin() != null) {
            this.f.deny();
        }
        b0(Boolean.FALSE);
    }

    public void X(Context context) {
        if (Q(this.n) != 0) {
            lm.b("H5FaceVerifyWebChromeClient", "openCamera no CAMERA_PERMISSION");
            U();
        } else {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", ti.e(context));
            intent.addFlags(1);
            this.q.launch(intent);
        }
    }

    public void Y() {
        lm.f("H5FaceVerifyWebChromeClient", "enterTrtcFaceVerify");
        PermissionRequest permissionRequest = this.f;
        if (permissionRequest == null || permissionRequest.getOrigin() == null) {
            if (this.f == null) {
                lm.b("H5FaceVerifyWebChromeClient", "enterTrtcFaceVerify request==null");
                WebView webView = this.g;
                if (webView == null || !webView.canGoBack()) {
                    return;
                }
                this.g.goBack();
                return;
            }
            return;
        }
        lm.b("H5FaceVerifyWebChromeClient", "enterTrtcFaceVerify getOrigin()!=null");
        if (!th.a().c(this.f.getOrigin().toString())) {
            lm.b("H5FaceVerifyWebChromeClient", "enterTrtcFaceVerify 授权成识别");
            return;
        }
        lm.b("H5FaceVerifyWebChromeClient", "enterTrtcFaceVerify 授权成功");
        PermissionRequest permissionRequest2 = this.f;
        permissionRequest2.grant(permissionRequest2.getResources());
        this.f.getOrigin();
        lm.b("H5FaceVerifyWebChromeClient", "enterTrtcFaceVerify 授权成功   end ~~~~~");
    }

    public final void Z(Boolean bool, Boolean bool2) {
        this.o = bool.booleanValue();
        this.p = bool2.booleanValue();
        boolean z = Q(this.n) == 0;
        lm.b("H5FaceVerifyWebChromeClient", "gent = " + z);
        if (!z) {
            ad.b(this.e.requireActivity());
            this.l.launch(this.n);
            return;
        }
        lm.b("H5FaceVerifyWebChromeClient", "trtc = " + bool);
        if (bool.booleanValue()) {
            Y();
        } else {
            S(bool2.booleanValue());
        }
    }

    public final void a0() {
        b bVar = new b();
        new COUIAlertDialogBuilder(this.e.requireActivity()).setCancelable(false).setTitle(com.oplus.accountsdk.open.R$string.ac_open_verify_sys_permission_dialog_title_denied).setMessage(com.oplus.accountsdk.open.R$string.ac_open_verify_sys_permission_dialog_content_denied).setPositiveButton(com.oplus.accountsdk.open.R$string.ac_open_verify_sys_permission_dialog_positive, bVar).setNegativeButton(com.oplus.accountsdk.open.R$string.ac_open_verify_sys_permission_dialog_negative, new c()).show();
    }

    public final void b0(Boolean bool) {
        lm.f("H5FaceVerifyWebChromeClient", "tracePermissonResult " + bool);
        AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
        if (acOpenCoreConfigA == null) {
            lm.f("H5FaceVerifyWebChromeClient", "upload permission is fail config is null");
        } else {
            ee.v(this.e.getContext()).A(acOpenCoreConfigA.getAppI(), AcBaseTraceHelper.d(acOpenCoreConfigA.getAppI()), hi.a(this.e.getContext().getPackageName(), String.valueOf(bool)));
        }
    }

    @Override // com.heytap.webview.extension.fragment.WebChromeClient, android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        jsResult.confirm();
        return true;
    }

    @Override // com.heytap.webview.extension.fragment.WebChromeClient, android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        if (permissionRequest == null || permissionRequest.getOrigin() == null) {
            lm.f("H5FaceVerifyWebChromeClient", "onPermissionRequest request == null || request.getOrigin() == null");
            return;
        }
        if (permissionRequest.getResources() == null || permissionRequest.getResources().length == 0) {
            lm.f("H5FaceVerifyWebChromeClient", "request.getResources() == null || request.getResources().length == 0");
            return;
        }
        this.f = permissionRequest;
        String str = permissionRequest.getResources()[0];
        lm.b("H5FaceVerifyWebChromeClient", "onPermissionRequest 发起授权请求 " + permissionRequest.getOrigin() + "  " + str);
        if ("android.webkit.resource.VIDEO_CAPTURE".equals(str) || this.n.equals(str)) {
            lm.b("H5FaceVerifyWebChromeClient", "onPermissionRequest 发起授权请求 " + permissionRequest.getOrigin() + "  " + str);
            if (this.e != null) {
                Z(Boolean.TRUE, Boolean.FALSE);
            }
        }
    }

    @Override // com.heytap.webview.extension.fragment.WebChromeClient, android.webkit.WebChromeClient
    @TargetApi(21)
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean z;
        boolean z2;
        this.g = webView;
        this.j = valueCallback;
        this.k = fileChooserParams;
        boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
        if (fileChooserParams.getAcceptTypes() == null || fileChooserParams.getAcceptTypes().length <= 0) {
            z = false;
            z2 = false;
        } else {
            z = false;
            z2 = false;
            for (int i = 0; i < fileChooserParams.getAcceptTypes().length; i++) {
                String str = fileChooserParams.getAcceptTypes()[i];
                lm.b("H5FaceVerifyWebChromeClient", "onShowFileChooser---- " + i + " acceptType = " + str);
                if (str.contains("image")) {
                    z2 = true;
                }
                if ("image/camera".equals(str)) {
                    z = true;
                }
            }
        }
        if (z) {
            if (zIsCaptureEnabled) {
                X(webView.getContext());
                return true;
            }
            U();
            return true;
        }
        if (z2) {
            R(ti.e(this.e.getContext()), false);
            return true;
        }
        if (!th.a().b(webView, fileChooserParams, fileChooserParams.getAcceptTypes()[0])) {
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
        th.a().h(valueCallback);
        if (this.e != null) {
            Boolean bool = Boolean.FALSE;
            Z(bool, bool);
        }
        return true;
    }
}
