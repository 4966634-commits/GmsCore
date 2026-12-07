package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.ocs.base.common.api.OnConnectionFailedListener;
import com.oplus.ocs.base.common.api.OnConnectionSucceedListener;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00162\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ju0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "g", "()V", "", "f", "()Z", "Lcom/oplus/aiunit/vision/gu0;", "callback", "c", "(Lcom/oplus/aiunit/vision/gu0;)V", "d", "Lcom/oplus/aiunit/vision/eed;", "e", "()Lcom/oplus/aiunit/vision/eed;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Z", "Lkotlin/Result;", "b", "(Lcom/oplus/aiunit/vision/gu0;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/eed;", "ocsApi", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthClient.kt\ncom/oplus/aiunit/auth/AuthClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
/* loaded from: classes7.dex */
public final class ju0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public eed ocsApi;

    public ju0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean a(Context context) {
        return pu0.a(context);
    }

    public final Object b(final gu0 callback) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            eed eedVarE = e();
            if (eedVarE != null) {
                eedVarE.addOnConnectionSucceedListener(new OnConnectionSucceedListener() { // from class: com.oplus.aiunit.vision.hu0
                });
                eedVarE.addOnConnectionFailedListener(new OnConnectionFailedListener() { // from class: com.oplus.aiunit.vision.iu0
                });
            } else {
                eedVarE = null;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(eedVarE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            o1.c("AuthClient", "authOcs err. " + thM4892exceptionOrNullimpl.getClass().getSimpleName() + " -> " + thM4892exceptionOrNullimpl.getMessage());
            callback.onFail((((thM4892exceptionOrNullimpl instanceof ReflectiveOperationException) || (thM4892exceptionOrNullimpl instanceof LinkageError)) ? ErrorCode.KErrorClassNotFound : ErrorCode.kErrorAuthorizeFail).value());
        }
        return objM4889constructorimpl;
    }

    public final void c(@NotNull gu0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!p1.m(this.context)) {
            callback.onFail(ErrorCode.kErrorDeviceNotSupported.value());
            o1.n("AuthClient", "authenticate device not supported!");
        } else if (f()) {
            b(callback);
        } else if (a(this.context)) {
            callback.onSuccess();
        } else {
            callback.onFail(ErrorCode.kErrorAuthorizeFail.value());
        }
    }

    public final void d(@NotNull gu0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        c(callback);
    }

    public final eed e() {
        Context applicationContext = this.context;
        if (!(applicationContext instanceof Application)) {
            applicationContext = applicationContext.getApplicationContext();
        }
        if (this.ocsApi == null) {
            Intrinsics.checkNotNull(applicationContext);
            eed eedVar = new eed(applicationContext, true, 207);
            this.ocsApi = eedVar;
            eedVar.b();
        }
        eed eedVar2 = this.ocsApi;
        if (eedVar2 == null) {
            return null;
        }
        eedVar2.a();
        return eedVar2;
    }

    public final boolean f() {
        return !pu0.c(this.context);
    }

    public final void g() {
        eed eedVar = this.ocsApi;
        if (eedVar != null) {
            eedVar.b();
        }
        this.ocsApi = null;
    }
}
