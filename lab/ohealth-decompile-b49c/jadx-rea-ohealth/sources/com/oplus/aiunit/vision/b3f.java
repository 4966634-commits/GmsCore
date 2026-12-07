package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.data.ServiceType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/b3f;", "", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b3f {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/b3f$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "detectName", "Lcom/oplus/aiunit/core/data/ServiceType;", "type", "", "c", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/aiunit/core/data/ServiceType;)Z", "arg", "Landroid/os/Bundle;", "extras", HttpHeaders.METHOD, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/core/data/ServiceType;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;", "TAG", "Ljava/lang/String;", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.b3f$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.b3f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0511a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ServiceType.values().length];
                try {
                    iArr[ServiceType.AIUNIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ServiceType.OCRSERVICE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Companion() {
        }

        public static /* synthetic */ Bundle b(Companion companion, Context context, ServiceType serviceType, String str, Bundle bundle, String str2, int i, Object obj) {
            if ((i & 16) != 0) {
                str2 = "common_call";
            }
            return companion.a(context, serviceType, str, bundle, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.StringBuilder] */
        @JvmStatic
        @Nullable
        public final Bundle a(@NotNull Context context, @NotNull ServiceType type, @Nullable String arg, @NotNull Bundle extras, @NotNull String method) {
            String str;
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
            long jCurrentTimeMillis;
            String string = "] ms";
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(extras, "extras");
            Intrinsics.checkNotNullParameter(method, "method");
            int i = C0511a.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                str = "content://com.oplus.aiunit.authority.open";
            } else {
                if (i != 2) {
                    return null;
                }
                str = "content://com.coloros.ocrservice.authority.open";
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                try {
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                    try {
                        Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient != null ? contentProviderClientAcquireUnstableContentProviderClient.call(type == ServiceType.AIUNIT ? "com.oplus.aiunit.authority.open" : "com.coloros.ocrservice.authority.open", method, arg, extras) : null;
                        StringBuilder sb = new StringBuilder("call: code = ");
                        sb.append(bundleCall != null ? Integer.valueOf(bundleCall.getInt("package::error_code", 0)) : null);
                        sb.append(", result = ");
                        sb.append(bundleCall);
                        o1.f("ProviderClient", sb.toString());
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                        o1.f("ProviderClient", "call " + type + " cost[" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "] ms");
                        return bundleCall;
                    } catch (RemoteException e) {
                        e = e;
                        o1.n("ProviderClient", "call " + extras + " remote failed. " + e.getMessage());
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        context = new StringBuilder("call ");
                        context.append(type);
                        context.append(" cost[");
                        context.append(jCurrentTimeMillis - jCurrentTimeMillis2);
                        context.append("] ms");
                        string = context.toString();
                        o1.f("ProviderClient", string);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        o1.c("ProviderClient", "call " + extras + " failed. " + th.getMessage());
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            contentProviderClientAcquireUnstableContentProviderClient.close();
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        context = new StringBuilder("call ");
                        context.append(type);
                        context.append(" cost[");
                        context.append(jCurrentTimeMillis - jCurrentTimeMillis2);
                        context.append("] ms");
                        string = context.toString();
                        o1.f("ProviderClient", string);
                        return null;
                    }
                } catch (Throwable th2) {
                    if (context != 0) {
                        context.close();
                    }
                    o1.f("ProviderClient", "call " + type + " cost[" + (System.currentTimeMillis() - jCurrentTimeMillis2) + string);
                    throw th2;
                }
            } catch (RemoteException e2) {
                e = e2;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            } catch (Throwable th3) {
                th = th3;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
        }

        @JvmStatic
        public final boolean c(@NotNull Context context, @NotNull String detectName, @NotNull ServiceType type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            Intrinsics.checkNotNullParameter(type, "type");
            ContentResolver contentResolver = context.getContentResolver();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Cursor cursorQuery = contentResolver.query(Uri.parse((type == ServiceType.AIUNIT ? "content://com.oplus.aiunit.authority.open/query/unit" : "content://com.coloros.ocrservice.authority.open/query/unit") + '/' + detectName), null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.moveToNext();
                    int columnIndex = cursorQuery.getColumnIndex("unitName");
                    int columnIndex2 = cursorQuery.getColumnIndex("unitId");
                    int columnIndex3 = cursorQuery.getColumnIndex("enabled");
                    String string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : detectName;
                    int i = columnIndex2 >= 0 ? cursorQuery.getInt(columnIndex2) : 0;
                    boolean z = columnIndex3 >= 0 && cursorQuery.getInt(columnIndex3) > 0;
                    cursorQuery.close();
                    o1.f("ProviderClient", "queryUnitSupported " + type + ' ' + detectName + ": [" + string + Consistents.SPLIT_DOS + i + Consistents.SPLIT_DOS + z + "]. cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return z;
                }
                o1.a("ProviderClient", "queryUnitSupported false by cursor is empty!");
                return false;
            } catch (Exception e) {
                o1.c("ProviderClient", "queryUnitSupported " + type + ' ' + detectName + " err. " + e.getMessage());
                return false;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
