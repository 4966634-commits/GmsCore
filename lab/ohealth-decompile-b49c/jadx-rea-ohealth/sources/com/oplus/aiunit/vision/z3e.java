package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/z3e;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class z3e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/z3e$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "uid", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;I)I", "", "c", "(Landroid/content/Context;I)Ljava/lang/String;", "Landroid/content/pm/PackageManager;", "b", "(Landroid/content/Context;)Landroid/content/pm/PackageManager;", "PN_XUNJI", "Ljava/lang/String;", "PN_LIANLIAN", "PN_TBULU", "PN_SDK_DEMO", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z3e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(@NotNull Context context, int uid) {
            Intrinsics.checkNotNullParameter(context, "context");
            String strC = c(context, uid);
            if (strC == null) {
                return 0;
            }
            switch (strC.hashCode()) {
                case -2073311747:
                    return !strC.equals("com.trainnote.rn") ? 0 : 1;
                case -54547863:
                    return !strC.equals("com.lolaage.tbulu.tools") ? 0 : 3;
                case 158732886:
                    return !strC.equals("com.gzyunke.lianlian") ? 0 : 2;
                case 278237921:
                    return !strC.equals("com.example.healthsdkdemoforauth") ? 0 : -1;
                default:
                    return 0;
            }
        }

        public final PackageManager b(Context context) {
            if (context != null) {
                return context.getPackageManager();
            }
            return null;
        }

        @Nullable
        public final String c(@NotNull Context context, int uid) {
            String[] packagesForUid;
            Intrinsics.checkNotNullParameter(context, "context");
            PackageManager packageManagerB = b(context);
            if (packageManagerB == null || (packagesForUid = packageManagerB.getPackagesForUid(uid)) == null || packagesForUid.length == 0) {
                return null;
            }
            return packagesForUid[0];
        }

        public Companion() {
        }
    }
}
