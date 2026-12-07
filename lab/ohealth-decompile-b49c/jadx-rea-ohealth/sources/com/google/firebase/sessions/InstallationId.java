package com.google.firebase.sessions;

import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.sca;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.tasks.TasksKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\r"}, d2 = {"Lcom/google/firebase/sessions/InstallationId;", "", "", "fid", "authToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InstallationId {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String fid;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String authToken;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/InstallationId$Companion;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ds7;", "firebaseInstallations", "Lcom/google/firebase/sessions/InstallationId;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ds7;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
        
            if (r7 == r9) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v16 */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v8 */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(@NotNull ds7 ds7Var, @NotNull Continuation<? super InstallationId> continuation) {
            InstallationId$Companion$create$1 installationId$Companion$create$1;
            ds7 ds7Var2;
            ?? r8;
            ?? r82;
            if (continuation instanceof InstallationId$Companion$create$1) {
                installationId$Companion$create$1 = (InstallationId$Companion$create$1) continuation;
                int i = installationId$Companion$create$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    installationId$Companion$create$1.label = i - Integer.MIN_VALUE;
                } else {
                    installationId$Companion$create$1 = new InstallationId$Companion$create$1(this, continuation);
                }
            }
            Object objAwait = installationId$Companion$create$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = installationId$Companion$create$1.label;
            String str = "";
            try {
                try {
                } catch (Exception e) {
                    Log.w("InstallationId", "Error getting authentication token.", e);
                    ds7Var2 = ds7Var;
                    r8 = "";
                }
            } catch (Exception e2) {
                Log.w("InstallationId", "Error getting Firebase installation id .", e2);
                r82 = ds7Var;
            }
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                nkm<sca> nkmVarA = ds7Var.a(false);
                Intrinsics.checkNotNullExpressionValue(nkmVarA, "firebaseInstallations.getToken(false)");
                installationId$Companion$create$1.L$0 = ds7Var;
                installationId$Companion$create$1.label = 1;
                objAwait = TasksKt.await(nkmVarA, installationId$Companion$create$1);
                ds7Var = ds7Var;
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ?? r83 = (String) installationId$Companion$create$1.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    ds7Var = r83;
                    Intrinsics.checkNotNullExpressionValue(objAwait, "{\n          firebaseInst…ions.id.await()\n        }");
                    str = (String) objAwait;
                    r82 = ds7Var;
                    return new InstallationId(str, r82, null);
                }
                ds7 ds7Var3 = (ds7) installationId$Companion$create$1.L$0;
                ResultKt.throwOnFailure(objAwait);
                ds7Var = ds7Var3;
            }
            String strB = ((sca) objAwait).b();
            Intrinsics.checkNotNullExpressionValue(strB, "{\n          firebaseInst…).await().token\n        }");
            ds7 ds7Var4 = ds7Var;
            r8 = strB;
            ds7Var2 = ds7Var4;
            nkm<String> id = ds7Var2.getId();
            Intrinsics.checkNotNullExpressionValue(id, "firebaseInstallations.id");
            installationId$Companion$create$1.L$0 = r8;
            installationId$Companion$create$1.label = 2;
            objAwait = TasksKt.await(id, installationId$Companion$create$1);
            ds7Var = r8;
        }

        public Companion() {
        }
    }

    public /* synthetic */ InstallationId(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFid() {
        return this.fid;
    }

    public InstallationId(String str, String str2) {
        this.fid = str;
        this.authToken = str2;
    }
}
