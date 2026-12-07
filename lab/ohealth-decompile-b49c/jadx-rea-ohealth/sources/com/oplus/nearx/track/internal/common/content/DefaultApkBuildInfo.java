package com.oplus.nearx.track.internal.common.content;

import android.content.Context;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.StdId;
import com.oplus.aiunit.vision.dg0;
import com.oplus.aiunit.vision.m7l;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/nearx/track/internal/common/content/DefaultApkBuildInfo;", "Lcom/oplus/aiunit/vision/dg0;", "Landroid/content/Context;", "context", "", "enableCacheStdid", "<init>", "(Landroid/content/Context;Z)V", "", "getClientId", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/n7l;", "b", "()Lcom/oplus/aiunit/vision/n7l;", "c", "", "e", "()V", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/n7l;", "stdId", "Landroid/content/Context;", "d", "KEY_DUID", "KEY_OUID", "f", "Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class DefaultApkBuildInfo implements dg0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: b, reason: from kotlin metadata */
    public StdId stdId;

    /* renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final String KEY_DUID;

    /* renamed from: e, reason: from kotlin metadata */
    public final String KEY_OUID;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean enableCacheStdid;

    public DefaultApkBuildInfo(@NotNull Context context, boolean z) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.enableCacheStdid = z;
        this.TAG = "DefaultApkBuildInfo";
        this.context = context;
        this.KEY_DUID = "duid";
        this.KEY_OUID = "ouid";
    }

    @Override // com.oplus.aiunit.vision.dg0
    @Nullable
    public String a() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.dg0
    @Nullable
    public StdId b() {
        if (this.enableCacheStdid && this.stdId == null) {
            String string = SharePreferenceHelper.h().getString(this.KEY_DUID, "");
            String string2 = SharePreferenceHelper.h().getString(this.KEY_OUID, "");
            if ((string != null && !StringsKt.isBlank(string)) || (string2 != null && !StringsKt.isBlank(string2))) {
                this.stdId = new StdId(string, string2);
            }
            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.internal.common.content.DefaultApkBuildInfo$getStdId$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.e();
                }
            });
        }
        return this.stdId;
    }

    @Override // com.oplus.aiunit.vision.dg0
    @Nullable
    public StdId c() {
        StdId stdId = this.stdId;
        if (stdId != null) {
            return stdId;
        }
        e();
        return this.stdId;
    }

    public final void e() {
        String strE;
        synchronized (this) {
            try {
                if (this.stdId != null) {
                    Logger.b(upn.b(), this.TAG, "StdIDSDK buildStdId but stdId is not null", null, null, 12, null);
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    m7l.g(this.context);
                    if (m7l.h()) {
                        String strD = m7l.d(this.context);
                        if (m7l.f(this.context)) {
                            strE = m7l.e(this.context);
                        } else {
                            Logger.b(upn.b(), this.TAG, "getOUIDStatus is [" + m7l.f(this.context) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                            strE = "";
                        }
                        this.stdId = new StdId(strD, strE);
                        if (this.enableCacheStdid && !StringsKt.equals$default(SharePreferenceHelper.h().getString(this.KEY_DUID, ""), strD, false, 2, null)) {
                            SharePreferenceHelper.h().c(this.KEY_DUID, strD);
                        }
                        if (this.enableCacheStdid && !StringsKt.equals$default(SharePreferenceHelper.h().getString(this.KEY_OUID, ""), strD, false, 2, null)) {
                            SharePreferenceHelper.h().c(this.KEY_OUID, strE);
                        }
                        if (pf8.m.l()) {
                            Logger.b(upn.b(), this.TAG, "stdId=[" + this.stdId + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                        }
                    } else {
                        Logger.d(upn.b(), this.TAG, "StdIDSDK isSupported[" + m7l.h() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                    }
                    m7l.a(this.context);
                    Logger.b(upn.b(), this.TAG, "StdIDSDK get time=[" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dg0
    @NotNull
    public String getClientId() {
        return "";
    }
}
