package com.heytap.health.connect.rawapi;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.connect.rawapi.host.HeytapManager;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.jf8;
import com.oplus.wearable.linkservice.WearableApiManager;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J%\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/connect/rawapi/b;", "", "<init>", "()V", "Lcom/heytap/health/connect/rawapi/IHeytap;", "d", "()Lcom/heytap/health/connect/rawapi/IHeytap;", "Landroid/content/Context;", "context", "", "f", "(Landroid/content/Context;)V", "g", "Ljava/io/PrintWriter;", "writer", "", "", "args", "c", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Lcom/oplus/wearable/linkservice/WearableApiManager;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/wearable/linkservice/WearableApiManager;", "getMOlink", "()Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOlink", "Lcom/heytap/health/oaf/OafHost;", "b", "Lcom/heytap/health/oaf/OafHost;", "e", "()Lcom/heytap/health/oaf/OafHost;", "mOaf", "Lcom/heytap/health/connect/rawapi/host/HeytapManager;", "Lcom/heytap/health/connect/rawapi/host/HeytapManager;", "getMManager", "()Lcom/heytap/health/connect/rawapi/host/HeytapManager;", "mManager", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeytapHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeytapHost.kt\ncom/heytap/health/connect/rawapi/HeytapHost\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1869#2,2:71\n*S KotlinDebug\n*F\n+ 1 HeytapHost.kt\ncom/heytap/health/connect/rawapi/HeytapHost\n*L\n61#1:71,2\n*E\n"})
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static b e;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WearableApiManager mOlink;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OafHost mOaf;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HeytapManager mManager;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/connect/rawapi/b$a;", "", "<init>", "()V", "Lcom/heytap/health/connect/rawapi/b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/connect/rawapi/b;", "sInstance", "Lcom/heytap/health/connect/rawapi/b;", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.connect.rawapi.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final synchronized b a() {
            b bVar;
            bVar = b.e;
            if (bVar == null) {
                bVar = new b();
                b.e = bVar;
            }
            return bVar;
        }

        public Companion() {
        }
    }

    public b() {
        Context contextA = jf8.a();
        WearableApiManager wearableApiManagerV = WearableApiManager.v(contextA);
        Intrinsics.checkNotNullExpressionValue(wearableApiManagerV, "getInstance(...)");
        this.mOlink = wearableApiManagerV;
        OafHost oafHostK = OafHost.k(contextA);
        Intrinsics.checkNotNullExpressionValue(oafHostK, "getInstance(...)");
        this.mOaf = oafHostK;
        String packageName = contextA.getPackageName();
        Intrinsics.checkNotNull(contextA);
        Intrinsics.checkNotNull(packageName);
        this.mManager = new HeytapManager(contextA, packageName, wearableApiManagerV, oafHostK);
    }

    public final void c(@NotNull PrintWriter writer, @NotNull String[] args) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.length == 0) {
            ConnectManager.a.l(writer, args);
            this.mOlink.q(writer, args);
            this.mOaf.i(writer, args);
            return;
        }
        String str = args[0];
        String[] strArr = (String[]) ArraysKt.copyOfRange(args, 1, args.length);
        for (String str2 : StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null)) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1220540665) {
                if (iHashCode != 109780) {
                    if (iHashCode == 105832681 && str2.equals("olink")) {
                        this.mOlink.q(writer, strArr);
                    }
                } else if (str2.equals("oaf")) {
                    this.mOaf.i(writer, strArr);
                }
            } else if (str2.equals("heytap")) {
                ConnectManager.a.l(writer, strArr);
            }
        }
    }

    @NotNull
    public final IHeytap d() {
        return this.mManager;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final OafHost getMOaf() {
        return this.mOaf;
    }

    public final void f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mOlink.w();
        this.mOaf.q();
        this.mManager.init(context);
    }

    public final void g() {
        this.mOlink.y();
        this.mOaf.p();
        this.mManager.release();
    }
}
