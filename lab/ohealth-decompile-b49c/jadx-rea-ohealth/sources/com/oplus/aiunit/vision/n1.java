package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.data.ErrorRsp;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.livephotomatting.data.ImageMattingResultRspData;
import com.oplus.aiunit.livephotomatting.data.LivephotoMattingRspData;
import com.oplus.aiunit.livephotomatting.data.ProcessRspData;
import com.oplus.aiunit.livephotomatting.request.CancelRequest;
import com.oplus.aiunit.livephotomatting.request.ImageMattingRequest;
import com.oplus.aiunit.livephotomatting.request.LivephotoMattingRequest;
import com.oplus.aiunit.livephotomatting.request.PreUploadRequest;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes7.dex */
public final class n1 extends BaseClient<ga1, rc1, kxa> {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public final ConcurrentHashMap<String, Boolean> e;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements f7a {
        @Override // com.oplus.aiunit.vision.f7a
        public void c(@Nullable String str, @NotNull String callbackType, @Nullable FramePackage framePackage) {
            Intrinsics.checkNotNullParameter(callbackType, "callbackType");
            o1.a("AILivephotoMattingClient", "cancelRequest onDispatch callbackType = " + callbackType);
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int i, @Nullable String str, @Nullable String str2) {
            o1.a("AILivephotoMattingClient", "cancelRequest onError errorCode = " + i + ", errorMsg = " + str);
        }
    }

    public static final class c implements f7a {
        public final /* synthetic */ p1a a;
        public final /* synthetic */ n1 b;
        public final /* synthetic */ ImageMattingRequest c;

        public c(p1a p1aVar, n1 n1Var, ImageMattingRequest imageMattingRequest) {
            this.a = p1aVar;
            this.b = n1Var;
            this.c = imageMattingRequest;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.oplus.aiunit.vision.f7a
        public void c(@Nullable String str, @NotNull String callbackType, @Nullable FramePackage framePackage) {
            p1a p1aVar;
            p1a p1aVar2;
            p1a p1aVar3;
            p1a p1aVar4;
            Intrinsics.checkNotNullParameter(callbackType, "callbackType");
            o1.a(this.b.getTAG(), "onDispatch jsonString = " + str + ", callbackType = " + callbackType);
            switch (callbackType.hashCode()) {
                case -1383253684:
                    if (callbackType.equals("callback_method_on_error")) {
                        ErrorRsp errorRsp = (ErrorRsp) a9e.a(str, ErrorRsp.class);
                        o1.a("AILivephotoMattingClient", "CALLBACK_ERROR errorData = " + errorRsp);
                        if (errorRsp != null && (p1aVar = this.a) != null) {
                            p1aVar.g(errorRsp.getErrorCode(), errorRsp.getErrorMsg(), null);
                            break;
                        }
                    }
                    break;
                case -1238113232:
                    if (callbackType.equals("callback_download_finish")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_DOWNLOAD_FINISH");
                        if (this.b.t(this.c.getRequestId()) && (p1aVar2 = this.a) != null) {
                            p1aVar2.b();
                            break;
                        }
                    }
                    break;
                case -423592425:
                    if (callbackType.equals("callback_upload_finish")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_UPLOAD_FINISH");
                        if (this.b.t(this.c.getRequestId()) && (p1aVar3 = this.a) != null) {
                            p1aVar3.a();
                            break;
                        }
                    }
                    break;
                case -209386693:
                    if (callbackType.equals("callback_upload")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_UPLOAD processData = " + ((ProcessRspData) a9e.a(str, ProcessRspData.class)));
                        break;
                    }
                    break;
                case 506681154:
                    if (callbackType.equals("callback_download")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_DOWNLOAD processData = " + ((ProcessRspData) a9e.a(str, ProcessRspData.class)));
                        break;
                    }
                    break;
                case 1783213012:
                    if (callbackType.equals("callback_infer")) {
                        ImageMattingResultRspData imageMattingResultRspData = (ImageMattingResultRspData) a9e.a(str, ImageMattingResultRspData.class);
                        o1.a("AILivephotoMattingClient", "CALLBACK_INFER rspData = " + imageMattingResultRspData);
                        if (imageMattingResultRspData != null && this.b.t(this.c.getRequestId()) && (p1aVar4 = this.a) != null) {
                            p1aVar4.f(imageMattingResultRspData);
                            break;
                        }
                    }
                    break;
            }
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int i, @Nullable String str, @Nullable String str2) {
            o1.c("AILivephotoMattingClient", "createImageMatting on errorCode = " + i + ", errorMsg = " + str);
            p1a p1aVar = this.a;
            if (p1aVar != null) {
                p1aVar.g(i, str, str2);
            }
        }
    }

    public static final class d implements f7a {
        public final /* synthetic */ jxa a;
        public final /* synthetic */ n1 b;
        public final /* synthetic */ LivephotoMattingRequest c;

        public d(jxa jxaVar, n1 n1Var, LivephotoMattingRequest livephotoMattingRequest) {
            this.a = jxaVar;
            this.b = n1Var;
            this.c = livephotoMattingRequest;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.oplus.aiunit.vision.f7a
        public void c(@Nullable String str, @NotNull String callbackType, @Nullable FramePackage framePackage) {
            jxa jxaVar;
            jxa jxaVar2;
            jxa jxaVar3;
            jxa jxaVar4;
            Intrinsics.checkNotNullParameter(callbackType, "callbackType");
            if (!this.b.t(this.c.getRequestId())) {
                o1.f("AILivephotoMattingClient", "request is canceled " + this.c.getRequestId() + ", callback return ");
            }
            o1.a(this.b.getTAG(), "onDispatch jsonString = " + str + ", callbackType = " + callbackType);
            switch (callbackType.hashCode()) {
                case -1383253684:
                    if (callbackType.equals("callback_method_on_error")) {
                        ErrorRsp errorRsp = (ErrorRsp) a9e.a(str, ErrorRsp.class);
                        o1.a("AILivephotoMattingClient", "CALLBACK_ERROR errorData = " + errorRsp);
                        if (errorRsp != null && (jxaVar = this.a) != null) {
                            jxaVar.g(errorRsp.getErrorCode(), errorRsp.getErrorMsg(), null);
                            break;
                        }
                    }
                    break;
                case -1238113232:
                    if (callbackType.equals("callback_download_finish")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_DOWNLOAD_FINISH");
                        if (this.b.t(this.c.getRequestId()) && (jxaVar2 = this.a) != null) {
                            jxaVar2.b();
                            break;
                        }
                    }
                    break;
                case -423592425:
                    if (callbackType.equals("callback_upload_finish")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_UPLOAD_FINISH");
                        if (this.b.t(this.c.getRequestId()) && (jxaVar3 = this.a) != null) {
                            jxaVar3.a();
                            break;
                        }
                    }
                    break;
                case -209386693:
                    if (callbackType.equals("callback_upload")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_UPLOAD processData = " + ((ProcessRspData) a9e.a(str, ProcessRspData.class)));
                        break;
                    }
                    break;
                case 506681154:
                    if (callbackType.equals("callback_download")) {
                        o1.a("AILivephotoMattingClient", "CALLBACK_DOWNLOAD processData = " + ((ProcessRspData) a9e.a(str, ProcessRspData.class)));
                        break;
                    }
                    break;
                case 1783213012:
                    if (callbackType.equals("callback_infer")) {
                        LivephotoMattingRspData livephotoMattingRspData = (LivephotoMattingRspData) a9e.a(str, LivephotoMattingRspData.class);
                        o1.a("AILivephotoMattingClient", "CALLBACK_INFER rspData = " + livephotoMattingRspData);
                        if (livephotoMattingRspData != null && this.b.t(this.c.getRequestId()) && (jxaVar4 = this.a) != null) {
                            jxaVar4.d(livephotoMattingRspData);
                            break;
                        }
                    }
                    break;
            }
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int i, @Nullable String str, @Nullable String str2) {
            jxa jxaVar = this.a;
            if (jxaVar != null) {
                jxaVar.g(i, str, str2);
            }
        }
    }

    public static final class e implements f7a {
        public final /* synthetic */ ese a;

        public e(ese eseVar) {
            this.a = eseVar;
        }

        @Override // com.oplus.aiunit.vision.f7a
        public void c(@Nullable String str, @NotNull String callbackType, @Nullable FramePackage framePackage) {
            Intrinsics.checkNotNullParameter(callbackType, "callbackType");
            o1.a("AILivephotoMattingClient", "preUpload onDispatch jsonString = " + str + ", callbackType = " + callbackType);
            if (Intrinsics.areEqual(callbackType, "callback_method_on_result")) {
                fse fseVar = (fse) a9e.a(str, fse.class);
                ese eseVar = this.a;
                if (eseVar != null) {
                    eseVar.e(fseVar);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int i, @Nullable String str, @Nullable String str2) {
            ese eseVar = this.a;
            if (eseVar != null) {
                eseVar.g(i, str, str2);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public n1(@NotNull Context context, @NotNull String appTag) {
        this(context, appTag, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
    }

    public final boolean q(@NotNull CancelRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!this.e.containsKey(request.getRequestId())) {
            this.e.put(request.getRequestId(), Boolean.TRUE);
            o1.a("AILivephotoMattingClient", "cancelRequest requestId = " + request.getRequestId());
        }
        k(request, new b(), "method_cancel");
        return true;
    }

    public final void r(@NotNull ImageMattingRequest request, @Nullable p1a p1aVar) {
        Intrinsics.checkNotNullParameter(request, "request");
        k(request, new c(p1aVar, this, request), "method_image_matting");
    }

    public final void s(@NotNull LivephotoMattingRequest request, @Nullable jxa jxaVar) {
        Intrinsics.checkNotNullParameter(request, "request");
        k(request, new d(jxaVar, this, request), "method_livephoto_matting");
    }

    public final boolean t(String str) {
        return !this.e.containsKey(str);
    }

    public final void u(@NotNull PreUploadRequest request, @Nullable ese eseVar) {
        Intrinsics.checkNotNullParameter(request, "request");
        String uri = request.getUri();
        if (uri != null && !StringsKt.isBlank(uri)) {
            k(request, new e(eseVar), "method_pre_upload");
        } else if (eseVar != null) {
            eseVar.g(800003, "uri is null or empty", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public n1(@NotNull Context context, @NotNull String appTag, @NotNull kxa detector) {
        super(context, appTag, detector, "AILivephotoMattingClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        Intrinsics.checkNotNullParameter(detector, "detector");
        this.e = new ConcurrentHashMap<>();
    }

    public /* synthetic */ n1(Context context, String str, kxa kxaVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new kxa(context, str, "ai_livephoto_matting") : kxaVar);
    }
}
